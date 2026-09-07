package com.xiaomi.joyose.enhance.iris;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.irisconfig.IIrisConfigStateListener;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.enhance.e;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.j;
import com.xiaomi.joyose.utils.q;
import com.xiaomi.joyose.utils.w;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import miui.util.FeatureParser;
import n.d;
import y0.f;

/* JADX INFO: loaded from: classes.dex */
public class IrisEnhanceContext implements u0.a, e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile IrisEnhanceContext f1046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f1047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f1048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Map<String, com.xiaomi.joyose.enhance.iris.a> f1049i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static com.xiaomi.joyose.enhance.iris.a f1050j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f1054n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f1055o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f1056p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1044d = "SmartPhoneTag_" + IrisEnhanceContext.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b0 f1045e = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static HandlerThread f1051k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static a f1052l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static List<String> f1053m = new ArrayList();

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            float fM;
            float fL;
            int iB = 0;
            switch (message.what) {
                case 1000:
                    v0.b.a(IrisEnhanceContext.f1044d, "MSG_UPDATE_TEMP");
                    if (IrisEnhanceContext.f1050j != null) {
                        String strQ = z.p(IrisEnhanceContext.this.f1058b).q();
                        if ("MGAME".equals(strQ)) {
                            fM = IrisEnhanceContext.f1050j.f();
                            fL = IrisEnhanceContext.f1050j.e();
                        } else if (!"TGAME".equals(strQ)) {
                            v0.b.a(IrisEnhanceContext.f1044d, "unknown mode! enhance return!");
                        } else {
                            fM = IrisEnhanceContext.f1050j.m();
                            fL = IrisEnhanceContext.f1050j.l();
                        }
                        v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + " threshold:" + fM + ", recoveryThreshold:" + fL);
                        if (q.c(IrisEnhanceContext.this.f1058b) > fM) {
                            if (!IrisEnhanceContext.f1055o) {
                                v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + " temperature is too high, stop enhance way");
                                v0.b.f(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + " temperature is too high, stop enhance way");
                                IrisEnhanceContext.f1055o = true;
                                IrisEnhanceContext.this.x(IrisEnhanceContext.f1050j, IrisEnhanceContext.f1047g);
                            }
                        } else if ((q.c(IrisEnhanceContext.this.f1058b) <= fL || IrisEnhanceContext.this.f1059c < fM) && IrisEnhanceContext.f1055o) {
                            v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "temperature is normal, do enhance way");
                            v0.b.f(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "temperature is normal, do enhance way");
                            IrisEnhanceContext.f1055o = false;
                            IrisEnhanceContext.this.j(IrisEnhanceContext.f1050j, IrisEnhanceContext.f1047g);
                        }
                        IrisEnhanceContext.this.f1059c = fM;
                        if (IrisEnhanceContext.f1052l != null) {
                            IrisEnhanceContext.f1052l.sendEmptyMessageDelayed(1000, 10000L);
                        }
                        break;
                    }
                    break;
                case 1001:
                    v0.b.a(IrisEnhanceContext.f1044d, "MSG_UPDATE_POWER_SAVE");
                    if (IrisEnhanceContext.f1050j != null && IrisEnhanceContext.f1047g.equals(IrisEnhanceContext.f1050j.d())) {
                        if (!IrisEnhanceContext.f1054n) {
                            v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "power save mode is disable");
                            v0.b.f(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "power save mode is disable");
                            IrisEnhanceContext.this.j(IrisEnhanceContext.f1050j, IrisEnhanceContext.f1047g);
                        } else {
                            v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "power save mode is enable");
                            v0.b.f(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "power save mode is enable");
                            IrisEnhanceContext.this.x(IrisEnhanceContext.f1050j, IrisEnhanceContext.f1047g);
                        }
                        break;
                    }
                    break;
                case 1002:
                    v0.b.a(IrisEnhanceContext.f1044d, "MSG_UPDATE_IRIS_THERMAL");
                    if (IrisEnhanceContext.f1050j != null && IrisEnhanceContext.f1047g != null && IrisEnhanceContext.f1047g.equals(IrisEnhanceContext.f1050j.d())) {
                        if (!IrisEnhanceContext.f1056p) {
                            v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "iris thermal is normal");
                            v0.b.f(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "iris thermal is normal");
                            IrisEnhanceContext.this.j(IrisEnhanceContext.f1050j, IrisEnhanceContext.f1047g);
                        } else {
                            v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "iris thermal is too high");
                            v0.b.f(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "iris thermal is too high");
                            IrisEnhanceContext.this.x(IrisEnhanceContext.f1050j, IrisEnhanceContext.f1047g);
                        }
                        break;
                    }
                    break;
                case 1003:
                    v0.b.a(IrisEnhanceContext.f1044d, "MSG_UPDATE_TARGET_FPS_CHANGE");
                    int iIntValue = Integer.parseInt("60");
                    try {
                        iIntValue = ((Integer) message.obj).intValue();
                    } catch (Exception e2) {
                        v0.b.c(IrisEnhanceContext.f1044d, "Interget parse error: " + e2.getMessage());
                    }
                    if (IrisEnhanceContext.f1050j != null && IrisEnhanceContext.f1047g != null && IrisEnhanceContext.f1047g.equals(IrisEnhanceContext.f1050j.d()) && IrisEnhanceContext.f1050j.g()) {
                        if ((IrisEnhanceContext.f1050j.c() instanceof n.b) || (IrisEnhanceContext.f1050j.c() instanceof n.a)) {
                            if (IrisEnhanceContext.f1050j.c() instanceof n.b) {
                                iB = IrisEnhanceContext.f1050j.a();
                            } else if (IrisEnhanceContext.f1050j.c() instanceof n.a) {
                                iB = IrisEnhanceContext.f1050j.b();
                            }
                            if (iB > iIntValue) {
                                v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "fps does not meet the requirements");
                                v0.b.f(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "fps does not meet the requirements");
                                IrisEnhanceContext.this.x(IrisEnhanceContext.f1050j, IrisEnhanceContext.f1047g);
                            } else {
                                v0.b.a(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "fps meets the requirements");
                                v0.b.f(IrisEnhanceContext.f1044d, IrisEnhanceContext.f1047g + "fps meets the requirements");
                                IrisEnhanceContext.this.j(IrisEnhanceContext.f1050j, IrisEnhanceContext.f1047g);
                            }
                        }
                        break;
                    }
                    break;
                case 1004:
                    try {
                        str = (String) message.obj;
                    } catch (Exception e3) {
                        v0.b.c(IrisEnhanceContext.f1044d, e3.getMessage());
                        str = "";
                    }
                    IrisEnhanceContext.this.j(IrisEnhanceContext.f1050j, str);
                    break;
            }
        }
    }

    static class b extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1061a;

        public b(Context context) {
            super(new Handler(Looper.getMainLooper()));
            this.f1061a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
            IrisEnhanceContext.f1056p = Settings.Global.getInt(this.f1061a.getContentResolver(), "x7_thermal_limit_switch", 0) != 0;
            v0.b.a(IrisEnhanceContext.f1044d, "isIrisThermalLimit: " + IrisEnhanceContext.f1056p);
            if (IrisEnhanceContext.f1052l != null) {
                IrisEnhanceContext.f1052l.sendEmptyMessage(1002);
            }
        }
    }

    static class c extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1062a;

        public c(Context context) {
            super(new Handler(Looper.getMainLooper()));
            this.f1062a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
            IrisEnhanceContext.f1054n = Settings.System.getInt(this.f1062a.getContentResolver(), "POWER_SAVE_MODE_OPEN", 0) != 0;
            v0.b.a(IrisEnhanceContext.f1044d, "PowerSaveMode: " + IrisEnhanceContext.f1054n);
            if (IrisEnhanceContext.f1052l != null) {
                IrisEnhanceContext.f1052l.sendEmptyMessageDelayed(1001, 200L);
            }
        }
    }

    private IrisEnhanceContext(Context context) {
        this.f1058b = context;
        b0 b0VarR2 = b0.r2(context);
        f1045e = b0VarR2;
        f1049i = b0VarR2.h2();
        boolean zBooleanValue = f.c("ro.vendor.display.iris_x7.support", false).booleanValue();
        this.f1057a = zBooleanValue;
        if (zBooleanValue) {
            context.getContentResolver().registerContentObserver(Settings.System.getUriFor("POWER_SAVE_MODE_OPEN"), true, new c(context));
            context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("x7_thermal_limit_switch"), true, new b(context));
            com.xiaomi.joyose.enhance.iris.b.a().d(new IIrisConfigStateListener.Stub() { // from class: com.xiaomi.joyose.enhance.iris.IrisEnhanceContext.1
                @Override // android.os.irisconfig.IIrisConfigStateListener
                public void onStateReport(int i2) {
                    if (IrisEnhanceContext.f1052l != null) {
                        IrisEnhanceContext.f1052l.sendEmptyMessage(i2);
                    }
                }
            });
        }
        v0.b.a(f1044d, "irisSupport:" + zBooleanValue);
    }

    private void i(com.xiaomi.joyose.enhance.iris.a aVar, com.xiaomi.joyose.enhance.f fVar) {
        if (!this.f1057a || aVar == null || aVar.c() == fVar) {
            return;
        }
        x(aVar, f1047g);
        aVar.s(fVar);
        j(aVar, f1047g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(com.xiaomi.joyose.enhance.iris.a aVar, String str) {
        if (aVar != null) {
            if (aVar.c() != null && !p()) {
                aVar.c().c(str);
            }
        }
    }

    private int k() {
        com.xiaomi.joyose.enhance.iris.a aVar;
        if (!this.f1057a || !m(f1047g)) {
            return -1;
        }
        if ((l(f1047g) != 1 && l(f1047g) != 4) || (aVar = f1049i.get(f1047g)) == null) {
            return -1;
        }
        int iL = l(f1047g);
        if (iL == 1) {
            return aVar.a();
        }
        if (iL != 4) {
            return 0;
        }
        return aVar.b();
    }

    private int l(String str) {
        return x.c(this.f1058b, "iris_config_frame_insert_or_super_resolution_" + str, 1);
    }

    private boolean m(String str) {
        return x.b(this.f1058b, "iris_config_picture_enhance_" + str, false);
    }

    private int n(String str) {
        com.xiaomi.joyose.enhance.iris.a aVar;
        if (!this.f1057a || !f1045e.t0(str) || (aVar = f1045e.h2().get(str)) == null) {
            return 0;
        }
        int integer = FeatureParser.getInteger("support_max_fps", 120);
        int i2 = Settings.Secure.getInt(this.f1058b.getContentResolver(), "user_refresh_rate", 120);
        boolean z2 = aVar.j() > i2 && !(integer == 144 && i2 == 120);
        boolean z3 = aVar.a() > q.b(this.f1058b, str);
        v0.b.d(f1044d, "Enhance status isPowerSaveMode:" + f1054n + ", isHighTemp:" + f1055o + ", isIrisThermalLimit:" + f1056p + ", lowRefresh:" + z2 + ", lowFps:" + z3);
        if (f1054n || f1055o || f1056p || z2 || z3) {
            return 1;
        }
        return aVar.j();
    }

    public static IrisEnhanceContext o(Context context) {
        if (f1046f == null) {
            synchronized (IrisEnhanceContext.class) {
                if (f1046f == null) {
                    f1046f = new IrisEnhanceContext(context);
                }
            }
        }
        return f1046f;
    }

    private boolean p() {
        com.xiaomi.joyose.enhance.iris.a aVar;
        return !this.f1057a || (aVar = f1050j) == null || !aVar.g() || f1055o || f1054n || f1056p;
    }

    private boolean q() {
        boolean z2 = true;
        if (!p() && (l(f1047g) == 1 || l(f1047g) == 4)) {
            z2 = false;
        }
        v0.b.a(f1044d, "judgeStatusWhetherFrameInsert: " + z2);
        return z2;
    }

    private void r() {
        if (this.f1057a) {
            x(f1050j, f1047g);
        }
    }

    private void s() {
        if (this.f1057a) {
            j(f1050j, f1047g);
        }
    }

    private void t() {
        if (f1050j == null || !f1053m.contains(f1047g)) {
            return;
        }
        x.n(this.f1058b, "iris_config_picture_enhance_" + f1047g, true);
        f1050j.u(true);
        x.o(this.f1058b, "iris_config_frame_insert_or_super_resolution_" + f1047g, 3);
        f1050j.t(3);
        f1050j.s(n.c.j(this.f1058b));
    }

    private void u(String str, int i2) {
        if (this.f1057a) {
            com.xiaomi.joyose.enhance.iris.a aVar = f1049i.get(str);
            if (aVar != null) {
                if (i2 == 1) {
                    x.o(this.f1058b, "iris_config_frame_insert_or_super_resolution_" + str, 1);
                    aVar.t(1);
                    i(aVar, n.b.j(this.f1058b));
                } else if (i2 == 2 || i2 == 4) {
                    if (aVar.q()) {
                        x.o(this.f1058b, "iris_config_frame_insert_or_super_resolution_" + str, 4);
                        aVar.t(4);
                        i(aVar, n.a.j(this.f1058b));
                    } else {
                        x.o(this.f1058b, "iris_config_frame_insert_or_super_resolution_" + str, 2);
                        aVar.t(2);
                        i(aVar, d.j(this.f1058b));
                    }
                }
            }
            int iC = x.c(this.f1058b, "iris_config_frame_insert_or_super_resolution_" + str, 1);
            v0.b.a(f1044d, str + " picture enhancement functions: " + iC);
            v0.b.f("security", str + " picture enhancement functions: " + iC);
        }
    }

    private void v(String str, boolean z2) {
        com.xiaomi.joyose.enhance.iris.a aVar;
        if (this.f1057a && (aVar = f1049i.get(str)) != null) {
            x.n(this.f1058b, "iris_config_picture_enhance_" + str, z2);
            aVar.u(z2);
            if (z2) {
                w();
                u(str, x.c(this.f1058b, "iris_config_frame_insert_or_super_resolution_" + str, 1));
            } else {
                i(aVar, null);
                y();
            }
            v0.b.a(f1044d, str + " picture enhancement status: " + z2);
            v0.b.f("security", str + " picture enhancement status: " + z2);
        }
    }

    private void w() {
        if (f1051k == null) {
            HandlerThread handlerThread = new HandlerThread("enhance_work_thread");
            f1051k = handlerThread;
            handlerThread.start();
            a aVar = new a(f1051k.getLooper());
            f1052l = aVar;
            aVar.sendEmptyMessage(1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void x(com.xiaomi.joyose.enhance.iris.a aVar, String str) {
        if (aVar != null) {
            if (aVar.c() != null) {
                aVar.c().b(str);
            }
        }
    }

    private void y() {
        if (f1051k != null) {
            a aVar = f1052l;
            if (aVar != null) {
                if (aVar.hasMessages(1000)) {
                    f1052l.removeMessages(1000);
                }
                if (f1052l.hasMessages(1001)) {
                    f1052l.removeMessages(1001);
                }
                if (f1052l.hasMessages(1004)) {
                    f1052l.removeMessages(1004);
                }
            }
            f1052l = null;
            f1051k.quit();
            f1051k = null;
        }
    }

    private void z() {
        if (f1050j == null) {
            return;
        }
        boolean zB = x.b(this.f1058b, "iris_config_picture_enhance_" + f1047g, false);
        int iC = x.c(this.f1058b, "iris_config_frame_insert_or_super_resolution_" + f1047g, 1);
        f1050j.u(zB);
        f1050j.t(iC);
        if (zB) {
            if (iC == 1) {
                f1050j.s(n.b.j(this.f1058b));
                return;
            }
            if (iC == 2 || iC == 4) {
                if (f1050j.q()) {
                    f1050j.s(n.a.j(this.f1058b));
                } else {
                    f1050j.s(d.j(this.f1058b));
                }
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean checkIfSupportFrameInsert(String str) {
        if (Utils.f1634h) {
            return f1045e.t0(str);
        }
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (v0.b.e()) {
            printWriter.println("===================dump EnhanceContext start======================");
            Iterator<String> it = f1049i.keySet().iterator();
            while (it.hasNext()) {
                com.xiaomi.joyose.enhance.iris.a aVar = f1049i.get(it.next());
                if (aVar != null) {
                    printWriter.println("Enhance bean: " + aVar);
                }
            }
            printWriter.println("===================dump EnhanceContext end======================");
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceActionKeyIndex(String str) {
        int i2 = Settings.System.getInt(this.f1058b.getContentResolver(), "game_iris_status", 0);
        if (i2 == 4) {
            return 2;
        }
        return i2;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceDynamicFps(String str) {
        return k();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceStatus(String str) {
        int iL = l(str);
        if (iL == 4) {
            return 2;
        }
        return iL;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int[] getPictureEnhanceSupportType(String str) {
        return f1045e.t0(str) ? new int[]{1, 2} : new int[2];
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isContainsFrameInsert(String str) {
        return m(str) && (l(str) == 1 || l(str) == 4);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isEnhanceOn(String str) {
        return m(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isFrameInsertWorking(String str) {
        return !q();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int isSupportEnhance(String str) {
        if (f1053m.contains(str)) {
            return 0;
        }
        return n(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isSupportSuperResolutionWithFrameInsert(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyCGame(boolean z2) {
        v0.b.a(f1044d, "notifyCGame: " + z2);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyPackageChange(String str, String str2) throws Throwable {
        if (this.f1057a) {
            f1047g = str;
            f1048h = str2;
            if (f1045e.t0(str2)) {
                x(f1050j, f1048h);
                if (x.b(this.f1058b, "iris_config_picture_enhance_" + f1048h, false)) {
                    y();
                }
                com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f1058b).V(this);
            }
            if (f1045e.t0(str)) {
                j.l("/data/system/mcd/fi", new String[]{str}, false);
                f1050j = f1049i.get(f1047g);
                com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f1058b).J(this);
                if (f1050j != null) {
                    if (x.b(this.f1058b, "iris_config_picture_enhance_" + f1047g, false)) {
                        w();
                    }
                }
                t();
                z();
                if (!w.c(this.f1058b).d(f1048h)) {
                    j(f1050j, f1047g);
                } else if (f1052l != null) {
                    Message message = new Message();
                    message.what = 1004;
                    message.obj = f1047g;
                    f1052l.sendMessageDelayed(message, 500L);
                }
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onGameInSmallWindow(String str, int i2) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onTGPAParamsUpdate(String str, Object obj) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOff(String str) {
        r();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOn(String str) {
        s();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceOn(String str, boolean z2) {
        v(str, z2);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceStatus(String str, int i2) {
        u(str, i2);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setPerformancePolicy(String str, int i2) {
    }

    @Override // u0.a
    public void sharedPreferencesUpdate(SharedPreferences sharedPreferences, String str) {
        if (!this.f1057a || f1049i == null || f1047g == null) {
            return;
        }
        if (!str.equals("CALCULATE_TARGET_FPS_" + f1047g)) {
            if (!str.equals("TARGET_FPS_" + f1047g)) {
                return;
            }
        }
        com.xiaomi.joyose.enhance.iris.a aVar = f1049i.get(f1047g);
        if (aVar == null) {
            return;
        }
        int iB = q.b(this.f1058b, aVar.d());
        if (f1052l != null) {
            Message message = new Message();
            message.what = 1003;
            message.obj = Integer.valueOf(iB);
            f1052l.sendMessage(message);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void updateThermalConfig(String str) {
    }
}
