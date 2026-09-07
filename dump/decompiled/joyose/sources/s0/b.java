package s0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import c0.b0;
import com.xiaomi.joyose.utils.g;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import vendor.xring.hardware.schedgenius.ISmartGaming;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static b f4053w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Object f4054x = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ISmartGaming f4056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4058d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f4069o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b0 f4070p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4059e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4060f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TreeMap<String, vendor.xring.hardware.schedgenius.a> f4061g = new TreeMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashSet<String> f4062h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f4063i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4064j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4065k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4066l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f4067m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f4068n = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f4071q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HashSet<String> f4072r = new HashSet<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f4073s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4074t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f4075u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private HandlerThread f4076v = null;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4077a;

        static {
            int[] iArr = new int[EnumC0044b.values().length];
            f4077a = iArr;
            try {
                iArr[EnumC0044b.Binder.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4077a[EnumC0044b.CpuLimit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4077a[EnumC0044b.SpMode.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4077a[EnumC0044b.Xfi.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: s0.b$b, reason: collision with other inner class name */
    public enum EnumC0044b {
        Binder,
        CpuLimit,
        SpMode,
        Xfi
    }

    class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            synchronized (b.f4054x) {
                s0.c.c(b.this.f4055a).i();
                b.this.f4075u.sendEmptyMessageDelayed(1, 10000L);
            }
        }
    }

    private b(Context context) throws Throwable {
        this.f4055a = context;
        this.f4069o = new d(this.f4055a);
        this.f4070p = b0.r2(this.f4055a);
        p();
    }

    private void d(int i2, vendor.xring.hardware.schedgenius.b bVar) {
        try {
            if (this.f4059e) {
                this.f4056b.active(i2, bVar);
                int i3 = this.f4057c;
                if (i3 <= 300) {
                    this.f4057c = i3 + 1;
                } else {
                    v0.b.d("SmartGamingGameRenderInfoSender", "active targetFps:" + i2 + ", pendBufNum:" + bVar.f4224a + ", composeTime:" + bVar.f4225b);
                    this.f4057c = 0;
                }
                this.f4058d++;
                String str = "Binder:" + Process.myTid();
                if (this.f4062h.contains(str)) {
                    return;
                }
                q(EnumC0044b.Binder, str);
                this.f4062h.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean e() {
        ISmartGaming iSmartGamingAsInterface = ISmartGaming.Stub.asInterface(y0.e.b(g.a("dmVuZG9yLnhyaW5nLmhhcmR3YXJlLnNjaGVkZ2VuaXVzLklTbWFydEdhbWluZy9kZWZhdWx0")));
        this.f4056b = iSmartGamingAsInterface;
        if (iSmartGamingAsInterface == null) {
            v0.b.d("SmartGamingGameRenderInfoSender", "bindSmartGamingService fail, return.");
            return false;
        }
        v0.b.d("SmartGamingGameRenderInfoSender", "bindSmartGamingService successfully");
        return true;
    }

    private void i(String str) {
        v0.b.a("SmartGamingGameRenderInfoSender", "gameHotStart, gamePackage: " + str);
        TreeMap<String, vendor.xring.hardware.schedgenius.a> treeMap = this.f4061g;
        if (treeMap == null || treeMap.isEmpty()) {
            return;
        }
        for (String str2 : this.f4061g.keySet()) {
            if (str.equals(str2)) {
                r(this.f4061g.get(str2));
            }
        }
    }

    private String j(String str) {
        Map<String, Set<String>> mapE2 = this.f4070p.e2();
        if (!this.f4070p.f2() || mapE2 == null || mapE2.isEmpty()) {
            v0.b.a("SmartGamingGameRenderInfoSender", "do not support gameGroupMapList.");
            return str;
        }
        for (Map.Entry<String, Set<String>> entry : mapE2.entrySet()) {
            if (entry.getValue().contains(str)) {
                v0.b.a("SmartGamingGameRenderInfoSender", "groupName: " + entry.getKey());
                return entry.getKey();
            }
        }
        return str;
    }

    public static b n(Context context) {
        if (f4053w == null) {
            synchronized (f4054x) {
                if (f4053w == null) {
                    f4053w = new b(context);
                }
            }
        }
        return f4053w;
    }

    private void p() throws Throwable {
        e.c("/data/system/mcd/rf", null);
        this.f4059e = false;
        this.f4060f = false;
        this.f4067m = "";
        this.f4068n = "";
        this.f4071q = null;
        this.f4072r.clear();
        this.f4073s = null;
        this.f4074t = -1;
        this.f4062h.clear();
        s0.c.c(this.f4055a).j();
        t();
    }

    private void r(vendor.xring.hardware.schedgenius.a aVar) {
        try {
            aVar.f4221a = this.f4068n;
            this.f4056b.start(aVar);
            v0.b.d("SmartGamingGameRenderInfoSender", "start appName:" + aVar.f4221a + ", pid:" + aVar.f4222b + ", tid:" + aVar.f4223c);
            this.f4059e = true;
            v0.b.a("SmartGamingGameRenderInfoSender", "cmdCpuLimit: " + this.f4071q + ", cmdSpModeSet: " + this.f4072r + ", cmdXfi: " + this.f4073s + " ,curPid: " + aVar.f4222b + ", lastPid: " + this.f4074t);
            if (this.f4074t != aVar.f4222b) {
                String str = this.f4071q;
                if (str != null) {
                    q(EnumC0044b.CpuLimit, str);
                }
                if (!this.f4072r.isEmpty()) {
                    Iterator<String> it = this.f4072r.iterator();
                    while (it.hasNext()) {
                        q(EnumC0044b.SpMode, it.next());
                    }
                }
                String str2 = this.f4073s;
                if (str2 != null) {
                    q(EnumC0044b.Xfi, str2);
                }
                this.f4074t = aVar.f4222b;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void t() {
        if (this.f4076v == null) {
            return;
        }
        if (this.f4075u.hasMessages(1)) {
            this.f4075u.removeMessages(1);
        }
        this.f4076v.quit();
        this.f4076v = null;
    }

    public void f(String str) {
        if (this.f4070p.v3()) {
            v0.b.a("SmartGamingGameRenderInfoSender", "gameBackground, gamePackage: " + str);
            o();
            p();
        }
    }

    public void g(String str) {
        if (this.f4070p.v3()) {
            v0.b.a("SmartGamingGameRenderInfoSender", "gameColdStart, gamePackage: " + str);
            this.f4060f = true;
        }
    }

    public void h(String str) {
        if (this.f4070p.v3()) {
            v0.b.a("SmartGamingGameRenderInfoSender", "gameForeground, gamePackage: " + str);
            if (e()) {
                this.f4067m = str;
                this.f4068n = j(str);
                s();
                e.b("/data/system/mcd/rf");
                e.c("/data/system/mcd/rf", str);
                if (this.f4060f) {
                    return;
                }
                i(str);
            }
        }
    }

    public void k(String str, int i2, int i3) {
        vendor.xring.hardware.schedgenius.a aVar = new vendor.xring.hardware.schedgenius.a();
        aVar.f4221a = str;
        aVar.f4222b = i2;
        aVar.f4223c = i3;
        if (!this.f4067m.isEmpty() && this.f4067m.equals(str)) {
            r(aVar);
        }
        this.f4061g.put(str, aVar);
    }

    public void l(String str, int i2, int i3, int i4) {
        if (!str.contains("com.ryg.dynamicload.DLProxyProcessActivity")) {
            this.f4066l = false;
            this.f4063i = i2;
            this.f4064j = i3;
            this.f4065k = this.f4069o.e(this.f4067m, i4);
            return;
        }
        if (this.f4066l || this.f4058d <= 55) {
            return;
        }
        o();
        this.f4066l = true;
        this.f4058d = 0;
    }

    public void m(String str) {
        vendor.xring.hardware.schedgenius.b bVar = new vendor.xring.hardware.schedgenius.b();
        bVar.f4224a = this.f4063i;
        bVar.f4225b = this.f4064j;
        d(this.f4065k, bVar);
    }

    public void o() {
        try {
            if (this.f4059e) {
                this.f4056b.pause();
                v0.b.d("SmartGamingGameRenderInfoSender", "pause");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void q(EnumC0044b enumC0044b, String str) {
        try {
            int i2 = a.f4077a[enumC0044b.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    this.f4071q = str;
                } else if (i2 == 3) {
                    this.f4072r.add(str);
                } else if (i2 != 4) {
                    return;
                } else {
                    this.f4073s = str;
                }
            } else if (!this.f4070p.w3()) {
                return;
            }
            if (this.f4059e) {
                this.f4056b.sendCmd(str);
                v0.b.d("SmartGamingGameRenderInfoSender", "sendCmd " + str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void s() {
        if (this.f4070p.T3().isEmpty() || this.f4070p.S3() == null) {
            return;
        }
        HandlerThread handlerThread = this.f4076v;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a("SmartGamingGameRenderInfoSender", "Work thread is already running.");
            return;
        }
        HandlerThread handlerThread2 = new HandlerThread("game_obtain_thermal_thread");
        this.f4076v = handlerThread2;
        handlerThread2.start();
        c cVar = new c(this.f4076v.getLooper());
        this.f4075u = cVar;
        cVar.sendEmptyMessage(1);
    }
}
