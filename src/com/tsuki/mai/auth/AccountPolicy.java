package com.tsuki.mai.auth;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountPolicy {
    public final String accountStatus;
    public final List<String> authProviders;
    public final String botUsername;
    public final String customMessage;
    public final long issuedAtMs;
    public final boolean offlineLocalMode;
    public final String pendingTelegramUsername;
    public final long policyTtlSec;
    public final List<String> restrictedFeatures;
    public final String restrictionReason;
    public final long sessionEpoch;
    public final long suspensionExpiresAtMs;
    public final String telegramId;
    public final boolean telegramLinked;
    public final String telegramUsername;
    public final String uid;
    public final long userNumber;
    public final String verificationReason;
    public final boolean verificationRequired;

    public enum GateState {
        CHECKING,
        LINK_REQUIRED,
        REFRESH_REQUIRED,
        RESTRICTED_LOCK,
        VERIFIED
    }

    private AccountPolicy(String str, long j, String str2, List<String> list, String str3, String str4, long j2, boolean z, String str5, String str6, boolean z2, String str7, String str8, String str9, List<String> list2, long j3, long j4, long j5, boolean z3) {
        this.uid = str;
        this.userNumber = j;
        this.accountStatus = str2;
        this.restrictedFeatures = Collections.unmodifiableList(list);
        this.customMessage = str3;
        this.restrictionReason = str4;
        this.suspensionExpiresAtMs = j2;
        this.verificationRequired = z;
        this.verificationReason = str5;
        this.pendingTelegramUsername = str6;
        this.telegramLinked = z2;
        this.telegramId = str7;
        this.telegramUsername = str8;
        this.botUsername = str9;
        this.authProviders = Collections.unmodifiableList(list2);
        this.sessionEpoch = j3;
        this.issuedAtMs = j4;
        this.policyTtlSec = j5;
        this.offlineLocalMode = z3;
    }

    public static AccountPolicy fromJson(String str) {
        long epochMilli;
        try {
            JSONObject jSONObject = new JSONObject(str);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("restrictedFeatures");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i, null);
                    if (strOptString != null && !strOptString.isEmpty()) {
                        arrayList.add(strOptString);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("authProviders");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2, null);
                    if (strOptString2 != null && !strOptString2.isEmpty()) {
                        arrayList2.add(strOptString2);
                    }
                }
            }
            String strOptNullable = optNullable(jSONObject, "suspensionExpiresAt");
            if (strOptNullable != null) {
                try {
                    epochMilli = Instant.parse(strOptNullable).toEpochMilli();
                } catch (Throwable th) {
                    epochMilli = 0;
                }
            } else {
                epochMilli = 0;
            }
            try {
                return new AccountPolicy(jSONObject.optString("uid", ""), jSONObject.optLong("userNumber", 0L), jSONObject.optString("accountStatus", "ACTIVE"), arrayList, optNullable(jSONObject, "customMessage"), optNullable(jSONObject, "restrictionReason"), epochMilli, jSONObject.optBoolean("verificationRequired", false), optNullable(jSONObject, "verificationReason"), optNullable(jSONObject, "pendingTelegramUsername"), jSONObject.optBoolean("telegramLinked", false), optNullable(jSONObject, "telegramId"), optNullable(jSONObject, "telegramUsername"), optNullable(jSONObject, "botUsername"), arrayList2, jSONObject.optLong("sessionEpoch", 1L), jSONObject.optLong("issuedAt", System.currentTimeMillis()), jSONObject.optLong("policyTtlSec", 900L), false);
            } catch (Throwable th2) {
                return null;
            }
        } catch (Throwable th3) {
            return null;
        }
    }

    public static AccountPolicy localOffline(String str) {
        return new AccountPolicy(str, 0L, "ACTIVE", Collections.singletonList("cloud_sync"), "Offline local mode — connect to internet to verify Telegram.", null, 0L, false, null, null, false, null, null, null, Collections.singletonList("offline_local"), 0L, System.currentTimeMillis(), 300L, true);
    }

    public static AccountPolicy localBannedFallback(String str) {
        return new AccountPolicy("", 0L, "BANNED", Collections.emptyList(), str != null ? str : "Your account has been disabled.", str != null ? str : "USER_DISABLED", 0L, false, null, null, false, null, null, null, Collections.emptyList(), 0L, System.currentTimeMillis(), 900L, false);
    }

    public boolean isBannedOrSuspended() {
        if ("BANNED".equals(this.accountStatus)) {
            return true;
        }
        if ("SUSPENDED".equals(this.accountStatus)) {
            return this.suspensionExpiresAtMs == 0 || System.currentTimeMillis() < this.suspensionExpiresAtMs;
        }
        return false;
    }

    public GateState getGateState() {
        if (isBannedOrSuspended()) {
            return GateState.RESTRICTED_LOCK;
        }
        if (this.offlineLocalMode) {
            return GateState.VERIFIED;
        }
        if (this.telegramLinked) {
            return this.verificationRequired ? GateState.REFRESH_REQUIRED : GateState.VERIFIED;
        }
        return GateState.LINK_REQUIRED;
    }

    public boolean isVerifiedForApp() {
        return getGateState() == GateState.VERIFIED;
    }

    public boolean isFeatureAllowed(String str) {
        if (isBannedOrSuspended()) {
            return false;
        }
        if (!this.offlineLocalMode && (!this.telegramLinked || this.verificationRequired)) {
            return false;
        }
        if (this.offlineLocalMode && "cloud_sync".equals(str)) {
            return false;
        }
        return !this.restrictedFeatures.contains(str);
    }

    public String getDisplayMessage(String str) {
        if (this.customMessage == null || this.customMessage.trim().isEmpty()) {
            return (this.restrictionReason == null || this.restrictionReason.trim().isEmpty()) ? str : this.restrictionReason;
        }
        return this.customMessage;
    }

    private static String optNullable(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        String strOptString = jSONObject.optString(str, "");
        if (strOptString.isEmpty() || "null".equals(strOptString)) {
            return null;
        }
        return strOptString;
    }
}
