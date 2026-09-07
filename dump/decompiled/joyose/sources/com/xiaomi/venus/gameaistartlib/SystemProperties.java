package com.xiaomi.venus.gameaistartlib;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class SystemProperties {
    private static final String TAG = "SystemProperties";

    public static String get(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e2) {
            Log.e(TAG, "get e", e2);
            return str2;
        }
    }

    public static Boolean getBoolean(String str, boolean z2) {
        try {
            return Boolean.valueOf(((Boolean) Class.forName("android.os.SystemProperties").getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, str, Boolean.valueOf(z2))).booleanValue());
        } catch (Exception e2) {
            Log.e(TAG, "getBoolean e", e2);
            return Boolean.valueOf(z2);
        }
    }

    public static int getInt(String str, int i2) {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i2))).intValue();
        } catch (Exception e2) {
            Log.e(TAG, "getInt e", e2);
            return i2;
        }
    }

    public static long getLong(String str, long j2) {
        try {
            return ((Long) Class.forName("android.os.SystemProperties").getMethod("getLong", String.class, Long.TYPE).invoke(null, str, Long.valueOf(j2))).longValue();
        } catch (Exception e2) {
            Log.e(TAG, "getLong e", e2);
            return j2;
        }
    }

    public static void set(String str, String str2) {
        try {
            Class.forName("android.os.SystemProperties").getMethod("set", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e2) {
            Log.e(TAG, "set e", e2);
        }
    }

    public static String get(String str) {
        return get(str, "");
    }
}
