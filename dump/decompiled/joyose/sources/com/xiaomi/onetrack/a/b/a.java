package com.xiaomi.onetrack.a.b;

import android.text.TextUtils;
import com.xiaomi.onetrack.util.q;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f1874a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f1875b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1876c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1877d = "AdMonitor";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f1880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1881h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1882i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f1883j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1884k = 0;

    public String a() {
        return this.f1883j;
    }

    public int b() {
        return this.f1878e;
    }

    public String c() {
        return this.f1879f;
    }

    public long d() {
        return this.f1880g;
    }

    public String e() {
        return this.f1881h;
    }

    public String f() {
        return this.f1882i;
    }

    public int g() {
        return this.f1884k;
    }

    public boolean h() {
        try {
            return (TextUtils.isEmpty(this.f1879f) || TextUtils.isEmpty(this.f1881h) || TextUtils.isEmpty(this.f1882i)) ? false : true;
        } catch (Exception e2) {
            q.a(f1877d, "check AdMonitor isValid error:" + e2.getMessage());
            return false;
        }
    }

    public void a(String str) {
        this.f1883j = str;
    }

    public void b(String str) {
        this.f1879f = str;
    }

    public void c(String str) {
        this.f1881h = str;
    }

    public void d(String str) {
        this.f1882i = str;
    }

    public void a(int i2) {
        this.f1878e = i2;
    }

    public void b(int i2) {
        this.f1884k = i2;
    }

    public void a(long j2) {
        this.f1880g = j2;
    }
}
