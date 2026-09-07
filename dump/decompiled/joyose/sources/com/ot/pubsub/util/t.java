package com.ot.pubsub.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f881a = "SysPrefUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f882b = "one_track_pub_sub";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f883c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static SharedPreferences.Editor f884d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f885e = "loc_token";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f886f = "loc_config";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f887g = "pub_sub_secret_key_data";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f888h = "last_secret_key_time";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f889i = "pref_custom_privacy_policy_";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f890j = "pref_instance_id";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f891k = "pref_instance_id_last_use_time";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f892l = "custom_id";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f893m = "first_launch_time";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f894n = "next_update_common_conf_time";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f895o = "common_cloud_data";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f896p = "common_config_hash";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f897q = "region_rul";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f898r = "app_config_region";

    private static String a(String str, String str2) {
        m();
        return f883c.getString(str, str2);
    }

    private static void b(String str, String str2) {
        m();
        f884d.putString(str, str2).apply();
    }

    private static void c(String str, boolean z2) {
        m();
        f884d.putBoolean(str, z2).apply();
    }

    public static String d() {
        return a(f887g, "");
    }

    public static long e() {
        return a(f888h, 0L);
    }

    public static String f() {
        return a(f890j, "");
    }

    public static long g() {
        return a(f893m, 0L);
    }

    public static String h() {
        return a(f895o, "");
    }

    public static long i() {
        return a(f894n, 0L);
    }

    public static String j() {
        return a(f897q, "");
    }

    public static String k() {
        return a(f896p, "");
    }

    public static String l() {
        return a(f898r, "");
    }

    private static void m() {
        if (f884d != null) {
            return;
        }
        synchronized (t.class) {
            if (f884d == null) {
                SharedPreferences sharedPreferences = b.a().getSharedPreferences(f882b, 0);
                f883c = sharedPreferences;
                f884d = sharedPreferences.edit();
            }
        }
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return b(f889i + str, true);
    }

    public static void e(String str) {
        b(f890j, str);
        a(v.a());
    }

    public static void f(String str) {
        b(f895o, str);
    }

    public static void g(String str) {
        b(f897q, str);
    }

    public static void h(String str) {
        b(f896p, str);
    }

    public static void i(String str) {
        b(f898r, str);
    }

    private static long a(String str, long j2) {
        m();
        return f883c.getLong(str, j2);
    }

    private static void b(String str, long j2) {
        m();
        f884d.putLong(str, j2).apply();
    }

    public static String c() {
        return a(f886f, "");
    }

    public static void c(String str) {
        b(f887g, str);
    }

    public static void d(long j2) {
        b(f894n, j2);
    }

    private static void a(String str, float f2) {
        m();
        f884d.putFloat(str, f2).apply();
    }

    private static boolean b(String str, boolean z2) {
        m();
        return f883c.getBoolean(str, z2);
    }

    public static void c(long j2) {
        b(f893m, j2);
    }

    public static long a() {
        return a(f891k, 0L);
    }

    private static float b(String str, float f2) {
        m();
        return f883c.getFloat(str, f2);
    }

    public static void a(long j2) {
        b(f891k, j2);
    }

    public static void a(String str) {
        b(f885e, str);
    }

    public static String b() {
        return a(f885e, "");
    }

    public static void a(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c(f889i + str, z2);
    }

    public static void b(String str) {
        b(f886f, str);
    }

    public static void b(long j2) {
        b(f888h, j2);
    }

    public static void a(Context context, String str) {
        b(f892l, str);
    }

    public static String a(Context context) {
        return a(f892l, "");
    }
}
