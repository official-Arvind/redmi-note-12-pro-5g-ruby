package com.xiaomi.joyose.utils;

import android.content.Context;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public class y {
    public static int a(Context context, String str, int i2) {
        return Settings.System.getInt(context.getContentResolver(), str, i2);
    }

    public static String b(Context context, String str) {
        return Settings.System.getString(context.getContentResolver(), str);
    }

    public static void c(Context context, String str, int i2) {
        Settings.System.putInt(context.getContentResolver(), str, i2);
    }

    public static void d(Context context, String str, String str2) {
        Settings.System.putString(context.getContentResolver(), str, str2);
    }
}
