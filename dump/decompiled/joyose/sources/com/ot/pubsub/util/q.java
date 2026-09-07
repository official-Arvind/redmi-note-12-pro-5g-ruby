package com.ot.pubsub.util;

import com.ot.pubsub.Configuration;
import com.ot.pubsub.PubSubTrack;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f866a = "custom_open";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f867b = "custom_close";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f868c = "exprience_open";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f869d = "exprience_close";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f870e = "PrivacyManager";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f871k = 900000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PubSubTrack.IEventHook f872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Configuration f873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f876j = 0;

    public q(Configuration configuration) {
        this.f873g = configuration;
        this.f874h = t.d(m.a(configuration));
    }

    private boolean b(String str) {
        return "onetrack_dau".equals(str) || "onetrack_pa".equals(str);
    }

    private boolean c(String str) {
        PubSubTrack.IEventHook iEventHook = this.f872f;
        return iEventHook != null && iEventHook.isRecommendEvent(str);
    }

    private boolean d(String str) {
        PubSubTrack.IEventHook iEventHook = this.f872f;
        return iEventHook != null && iEventHook.isCustomDauEvent(str);
    }

    public boolean a(String str) {
        boolean zB;
        if (this.f873g.isUseCustomPrivacyPolicy()) {
            StringBuilder sb = new StringBuilder();
            sb.append("use custom privacy policy, the policy is ");
            sb.append(this.f874h ? "open" : "close");
            j.a(f870e, sb.toString());
            zB = this.f874h;
        } else {
            zB = b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("use system experience plan, the policy is ");
            sb2.append(zB ? "open" : "close");
            j.a(f870e, sb2.toString());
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
        j.a(f870e, sb3.toString());
        return zB2 || zC || zD;
    }

    private boolean b() {
        if (Math.abs(System.currentTimeMillis() - this.f876j) > f871k) {
            this.f876j = System.currentTimeMillis();
            this.f875i = l.a(b.b());
        }
        return this.f875i;
    }

    public void a(PubSubTrack.IEventHook iEventHook) {
        this.f872f = iEventHook;
    }

    public void a(boolean z2) {
        this.f874h = z2;
    }

    public String a() {
        if (this.f873g.isUseCustomPrivacyPolicy()) {
            return this.f874h ? f866a : f867b;
        }
        return b() ? f868c : f869d;
    }
}
