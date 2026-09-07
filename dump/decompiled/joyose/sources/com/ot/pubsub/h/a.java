package com.ot.pubsub.h;

import android.content.Context;
import android.text.TextUtils;
import com.ot.pubsub.BuildConfig;
import com.ot.pubsub.Configuration;
import com.ot.pubsub.PubSubTrack;
import com.ot.pubsub.util.DeviceUtil;
import com.ot.pubsub.util.j;
import com.ot.pubsub.util.k;
import com.ot.pubsub.util.l;
import com.ot.pubsub.util.q;
import com.ot.pubsub.util.t;
import com.ot.pubsub.util.v;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final int f643a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f644b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f645c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f646d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f647e = "BaseMessage";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JSONObject f654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f655m;

    /* JADX INFO: renamed from: com.ot.pubsub.h.a$a, reason: collision with other inner class name */
    public static class C0001a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private JSONObject f661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f662g;

        public C0001a a(long j2) {
            this.f656a = this.f656a;
            return this;
        }

        public C0001a b(String str) {
            this.f658c = str;
            return this;
        }

        public C0001a c(String str) {
            this.f659d = str;
            return this;
        }

        public C0001a a(String str) {
            this.f657b = str;
            return this;
        }

        public C0001a b(long j2) {
            this.f662g = j2;
            return this;
        }

        public C0001a a(int i2) {
            this.f660e = i2;
            return this;
        }

        public C0001a a(JSONObject jSONObject) {
            this.f661f = jSONObject;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final String f663a = "protocol_ver";

        b() {
        }
    }

    static class c {
        public static String A = "ot_privacy_policy";
        public static String B = "market_name";
        public static String C = "ot_hybrid_type";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static String f664a = "event";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static String f665b = "oaid";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static String f666c = "gaid";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static String f667d = "instance_id";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static String f668e = "mfrs";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static String f669f = "model";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static String f670g = "platform";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static String f671h = "miui";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static String f672i = "build";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static String f673j = "os_ver";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static String f674k = "app_id";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static String f675l = "app_ver";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static String f676m = "pkg";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static String f677n = "channel";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static String f678o = "e_ts";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static String f679p = "tz";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static String f680q = "net";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static String f681r = "region";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static String f682s = "plugin_id";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static String f683t = "sdk_ver";

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static String f684u = "uid";

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static String f685v = "uid_type";

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static String f686w = "sid";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static String f687x = "sdk_mode";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static String f688y = "ot_first_day";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static String f689z = "ot_test_env";

        c() {
        }
    }

    public long a() {
        return this.f649g;
    }

    public String b() {
        return this.f650h;
    }

    public String c() {
        return this.f651i;
    }

    public String d() {
        return this.f652j;
    }

    public int e() {
        return this.f653k;
    }

    public JSONObject f() {
        return this.f654l;
    }

    public long g() {
        return this.f655m;
    }

    public String h() {
        return this.f648f;
    }

    public boolean i() {
        try {
            JSONObject jSONObject = this.f654l;
            return (jSONObject == null || !jSONObject.has("H") || !this.f654l.has("B") || TextUtils.isEmpty(this.f650h) || TextUtils.isEmpty(this.f651i)) ? false : true;
        } catch (Exception e2) {
            j.b(f647e, "check event isValid error, ", e2);
            return false;
        }
    }

    public a() {
    }

    public void a(long j2) {
        this.f649g = j2;
    }

    public void b(String str) {
        this.f651i = str;
    }

    public void c(String str) {
        this.f652j = str;
    }

    public void d(String str) {
        this.f648f = str;
    }

    private a(C0001a c0001a) {
        this.f649g = c0001a.f656a;
        this.f650h = c0001a.f657b;
        this.f651i = c0001a.f658c;
        this.f652j = c0001a.f659d;
        this.f653k = c0001a.f660e;
        this.f654l = c0001a.f661f;
        this.f655m = c0001a.f662g;
    }

    public void a(String str) {
        this.f650h = str;
    }

    public void b(long j2) {
        this.f655m = j2;
    }

    public void a(int i2) {
        this.f653k = i2;
    }

    public void a(JSONObject jSONObject) {
        this.f654l = jSONObject;
    }

    public static JSONObject a(String str, Configuration configuration, PubSubTrack.IEventHook iEventHook, q qVar) {
        return a(str, configuration, iEventHook, "", qVar);
    }

    public static JSONObject a(String str, Configuration configuration, PubSubTrack.IEventHook iEventHook, String str2, q qVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context contextB = com.ot.pubsub.util.b.b();
        jSONObject.put(c.f664a, str);
        if (iEventHook != null && iEventHook.isRecommendEvent(str)) {
            String strA = DeviceUtil.a(contextB);
            if (!TextUtils.isEmpty(strA)) {
                jSONObject.put(c.f666c, strA);
            }
        }
        jSONObject.put(c.f667d, com.ot.pubsub.g.b.a().b());
        jSONObject.put(c.f668e, DeviceUtil.c());
        jSONObject.put(c.f669f, DeviceUtil.a());
        jSONObject.put(c.f670g, "Android");
        jSONObject.put(c.f671h, l.d());
        jSONObject.put(c.f672i, l.c());
        jSONObject.put(c.f673j, l.e());
        jSONObject.put(c.f675l, com.ot.pubsub.util.b.c());
        jSONObject.put(c.f678o, System.currentTimeMillis());
        jSONObject.put(c.f679p, l.b());
        jSONObject.put(c.f680q, k.b(contextB).toString());
        String strI = l.i();
        com.ot.pubsub.b.a.a().d(strI);
        jSONObject.put(c.f681r, strI);
        jSONObject.put(c.f683t, BuildConfig.SDK_VERSION);
        jSONObject.put(c.f674k, configuration.getAppId());
        jSONObject.put(c.f676m, com.ot.pubsub.util.b.e());
        jSONObject.put(c.f677n, !TextUtils.isEmpty(configuration.getChannel()) ? configuration.getChannel() : "default");
        jSONObject.put(c.f686w, l.f());
        jSONObject.put(c.f687x, "sdk");
        jSONObject.put(c.f688y, v.d(t.g()));
        if (j.f802c) {
            jSONObject.put(c.f689z, true);
        }
        jSONObject.put(c.A, qVar.a());
        jSONObject.put(c.B, DeviceUtil.b());
        return jSONObject;
    }
}
