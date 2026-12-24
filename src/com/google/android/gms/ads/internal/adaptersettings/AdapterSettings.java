package com.google.android.gms.ads.internal.adaptersettings;

import p000.C0459g5;
import p000.SharedPreferencesOnSharedPreferenceChangeListenerC0858pc;

/* JADX INFO: loaded from: classes2.dex */
class AdapterSettings {
    private static volatile AdapterSettings instance;
    private final SharedPreferencesOnSharedPreferenceChangeListenerC0858pc adapterSettingsInternal = C0459g5.l844Z.ul9uLJUM;

    private boolean getBoolean(String str, boolean z) {
        SharedPreferencesOnSharedPreferenceChangeListenerC0858pc sharedPreferencesOnSharedPreferenceChangeListenerC0858pc = this.adapterSettingsInternal;
        sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.getClass();
        return !str.startsWith("adapter:") ? z : sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.ezDzCv6.optBoolean(str, z);
    }

    private float getFloat(String str, float f) {
        SharedPreferencesOnSharedPreferenceChangeListenerC0858pc sharedPreferencesOnSharedPreferenceChangeListenerC0858pc = this.adapterSettingsInternal;
        sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.getClass();
        return !str.startsWith("adapter:") ? f : (float) sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.ezDzCv6.optDouble(str, f);
    }

    public static AdapterSettings getInstance() {
        if (instance == null) {
            synchronized (AdapterSettings.class) {
                try {
                    if (instance == null) {
                        instance = new AdapterSettings();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private int getInt(String str, int i) {
        SharedPreferencesOnSharedPreferenceChangeListenerC0858pc sharedPreferencesOnSharedPreferenceChangeListenerC0858pc = this.adapterSettingsInternal;
        sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.getClass();
        return !str.startsWith("adapter:") ? i : sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.ezDzCv6.optInt(str, i);
    }

    private long getLong(String str, long j) {
        SharedPreferencesOnSharedPreferenceChangeListenerC0858pc sharedPreferencesOnSharedPreferenceChangeListenerC0858pc = this.adapterSettingsInternal;
        sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.getClass();
        return !str.startsWith("adapter:") ? j : sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.ezDzCv6.optLong(str, j);
    }

    private String getString(String str, String str2) {
        SharedPreferencesOnSharedPreferenceChangeListenerC0858pc sharedPreferencesOnSharedPreferenceChangeListenerC0858pc = this.adapterSettingsInternal;
        sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.getClass();
        return !str.startsWith("adapter:") ? str2 : sharedPreferencesOnSharedPreferenceChangeListenerC0858pc.ezDzCv6.optString(str, str2);
    }
}
