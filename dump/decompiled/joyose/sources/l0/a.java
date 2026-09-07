package l0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.u;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.j;
import com.xiaomi.joyose.utils.z;
import java.util.HashMap;
import java.util.Map;
import n0.q;
import p0.v;
import p0.x;
import y0.f;

/* JADX INFO: loaded from: classes.dex */
public class a implements v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile a f3282i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3283a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3288f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3285c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f3286d = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, b> f3289g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, b> f3290h = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerC0033a f3284b = new HandlerC0033a(Looper.getMainLooper());

    /* JADX INFO: renamed from: l0.a$a, reason: collision with other inner class name */
    class HandlerC0033a extends Handler {
        public HandlerC0033a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 != 0) {
                if (i2 != 1) {
                    return;
                }
                v0.b.a("DynamicPerformanceController", "onGameBackground");
                x.d(a.this.f3283a).i(a.this);
                a.this.f3289g.clear();
                a.this.f3290h.clear();
                return;
            }
            int i3 = message.arg1;
            int i4 = message.arg2;
            boolean zR = Utils.r(a.this.f3283a, a.this.f3286d, i3);
            boolean zG = a.this.g();
            int i5 = a.this.f3287e > 0 ? a.this.f3287e : 3;
            v0.b.a("DynamicPerformanceController", "onGameForeground, packageName" + a.this.f3286d + ", dynamicPerformanceStatus: " + zG + ", isInGameBooster: " + zR);
            if (zG && zR) {
                c cVarZ1 = b0.r2(a.this.f3283a).z1(a.this.f3286d, "TGAME", i4);
                c cVarZ2 = b0.r2(a.this.f3283a).z1(a.this.f3286d, "MGAME", i4);
                c cVarW1 = b0.r2(a.this.f3283a).w1(a.this.f3286d, "TGAME", i4);
                c cVarW2 = b0.r2(a.this.f3283a).w1(a.this.f3286d, "MGAME", i4);
                c cVarX1 = b0.r2(a.this.f3283a).x1(a.this.f3286d, "TGAME", i5);
                c cVarX2 = b0.r2(a.this.f3283a).x1(a.this.f3286d, "MGAME", i5);
                boolean zBooleanValue = false;
                for (q qVar : b0.r2(a.this.f3283a).u2().values()) {
                    if (qVar.F().contains(a.this.f3286d) && qVar.V(a.this.f3283a).booleanValue()) {
                        zBooleanValue = qVar.V(a.this.f3283a).booleanValue();
                    }
                }
                v0.b.a("DynamicPerformanceController", "drConfigT: " + cVarZ1);
                v0.b.a("DynamicPerformanceController", "drConfigM: " + cVarZ2);
                v0.b.a("DynamicPerformanceController", "hasMiGLDRByTempConfig: " + zBooleanValue);
                v0.b.a("DynamicPerformanceController", "drRRTempConfigT: " + cVarX1);
                if ((cVarZ1 == null || cVarZ1.b()) && ((cVarZ2 == null || cVarZ2.b()) && ((cVarW1 == null || cVarW1.b()) && ((cVarW2 == null || cVarW2.b()) && ((cVarX1 == null || cVarX1.b()) && ((cVarX2 == null || cVarX2.b()) && !zBooleanValue)))))) {
                    return;
                }
                x.d(a.this.f3283a).f(a.this);
            }
        }
    }

    static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3292a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3293b = -1;

        b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return this.f3292a - bVar.f3292a;
        }

        void b(int i2, int i3) {
            this.f3292a = i2;
            this.f3293b = i3;
        }

        public String toString() {
            return this.f3292a + "," + this.f3293b;
        }
    }

    private a(Context context) {
        this.f3283a = context.getApplicationContext();
    }

    public static a h(Context context) {
        if (f3282i == null) {
            synchronized (a.class) {
                if (f3282i == null) {
                    f3282i = new a(context);
                }
            }
        }
        return f3282i;
    }

    private boolean i(b bVar) {
        int i2;
        int i3;
        return bVar == null || (i2 = bVar.f3292a) < 100 || (i3 = bVar.f3293b) < 100 || i2 > 5000 || i3 > 5000;
    }

    private boolean j() throws Throwable {
        q.b bVarE2 = b0.r2(this.f3283a).E2(this.f3286d);
        if (bVarE2 == null) {
            return false;
        }
        int iE = bVarE2.e();
        return iE == 2 || iE == 4;
    }

    private b k(b bVar, b bVar2) {
        if (i(bVar) && i(bVar2)) {
            return null;
        }
        return (!i(bVar) && (i(bVar2) || bVar.compareTo(bVar2) <= 0)) ? bVar : bVar2;
    }

    private b p(String str) {
        b bVar = new b();
        if (str != null && !str.isEmpty()) {
            String[] strArrSplit = str.trim().split(",");
            if (strArrSplit.length == 2) {
                try {
                    bVar.b(Integer.parseInt(strArrSplit[0].trim()), Integer.parseInt(strArrSplit[1].trim()));
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return bVar;
    }

    @Override // p0.v
    public void a(float f2) throws Throwable {
        this.f3288f = f2;
        if (y.b.f4261a.contains(this.f3286d) || y.b.f4262b.contains(this.f3286d)) {
            String strQ = z.p(this.f3283a).q();
            int iF = u.b(this.f3283a).f(this.f3286d);
            c cVarZ1 = b0.r2(this.f3283a).z1(this.f3286d, strQ, iF);
            for (q qVar : b0.r2(this.f3283a).u2().values()) {
                if (qVar.F().contains(this.f3286d) && qVar.V(this.f3283a).booleanValue()) {
                    c cVarC = qVar.C(this.f3283a, strQ);
                    if (!cVarC.b()) {
                        cVarZ1 = cVarC;
                        break;
                    }
                    break;
                }
            }
            v0.b.a("DynamicPerformanceController", "onThermalInfoUpdate, temp: " + f2 + ", gameMode: " + strQ + ", reMode: " + iF + ", drTempConfig: " + cVarZ1);
            String strA = null;
            if (cVarZ1 != null && !cVarZ1.b()) {
                strA = cVarZ1.a(f2);
            }
            c cVarW1 = b0.r2(this.f3283a).w1(this.f3286d, strQ, iF);
            if (cVarW1 != null && !cVarW1.b()) {
                if (j()) {
                    v0.b.a("DynamicPerformanceController", "onThermalInfoUpdate, use enhance temp dr: " + cVarW1);
                    strA = cVarW1.a(f2);
                } else if (strA == null) {
                    strA = cVarW1.a(0.0f);
                }
            }
            c cVarX1 = b0.r2(this.f3283a).x1(this.f3286d, strQ, this.f3287e);
            if (cVarX1 != null && !cVarX1.b()) {
                if (this.f3287e > 0) {
                    v0.b.a("DynamicPerformanceController", "onThermalInfoUpdate, use RA temp dr: " + cVarX1);
                    strA = cVarX1.a(f2);
                } else {
                    strA = cVarX1.a(0.0f);
                }
            }
            if (strA == null) {
                return;
            }
            this.f3289g.put(this.f3286d, p(strA));
            q(this.f3286d);
        }
    }

    public boolean g() {
        boolean zBooleanValue = f.c("persist.sys.smartop.support_dynamic_performance", false).booleanValue();
        int i2 = Settings.Global.getInt(this.f3283a.getContentResolver(), "DYNAMIC_PERFORMANCE_DEFAULT_STATUS", 0);
        v0.b.a("DynamicPerformanceController", "getDynamicPerformanceStatus, dynamicPerformanceUIDefStatus: " + i2);
        int i3 = Settings.Global.getInt(this.f3283a.getContentResolver(), "DYNAMIC_PERFORMANCE_STATUS", i2);
        v0.b.a("DynamicPerformanceController", "getDynamicPerformanceStatus, dynamicPerformanceUIStatus: " + i3);
        return (zBooleanValue && 1 == i3) || b0.r2(this.f3283a).U1();
    }

    public void l() {
        this.f3286d = "";
        this.f3284b.sendEmptyMessageDelayed(1, 500L);
    }

    public void m(String str, int i2, boolean z2) {
        if (y.b.f4261a.contains(str) || y.b.f4262b.contains(str)) {
            int iG = u.b(this.f3283a).g(str, i2, z2);
            v0.b.f("onGameForeground", str + "  reMode=" + iG);
            this.f3286d = str;
            Message messageObtainMessage = this.f3284b.obtainMessage(0);
            messageObtainMessage.arg1 = i2;
            messageObtainMessage.arg2 = iG;
            this.f3284b.sendMessageDelayed(messageObtainMessage, 500L);
        }
    }

    public void n(int i2) {
        if (y.b.f4261a.contains(this.f3286d)) {
            this.f3287e = i2;
            String strQ = z.p(this.f3283a).q();
            c cVarX1 = b0.r2(this.f3283a).x1(this.f3286d, strQ, i2);
            if (cVarX1 == null || cVarX1.b()) {
                return;
            }
            v0.b.a("DynamicPerformanceController", "onRenderResolutionUpdate, renderReslution: " + i2 + ", gameMode: " + strQ + ", drRRConfig: " + cVarX1);
            this.f3289g.put(this.f3286d, p(cVarX1.a(this.f3288f)));
            q(this.f3286d);
        }
    }

    public void o(String str) {
        String strQ;
        l0.b bVarY1;
        if ((!y.b.f4261a.contains(this.f3286d) && !y.b.f4262b.contains(this.f3286d)) || (bVarY1 = b0.r2(this.f3283a).y1(this.f3286d, (strQ = z.p(this.f3283a).q()))) == null || bVarY1.b()) {
            return;
        }
        v0.b.a("DynamicPerformanceController", "onSceneIdUpdate, sceneId: " + str + ", gameMode: " + strQ + ", drSceneConfig: " + bVarY1);
        this.f3290h.put(this.f3286d, p(bVarY1.a(str)));
        q(this.f3286d);
    }

    public void q(String str) throws Throwable {
        if (str == null || str.isEmpty()) {
            return;
        }
        b bVar = this.f3289g.get(str);
        b bVar2 = this.f3290h.get(str);
        b bVarK = k(bVar, bVar2);
        v0.b.a("DynamicPerformanceController", "updateResolution, tempRS: " + bVar + ", sceneRS: " + bVar2 + ", chosenSize: " + bVarK);
        if (bVarK == null) {
            v0.b.h("DynamicPerformanceController", "updateResolution, chosenSize is null");
            return;
        }
        String strReplace = (str + "," + bVarK).replace(',', ' ');
        j.l("/data/system/mcd/dr", new String[]{strReplace}, false);
        v0.b.a("DynamicPerformanceController", "updateResolution: " + strReplace);
    }
}
