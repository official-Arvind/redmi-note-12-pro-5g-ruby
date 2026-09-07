package t0;

import android.content.Context;
import android.os.RemoteException;
import com.xiaomi.joyose.IMonitorSurface;
import com.xiaomi.joyose.utils.q;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p0.v;
import p0.x;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static e f4138u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4139a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f4145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f4146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4147i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4149k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f4152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f4153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f4154p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private IMonitorSurface f4158t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v f4140b = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private StringBuilder f4157s = new StringBuilder();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4150l = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f4148j = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f4155q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map<String, b> f4156r = new HashMap(10);

    private class a implements v {
        private a() {
        }

        @Override // p0.v
        public void a(float f2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            e eVar = e.this;
            eVar.f((int) (f2 * 1000.0f), jCurrentTimeMillis - eVar.f4153o);
            e.this.f4153o = jCurrentTimeMillis;
        }
    }

    private e(Context context) {
        this.f4139a = context.getApplicationContext();
    }

    private static long d(int i2) {
        return i2 * 10000;
    }

    private static int e(long j2) {
        return (int) (j2 / 10000);
    }

    public static e i(Context context) {
        if (f4138u == null) {
            f4138u = new e(context);
        }
        return f4138u;
    }

    public void c(IMonitorSurface iMonitorSurface) {
        this.f4158t = iMonitorSurface;
    }

    void f(int i2, long j2) {
        long j3 = this.f4143e - i2;
        long j4 = (j3 < 0 ? this.f4147i : this.f4146h) * j3;
        long j5 = this.f4151m;
        long j6 = this.f4145g;
        long j7 = j5 * j6;
        if (j3 < this.f4150l) {
            long j8 = (j6 * j3) + j7;
            if (Math.abs(j8) < d(this.f4142d)) {
                this.f4151m += j3;
                j7 = j8;
            }
        }
        long j9 = (this.f4148j * (j3 - this.f4152n)) / j2;
        this.f4152n = j3;
        int iE = e(j4 + j7 + j9) + this.f4141c;
        if (j3 < this.f4150l) {
            iE = Math.min(iE, this.f4149k);
        }
        int iMin = Math.min(iE, this.f4142d);
        this.f4149k = iMin;
        v0.b.a("SmartPhoneTag_ExcellentFpsManager", "p: " + j4 + " i: " + j7);
        v0.b.a("SmartPhoneTag_ExcellentFpsManager", "curr temp: " + i2 + " next fps: " + iMin);
        IMonitorSurface iMonitorSurface = this.f4158t;
        if (iMonitorSurface != null) {
            try {
                iMonitorSurface.getdyFps(iMin);
            } catch (RemoteException unused) {
                v0.b.c("SmartPhoneTag_ExcellentFpsManager", "ExcellentFps getdyFps is failed!");
            }
        }
    }

    public void g(String str) {
        b bVarA = this.f4155q.a(str);
        if (bVarA == null) {
            bVarA = this.f4156r.get(str);
        }
        if (bVarA != null) {
            this.f4154p = str;
            v0.b.a("SmartPhoneTag_ExcellentFpsManager", "game start");
            q.e();
            this.f4142d = bVarA.b();
            this.f4141c = bVarA.e();
            int iA = bVarA.a();
            this.f4143e = iA;
            if (iA < 1000) {
                this.f4143e = iA * 1000;
            }
            int iF = bVarA.f();
            this.f4144f = iF;
            if (iF < 1000) {
                this.f4144f = iF * 1000;
            }
            this.f4147i = d(this.f4141c) / ((long) (this.f4143e - this.f4144f));
            this.f4146h = d(this.f4142d - this.f4141c) / ((long) (this.f4143e - this.f4144f));
            if (bVarA.c() <= 0) {
                long j2 = this.f4146h / 10;
                this.f4145g = j2;
                if (j2 <= 0) {
                    j2 = 1;
                }
                this.f4145g = j2;
            } else {
                this.f4145g = bVarA.c();
            }
            this.f4151m = 0L;
            this.f4152n = 0L;
            this.f4153o = 0L;
            String strB = t0.a.a(this.f4139a).b(str);
            if (strB != null) {
                String[] strArrSplit = strB.split("#");
                this.f4145g = Long.parseLong(strArrSplit[0]);
                this.f4146h = Long.parseLong(strArrSplit[1]);
                this.f4147i = Long.parseLong(strArrSplit[2]);
                this.f4148j = Long.parseLong(strArrSplit[3]);
            }
            x.d(this.f4139a).f(this.f4140b);
            StringBuilder sb = this.f4157s;
            sb.append(this.f4145g);
            sb.append("#");
            sb.append(this.f4146h);
            sb.append("#");
            sb.append(this.f4147i);
            sb.append("#");
            sb.append(this.f4148j);
            sb.append("#");
        }
    }

    public void h(String str) {
        if (this.f4154p != null) {
            if (x.d(this.f4139a).i(this.f4140b)) {
                v0.b.a("SmartPhoneTag_ExcellentFpsManager", "game stop");
            }
            q.g(this.f4139a, null, -1, 17);
            this.f4154p = null;
        }
        t0.a.a(this.f4139a).f(str, this.f4149k, this.f4143e, this.f4157s);
    }

    public void j(String str, JSONObject jSONObject) {
        this.f4156r.put(str, new b(str, jSONObject));
    }
}
