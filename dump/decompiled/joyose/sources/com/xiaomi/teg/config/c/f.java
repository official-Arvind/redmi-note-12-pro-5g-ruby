package com.xiaomi.teg.config.c;

import android.content.SharedPreferences;
import com.xiaomi.teg.config.g;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2807a = "teg_config_pref";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2808b = 1440;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2809c = "pref_update_interval";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2810d = "pref_last_update_time";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2811e = "pref_network_access_enabled";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2812f = "pref_local_max_version";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2813g = "pref_is_international_version";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f2814h = "pref_m_d";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f2815i = "pref_s_d";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f2816j = "pref_in_d";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static SharedPreferences f2817k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f2818l = false;

    public static void a() {
        f2817k = g.a().getSharedPreferences(f2807a, 0);
    }

    public static int b() {
        return f2817k.getInt(f2809c, f2808b);
    }

    public static long c() {
        return f2817k.getLong(f2810d, 0L);
    }

    public static boolean d() {
        return f2817k.getBoolean(f2811e, true);
    }

    public static long e() {
        return f2817k.getLong(f2812f, 0L);
    }

    public static boolean f() {
        return f2818l;
    }

    public static boolean g() {
        return f2817k.getBoolean(f2813g, false);
    }

    public static String h() {
        return f2817k.getString(f2814h, null);
    }

    public static String i() {
        return f2817k.getString(f2815i, null);
    }

    public static String j() {
        return f2817k.getString(f2816j, null);
    }

    public static void b(long j2) {
        f2817k.edit().putLong(f2812f, j2).apply();
    }

    public static void c(boolean z2) {
        f2817k.edit().putBoolean(f2813g, z2).apply();
    }

    public static void a(int i2) {
        f2817k.edit().putInt(f2809c, i2).apply();
    }

    public static void b(boolean z2) {
        f2818l = z2;
    }

    public static void a(long j2) {
        f2817k.edit().putLong(f2810d, j2).apply();
    }

    public static void b(String str) {
        f2817k.edit().putString(f2815i, str).apply();
    }

    public static void c(String str) {
        f2817k.edit().putString(f2816j, str).apply();
    }

    public static void a(boolean z2) {
        f2817k.edit().putBoolean(f2811e, z2).apply();
    }

    public static void a(String str) {
        f2817k.edit().putString(f2814h, str).apply();
    }
}
