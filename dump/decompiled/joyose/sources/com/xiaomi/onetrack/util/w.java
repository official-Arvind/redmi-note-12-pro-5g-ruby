package com.xiaomi.onetrack.util;

import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2701a = "custom_open";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2702b = "custom_close";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2703c = "exprience_open";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2704d = "exprience_close";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2705e = "PrivacyManager";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f2706k = 900000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OneTrack.IEventHook f2707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Configuration f2708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f2711j = 0;

    public w(Configuration configuration) {
        this.f2708g = configuration;
        this.f2709h = ab.k(s.a(configuration));
    }

    private boolean b(String str) {
        return "onetrack_dau".equals(str) || "onetrack_pa".equals(str);
    }

    private boolean c(String str) {
        OneTrack.IEventHook iEventHook = this.f2707f;
        return iEventHook != null && iEventHook.isRecommendEvent(str);
    }

    private boolean d(String str) {
        OneTrack.IEventHook iEventHook = this.f2707f;
        return iEventHook != null && iEventHook.isCustomDauEvent(str);
    }

    public boolean a(String str) {
        boolean zB;
        if (this.f2708g.isUseCustomPrivacyPolicy()) {
            StringBuilder sb = new StringBuilder();
            sb.append("use custom privacy policy, the policy is ");
            sb.append(this.f2709h ? "open" : "close");
            q.a(f2705e, sb.toString());
            zB = this.f2709h;
        } else {
            zB = b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("use system experience plan, the policy is ");
            sb2.append(zB ? "open" : "close");
            q.a(f2705e, sb2.toString());
        }
        if (zB) {
            return zB;
        }
        boolean zB2 = b(str);
        boolean zC = c(str);
        boolean zD = d(str);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("This event ");
        sb3.append(str);
        sb3.append(zB2 ? " is " : " is not ");
        sb3.append("basic event and ");
        sb3.append(zC ? "is" : "is not");
        sb3.append(" recommend event and ");
        sb3.append(zD ? "is" : "is not");
        sb3.append(" custom dau event");
        q.a(f2705e, sb3.toString());
        return zB2 || zC || zD;
    }

    private boolean b() {
        if (Math.abs(System.currentTimeMillis() - this.f2711j) > f2706k) {
            this.f2711j = System.currentTimeMillis();
            this.f2710i = r.a(com.xiaomi.onetrack.f.a.b());
        }
        return this.f2710i;
    }

    public void a(OneTrack.IEventHook iEventHook) {
        this.f2707f = iEventHook;
    }

    public void a(boolean z2) {
        this.f2709h = z2;
    }

    public String a() {
        if (this.f2708g.isUseCustomPrivacyPolicy()) {
            return this.f2709h ? f2701a : f2702b;
        }
        return b() ? f2703c : f2704d;
    }
}
