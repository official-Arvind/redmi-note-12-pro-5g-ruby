package com.ot.pubsub.a;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import com.ot.pubsub.Configuration;
import com.ot.pubsub.PubSubMainThreadException;
import com.ot.pubsub.PubSubTrack;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f319a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f320b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f321c = "PubSubTrackImp";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ExecutorService f322e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f323d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PubSubTrack.ICommonPropertyProvider f324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Configuration f326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.ot.pubsub.util.q f327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PubSubTrack.IEventHook f328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BroadcastReceiver f329k = new k(this);

    public d(Context context, Configuration configuration) {
        Context applicationContext = context.getApplicationContext();
        this.f325g = applicationContext;
        this.f326h = configuration;
        a(applicationContext);
    }

    private void c() {
        try {
            Context contextB = com.ot.pubsub.util.b.b();
            if (contextB == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            contextB.registerReceiver(this.f329k, intentFilter);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f321c, "registerScreenReceiver: %s", e2.toString());
        }
    }

    private void d() {
        try {
            Context contextB = com.ot.pubsub.util.b.b();
            if (contextB == null) {
                return;
            }
            ((Application) contextB).registerActivityLifecycleCallbacks(new j(this));
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f321c, "registerLifecycleCallback: " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (com.ot.pubsub.g.i.c()) {
            com.ot.pubsub.util.e.a(new m(this));
        }
    }

    private void a(Context context) {
        com.ot.pubsub.util.l.a(this.f326h.isInternational(), this.f326h.getRegion());
        if (f322e == null) {
            f322e = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        com.ot.pubsub.util.q qVar = new com.ot.pubsub.util.q(this.f326h);
        this.f327i = qVar;
        this.f323d = new q(this.f325g, this.f326h, qVar);
        c();
        com.ot.pubsub.util.l.a(this.f326h.isOverrideMiuiRegionSetting());
        d();
        f322e.execute(new e(this));
    }

    public void b(String str) {
        f322e.execute(new g(this, str));
    }

    public String b() throws PubSubMainThreadException {
        if (com.ot.pubsub.util.r.a()) {
            if (!com.ot.pubsub.util.j.f800a) {
                Log.e(f321c, "getInstanceId() throw exception : Don't use it on the main thread");
                return "";
            }
            throw new PubSubMainThreadException("Don't use it on the main thread");
        }
        return com.ot.pubsub.g.b.a().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject d(String str) throws Throwable {
        try {
            PubSubTrack.ICommonPropertyProvider iCommonPropertyProvider = this.f324f;
            JSONObject jSONObjectA = com.ot.pubsub.util.m.a(iCommonPropertyProvider != null ? iCommonPropertyProvider.getDynamicProperty(str) : null, false);
            String strA = com.ot.pubsub.util.g.a(com.ot.pubsub.util.m.a(this.f326h));
            return com.ot.pubsub.util.m.a(jSONObjectA, !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f321c, "getCommonProperty: " + e2.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        boolean zA = com.ot.pubsub.util.m.a(str);
        if (!zA) {
            com.ot.pubsub.util.j.b(f321c, String.format("Invalid eventname: %s. Eventname can only consist of numbers, letters, underscores ,and can not start with a number or \"onetrack_\" or \"ot_\"", str));
        }
        return !zA;
    }

    public void a(String str, String str2, String str3, Map<String, String> map, boolean z2) {
        f322e.execute(new h(this, str, str2, str3, map, z2));
    }

    public void a(String str, String str2, String str3, Map<String, Object> map, Map<String, String> map2) {
        f322e.execute(new i(this, str3, map, str, str2, map2));
    }

    public void a(int i2) {
        com.ot.pubsub.j.d.a().b(i2);
    }

    public void a(PubSubTrack.IEventHook iEventHook) {
        this.f328j = iEventHook;
        this.f327i.a(iEventHook);
    }

    public void a(PubSubTrack.ICommonPropertyProvider iCommonPropertyProvider) {
        this.f324f = iCommonPropertyProvider;
    }

    public void a(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        f322e.execute(new n(this, map));
    }

    public void a() {
        f322e.execute(new o(this));
    }

    public void a(String str) {
        f322e.execute(new p(this, str));
    }

    public void a(boolean z2) {
        if (this.f326h.isUseCustomPrivacyPolicy()) {
            f322e.execute(new f(this, z2));
        }
    }
}
