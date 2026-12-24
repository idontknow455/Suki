package com.tsuki.mai.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.tsuki.mai.p006ui.CreditsBridge;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes3.dex */
public final class SecureAuthStore {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    private static final String AUTH_PREFS = "tsuki_firebase_auth";
    private static final String CIPHER_ALGO = "AES/GCM/NoPadding";
    private static final String ENC_PREFIX = "v1:";
    private static final String KEY_ALIAS = "tsuki_auth_aes_v1";
    private static final String K_EXPIRES_AT = "firebase_token_expires_at";
    private static final String K_ID_TOKEN = "firebase_id_token";
    private static final String K_LAST_PROVIDERS = "auth_providers";
    private static final String K_LEGACY_OFFLINE = "legacy_offline_id";
    private static final String K_PENDING_LOCAL = "pending_local_id";
    private static final String K_REFRESH_TOKEN = "firebase_refresh_token";
    private static final String K_UID = "firebase_uid";
    private static final String POLICY_PREFS = "tsuki_policy_cache";
    private static final String PROFILE_PREFS = "tsuki_user_profile";
    private static final String P_LAST_FETCH = "last_policy_fetch_ms";
    private static final String P_PENDING_TG = "pending_telegram_return";
    private static final String P_POLICY_JSON = "cached_policy_json";
    private static final String P_VERIFIED_AT = "last_verified_at_ms";
    private final Context appContext;
    private final SharedPreferences authPrefs;
    private final SharedPreferences policyPrefs;
    private final SharedPreferences profilePrefs;

    public SecureAuthStore(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.authPrefs = applicationContext.getSharedPreferences(AUTH_PREFS, 0);
        this.policyPrefs = applicationContext.getSharedPreferences(POLICY_PREFS, 0);
        this.profilePrefs = applicationContext.getSharedPreferences(PROFILE_PREFS, 0);
        migrateAndSanitize();
    }

    private void migrateAndSanitize() {
        String string;
        AccountPolicy accountPolicyFromJson;
        String strDecryptString = decryptString(this.authPrefs.getString(K_UID, null));
        if (strDecryptString != null && strDecryptString.startsWith("offline_")) {
            this.authPrefs.edit().putString(K_LEGACY_OFFLINE, strDecryptString).remove(K_UID).remove(K_ID_TOKEN).remove(K_REFRESH_TOKEN).remove(K_EXPIRES_AT).apply();
        } else if (strDecryptString != null && (string = this.authPrefs.getString(K_UID, null)) != null && !string.startsWith(ENC_PREFIX)) {
            saveAuthTokens(strDecryptString, decryptString(this.authPrefs.getString(K_ID_TOKEN, null)), decryptString(this.authPrefs.getString(K_REFRESH_TOKEN, null)), this.authPrefs.getLong(K_EXPIRES_AT, 0L));
        }
        String cachedPolicyJson = getCachedPolicyJson();
        if (cachedPolicyJson != null && this.policyPrefs.getBoolean("gate_verified", false) && (accountPolicyFromJson = AccountPolicy.fromJson(cachedPolicyJson)) != null && accountPolicyFromJson.isVerifiedForApp()) {
            CreditsBridge.safeSyncGate(this.appContext, true, accountPolicyFromJson.uid != null ? accountPolicyFromJson.uid : "", cachedPolicyJson);
        }
    }

    public synchronized void saveAuthTokens(String str, String str2, String str3, long j) {
        if (str != null) {
            if (!str.isEmpty() && !str.startsWith("offline_")) {
                SharedPreferences.Editor editorEdit = this.authPrefs.edit();
                editorEdit.putString(K_UID, encryptString(str));
                if (str2 != null) {
                    editorEdit.putString(K_ID_TOKEN, encryptString(str2));
                }
                if (str3 != null) {
                    editorEdit.putString(K_REFRESH_TOKEN, encryptString(str3));
                }
                editorEdit.putLong(K_EXPIRES_AT, j);
                editorEdit.remove(K_PENDING_LOCAL);
                editorEdit.apply();
            }
        }
    }

    public String getUid() {
        String strDecryptString = decryptString(this.authPrefs.getString(K_UID, null));
        if (strDecryptString == null || !strDecryptString.startsWith("offline_")) {
            return strDecryptString;
        }
        return null;
    }

    public String getIdToken() {
        return decryptString(this.authPrefs.getString(K_ID_TOKEN, null));
    }

    public String getRefreshToken() {
        return decryptString(this.authPrefs.getString(K_REFRESH_TOKEN, null));
    }

    public long getExpiresAtMs() {
        return this.authPrefs.getLong(K_EXPIRES_AT, 0L);
    }

    public String getLegacyOfflineId() {
        return this.authPrefs.getString(K_LEGACY_OFFLINE, null);
    }

    public void clearLegacyOfflineId() {
        this.authPrefs.edit().remove(K_LEGACY_OFFLINE).apply();
    }

