package com.tsuki.mai.auth;

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class FirebaseAuthRestClient {
    private static final String TAG = "TsukiAuthClient";

    public enum Status {
        OK,
        USER_DISABLED,
        REAUTH_REQUIRED,
        NETWORK_ERROR
    }

    public static final class SessionResult {
        public final String errorMessage;
        public final String idToken;
        public final Status status;
        public final String uid;

        public SessionResult(Status status, String str, String str2, String str3) {
            this.status = status;
            this.uid = str;
            this.idToken = str2;
            this.errorMessage = str3;
        }
    }

    private FirebaseAuthRestClient() {
    }

    public static SessionResult ensureValidSession(Context context, SecureAuthStore secureAuthStore, boolean z) {
        String uid = secureAuthStore.getUid();
        String idToken = secureAuthStore.getIdToken();
        String refreshToken = secureAuthStore.getRefreshToken();
        long expiresAtMs = secureAuthStore.getExpiresAtMs();
        if (!z && uid != null && !uid.isEmpty() && idToken != null && !idToken.isEmpty() && System.currentTimeMillis() < expiresAtMs - 300000) {
            return new SessionResult(Status.OK, uid, idToken, null);
        }
        if (refreshToken != null && !refreshToken.isEmpty()) {
            SessionResult sessionResultRefreshIdToken = refreshIdToken(secureAuthStore, refreshToken);
            if (sessionResultRefreshIdToken.status == Status.OK || sessionResultRefreshIdToken.status == Status.USER_DISABLED || sessionResultRefreshIdToken.status == Status.NETWORK_ERROR) {
                return sessionResultRefreshIdToken;
            }
            if (secureAuthStore.hasNonAnonymousProvider()) {
                secureAuthStore.clearAuthSession();
                return new SessionResult(Status.REAUTH_REQUIRED, null, null, sessionResultRefreshIdToken.errorMessage);
            }
            secureAuthStore.clearAuthSession();
        }
        return signInAnonymously(secureAuthStore);
    }

    public static SessionResult refreshIdToken(SecureAuthStore secureAuthStore, String str) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        try {
            httpURLConnection = (HttpURLConnection) new URL(AuthConfig.TOKEN_URL).openConnection();
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(12000);
                httpURLConnection.setReadTimeout(12000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                String str2 = "grant_type=refresh_token&refresh_token=" + URLEncoder.encode(str, "UTF-8");
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(str2.getBytes(StandardCharsets.UTF_8));
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    String stream = readStream(responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream());
                    if (responseCode >= 200 && responseCode < 300) {
                        JSONObject jSONObject = new JSONObject(stream);
                        String string = jSONObject.getString("id_token");
                        String string2 = jSONObject.getString("refresh_token");
                        String string3 = jSONObject.getString("user_id");
                        secureAuthStore.saveAuthTokens(string3, string, string2, (jSONObject.optLong("expires_in", 3600L) * 1000) + System.currentTimeMillis());
                        SessionResult sessionResult = new SessionResult(Status.OK, string3, string, null);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return sessionResult;
                    }
                    String strExtractFirebaseError = extractFirebaseError(stream);
                    Log.w(TAG, "Token refresh HTTP " + responseCode + ": " + strExtractFirebaseError);
                    if ("USER_DISABLED".equals(strExtractFirebaseError)) {
                        SessionResult sessionResult2 = new SessionResult(Status.USER_DISABLED, null, null, strExtractFirebaseError);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return sessionResult2;
                    }
                    if (!"TOKEN_EXPIRED".equals(strExtractFirebaseError) && !"INVALID_REFRESH_TOKEN".equals(strExtractFirebaseError) && !"USER_NOT_FOUND".equals(strExtractFirebaseError)) {
                        SessionResult sessionResult3 = new SessionResult(Status.NETWORK_ERROR, null, null, strExtractFirebaseError);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return sessionResult3;
                    }
                    SessionResult sessionResult4 = new SessionResult(Status.REAUTH_REQUIRED, null, null, strExtractFirebaseError);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return sessionResult4;
                } catch (Throwable th2) {
                    if (outputStream == null) {
                        throw th2;
                    }
                    try {
                        outputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    Log.w(TAG, "Token refresh failed", th);
                    return new SessionResult(Status.NETWORK_ERROR, null, null, th.getMessage());
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
    }

    public static SessionResult signInAnonymously(SecureAuthStore secureAuthStore) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        try {
            httpURLConnection = (HttpURLConnection) new URL(AuthConfig.SIGN_UP_URL).openConnection();
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(12000);
                httpURLConnection.setReadTimeout(12000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write("{\"returnSecureToken\":true}".getBytes(StandardCharsets.UTF_8));
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    String stream = readStream(responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream());
                    if (responseCode < 200 || responseCode >= 300) {
                        SessionResult sessionResult = new SessionResult(Status.NETWORK_ERROR, null, null, extractFirebaseError(stream));
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return sessionResult;
                    }
                    JSONObject jSONObject = new JSONObject(stream);
                    String string = jSONObject.getString("localId");
                    String string2 = jSONObject.getString("idToken");
                    secureAuthStore.saveAuthTokens(string, string2, jSONObject.getString("refreshToken"), System.currentTimeMillis() + (jSONObject.optLong("expiresIn", 3600L) * 1000));
                    SessionResult sessionResult2 = new SessionResult(Status.OK, string, string2, null);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return sessionResult2;
                } catch (Throwable th2) {
                    if (outputStream == null) {
                        throw th2;
                    }
                    try {
                        outputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    Log.w(TAG, "Anonymous sign-in error", th);
                    return new SessionResult(Status.NETWORK_ERROR, null, null, th.getMessage());
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
    }

    public static String linkEmailPassword(SecureAuthStore secureAuthStore, String str, String str2) {
        Throwable th;
        String idToken = secureAuthStore.getIdToken();
        if (idToken == null || idToken.isEmpty()) {
            return "NO_ACTIVE_SESSION";
        }
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(AuthConfig.UPDATE_URL).openConnection();
            try {
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setConnectTimeout(12000);
                httpURLConnection2.setReadTimeout(12000);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("idToken", idToken);
                jSONObject.put("email", str);
                jSONObject.put("password", str2);
                jSONObject.put("returnSecureToken", true);
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                try {
                    outputStream.write(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    String stream = readStream(responseCode < 400 ? httpURLConnection2.getInputStream() : httpURLConnection2.getErrorStream());
                    if (responseCode < 200 || responseCode >= 300) {
                        String strExtractFirebaseError = extractFirebaseError(stream);
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return strExtractFirebaseError;
                    }
                    JSONObject jSONObject2 = new JSONObject(stream);
                    secureAuthStore.saveAuthTokens(jSONObject2.getString("localId"), jSONObject2.getString("idToken"), jSONObject2.getString("refreshToken"), System.currentTimeMillis() + (jSONObject2.optLong("expiresIn", 3600L) * 1000));
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return "OK";
                } catch (Throwable th2) {
                    if (outputStream == null) {
                        throw th2;
                    }
                    try {
                        outputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = httpURLConnection2;
                try {
                    return th.getMessage() != null ? th.getMessage() : "NETWORK_ERROR";
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static String linkGoogleIdToken(SecureAuthStore secureAuthStore, String str) {
        Throwable th;
        String idToken = secureAuthStore.getIdToken();
        if (idToken == null || idToken.isEmpty()) {
            return "NO_ACTIVE_SESSION";
        }
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(AuthConfig.IDP_URL).openConnection();
            try {
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setConnectTimeout(12000);
                httpURLConnection2.setReadTimeout(12000);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("idToken", idToken);
                jSONObject.put("postBody", "id_token=" + URLEncoder.encode(str, "UTF-8") + "&providerId=google.com");
                jSONObject.put("requestUri", "http://localhost");
                jSONObject.put("returnSecureToken", true);
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                try {
                    outputStream.write(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    String stream = readStream(responseCode < 400 ? httpURLConnection2.getInputStream() : httpURLConnection2.getErrorStream());
                    if (responseCode < 200 || responseCode >= 300) {
                        String strExtractFirebaseError = extractFirebaseError(stream);
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return strExtractFirebaseError;
                    }
                    JSONObject jSONObject2 = new JSONObject(stream);
                    secureAuthStore.saveAuthTokens(jSONObject2.getString("localId"), jSONObject2.getString("idToken"), jSONObject2.getString("refreshToken"), System.currentTimeMillis() + (jSONObject2.optLong("expiresIn", 3600L) * 1000));
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return "OK";
                } catch (Throwable th2) {
                    if (outputStream == null) {
                        throw th2;
                    }
                    try {
                        outputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = httpURLConnection2;
                try {
                    return th.getMessage() != null ? th.getMessage() : "NETWORK_ERROR";
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private static String extractFirebaseError(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("error");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("message", "");
                return !strOptString.isEmpty() ? strOptString : "AUTH_ERROR";
            }
            return "AUTH_ERROR";
        } catch (Throwable th) {
            return "AUTH_ERROR";
        }
    }

    static String readStream(InputStream inputStream) {
        if (inputStream == null) {
            return "";
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                    } else {
                        String string = sb.toString();
                        bufferedReader.close();
                        return string;
                    }
                    return "";
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            return "";
        }
    }
}
