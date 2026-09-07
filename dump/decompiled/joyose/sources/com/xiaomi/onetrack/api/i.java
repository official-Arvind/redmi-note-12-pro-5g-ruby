package com.xiaomi.onetrack.api;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2065a = "H5DataModel";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f2067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2071g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static String f2072a = "event";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static String f2073b = "session_id";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static String f2074c = "instance_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static String f2075d = "platform";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static String f2076e = "e_ts";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static String f2077f = "tz";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static String f2078g = "sdk_ver";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static String f2079h = "app_id";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static String f2080i = "channel";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static String f2081j = "uid";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static String f2082k = "uid_type";
    }

    public i(JSONObject jSONObject) {
        this.f2066b = a(jSONObject, a.f2072a);
        try {
            this.f2067c = Long.parseLong(a(jSONObject, a.f2076e));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2065a, "e_ts parse error: " + e2.getMessage());
        }
        this.f2068d = a(jSONObject, a.f2079h);
        this.f2069e = a(jSONObject, a.f2080i);
        this.f2070f = a(jSONObject, a.f2081j);
        this.f2071g = a(jSONObject, a.f2082k);
    }

    private String a(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        return objOpt == null ? "" : String.valueOf(objOpt);
    }

    public long b() {
        return this.f2067c;
    }

    public String c() {
        return this.f2068d;
    }

    public String d() {
        return this.f2069e;
    }

    public String e() {
        return this.f2070f;
    }

    public String f() {
        return this.f2071g;
    }

    public String toString() {
        return "H5DataModel{eventName='" + this.f2066b + "', e_ts=" + this.f2067c + ", appId='" + this.f2068d + "', channel='" + this.f2069e + "', uid='" + this.f2070f + "', uidType='" + this.f2071g + "'}";
    }

    public String a() {
        return this.f2066b;
    }
}
