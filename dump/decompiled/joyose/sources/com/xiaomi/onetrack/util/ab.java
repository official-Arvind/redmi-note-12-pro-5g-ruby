package com.xiaomi.onetrack.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class ab {
    private static final String A = "onetrack_user_id";
    private static final String B = "onetrack_user_type";
    private static final String C = "custom_id";
    private static final String D = "page_end";
    private static final String E = "last_app_version";
    private static final String F = "first_launch_time";
    private static final String G = "pref_custom_privacy_policy_";
    private static final String H = "app_config_region";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2482a = "onetrack";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2483b = "one_track_pref";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f2484c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static SharedPreferences.Editor f2485d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2486e = "last_upload_active_time";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2487f = "last_upload_usage_time";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2488g = "last_collect_crash_time";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f2489h = "report_crash_ticket";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f2490i = "last_secret_key_time";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f2491j = "last_common_cloud_time";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2492k = "next_update_common_conf_time";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2493l = "common_cloud_data";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f2494m = "common_config_hash";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f2495n = "s_t";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f2496o = "l_t";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f2497p = "e_t";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f2498q = "secret_key_data";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f2499r = "region_rul";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f2500s = "pref_instance_id";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f2501t = "pref_instance_id_last_use_time";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f2502u = "last_usage_resume_component";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f2503v = "last_usage_resume_time";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f2504w = "network_access_enabled";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f2505x = "anonymous_enabled";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f2506y = "onetrack_first_open";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f2507z = "dau_last_time";

    public static String A() {
        return a(E, "");
    }

    public static long B() {
        return a(F, 0L);
    }

    public static String C() {
        return a(H, "");
    }

    private static void D() {
        if (f2485d != null) {
            return;
        }
        synchronized (ab.class) {
            if (f2485d == null) {
                SharedPreferences sharedPreferences = com.xiaomi.onetrack.f.a.a().getSharedPreferences(f2483b, 0);
                f2484c = sharedPreferences;
                f2485d = sharedPreferences.edit();
            }
        }
    }

    private static String a(String str, String str2) {
        D();
        return f2484c.getString(str, str2);
    }

    private static void b(String str, String str2) {
        D();
        f2485d.putString(str, str2).apply();
    }

    private static void c(String str, boolean z2) {
        D();
        f2485d.putBoolean(str, z2).apply();
    }

    public static void d(long j2) {
        b(f2489h, j2);
    }

    public static void e(long j2) {
        b(f2487f, j2);
    }

    public static void f(long j2) {
        b(f2495n, j2);
    }

    public static void g(long j2) {
        b(f2496o, j2);
    }

    public static void h(long j2) {
        b(f2497p, j2);
    }

    public static void i(long j2) {
        b(f2490i, j2);
    }

    public static void j(long j2) {
        b(f2492k, j2);
    }

    public static String k() {
        return a(f2494m, "");
    }

    public static String l() {
        return a(f2493l, "");
    }

    private static void m(String str) {
        D();
        f2485d.remove(str).apply();
    }

    public static long n() {
        return a(f2501t, 0L);
    }

    public static String o() {
        return a(f2502u, "");
    }

    public static long p() {
        return a(f2503v, 0L);
    }

    public static boolean q() {
        return b(f2504w, true);
    }

    public static boolean r() {
        return b(f2505x, false);
    }

    public static boolean s() {
        return b(f2506y, true);
    }

    public static long t() {
        return a(f2507z, 0L);
    }

    public static String u() {
        return a(A, "");
    }

    public static void v() {
        m(A);
    }

    public static String w() {
        return a(B, "");
    }

    public static void x() {
        m(B);
    }

    public static long y() {
        return a(f2504w, 0L);
    }

    public static String z() {
        return a(D, "");
    }

    public static long d() {
        return a(f2495n, 0L);
    }

    public static long e() {
        return a(f2496o, 0L);
    }

    public static long f() {
        return a(f2497p, 0L);
    }

    public static String g() {
        return a(f2498q, "");
    }

    public static String h() {
        return a(f2499r, "");
    }

    public static long i() {
        return a(f2490i, 0L);
    }

    public static long j() {
        return a(f2492k, 0L);
    }

    public static void k(long j2) {
        b(f2501t, j2);
    }

    public static void l(long j2) {
        b(f2503v, j2);
    }

    public static void n(long j2) {
        b(F, j2);
    }

    private static long a(String str, long j2) {
        D();
        return f2484c.getLong(str, j2);
    }

    private static void b(String str, long j2) {
        D();
        f2485d.putLong(str, j2).apply();
    }

    public static void c(long j2) {
        b(f2488g, j2);
    }

    public static void d(String str) {
        b(f2493l, str);
    }

    public static void e(String str) {
        b(f2500s, str);
        k(ad.a());
    }

    public static void f(String str) {
        b(f2502u, str);
    }

    public static void g(String str) {
        b(A, str);
    }

    public static void h(String str) {
        b(B, str);
    }

    public static void i(String str) {
        b(D, str);
    }

    public static void j(String str) {
        b(E, str);
    }

    public static boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return b(G + str, true);
    }

    public static void l(String str) {
        b(H, str);
    }

    public static String m() {
        return a(f2500s, "");
    }

    public static long c() {
        return a(f2489h, 0L);
    }

    public static void m(long j2) {
        b(f2507z, j2);
    }

    private static void a(String str, float f2) {
        D();
        f2485d.putFloat(str, f2).apply();
    }

    private static boolean b(String str, boolean z2) {
        D();
        return f2484c.getBoolean(str, z2);
    }

    public static void c(String str) {
        b(f2494m, str);
    }

    public static void c(boolean z2) {
        c(f2506y, z2);
    }

    public static long a() {
        return a(f2486e, 0L);
    }

    private static float b(String str, float f2) {
        D();
        return f2484c.getFloat(str, f2);
    }

    public static void a(long j2) {
        b(f2486e, j2);
    }

    public static void a(String str) {
        b(f2498q, str);
    }

    public static long b(long j2) {
        return a(f2487f, j2);
    }

    public static void a(boolean z2) {
        c(f2504w, z2);
    }

    public static long b() {
        return a(f2488g, 0L);
    }

    public static void a(Context context, String str) {
        b(C, str);
    }

    public static void b(String str) {
        b(f2499r, str);
    }

    public static String a(Context context) {
        return a(C, "");
    }

    public static void b(boolean z2) {
        c(f2505x, z2);
    }

    public static void a(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c(G + str, z2);
    }
}
