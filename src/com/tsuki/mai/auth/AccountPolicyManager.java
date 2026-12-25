package com.tsuki.mai.auth;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import com.tsuki.mai.p006ui.CreditsBridge;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountPolicyManager {
    private static final long OFFLINE_GRACE_MS = 259200000;
    private static final long RESUME_THROTTLE_MS = 900000;
    private static final String TAG = "TsukiPolicyMgr";
    private static volatile AccountPolicyManager instance;
    private final Context appContext;
    private volatile AccountPolicy currentPolicy;
    private final SecureAuthStore store;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final AtomicBoolean syncInFlight = new AtomicBoolean(false);
    private final List<ActionCallback> pendingCheckCallbacks = new ArrayList();
    private final Random random = new Random();
    private volatile WeakReference<Activity> currentActivity = new WeakReference<>(null);
    private volatile boolean offlinePromptActive = false;
    private volatile String lastSyncError = null;

    public interface ActionCallback {
        void onComplete(boolean z, String str);
    }

    public interface CodeCallback {
        void onError(String str);

        void onSuccess(String str, String str2, String str3, long j);
    }

    private AccountPolicyManager(Context context) {
        AccountPolicy accountPolicyFromJson;
        this.appContext = context.getApplicationContext();
        this.store = new SecureAuthStore(this.appContext);
        String cachedPolicyJson = this.store.getCachedPolicyJson();
        if (cachedPolicyJson != null && (accountPolicyFromJson = AccountPolicy.fromJson(cachedPolicyJson)) != null) {
            this.currentPolicy = accountPolicyFromJson;
        }
    }

    public static AccountPolicyManager getInstance(Context context) {
        if (instance == null) {
            synchronized (AccountPolicyManager.class) {
                if (instance == null) {
                    instance = new AccountPolicyManager(context);
                }
            }
        }
        return instance;
    }

    public static void onActivityCreate(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            AccountPolicyManager accountPolicyManager = getInstance(activity);
            accountPolicyManager.currentActivity = new WeakReference<>(activity);
            accountPolicyManager.renderGateIfNeeded(activity);
            accountPolicyManager.triggerSync(activity, true, false);
        } catch (Throwable th) {
            Log.e(TAG, "onActivityCreate error", th);
        }
    }

    public static void onActivityResume(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            AccountPolicyManager accountPolicyManager = getInstance(activity);
            accountPolicyManager.currentActivity = new WeakReference<>(activity);
            if (accountPolicyManager.store.isPendingTelegramReturn()) {
                accountPolicyManager.store.setPendingTelegramReturn(false);
                accountPolicyManager.triggerSync(activity, false, true);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - accountPolicyManager.store.getLastPolicyFetchMs();
            if (accountPolicyManager.currentPolicy != null && accountPolicyManager.currentPolicy.isVerifiedForApp() && jCurrentTimeMillis < RESUME_THROTTLE_MS) {
                accountPolicyManager.renderGateIfNeeded(activity);
                return;
            }
            accountPolicyManager.triggerSync(activity, false, false);
        } catch (Throwable th) {
            Log.e(TAG, "onActivityResume error", th);
        }
    }

    public static boolean isFeatureAllowed(String str) {
        AccountPolicyManager accountPolicyManager = instance;
        if (accountPolicyManager == null) {
            return true;
        }
        AccountPolicy accountPolicy = accountPolicyManager.currentPolicy;
        if (accountPolicy == null) {
            return false;
        }
        return accountPolicy.isFeatureAllowed(str);
    }

    public static boolean checkFeatureOrNotify(final Context context, final String str) {
        final String displayMessage;
        if (isFeatureAllowed(str)) {
            return true;
        }
        AccountPolicyManager accountPolicyManager = instance;
        AccountPolicy accountPolicy = accountPolicyManager != null ? accountPolicyManager.currentPolicy : null;
        if (accountPolicy != null) {
            displayMessage = accountPolicy.getDisplayMessage("Feature '" + str + "' is currently restricted on your account.");
        } else {
            displayMessage = "Please verify your Telegram account before using this feature.";
        }
        if (context != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.5
                @Override // java.lang.Runnable
                public final void run() {
                    AccountPolicyManager.lambda$checkFeatureOrNotify$0(context, str, displayMessage);
                }
            });
            return false;
        }
        return false;
    }

    static /* synthetic */ void lambda$checkFeatureOrNotify$0(Context context, String str, String str2) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing()) {
                TelegramGateOverlay.showFeatureRestrictedDialog(activity, str, str2);
                return;
            }
        }
        Toast.makeText(context, str2, 1).show();
    }

    public static boolean isProUnlocked() {
        AccountPolicy accountPolicy;
        AccountPolicyManager accountPolicyManager = instance;
        if (accountPolicyManager == null || (accountPolicy = accountPolicyManager.currentPolicy) == null) {
            return true;
        }
        if (accountPolicy.isBannedOrSuspended()) {
            return false;
        }
        return !accountPolicy.restrictedFeatures.contains("pro_features");
    }

    public static String getProfileTelegramSummary() {
        AccountPolicyManager accountPolicyManager = instance;
        AccountPolicy accountPolicy = accountPolicyManager != null ? accountPolicyManager.currentPolicy : null;
        if (accountPolicy == null) {
            return "Checking...";
        }
        if (accountPolicy.offlineLocalMode) {
            return "Offline Mode";
        }
        if (accountPolicy.isBannedOrSuspended()) {
            return accountPolicy.accountStatus;
        }
        if (accountPolicy.verificationRequired) {
            return "Refresh Required";
        }
        if (accountPolicy.telegramLinked) {
            if (accountPolicy.telegramUsername == null || accountPolicy.telegramUsername.isEmpty()) {
                return "ID " + accountPolicy.telegramId + " 遯ｶｽ｢ Verified";
            }
            return "@" + accountPolicy.telegramUsername + " 遯ｶｽ｢ Verified";
        }
        return "Not Linked";
    }

    public static String getProfileMemberSummary() {
        String str;
        AccountPolicyManager accountPolicyManager = instance;
        AccountPolicy accountPolicy = accountPolicyManager != null ? accountPolicyManager.currentPolicy : null;
        if (accountPolicy == null) {
            return "Syncing...";
        }
        if (accountPolicy.offlineLocalMode) {
            return "Local Offline";
        }
        if (accountPolicy.userNumber > 0) {
            str = "#" + accountPolicy.userNumber;
        } else {
            str = "Pending";
        }
        return str + " 遯ｶｽ｢ " + accountPolicy.accountStatus;
    }

    public AccountPolicy getCurrentPolicy() {
        return this.currentPolicy;
    }

    public SecureAuthStore getStore() {
        return this.store;
    }

    public boolean isOfflinePromptActive() {
        return this.offlinePromptActive;
    }

    public String getLastSyncError() {
        return this.lastSyncError;
    }

    public void enterOfflineLocalMode() {
        AccountPolicy accountPolicy = this.currentPolicy;
        if (accountPolicy != null && accountPolicy.isBannedOrSuspended()) {
            return;
        }
        this.offlinePromptActive = false;
        String orCreatePendingLocalId = this.store.getOrCreatePendingLocalId();
        this.currentPolicy = AccountPolicy.localOffline(orCreatePendingLocalId);
        CreditsBridge.safeSyncGate(this.appContext, true, orCreatePendingLocalId, null);
        renderGateOnMain();
    }

    public void manualRefreshNow(Activity activity) {
        manualRefreshNow(activity, null);
    }

    public void manualRefreshNow(Activity activity, ActionCallback actionCallback) {
        if (activity != null) {
            this.currentActivity = new WeakReference<>(activity);
        }
        if (actionCallback != null) {
            synchronized (this.pendingCheckCallbacks) {
                this.pendingCheckCallbacks.add(actionCallback);
            }
        }
        triggerSync(activity, false, true);
    }

    public void triggerSync(Activity activity, final boolean z, final boolean z2) {
        if (!this.syncInFlight.compareAndSet(false, true)) {
            return;
        }
        this.offlinePromptActive = false;
        if (activity != null) {
            renderGateIfNeeded(activity);
        }
        this.executor.execute(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.15
            @Override // java.lang.Runnable
            public final void run() {
                AccountPolicyManager.this.m380lambda$triggerSync$1$comtsukitsukiauthAccountPolicyManager(z, z2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$triggerSync$1$com-tsuki-tsuki-auth-AccountPolicyManager, reason: not valid java name */
    /* synthetic */ void m380lambda$triggerSync$1$comtsukitsukiauthAccountPolicyManager(boolean z, boolean z2) {
        try {
            performSyncInternal(z, z2);
        } catch (Throwable th) {
            try {
                Log.e(TAG, "Sync failed", th);
                handleOfflineOrTransientFailure(th.getMessage());
            } finally {
                this.syncInFlight.set(false);
                notifyPendingCheckCallbacks();
                renderGateOnMain();
            }
        }
    }

    private void notifyPendingCheckCallbacks() {
        final String displayMessage;
        synchronized (this.pendingCheckCallbacks) {
            if (this.pendingCheckCallbacks.isEmpty()) {
                return;
            }
            final ArrayList arrayList = new ArrayList(this.pendingCheckCallbacks);
            this.pendingCheckCallbacks.clear();
            AccountPolicy accountPolicy = this.currentPolicy;
            final boolean z = (accountPolicy == null || !accountPolicy.isVerifiedForApp() || this.offlinePromptActive) ? false : true;
            if (z) {
                displayMessage = "Verified";
            } else if (accountPolicy != null && accountPolicy.isBannedOrSuspended()) {
                displayMessage = accountPolicy.getDisplayMessage("Account restricted");
            } else if (this.offlinePromptActive) {
                displayMessage = "Could not reach server";
            } else {
                displayMessage = "Not verified";
            }
            this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.6
                @Override // java.lang.Runnable
                public final void run() {
                    AccountPolicyManager.lambda$notifyPendingCheckCallbacks$2(arrayList, z, displayMessage);
                }
            });
        }
    }

    static /* synthetic */ void lambda$notifyPendingCheckCallbacks$2(List list, boolean z, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ActionCallback) it.next()).onComplete(z, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01db  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13, types: [int] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v3 */
    private void performSyncInternal(boolean z, boolean z2) {
        Object r13;
        String message;
        Object r3 = 0;
        FirebaseAuthRestClient.SessionResult sessionResultEnsureValidSession = FirebaseAuthRestClient.ensureValidSession(this.appContext, this.store, false);
        if (sessionResultEnsureValidSession.status == FirebaseAuthRestClient.Status.USER_DISABLED) {
            String strFetchBanReasonFallback = fetchBanReasonFallback(this.store.getUid(), "Your account has been permanently banned.");
            AccountPolicy accountPolicyLocalBannedFallback = AccountPolicy.localBannedFallback(strFetchBanReasonFallback);
            this.currentPolicy = accountPolicyLocalBannedFallback;
            this.store.savePolicyJson("{\"accountStatus\":\"BANNED\",\"restrictionReason\":" + JSONObject.quote(strFetchBanReasonFallback) + ",\"customMessage\":" + JSONObject.quote(strFetchBanReasonFallback) + ",\"telegramLinked\":false}", false);
            this.lastSyncError = "ACCOUNT_BANNED";
            applyRuntimeSideEffects(accountPolicyLocalBannedFallback);
            return;
        }
        if (sessionResultEnsureValidSession.status != FirebaseAuthRestClient.Status.OK) {
            handleOfflineOrTransientFailure(sessionResultEnsureValidSession.errorMessage);
            return;
        }
        String str = z ? "/v1/bootstrapAndCheckSession" : "/v1/getAccountPolicy";
        long[] jArr = {0, 2000, 5000, 15000};
        FirebaseAuthRestClient.SessionResult sessionResultEnsureValidSession2 = sessionResultEnsureValidSession;
        int i = 0;
        for (int i2 = 4; i < i2; i2 = 4) {
            if (jArr[i] > 0) {
                try {
                    Thread.sleep(jArr[i] + ((long) this.random.nextInt(700)));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appVersion", AuthConfig.APP_VERSION);
                jSONObject.put("appBuild", 46);
                jSONObject.put("platform", AuthConfig.PLATFORM);
                try {
                    jSONObject.put("forceTelegramSync", z2);
                    String legacyOfflineId = this.store.getLegacyOfflineId();
                    if (legacyOfflineId != null) {
                        jSONObject.put("legacyOfflineId", legacyOfflineId);
                    }
                    HttpResponse httpResponsePostWorker = postWorker(str, sessionResultEnsureValidSession2.idToken, jSONObject.toString());
                    r13 = httpResponsePostWorker.code;
                    if (r13 == 200) {
                        try {
                            AccountPolicy accountPolicyFromJson = AccountPolicy.fromJson(httpResponsePostWorker.body);
                            if (accountPolicyFromJson != null) {
                                this.currentPolicy = accountPolicyFromJson;
                                this.lastSyncError = null;
                                this.offlinePromptActive = r3;
                                this.store.clearLegacyOfflineId();
                                this.store.saveAuthProviders(String.join(",", accountPolicyFromJson.authProviders));
                                this.store.savePolicyJson(httpResponsePostWorker.body, accountPolicyFromJson.isVerifiedForApp());
                                applyRuntimeSideEffects(accountPolicyFromJson);
                                return;
                            }
                            r13 = 0;
                        } catch (Throwable th) {
                            th = th;
                            r13 = 0;
                            if (th.getMessage() != null) {
                                message = th.getMessage();
                            } else {
                                message = "Network unavailable";
                            }
                            this.lastSyncError = message;
                        }
                    } else if (httpResponsePostWorker.code == 401 && i == 0) {
                        sessionResultEnsureValidSession2 = FirebaseAuthRestClient.ensureValidSession(this.appContext, this.store, true);
                        if (sessionResultEnsureValidSession2.status == FirebaseAuthRestClient.Status.USER_DISABLED) {
                            AccountPolicy accountPolicyLocalBannedFallback2 = AccountPolicy.localBannedFallback("Your account has been banned.");
                            this.currentPolicy = accountPolicyLocalBannedFallback2;
                            applyRuntimeSideEffects(accountPolicyLocalBannedFallback2);
                            return;
                        } else {
                            if (sessionResultEnsureValidSession2.status != FirebaseAuthRestClient.Status.OK) {
                                handleOfflineOrTransientFailure(sessionResultEnsureValidSession2.errorMessage);
                                return;
                            }
                            r13 = 0;
                        }
                    } else {
                        if (httpResponsePostWorker.code == 403) {
                            String strExtractBanReason = extractBanReason(httpResponsePostWorker.body, "Your account has been permanently banned.");
                            AccountPolicy accountPolicyLocalBannedFallback3 = AccountPolicy.localBannedFallback(strExtractBanReason);
                            this.currentPolicy = accountPolicyLocalBannedFallback3;
                            this.store.savePolicyJson("{\"accountStatus\":\"BANNED\",\"restrictionReason\":" + JSONObject.quote(strExtractBanReason) + ",\"customMessage\":" + JSONObject.quote(strExtractBanReason) + ",\"telegramLinked\":false}", false);
                            this.lastSyncError = "ACCOUNT_BANNED";
                            applyRuntimeSideEffects(accountPolicyLocalBannedFallback3);
                            return;
                        }
                        try {
                            r13 = 0;
                            if (httpResponsePostWorker.code != 429 && httpResponsePostWorker.code < 500) {
                                this.lastSyncError = extractErrorMessage(httpResponsePostWorker.body, "HTTP " + httpResponsePostWorker.code);
                                break;
                            }
                            this.lastSyncError = "Server busy (" + httpResponsePostWorker.code + ")";
                        } catch (Throwable th2) {
                            th = th2;
                            if (th.getMessage() != null) {
                                message = th.getMessage();
                            } else {
                                message = "Network unavailable";
                            }
                            this.lastSyncError = message;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r13 = r3;
                    if (th.getMessage() != null) {
                        message = th.getMessage();
                    } else {
                        message = "Network unavailable";
                    }
                    this.lastSyncError = message;
                    i++;
                    r3 = r13;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            i++;
            r3 = r13;
        }
        handleOfflineOrTransientFailure(this.lastSyncError);
    }

    private void handleOfflineOrTransientFailure(String str) {
        if (str == null) {
            str = "Offline";
        }
        this.lastSyncError = str;
        AccountPolicy accountPolicy = this.currentPolicy;
        if (accountPolicy != null) {
            if (accountPolicy.isBannedOrSuspended()) {
                applyRuntimeSideEffects(accountPolicy);
                return;
            }
            long lastVerifiedAtMs = this.store.getLastVerifiedAtMs();
            if (accountPolicy.isVerifiedForApp() && lastVerifiedAtMs > 0 && System.currentTimeMillis() - lastVerifiedAtMs < OFFLINE_GRACE_MS) {
                applyRuntimeSideEffects(accountPolicy);
                return;
            }
        }
        this.offlinePromptActive = true;
    }

    public void requestLinkCode(final boolean z, final CodeCallback codeCallback) {
        this.executor.execute(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.16
            @Override // java.lang.Runnable
            public final void run() {
                AccountPolicyManager.this.m20x5c508f5d(codeCallback, z);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0125  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.tsuki.mai.auth.AccountPolicyManager$CodeCallback] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX INFO: renamed from: lambda$requestLinkCode$7$com-tsuki-tsuki-auth-AccountPolicyManager */
    /* synthetic */ void m20x5c508f5d(final CodeCallback codeCallback, boolean z) {
        Object r4;
        Throwable th;
        final Object r5;
        final String message;
        final String str;
        final String str2;
        FirebaseAuthRestClient.SessionResult sessionResultEnsureValidSession = FirebaseAuthRestClient.ensureValidSession(this.appContext, this.store, false);
        if (sessionResultEnsureValidSession.status != FirebaseAuthRestClient.Status.OK) {
            final String str3 = sessionResultEnsureValidSession.errorMessage;
            this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.1
                @Override // java.lang.Runnable
                public final void run() {
                    AccountPolicyManager.lambda$requestLinkCode$3(codeCallback, str3);
                }
            });
            return;
        }
        String str4 = z ? "/v1/createTelegramRefreshCode" : "/v1/createTelegramLinkCode";
        try {
            HttpResponse httpResponsePostWorker = postWorker(str4, sessionResultEnsureValidSession.idToken, "{}");
            int i = httpResponsePostWorker.code;
            r4 = i;
            if (i == 401) {
                try {
                    FirebaseAuthRestClient.SessionResult sessionResultEnsureValidSession2 = FirebaseAuthRestClient.ensureValidSession(this.appContext, this.store, true);
                    FirebaseAuthRestClient.Status status = sessionResultEnsureValidSession2.status;
                    r4 = sessionResultEnsureValidSession2;
                    if (status == FirebaseAuthRestClient.Status.OK) {
                        httpResponsePostWorker = postWorker(str4, sessionResultEnsureValidSession2.idToken, "{}");
                        r4 = sessionResultEnsureValidSession2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r5 = codeCallback;
                    if (th.getMessage() != null) {
                        message = th.getMessage();
                    } else {
                        message = "Network error";
                    }
                    this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            r5.onError(message);
                        }
                    });
                }
            }
            try {
                if (httpResponsePostWorker.code < 200 || httpResponsePostWorker.code >= 300) {
                    final CodeCallback codeCallback2 = codeCallback;
                    final String strExtractErrorMessage = extractErrorMessage(httpResponsePostWorker.body, "Failed (" + httpResponsePostWorker.code + ")");
                    this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            codeCallback2.onError(strExtractErrorMessage);
                        }
                    });
                    r4 = codeCallback2;
                } else {
                    JSONObject jSONObject = new JSONObject(httpResponsePostWorker.body);
                    final String string = jSONObject.getString("code");
                    String strOptString = jSONObject.optString("botUsername", "");
                    if (strOptString.isEmpty() || "null".equals(strOptString)) {
                        String fallbackBotUsername = AuthConfig.getFallbackBotUsername(this.appContext);
                        if (fallbackBotUsername == null) {
                            fallbackBotUsername = "";
                        }
                        str = fallbackBotUsername;
                    } else {
                        str = strOptString;
                    }
                    String strOptString2 = jSONObject.optString("deepLinkUrl", "");
                    if ((strOptString2.isEmpty() || "null".equals(strOptString2)) && !str.isEmpty()) {
                        str2 = "https://t.me/" + str + "?start=" + (z ? "refresh_" : "link_") + jSONObject.optString("rawCode", string.replace("-", ""));
                    } else {
                        str2 = strOptString2;
                    }
                    final long jOptLong = jSONObject.optLong("expiresInSec", 600L);
                    final CodeCallback codeCallback3 = codeCallback;
                    this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            codeCallback3.onSuccess(string, str2, str, jOptLong);
                        }
                    });
                    r4 = codeCallback3;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                r5 = r4;
                if (th.getMessage() != null) {
                    message = th.getMessage();
                } else {
                    message = "Network error";
                }
                this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        r5.onError(message);
                    }
                });
            }
        } catch (Throwable th4) {
            th = th4;
            r4 = codeCallback;
        }
    }

    static /* synthetic */ void lambda$requestLinkCode$3(CodeCallback codeCallback, String str) {
        codeCallback.onError("Session error: " + str);
    }

    public void linkEmailPassword(final String str, final String str2, final ActionCallback actionCallback) {
        this.executor.execute(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.10
            @Override // java.lang.Runnable
            public final void run() {
                AccountPolicyManager.this.m18x265ae2d4(str, str2, actionCallback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$linkEmailPassword$10$com-tsuki-tsuki-auth-AccountPolicyManager */
    /* synthetic */ void m18x265ae2d4(String str, String str2, final ActionCallback actionCallback) {
        final String strLinkEmailPassword = FirebaseAuthRestClient.linkEmailPassword(this.store, str, str2);
        if ("OK".equals(strLinkEmailPassword)) {
            performSyncInternal(false, false);
            this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.8
                @Override // java.lang.Runnable
                public final void run() {
                    actionCallback.onComplete(true, "Email linked to your Tsuki account.");
                }
            });
        } else {
            this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.9
                @Override // java.lang.Runnable
                public final void run() {
                    actionCallback.onComplete(false, strLinkEmailPassword);
                }
            });
        }
    }

    public void unlinkTelegram(final ActionCallback actionCallback) {
        this.executor.execute(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.0
            @Override // java.lang.Runnable
            public final void run() {
                AccountPolicyManager.this.m21x92e7268(actionCallback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$unlinkTelegram$15$com-tsuki-tsuki-auth-AccountPolicyManager */
    /* synthetic */ void m21x92e7268(final ActionCallback actionCallback) {
        FirebaseAuthRestClient.SessionResult sessionResultEnsureValidSession = FirebaseAuthRestClient.ensureValidSession(this.appContext, this.store, false);
        if (sessionResultEnsureValidSession.status != FirebaseAuthRestClient.Status.OK) {
            this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.11
                @Override // java.lang.Runnable
                public final void run() {
                    actionCallback.onComplete(false, "Authentication required.");
                }
            });
            return;
        }
        try {
            HttpResponse httpResponsePostWorker = postWorker("/v1/unlinkTelegram", sessionResultEnsureValidSession.idToken, "{}");
            if (httpResponsePostWorker.code >= 200 && httpResponsePostWorker.code < 300) {
                performSyncInternal(false, false);
                renderGateOnMain();
                this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.12
                    @Override // java.lang.Runnable
                    public final void run() {
                        actionCallback.onComplete(true, "Telegram unlinked.");
                    }
                });
            } else {
                final String strExtractErrorMessage = extractErrorMessage(httpResponsePostWorker.body, "HTTP " + httpResponsePostWorker.code);
                this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.13
                    @Override // java.lang.Runnable
                    public final void run() {
                        actionCallback.onComplete(false, strExtractErrorMessage);
                    }
                });
            }
        } catch (Throwable th) {
            this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.14
                @Override // java.lang.Runnable
                public final void run() {
                    AccountPolicyManager.lambda$unlinkTelegram$14(actionCallback, th);
                }
            });
        }
    }

    static /* synthetic */ void lambda$unlinkTelegram$14(ActionCallback actionCallback, Throwable th) {
        actionCallback.onComplete(false, th.getMessage());
    }

    public void signOutAndReset(Activity activity) {
        this.store.clearAuthSession();
        this.store.clearPolicyCache();
        this.currentPolicy = null;
        this.offlinePromptActive = false;
        resetLegacyProfileManager();
        triggerSync(activity, true, false);
    }

    private void renderGateOnMain() {
        this.mainHandler.post(new Runnable() { // from class: com.tsuki.mai.auth.AccountPolicyManager.7
            @Override // java.lang.Runnable
            public final void run() {
                AccountPolicyManager.this.m19x346139a4();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$renderGateOnMain$16$com-tsuki-tsuki-auth-AccountPolicyManager */
    /* synthetic */ void m19x346139a4() {
        Activity activity = this.currentActivity.get();
        if (activity != null && !activity.isFinishing()) {
            renderGateIfNeeded(activity);
        }
    }

    private void renderGateIfNeeded(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        AccountPolicy accountPolicy = this.currentPolicy;
        if (accountPolicy != null && accountPolicy.isVerifiedForApp() && !this.offlinePromptActive) {
            TelegramGateOverlay.dismiss(activity);
        } else {
            TelegramGateOverlay.showOrUpdate(activity, this);
        }
    }

    private void applyRuntimeSideEffects(AccountPolicy accountPolicy) {
        try {
            if (accountPolicy.userNumber > 0) {
                this.appContext.getSharedPreferences("tsuki_user_profile", 0).edit().putLong("user_number", accountPolicy.userNumber).apply();
                Class<?> cls = Class.forName("N0DYOj99nj");
                Object obj = cls.getField("UHRdfFZU").get(null);
                if (obj != null) {
                    cls.getField("GNJJJSAf").setLong(obj, accountPolicy.userNumber);
                    cls.getField("CGCJaHsiIM").setBoolean(obj, true);
                }
            }
        } catch (Throwable th) {
        }
        try {
            Class<?> cls2 = Class.forName("com.google.firebase.crashlytics.FirebaseCrashlytics");
            Object objInvoke = cls2.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke != null) {
                if (accountPolicy.userNumber > 0) {
                    cls2.getMethod("setCustomKey", String.class, Long.TYPE).invoke(objInvoke, "user_number", Long.valueOf(accountPolicy.userNumber));
                }
                if (accountPolicy.uid != null && !accountPolicy.uid.isEmpty()) {
                    cls2.getMethod("setCustomKey", String.class, String.class).invoke(objInvoke, "firebase_uid", accountPolicy.uid);
                }
            }
        } catch (Throwable th2) {
        }
        try {
            Class.forName("Support_b7adf3").getMethod("ezDzCv6", new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable th3) {
        }
    }

    private void resetLegacyProfileManager() {
        try {
            Class<?> cls = Class.forName("N0DYOj99nj");
            Object obj = cls.getField("UHRdfFZU").get(null);
            if (obj != null) {
                cls.getField("GNJJJSAf").setLong(obj, 0L);
                cls.getField("CGCJaHsiIM").setBoolean(obj, false);
            }
        } catch (Throwable th) {
        }
    }

    private static final class HttpResponse {
        final String body;
        final int code;

        HttpResponse(int i, String str) {
            this.code = i;
            this.body = str;
        }
    }

    private HttpResponse postWorker(String str, String str2, String str3) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(AuthConfig.getWorkerBaseUrl(this.appContext) + str).openConnection();
        try {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setConnectTimeout(12000);
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            if (str2 != null && !str2.isEmpty()) {
                httpURLConnection.setRequestProperty("Authorization", "Bearer " + str2);
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(str3.getBytes(StandardCharsets.UTF_8));
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                HttpResponse httpResponse = new HttpResponse(responseCode, FirebaseAuthRestClient.readStream(responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream()));
                httpURLConnection.disconnect();
                return httpResponse;
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            httpURLConnection.disconnect();
            throw th3;
        }
    }

    private String fetchBanReasonFallback(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", str);
            HttpResponse httpResponsePostWorker = postWorker("/v1/banStatus", null, jSONObject.toString());
            if (httpResponsePostWorker.code >= 200 && httpResponsePostWorker.code < 300) {
                return extractBanReason(httpResponsePostWorker.body, str2);
            }
        } catch (Throwable th) {
        }
        return str2;
    }

    private static String extractBanReason(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("restrictionReason", "");
            if (!strOptString.isEmpty() && !"null".equals(strOptString)) {
                return strOptString;
            }
            String strOptString2 = jSONObject.optString("customMessage", "");
            if (!strOptString2.isEmpty() && !"null".equals(strOptString2)) {
                return strOptString2;
            }
            String strOptString3 = jSONObject.optString("message", "");
            if (!strOptString3.isEmpty() && !"null".equals(strOptString3)) {
                return strOptString3;
            }
        } catch (Throwable th) {
        }
        return str2;
    }

    private static String extractErrorMessage(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("message", "");
            if (!strOptString.isEmpty()) {
                return strOptString;
            }
            String strOptString2 = jSONObject.optString("error", "");
            if (!strOptString2.isEmpty()) {
                return strOptString2;
            }
        } catch (Throwable th) {
        }
        return str2;
    }
}
