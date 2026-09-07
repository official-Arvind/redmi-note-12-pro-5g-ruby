package com.xiaomi.onetrack.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1984a = "name";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f1985b = "gender";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f1986c = "birthday";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f1987d = "phone";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f1988e = "job";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f1989f = "hobby";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f1990g = "region";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f1991h = "province";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f1992i = "city";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f1993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f1994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f1995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f1996m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f1997n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f1998o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f1999p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f2000q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f2001r;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f2004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f2005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f2006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f2007f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f2008g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f2009h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f2010i;

        public a a(String str) {
            this.f2002a = str;
            return this;
        }

        public a b(String str) {
            this.f2003b = str;
            return this;
        }

        public a c(String str) {
            this.f2004c = str;
            return this;
        }

        public a d(String str) {
            this.f2005d = str;
            return this;
        }

        public a e(String str) {
            this.f2006e = str;
            return this;
        }

        public a f(String str) {
            this.f2007f = str;
            return this;
        }

        public a g(String str) {
            this.f2008g = str;
            return this;
        }

        public a h(String str) {
            this.f2009h = str;
            return this;
        }

        public a i(String str) {
            this.f2010i = str;
            return this;
        }

        public at a() {
            at atVar = new at();
            atVar.f1998o = this.f2007f;
            atVar.f1997n = this.f2006e;
            atVar.f2001r = this.f2010i;
            atVar.f1996m = this.f2005d;
            atVar.f2000q = this.f2009h;
            atVar.f1995l = this.f2004c;
            atVar.f1993j = this.f2002a;
            atVar.f1999p = this.f2008g;
            atVar.f1994k = this.f2003b;
            return atVar;
        }
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f1984a, this.f1993j);
            jSONObject.put(f1985b, this.f1994k);
            jSONObject.put(f1986c, this.f1995l);
            jSONObject.put(f1987d, this.f1996m);
            jSONObject.put(f1988e, this.f1997n);
            jSONObject.put(f1989f, this.f1998o);
            jSONObject.put("region", this.f1999p);
            jSONObject.put(f1991h, this.f2000q);
            jSONObject.put(f1992i, this.f2001r);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return j().toString();
    }

    private at() {
    }

    public String a() {
        return this.f1993j;
    }

    public String b() {
        return this.f1994k;
    }

    public String c() {
        return this.f1995l;
    }

    public String d() {
        return this.f1996m;
    }

    public String e() {
        return this.f1997n;
    }

    public String f() {
        return this.f1998o;
    }

    public String g() {
        return this.f1999p;
    }

    public String h() {
        return this.f2000q;
    }

    public String i() {
        return this.f2001r;
    }
}