    public String getOrCreatePendingLocalId() {
        String string = this.authPrefs.getString(K_PENDING_LOCAL, null);
        if (string == null || string.isEmpty()) {
            String str = "local_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16);
            this.authPrefs.edit().putString(K_PENDING_LOCAL, str).apply();
            return str;
        }
        return string;
    }

    public void saveAuthProviders(String str) {
        this.authPrefs.edit().putString(K_LAST_PROVIDERS, str).apply();
    }

    public boolean hasNonAnonymousProvider() {
        String string = this.authPrefs.getString(K_LAST_PROVIDERS, "anonymous");
        if (string == null) {
            return false;
        }
        for (String str : string.split(",")) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty() && !"anonymous".equals(strTrim)) {
                return true;
            }
        }
        return false;
    }

    public synchronized void clearAuthSession() {
        this.authPrefs.edit().remove(K_UID).remove(K_ID_TOKEN).remove(K_REFRESH_TOKEN).remove(K_EXPIRES_AT).remove(K_LAST_PROVIDERS).apply();
        this.profilePrefs.edit().remove("user_number").apply();
    }

    public synchronized void savePolicyJson(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.policyPrefs.edit();
        editorEdit.putString(P_POLICY_JSON, encryptString(str));
        long jCurrentTimeMillis = System.currentTimeMillis();
        editorEdit.putLong(P_LAST_FETCH, jCurrentTimeMillis);
        if (z) {
            editorEdit.putLong(P_VERIFIED_AT, jCurrentTimeMillis);
        }
        editorEdit.putBoolean("gate_verified", z);
        editorEdit.apply();
        String strOptString = "";
        if (str != null) {
            try {
                strOptString = new JSONObject(str).optString("uid", "");
            } catch (Throwable th) {
            }
        }
        if ((strOptString == null || strOptString.isEmpty()) && (strOptString = getUid()) == null) {
            strOptString = "";
        }
        CreditsBridge.safeSyncGate(this.appContext, z, strOptString, str);
    }

    public String getCachedPolicyJson() {
        return decryptString(this.policyPrefs.getString(P_POLICY_JSON, null));
    }

    public long getLastVerifiedAtMs() {
        return this.policyPrefs.getLong(P_VERIFIED_AT, 0L);
    }

    public long getLastPolicyFetchMs() {
        return this.policyPrefs.getLong(P_LAST_FETCH, 0L);
    }

    public void setPendingTelegramReturn(boolean z) {
        this.policyPrefs.edit().putBoolean(P_PENDING_TG, z).apply();
    }

    public boolean isPendingTelegramReturn() {
        return this.policyPrefs.getBoolean(P_PENDING_TG, false);
    }

    public synchronized void clearPolicyCache() {
        this.policyPrefs.edit().clear().apply();
        CreditsBridge.safeSyncGate(this.appContext, false, "", null);
    }

    private SecretKey getOrCreateKey() throws Exception {
        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
        keyStore.load(null);
        if (keyStore.containsAlias(KEY_ALIAS)) {
            KeyStore.Entry entry = keyStore.getEntry(KEY_ALIAS, null);
            if (entry instanceof KeyStore.SecretKeyEntry) {
                return ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            }
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", ANDROID_KEYSTORE);
        keyGenerator.init(new KeyGenParameterSpec.Builder(KEY_ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        return keyGenerator.generateKey();
    }

    private String encryptString(String str) {
        if (str == null) {
            return null;
        }
        try {
            SecretKey orCreateKey = getOrCreateKey();
            Cipher cipher = Cipher.getInstance(CIPHER_ALGO);
            cipher.init(1, orCreateKey);
            byte[] iv = cipher.getIV();
            byte[] bArrDoFinal = cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iv.length + 1 + bArrDoFinal.length);
            byteBufferAllocate.put((byte) iv.length);
            byteBufferAllocate.put(iv);
            byteBufferAllocate.put(bArrDoFinal);
            return ENC_PREFIX + Base64.encodeToString(byteBufferAllocate.array(), 2);
        } catch (Throwable th) {
            return str;
        }
    }

    private String decryptString(String str) {
        if (str == null) {
            return null;
        }
        if (!str.startsWith(ENC_PREFIX)) {
            return str;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(Base64.decode(str.substring(ENC_PREFIX.length()), 2));
            int i = byteBufferWrap.get() & 255;
            if (i >= 8 && i <= 32 && byteBufferWrap.remaining() >= i + 1) {
                byte[] bArr = new byte[i];
                byteBufferWrap.get(bArr);
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr2);
                SecretKey orCreateKey = getOrCreateKey();
                Cipher cipher = Cipher.getInstance(CIPHER_ALGO);
                cipher.init(2, orCreateKey, new GCMParameterSpec(Token.CATCH, bArr));
                return new String(cipher.doFinal(bArr2), StandardCharsets.UTF_8);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }
}
