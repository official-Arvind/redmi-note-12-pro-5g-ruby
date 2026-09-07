package o;

import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.utils.q;
import com.xiaomi.joyose.utils.t;
import com.xiaomi.joyose.utils.x;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import p0.l;
import p0.s;

/* JADX INFO: loaded from: classes.dex */
public class i implements com.xiaomi.joyose.enhance.e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static i f3467y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f3470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f3471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f3472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f3473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f3474f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f3483o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f3485q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f3486r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f3466x = "Enhance_" + i.class.getSimpleName();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f3468z = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3475g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3476h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3477i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3478j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3479k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3480l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<String> f3481m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<Integer> f3482n = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f3484p = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f3487s = "MGAME";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f3488t = "STANDARD";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3489u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3490v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final o.a f3491w = new o.a();

    class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3492a;

        public a(Context context) {
            super(new Handler(Looper.getMainLooper()));
            this.f3492a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
            i.this.f3475g = Settings.System.getInt(this.f3492a.getContentResolver(), "POWER_SAVE_MODE_OPEN", 0) != 0;
            v0.b.a(i.f3466x, "PowerSaveMode: " + i.this.f3475g);
            if (i.this.f3471c != null) {
                i.this.f3471c.sendMessageDelayed(i.this.f3471c.obtainMessage(1001, i.this.f3485q), 200L);
            }
        }
    }

    class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            float fK;
            float fJ;
            String str = (String) message.obj;
            com.xiaomi.joyose.enhance.f fVarC = i.this.f3491w.c();
            l.b bVar = i.this.f3470b.W1().get(str);
            switch (message.what) {
                case 1000:
                    if (fVarC instanceof m.a) {
                        if (bVar != null || str.equals(bVar.f())) {
                            if ("MGAME".equals(i.this.f3487s)) {
                                fK = bVar.e();
                                fJ = bVar.d();
                            } else if (!"TGAME".equals(i.this.f3487s)) {
                                v0.b.a(i.f3466x, "unknown game mode! enhance return!");
                            } else {
                                fK = bVar.k();
                                fJ = bVar.j();
                            }
                            if (q.c(i.this.f3469a) > fK) {
                                if (!i.this.f3476h) {
                                    v0.b.a(i.f3466x, str + " temperature is too high, stop enhance way");
                                    v0.b.f(i.f3466x, str + " temperature is too high, stop enhance way");
                                    i.this.f3476h = true;
                                    i iVar = i.this;
                                    iVar.A(iVar.f3491w, str);
                                }
                            } else if ((q.c(i.this.f3469a) <= fJ || i.this.f3483o < fK) && i.this.f3476h) {
                                v0.b.a(i.f3466x, str + "temperature is normal, do enhance way");
                                v0.b.f(i.f3466x, str + "temperature is normal, do enhance way");
                                i.this.f3476h = false;
                                i iVar2 = i.this;
                                iVar2.u(iVar2.f3491w, str);
                            }
                            i.this.f3483o = fK;
                            i.this.f3471c.sendMessageDelayed(i.this.f3471c.obtainMessage(1000, str), 10000L);
                        }
                    }
                    break;
                case 1001:
                    if (!i.this.f3475g) {
                        v0.b.a(i.f3466x, "power save mode is disable, do enhance way ");
                        v0.b.f(i.f3466x, "power save mode is disable, do enhance way ");
                        i iVar3 = i.this;
                        iVar3.u(iVar3.f3491w, str);
                    } else {
                        v0.b.a(i.f3466x, "power save mode is enable, stop " + i.this.f3491w.b());
                        v0.b.f(i.f3466x, "power save mode is enable, stop " + i.this.f3491w.b());
                        i iVar4 = i.this;
                        iVar4.A(iVar4.f3491w, str);
                    }
                    break;
                case 1002:
                    int i2 = message.arg1;
                    List<Integer> listQ1 = i.this.f3470b.Q1(str);
                    i.this.f3479k = listQ1 == null || listQ1.contains(Integer.valueOf(i2));
                    int enhanceStatus = i.this.getEnhanceStatus(str);
                    if (enhanceStatus == 1 || enhanceStatus == 4) {
                        if (i.this.f3479k) {
                            v0.b.d(i.f3466x, str + " changed target fps, doEnhance: " + i.this.f3491w.b());
                            v0.b.f(i.f3466x, str + " changed target fps, doEnhance:" + i.this.f3491w.b());
                            i iVar5 = i.this;
                            iVar5.u(iVar5.f3491w, str);
                        } else {
                            v0.b.d(i.f3466x, str + " changed target fps but does meet fi, stopEnhance: " + i.this.f3491w.b());
                            v0.b.f(i.f3466x, str + " changed target fps but does meet fi, stopEnhance: " + i.this.f3491w.b());
                            i iVar6 = i.this;
                            iVar6.A(iVar6.f3491w, str);
                        }
                    }
                    if (i.this.f3472d.q(str)) {
                        if (i.this.f3472d.r()) {
                            i.this.f3472d.y(str);
                        } else {
                            int iC = com.xiaomi.joyose.utils.i.c(str, i.this.f3469a);
                            v0.b.d(i.f3466x, "target fps update, targetFps: " + i2 + ", update refreshRate: " + iC);
                            com.xiaomi.joyose.utils.i.p(i.this.f3469a, str, iC);
                        }
                    }
                    if ((fVarC instanceof m.a) && bVar != null && i.this.f3491w.a() != 0) {
                        i.this.f3472d.x(bVar);
                        break;
                    }
                    break;
                case 1003:
                    String string = message.getData().getString("thermalConfig");
                    if (i.this.f3472d.q(str)) {
                        if (i.this.f3472d.r()) {
                            i.this.f3472d.y(str);
                        } else {
                            int iC2 = com.xiaomi.joyose.utils.i.c(str, i.this.f3469a);
                            v0.b.d(i.f3466x, "game mode update, mode: " + string + ", update refreshRate: " + iC2);
                            com.xiaomi.joyose.utils.i.p(i.this.f3469a, str, iC2);
                        }
                    }
                    if ((fVarC instanceof m.a) && bVar != null && i.this.f3491w.a() != 0) {
                        i.this.f3472d.x(bVar);
                        break;
                    }
                    break;
                case 1004:
                    i iVar7 = i.this;
                    iVar7.u(iVar7.f3491w, i.this.f3485q);
                    break;
                case 1005:
                    v0.b.a(i.f3466x, "TempShutDownFRC -- ShutDown");
                    y0.f.e("vendor.gpp.frc.enable", "0x21");
                    i.this.f3484p = true;
                    break;
                case 1006:
                    v0.b.a(i.f3466x, "TempShutDownFRC -- restore");
                    y0.f.e("vendor.gpp.frc.enable", "0x22");
                    i.this.f3484p = false;
                    break;
                default:
                    v0.b.d(i.f3466x, "unknown what");
                    break;
            }
        }
    }

    private i(Context context) {
        this.f3469a = context;
        this.f3470b = b0.r2(context);
        d dVarG = d.g(context);
        this.f3472d = dVarG;
        dVarG.n();
        this.f3473e = e.b(context);
        HandlerThread handlerThread = new HandlerThread(f3466x);
        handlerThread.start();
        this.f3471c = new b(handlerThread.getLooper());
        if (t.e.e(context)) {
            t.e.h(null, 0);
        }
        if (dVarG.s()) {
            s.w(context).E(null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A(o.a aVar, String str) {
        if (aVar != null) {
            if (aVar.c() != null) {
                v0.b.d(f3466x, "stopEnhance " + str + ", status: " + aVar.a());
                this.f3491w.e(0);
                aVar.c().b(str);
            }
        }
    }

    private void B() {
        if (b0.r2(this.f3469a).j4() && y.b.f4261a.contains(this.f3485q) && "1".equals(y0.f.b("vendor.gpp.create_frc_extension", "0")) && "0x22".equals(y0.f.a("vendor.gpp.frc.enable")) && this.f3471c != null) {
            Message message = new Message();
            message.what = 1005;
            this.f3471c.sendMessage(message);
        }
    }

    private void C() {
        Context context = this.f3469a;
        if (context == null) {
            return;
        }
        if (this.f3474f != null) {
            context.getContentResolver().unregisterContentObserver(this.f3474f);
            this.f3474f = null;
        }
        Handler handler = this.f3471c;
        if (handler != null) {
            if (handler.hasMessages(1001)) {
                this.f3471c.removeMessages(1001);
            }
            if (this.f3471c.hasMessages(1003)) {
                this.f3471c.removeMessages(1003);
            }
            if (this.f3471c.hasMessages(1002)) {
                this.f3471c.removeMessages(1002);
            }
            if (this.f3471c.hasMessages(1000)) {
                this.f3471c.removeMessages(1000);
            }
        }
    }

    private void t(o.a aVar, com.xiaomi.joyose.enhance.f fVar, String str) {
        if (aVar != null) {
            try {
                if (aVar.c() != fVar) {
                    v0.b.a(f3466x, "changeEnhanceStrategy, lastStatus: " + aVar.a() + ", newStrategy: " + fVar);
                    if (aVar.c() != null) {
                        A(aVar, str);
                    }
                    aVar.e(getEnhanceStatus(str));
                    aVar.h(fVar);
                    u(aVar, str);
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        v0.b.a(f3466x, "no change in strategy");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u(o.a aVar, String str) {
        Handler handler;
        if (aVar != null) {
            if (aVar.c() != null) {
                int enhanceStatus = getEnhanceStatus(str);
                if ((enhanceStatus == 1 || enhanceStatus == 4) && !this.f3479k) {
                    String str2 = f3466x;
                    v0.b.a(str2, "doEnhance fail, fps does not match");
                    v0.b.f(str2, "doEnhance fail, fps does not match");
                    return;
                }
                if (this.f3477i || this.f3475g || this.f3478j || this.f3480l) {
                    this.f3491w.e(0);
                    String str3 = f3466x;
                    v0.b.d(str3, "doEnhance fail, inSmallWindow: " + this.f3477i + ", isPowerSaveMode: " + this.f3475g + ", cGame: " + this.f3478j + ", isHighTemp: " + this.f3476h + ", isDisableScene: " + this.f3480l);
                    v0.b.f(str3, "doEnhance fail, inSmallWindow: " + this.f3477i + ", isPowerSaveMode: " + this.f3475g + ", cGame: " + this.f3478j + ", isHighTemp: " + this.f3476h + ", isDisableScene: " + this.f3480l);
                } else {
                    if ((aVar.c() instanceof m.a) && this.f3471c != null && this.f3470b.W1().containsKey(this.f3485q)) {
                        Handler handler2 = this.f3471c;
                        handler2.sendMessage(Message.obtain(handler2, 1000, str));
                        if (this.f3476h) {
                            String str4 = f3466x;
                            v0.b.a(str4, "doEnhance fail, temperature is too high " + q.c(this.f3469a));
                            v0.b.f(str4, "doEnhance fail, temperature is too high ");
                            return;
                        }
                        l.b bVar = this.f3470b.W1().get(this.f3485q);
                        if (bVar != null) {
                            bVar.o(getEnhanceStatus(this.f3485q));
                            bVar.p(m.a.k(this.f3469a));
                        }
                    }
                    f3468z++;
                    boolean zH = l.g(this.f3469a).h(str);
                    if ((aVar.c() instanceof p.a) && !zH && f3468z < 3 && (handler = this.f3471c) != null) {
                        Message messageObtainMessage = handler.obtainMessage(1004);
                        messageObtainMessage.obj = str;
                        messageObtainMessage.what = 1004;
                        this.f3471c.sendMessageDelayed(messageObtainMessage, 1000L);
                        v0.b.h(f3466x, "doEnhance fail, enhanceEnableRewriteTimes: " + f3468z);
                        return;
                    }
                    this.f3491w.e(enhanceStatus);
                    aVar.c().c(str);
                    v0.b.d(f3466x, "doEnhance " + str + ", status: " + aVar.a());
                }
            }
        }
    }

    public static i v(Context context) {
        v0.b.a(f3466x, "MIFISREnhanceContext init");
        if (f3467y == null) {
            synchronized (l.a.class) {
                if (f3467y == null) {
                    f3467y = new i(context);
                }
            }
        }
        return f3467y;
    }

    private boolean w(String str) {
        try {
            String strH = x.h(this.f3469a, "GPU_TUNER_MODE_" + str, "STANDARD");
            int iK = this.f3472d.k();
            if ((strH.equals(this.f3488t) || iK == this.f3489u) && (!strH.equals("STANDARD") || iK == -1)) {
                return false;
            }
            int enhanceStatus = getEnhanceStatus(str);
            this.f3488t = strH;
            this.f3489u = iK;
            String str2 = f3466x;
            v0.b.a(str2, "gpuModeChanged, current pkg: " + str + ", lastMode: " + this.f3488t + ", currentMode: " + strH + " currentRE: " + this.f3472d.k() + " , lastRE: " + this.f3489u + ", stopEnhance: " + enhanceStatus);
            StringBuilder sb = new StringBuilder();
            sb.append("GPU mode changed, close ");
            sb.append(enhanceStatus);
            v0.b.f(str2, sb.toString());
            return true;
        } catch (Exception e2) {
            v0.b.c(f3466x, "re close enhance fail");
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(PrintWriter printWriter, String str, com.xiaomi.joyose.enhance.f fVar) {
        printWriter.println("Enhance: Free, feature: " + str + " strategy: " + fVar.getClass().getSimpleName());
    }

    private void y() {
        if (this.f3474f == null) {
            this.f3474f = new a(this.f3469a);
        }
        this.f3475g = Settings.System.getInt(this.f3469a.getContentResolver(), "POWER_SAVE_MODE_OPEN", 0) != 0;
        this.f3469a.getContentResolver().registerContentObserver(Settings.System.getUriFor("POWER_SAVE_MODE_OPEN"), true, this.f3474f);
    }

    private void z() {
        if (y.b.f4261a.contains(this.f3485q) && "1".equals(y0.f.b("vendor.gpp.create_frc_extension", "0")) && this.f3484p && this.f3471c != null) {
            Message message = new Message();
            message.what = 1006;
            this.f3471c.sendMessageDelayed(message, 500L);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean checkIfSupportFrameInsert(String str) {
        if (!this.f3472d.l().contains(str)) {
            return false;
        }
        v0.b.a(f3466x, "checkIfSupportFrameInsert, forePkg: " + str + " status: " + isContainsFrameInsert(str));
        return isContainsFrameInsert(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void dump(FileDescriptor fileDescriptor, final PrintWriter printWriter, String[] strArr) {
        int iC = x.c(this.f3469a, "PICTURE_QUALITY_" + this.f3485q, 0);
        if (v0.b.e()) {
            if (this.f3470b.W1().containsKey(this.f3485q)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Enhance: ");
                l.b bVar = this.f3470b.W1().get(this.f3485q);
                Objects.requireNonNull(bVar);
                sb.append(bVar.toString());
                printWriter.println(sb.toString());
            }
            printWriter.println("Enhance: FI SupportTargetFPS, pkg: " + this.f3485q + " : " + this.f3470b.Q1(this.f3485q));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Enhance: disableSceneList: ");
            sb2.append(this.f3482n);
            printWriter.println(sb2.toString());
            if (this.f3491w.c() instanceof p.e) {
                p.e.l(this.f3469a).m().forEach(new BiConsumer() { // from class: o.h
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        i.x(printWriter, (String) obj, (com.xiaomi.joyose.enhance.f) obj2);
                    }
                });
            }
        }
        if (!this.f3481m.isEmpty()) {
            printWriter.println("Enhance: smallWindowAppList: " + Arrays.toString(this.f3481m.toArray()));
        }
        printWriter.println("Enhance: " + this.f3491w.toString());
        printWriter.println("Enhance: forePkg: " + this.f3485q + ", enhanceStatus: " + isEnhanceOn(this.f3485q) + ", re: " + this.f3472d.k() + ", sceneId: " + this.f3490v + ", sm: " + this.f3477i + ", ps: " + this.f3475g + ", pq: " + iC + ", cgame: " + this.f3478j + ", ht: " + this.f3476h + ", fiValidFps: " + this.f3479k + ", isDisableScene: " + this.f3480l);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceActionKeyIndex(String str) {
        if (this.f3472d.l().contains(str)) {
            return this.f3491w.a();
        }
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceDynamicFps(String str) {
        if (!isEnhanceOn(str) || !this.f3472d.l().contains(str) || this.f3491w.a() == 2) {
            return -1;
        }
        int iA = 0;
        com.xiaomi.joyose.enhance.f fVarH = this.f3472d.h(str, 1);
        Map<String, l.b> mapW1 = this.f3470b.W1();
        if (fVarH instanceof m.a) {
            if (!mapW1.containsKey(str)) {
                return 0;
            }
            Context context = this.f3469a;
            l.b bVar = mapW1.get(str);
            Objects.requireNonNull(bVar);
            return l.d.a(context, bVar);
        }
        if (fVarH instanceof p.a) {
            return q.b(this.f3469a, str);
        }
        if (!(fVarH instanceof p.e)) {
            return 0;
        }
        if (p.e.l(this.f3469a).m().containsKey("FRC")) {
            Context context2 = this.f3469a;
            l.b bVar2 = mapW1.get(str);
            Objects.requireNonNull(bVar2);
            iA = l.d.a(context2, bVar2);
        }
        return p.e.l(this.f3469a).m().containsKey("AFME") ? q.b(this.f3469a, str) : iA;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceStatus(String str) {
        if (this.f3472d.l().contains(str)) {
            return this.f3473e.c(str);
        }
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int[] getPictureEnhanceSupportType(String str) {
        if (!this.f3472d.l().contains(str)) {
            return new int[2];
        }
        int[] iArrA = this.f3473e.a(str);
        v0.b.a(f3466x, "getPictureEnhanceSupportType, forePkg: " + str + ", type: " + Arrays.toString(iArrA));
        return iArrA;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isContainsFrameInsert(String str) {
        if (this.f3472d.l().contains(str)) {
            return this.f3473e.e(str);
        }
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isEnhanceOn(String str) {
        if (!this.f3472d.l().contains(str)) {
            return false;
        }
        return x.b(this.f3469a, "fisr_enhance_status_" + str, false);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isFrameInsertWorking(String str) {
        if (!this.f3472d.l().contains(str)) {
            return false;
        }
        int iA = this.f3491w.a();
        return iA == 1 || iA == 4;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int isSupportEnhance(String str) {
        if (t.a() != y0.g.f4287b) {
            String str2 = f3466x;
            v0.b.d(str2, "current user is not owner, return");
            v0.b.f(str2, "current user is not owner, return");
            return 0;
        }
        if (!this.f3472d.l().contains(str)) {
            return 0;
        }
        if ("com.miHoYo.hkrpg".contains(str)) {
            boolean zV = this.f3472d.v(str);
            boolean zT = this.f3472d.t(str);
            String str3 = f3466x;
            v0.b.a(str3, str + " is Vulkan: " + zV + ", support: " + zT);
            if (zV && !zT) {
                v0.b.d(str3, str + " use vk mode, does not support enhance");
                v0.b.f(str3, str + " use vk mode, does not support enhance");
                return 0;
            }
        }
        v0.b.a(f3466x, "isSupportEnhance, forePkg: " + str);
        return this.f3472d.c(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isSupportSuperResolutionWithFrameInsert(String str) {
        if (!this.f3472d.l().contains(str)) {
            return false;
        }
        boolean zF = this.f3473e.f(str);
        v0.b.a(f3466x, "isSupportFIWithSR, pkgName: " + str + ", type: " + zF);
        return zF;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyCGame(boolean z2) {
        if (isEnhanceOn(this.f3485q) || b0.r2(this.f3469a).f4()) {
            String str = f3466x;
            v0.b.a(str, "notifyCGame, inCGame: " + z2 + " currentBean: " + this.f3491w.toString());
            if (this.f3478j == z2 || this.f3485q == null) {
                return;
            }
            this.f3478j = z2;
            if (z2) {
                v0.b.d(str, "inCGame, close " + getEnhanceStatus(this.f3485q));
                v0.b.f(str, "inCGame, close " + getEnhanceStatus(this.f3485q));
                A(this.f3491w, this.f3485q);
                return;
            }
            v0.b.d(str, "inCGame, open " + getEnhanceStatus(this.f3485q));
            v0.b.f(str, "inCGame, open " + getEnhanceStatus(this.f3485q));
            u(this.f3491w, this.f3485q);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyPackageChange(String str, String str2) {
        v0.b.a(f3466x, "notifyPackageChange, forePkg: " + str + ", preForePkg: " + str2);
        this.f3485q = str;
        this.f3486r = str2;
        if (this.f3472d.l().contains(str)) {
            y();
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onConfigurationChanged(Configuration configuration) {
        int i2 = configuration.orientation;
        if (1 == i2) {
            B();
        } else if (2 == i2) {
            z();
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onGameInSmallWindow(String str, int i2) {
        String str2 = f3466x;
        v0.b.a(str2, "onGameInSmallWindow, pkgName: " + str + ", status: " + i2);
        if (b0.r2(this.f3469a).f4()) {
            if (i2 != 1) {
                this.f3481m.remove(str);
                if (this.f3481m.isEmpty()) {
                    v0.b.d(str2, "sm closed, restore enhance");
                    this.f3477i = false;
                    this.f3471c.sendMessageDelayed(this.f3471c.obtainMessage(1004), 1500L);
                    return;
                }
                return;
            }
            this.f3481m.add(str);
            this.f3477i = true;
            v0.b.d(str2, Arrays.toString(this.f3481m.toArray()) + " in small window, stop enhance");
            v0.b.f(str2, Arrays.toString(this.f3481m.toArray()) + " in small window, stop enhance");
            A(this.f3491w, this.f3485q);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onTGPAParamsUpdate(String str, Object obj) {
        Handler handler;
        String str2 = f3466x;
        v0.b.a(str2, "onGameInfoUpdate, key: " + str + ", value: " + obj);
        if ("7".equals(str) && (handler = this.f3471c) != null) {
            Message messageObtainMessage = handler.obtainMessage(1002);
            messageObtainMessage.what = 1002;
            messageObtainMessage.obj = this.f3485q;
            messageObtainMessage.arg1 = ((Integer) obj).intValue();
            this.f3471c.sendMessage(messageObtainMessage);
        }
        if ("sceneId".equals(str)) {
            this.f3490v = ((Integer) obj).intValue();
            d dVar = this.f3472d;
            String str3 = this.f3485q;
            List<Integer> listA = dVar.a(str3, getEnhanceStatus(str3));
            this.f3482n = listA;
            if (listA == null || !listA.contains(Integer.valueOf(this.f3490v))) {
                this.f3480l = false;
                u(this.f3491w, this.f3485q);
                return;
            }
            this.f3480l = true;
            v0.b.d(str2, obj + " disable scene, stop enhance");
            v0.b.f(str2, obj + " disable scene, stop enhance");
            A(this.f3491w, this.f3485q);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOff(String str) {
        v0.b.a(f3466x, "screenOff, forePkg: " + str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOn(String str) {
        v0.b.a(f3466x, "screenOn, forePkg: " + str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceOn(String str, boolean z2) {
        if (isSupportEnhance(str) == 0) {
            return;
        }
        if (z2 && w(str)) {
            x.n(this.f3469a, "fisr_enhance_status_" + str, false);
            this.f3491w.f(false);
            setEnhanceStatus(str, 0);
            return;
        }
        List<Integer> listQ1 = this.f3470b.Q1(str);
        int iB = t.a.b(this.f3469a, str);
        if (listQ1 != null && !listQ1.contains(Integer.valueOf(iB))) {
            x.n(this.f3469a, "fisr_enhance_status_" + str, false);
            String str2 = f3466x;
            v0.b.d(str2, str + " targetFps does not support fi, return");
            v0.b.f(str2, str + " targetFps does not support fi, return");
            this.f3479k = false;
            return;
        }
        this.f3479k = true;
        if (!z2) {
            s0.c.c(this.f3469a).e(str, 0);
        }
        v0.b.a(f3466x, "setEnhanceOn " + z2 + ", current pkg: " + str + ", prePkg: " + this.f3486r + ", stopEnhance: " + this.f3491w.d());
        Context context = this.f3469a;
        StringBuilder sb = new StringBuilder();
        sb.append("fisr_enhance_status_");
        sb.append(str);
        x.n(context, sb.toString(), z2);
        this.f3491w.f(z2);
        f3468z = 0;
        if (z2) {
            setEnhanceStatus(str, getEnhanceStatus(str));
        } else {
            C();
            t(this.f3491w, null, str);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceStatus(String str, int i2) {
        if (this.f3472d.l().contains(str)) {
            if (!this.f3479k && (i2 == 1 || i2 == 4)) {
                v0.b.d(f3466x, "targetFps does not support fi, return");
                return;
            }
            List<Integer> listA = this.f3472d.a(str, i2);
            this.f3482n = listA;
            this.f3480l = listA != null && listA.contains(Integer.valueOf(this.f3490v));
            this.f3473e.h(str, i2);
            this.f3491w.g(i2);
            com.xiaomi.joyose.enhance.f fVarH = this.f3472d.h(str, i2);
            if (fVarH == null) {
                v0.b.h(f3466x, "strategy is null");
            }
            this.f3491w.e(i2);
            s0.c.c(this.f3469a).e(str, i2);
            v0.b.a(f3466x, "setEnhanceStatus, forePkg: " + str + ", status: " + i2 + ", getStrategy: " + this.f3491w.d());
            t(this.f3491w, fVarH, str);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setPerformancePolicy(String str, int i2) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void updateThermalConfig(String str) {
        String str2 = this.f3487s;
        if (str2 == null || !str2.equals(str)) {
            this.f3487s = str;
            if (this.f3471c != null) {
                Message message = new Message();
                message.what = 1003;
                message.obj = this.f3485q;
                Bundle bundle = new Bundle();
                bundle.putString("thermalConfig", str);
                message.setData(bundle);
                this.f3471c.sendMessage(message);
            }
        }
    }
}
