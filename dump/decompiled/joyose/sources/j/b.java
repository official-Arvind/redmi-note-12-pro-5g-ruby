package j;

import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import c0.b0;
import com.xiaomi.joyose.enhance.f;
import com.xiaomi.joyose.utils.j;
import com.xiaomi.joyose.utils.q;
import com.xiaomi.joyose.utils.t;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import y0.g;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.xiaomi.joyose.enhance.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3019k = "SmartPhoneTag_" + b.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile b f3020l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f3022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j.a f3023c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f3025e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3027g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f3029i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3026f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3028h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Set<String> f3030j = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f3024d = "";

    class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3031a;

        public a(Context context) {
            super(new Handler(Looper.getMainLooper()));
            this.f3031a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
            b.this.f3027g = Settings.System.getInt(this.f3031a.getContentResolver(), "POWER_SAVE_MODE_OPEN", 0) != 0;
            v0.b.a(b.f3019k, "PowerSaveMode: " + b.this.f3027g);
            if (b.this.f3022b != null) {
                b.this.f3022b.sendMessageDelayed(b.this.f3022b.obtainMessage(1001, b.this.f3024d), 200L);
            }
        }
    }

    /* JADX INFO: renamed from: j.b$b, reason: collision with other inner class name */
    class HandlerC0030b extends Handler {
        public HandlerC0030b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            float[] fArrH;
            float[] fArrG;
            String str = (String) message.obj;
            if (b.this.f3023c == null || !b.this.f3024d.equals(str)) {
                return;
            }
            int i2 = message.what;
            if (i2 == 1001) {
                if (b.this.f3027g) {
                    v0.b.a(b.f3019k, str + " power save mode is enable");
                    v0.b.f(b.f3019k, str + " power save mode is enable");
                    b bVar = b.this;
                    bVar.t(bVar.f3023c, str);
                    return;
                }
                v0.b.a(b.f3019k, str + " power save mode is disable");
                v0.b.f(b.f3019k, str + " power save mode is disable");
                b bVar2 = b.this;
                bVar2.o(bVar2.f3023c, str);
                return;
            }
            if (i2 != 1004) {
                v0.b.d(b.f3019k, "unknown what");
                return;
            }
            String strQ = z.p(b.this.f3021a).q();
            q.a aVarA = b.this.f3023c.a(b.this.getEnhanceStatus(str));
            if ("TGAME".equals(strQ)) {
                fArrH = aVarA.n();
                fArrG = aVarA.m();
            } else if (!"MGAME".equals(strQ)) {
                v0.b.c(b.f3019k, "unknown mode! enhance return!");
                return;
            } else {
                fArrH = aVarA.h();
                fArrG = aVarA.g();
            }
            boolean[] zArrF = aVarA.f();
            if (zArrF == null) {
                v0.b.c(b.f3019k, "highTempStatus is null");
                b.this.f3022b.sendMessageDelayed(b.this.f3022b.obtainMessage(1004, str), 10000L);
                return;
            }
            float fC = q.c(b.this.f3021a);
            int iK = aVarA.k();
            for (int i3 = iK - 1; i3 >= 0; i3--) {
                if (fC >= fArrH[i3]) {
                    if (!zArrF[i3] || !b.this.f3026f) {
                        zArrF[i3] = true;
                        int iD = aVarA.d();
                        int i4 = i3 + 1;
                        aVarA.o(i4);
                        b.this.f3025e = fArrH[i3];
                        if (i4 < iK) {
                            if (iD == i4 && b.this.f3023c.b() != 0) {
                                break;
                            }
                            b.this.f3026f = false;
                            v0.b.a(b.f3019k, str + " temperature is high, tranform from " + iD + " to " + i4);
                            v0.b.f(b.f3019k, str + " temperature is high, tranform from " + iD + " to " + i4);
                            b bVar3 = b.this;
                            bVar3.o(bVar3.f3023c, str);
                            break;
                        }
                        b.this.f3026f = true;
                        Arrays.fill(zArrF, true);
                        v0.b.a(b.f3019k, str + " temperature is too high, stop enhance way");
                        v0.b.f(b.f3019k, str + " temperature is too high, stop enhance way");
                        b bVar4 = b.this;
                        bVar4.t(bVar4.f3023c, str);
                        break;
                    }
                } else {
                    if ((fC <= fArrG[i3] || b.this.f3025e < fArrH[i3]) && (zArrF[i3] || b.this.f3026f)) {
                        zArrF[i3] = false;
                        b.this.f3026f = false;
                        int iD2 = aVarA.d();
                        if (iD2 > i3) {
                            aVarA.o(i3);
                            v0.b.a(b.f3019k, str + " temperature is normal, tranform from " + iD2 + " to " + i3);
                            v0.b.f(b.f3019k, str + " temperature is normal, tranform from " + iD2 + " to " + i3);
                            b bVar5 = b.this;
                            bVar5.o(bVar5.f3023c, str);
                            break;
                        }
                        v0.b.a(b.f3019k, str + " abnormal transform from " + iD2 + " to " + i3 + ", not to reset");
                        v0.b.f(b.f3019k, str + " abnormal transform from " + iD2 + " to " + i3 + ", not to reset");
                        b bVar6 = b.this;
                        bVar6.o(bVar6.f3023c, str);
                        break;
                    }
                }
            }
            v0.b.a(b.f3019k, "MSG_UPDATE_TEMP_PLUS " + fC + " " + strQ + " " + b.this.f3025e + " " + Arrays.toString(aVarA.f()));
            b.this.f3022b.sendMessageDelayed(b.this.f3022b.obtainMessage(1004, str), 10000L);
        }
    }

    private b(Context context) {
        this.f3021a = context;
        HandlerThread handlerThread = new HandlerThread(f3019k);
        handlerThread.start();
        this.f3022b = new HandlerC0030b(handlerThread.getLooper());
        if (e.j(context).p()) {
            v.d.u(context);
        }
        e.j(context).l();
    }

    private synchronized void n(j.a aVar, k.a aVar2, String str) {
        if (aVar != null) {
            if (aVar.c() != aVar2) {
                t(aVar, str);
                aVar.j(aVar2);
                aVar.h(e.j(this.f3021a).i(this.f3021a), aVar2 == null ? 0 : aVar2.a());
                o(aVar, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(j.a aVar, String str) {
        v0.b.a(f3019k, "doEnhance " + str);
        if (aVar != null && ((isEnhanceOn(str) || this.f3028h != 0) && aVar.c() != null && !this.f3026f && !this.f3027g)) {
            aVar.c().c(str);
        }
    }

    public static b p(Context context) {
        if (f3020l == null) {
            synchronized (b.class) {
                if (f3020l == null) {
                    f3020l = new b(context);
                }
            }
        }
        return f3020l;
    }

    private void r() {
        if (this.f3029i == null) {
            this.f3029i = new a(this.f3021a);
        }
        this.f3027g = Settings.System.getInt(this.f3021a.getContentResolver(), "POWER_SAVE_MODE_OPEN", 0) != 0;
        this.f3021a.getContentResolver().registerContentObserver(Settings.System.getUriFor("POWER_SAVE_MODE_OPEN"), true, this.f3029i);
        if (this.f3022b.hasMessages(1004)) {
            return;
        }
        this.f3022b.sendMessageDelayed(this.f3022b.obtainMessage(1004, this.f3024d), 200L);
    }

    private void s(f fVar) {
        if (fVar == null) {
            u();
        } else if (this.f3029i == null) {
            r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void t(j.a aVar, String str) {
        v0.b.a(f3019k, "stopEnhance " + str);
        if (aVar != null && aVar.c() != null) {
            aVar.c().b(str);
        }
    }

    private void u() {
        if (this.f3029i != null) {
            this.f3021a.getContentResolver().unregisterContentObserver(this.f3029i);
            this.f3029i = null;
        }
        if (this.f3022b.hasMessages(1004)) {
            this.f3022b.removeMessages(1004);
        }
        if (this.f3022b.hasMessages(1001)) {
            this.f3022b.removeMessages(1001);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean checkIfSupportFrameInsert(String str) {
        return e.j(this.f3021a).e(str) != null && e.j(this.f3021a).m(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump EnhanceContext start======================");
        e.j(this.f3021a).d(printWriter);
        printWriter.println(this.f3026f + " " + this.f3027g + " " + q.c(this.f3021a) + " " + z.p(this.f3021a).q());
        printWriter.println("===================dump EnhanceContext end======================");
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceActionKeyIndex(String str) {
        j.a aVarE;
        if ((!isEnhanceOn(str) && this.f3028h == 0) || this.f3026f || this.f3027g || (aVarE = e.j(this.f3021a).e(str)) == null || aVarE.b() == 0) {
            return 0;
        }
        return aVarE.b();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceDynamicFps(String str) {
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceStatus(String str) {
        boolean zO = e.j(this.f3021a).o(str);
        int iC = x.c(this.f3021a, "customize_enhance_status_" + str, zO ? 1 : 0);
        if (iC == 0 && zO) {
            return 1;
        }
        return iC;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int[] getPictureEnhanceSupportType(String str) {
        if (e.j(this.f3021a).e(str) == null) {
            return new int[2];
        }
        int[] iArr = new int[2];
        if (e.j(this.f3021a).m(str)) {
            iArr[0] = 1;
        }
        if (e.j(this.f3021a).n(str)) {
            iArr[1] = 2;
        }
        return iArr;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isContainsFrameInsert(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isEnhanceOn(String str) {
        return x.b(this.f3021a, "customize_switch_" + str, false);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isFrameInsertWorking(String str) {
        j.a aVarE = e.j(this.f3021a).e(str);
        if (aVarE == null) {
            return false;
        }
        int iB = aVarE.b();
        if (this.f3026f || this.f3027g) {
            return false;
        }
        if (isEnhanceOn(str) || this.f3028h != 0) {
            return iB == 1 || iB == 4;
        }
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int isSupportEnhance(String str) {
        if (t.a() != g.f4287b) {
            v0.b.d(f3019k, "current user is not owner, return");
            return 0;
        }
        if (e.j(this.f3021a).e(str) == null) {
            return 0;
        }
        return e.j(this.f3021a).q(str) ? 1 : 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isSupportSuperResolutionWithFrameInsert(String str) {
        return !e.j(this.f3021a).o(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyCGame(boolean z2) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyPackageChange(String str, String str2) throws Throwable {
        this.f3024d = str;
        if (TextUtils.isEmpty(str) || !str.equals(str2)) {
            if (e.j(this.f3021a).e(str2) != null) {
                u();
                n(this.f3023c, null, str2);
            }
            e.j(this.f3021a).x();
            if (e.j(this.f3021a).e(str) != null) {
                this.f3023c = e.j(this.f3021a).e(str);
                if (e.j(this.f3021a).m(str)) {
                    j.l("/data/system/mcd/fi", new String[]{str}, false);
                }
                if (t.e.e(this.f3021a)) {
                    t.e.h(str, 0);
                }
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onGameInSmallWindow(String str, int i2) {
        if (b0.r2(this.f3021a).f4()) {
            String str2 = f3019k;
            v0.b.a(str2, "onGameInSmallWindow, pkgName: " + str + ", status: " + i2);
            if (i2 == 1) {
                this.f3030j.add(str);
            } else {
                this.f3030j.remove(str);
            }
            j.a aVarE = e.j(this.f3021a).e(this.f3024d);
            if (aVarE == null || aVarE.c() == null) {
                return;
            }
            v0.b.f(str2, " sm list: " + Arrays.toString(this.f3030j.toArray()));
            aVarE.c().g(this.f3024d, q());
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onTGPAParamsUpdate(String str, Object obj) {
        String str2;
        j.a aVarE;
        int iA;
        if (this.f3024d == null) {
            return;
        }
        if ((!str.equals("7") && !str.equals("G_RenderResolution") && !str.equals("8")) || (aVarE = e.j(this.f3021a).e((str2 = this.f3024d))) == null || this.f3022b == null) {
            return;
        }
        if (isEnhanceOn(str2) || this.f3028h != 0) {
            if (!str.equals("7") || (iA = aVarE.c().a()) == 1 || iA == 4) {
                this.f3023c.c().d(str2, str, obj);
            }
        }
    }

    public boolean q() {
        return !this.f3030j.isEmpty();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOff(String str) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOn(String str) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceOn(String str, boolean z2) {
        j.a aVarE = e.j(this.f3021a).e(str);
        if (aVarE == null) {
            return;
        }
        x.n(this.f3021a, "customize_switch_" + str, z2);
        synchronized (b.class) {
            if (this.f3028h != 0) {
                return;
            }
            if (z2) {
                r();
                setEnhanceStatus(str, getEnhanceStatus(str));
            } else {
                u();
                n(aVarE, null, str);
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceStatus(String str, int i2) {
        j.a aVarE = e.j(this.f3021a).e(str);
        if (aVarE == null) {
            return;
        }
        x.o(this.f3021a, "customize_enhance_status_" + str, i2);
        k.a aVarH = e.j(this.f3021a).h(str, i2);
        if (aVarH != null) {
            n(aVarE, aVarH, str);
            return;
        }
        if (i2 != 0) {
            int iA = aVarE.c() == null ? 0 : aVarE.c().a();
            String str2 = f3019k;
            v0.b.a(str2, "call error status: " + i2 + " , now is " + iA);
            v0.b.f(str2, "call error status: " + i2 + " , now is " + iA);
            n(aVarE, null, str);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setPerformancePolicy(String str, int i2) {
        if (e.j(this.f3021a).r(str)) {
            synchronized (b.class) {
                if (i2 != -1) {
                    this.f3028h = i2;
                }
            }
            j.a aVarE = e.j(this.f3021a).e(str);
            if (aVarE == null) {
                v0.b.c(f3019k, "fatal error, bean is null");
                return;
            }
            k.a aVarH = null;
            if (i2 == -1) {
                u();
                n(aVarE, null, str);
                return;
            }
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2) {
                    v0.b.a(f3019k, "unknown policy " + i2);
                    return;
                }
                aVarH = e.j(this.f3021a).g(str, i2);
            } else if (isEnhanceOn(str)) {
                aVarH = e.j(this.f3021a).h(str, getEnhanceStatus(str));
            }
            s(aVarH);
            if (aVarE.c() == aVarH) {
                v0.b.a(f3019k, "enter policy " + i2 + ", strategy is the same, just redo then to switch diff policy");
                o(aVarE, str);
                return;
            }
            v0.b.a(f3019k, "enter policy " + i2 + ", will stop first then do");
            n(aVarE, aVarH, str);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void updateThermalConfig(String str) {
    }
}
