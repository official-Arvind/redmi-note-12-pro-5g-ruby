package com.xiaomi.onetrack.util.oaid;

import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.oaid.helpers.b;
import com.xiaomi.onetrack.util.oaid.helpers.g;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.x;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2571a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile a f2572b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f2573d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile String f2574c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2575e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile int f2576f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2577g = false;

    public static a a() {
        if (f2572b == null) {
            synchronized (a.class) {
                if (f2572b == null) {
                    f2572b = new a();
                }
            }
        }
        return f2572b;
    }

    private boolean d() {
        if (this.f2576f > 3) {
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jAbs = Math.abs(jElapsedRealtime - f2573d);
        if (this.f2576f == 1) {
            if (jAbs < 3000) {
                return true;
            }
        } else if (this.f2576f == 2) {
            if (jAbs < 10000) {
                return true;
            }
        } else if (this.f2576f == 3 && jAbs < 60000) {
            return true;
        }
        q.a(f2571a, "get time：" + this.f2576f);
        f2573d = jElapsedRealtime;
        return false;
    }

    public void b() {
        this.f2576f = 0;
    }

    public boolean c() {
        return (this.f2574c == null || this.f2574c.equals("")) ? false : true;
    }

    public void a(boolean z2) {
        this.f2577g = z2;
        q.a(f2571a, "setCloseOaidDependMsaSDK：" + this.f2577g);
    }

    public String a(Context context) {
        String strA;
        synchronized (this.f2574c) {
            if (x.a()) {
                if (!q.f2657a) {
                    q.b(f2571a, "getOaid() throw exception : Don't use it on the main thread");
                    return "";
                }
                throw new IllegalStateException("Don't use it on the main thread");
            }
            if (this.f2574c != null && !this.f2574c.equals("")) {
                return this.f2574c;
            }
            if (d()) {
                q.a(f2571a, "isNotAllowedGetOaid");
                return this.f2574c;
            }
            if (r.b()) {
                this.f2574c = o.a(context);
                this.f2576f++;
                return this.f2574c;
            }
            if (!this.f2577g && (strA = new g().a(context)) != null && !strA.equals("")) {
                this.f2574c = strA;
                this.f2576f++;
                return strA;
            }
            String strA2 = new b().a(context);
            if (strA2 != null && !strA2.equals("")) {
                this.f2574c = strA2;
                this.f2576f++;
                return strA2;
            }
            this.f2576f++;
            return this.f2574c;
        }
    }
}
