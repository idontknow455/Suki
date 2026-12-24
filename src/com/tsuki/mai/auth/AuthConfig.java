package com.tsuki.mai.auth;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthConfig {
    public static final int APP_BUILD = 46;
    public static final String APP_VERSION = "1.7.2";
    private static final String DEFAULT_WORKER_URL = "https://tsuki-bot.kagedrop.workers.dev";
    public static final String FIREBASE_API_KEY = "AIzaSyDQAqS8GDsW8MUzlO3DQWl-fu5riyT7PfU";
    public static final String IDP_URL = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithIdp?key=AIzaSyDQAqS8GDsW8MUzlO3DQWl-fu5riyT7PfU";
    private static final String OVERRIDE_PREFS = "tsuki_auth_overrides";
    public static final String PLATFORM = "android";
    public static final String SIGN_UP_URL = "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=AIzaSyDQAqS8GDsW8MUzlO3DQWl-fu5riyT7PfU";
    public static final String TOKEN_URL = "https://securetoken.googleapis.com/v1/token?key=AIzaSyDQAqS8GDsW8MUzlO3DQWl-fu5riyT7PfU";
    public static final String UPDATE_URL = "https://identitytoolkit.googleapis.com/v1/accounts:update?key=AIzaSyDQAqS8GDsW8MUzlO3DQWl-fu5riyT7PfU";

    private AuthConfig() {
    }

    public static String getWorkerBaseUrl(Context context) {
        if (context != null) {
            String string = context.getApplicationContext().getSharedPreferences(OVERRIDE_PREFS, 0).getString("worker_url", null);
            if (isValidHttps(string)) {
                return trimTrailingSlash(string);
            }
            int identifier = context.getResources().getIdentifier("tsuki_worker_url", "string", context.getPackageName());
            if (identifier != 0) {
                String string2 = context.getString(identifier);
                if (isValidHttps(string2)) {
                    return trimTrailingSlash(string2);
                }
            }
        }
        try {
            Object objInvoke = Class.forName("com.tsuki.mai.security.NativeGuardBridge").getMethod("nativeGetConfig", Integer.TYPE).invoke(null, 2);
            if ((objInvoke instanceof String) && isValidHttps((String) objInvoke)) {
                return trimTrailingSlash((String) objInvoke);
            }
            return DEFAULT_WORKER_URL;
        } catch (Throwable th) {
            return DEFAULT_WORKER_URL;
        }
    }

    public static String getFallbackBotUsername(Context context) {
        String string;
        if (context == null) {
            return null;
        }
        try {
            int identifier = context.getResources().getIdentifier("tsuki_telegram_bot", "string", context.getPackageName());
            if (identifier != 0 && (string = context.getString(identifier)) != null && !string.trim().isEmpty()) {
                return string.trim().replace("@", "");
            }
        } catch (Throwable th) {
        }
        return null;
    }

    private static boolean isValidHttps(String str) {
        return str != null && str.trim().startsWith("https://");
    }

    private static String trimTrailingSlash(String str) {
        String strTrim = str.trim();
        while (strTrim.endsWith("/")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        return strTrim;
    }
}
