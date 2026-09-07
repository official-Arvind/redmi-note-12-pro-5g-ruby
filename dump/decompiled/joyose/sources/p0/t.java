package p0;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import c0.b0;
import c0.z;
import com.xiaomi.joyose.cloud.cloudAnalysis.PowerSaveDynamicFps;
import com.xiaomi.joyose.utils.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class t implements com.xiaomi.joyose.smartop.gamebooster.control.m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f3817p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static t f3818q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k0.c f3819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z f3820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.xiaomi.joyose.smartop.gamebooster.control.g f3821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.xiaomi.joyose.smartop.gamebooster.control.k f3822d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f3825g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b0 f3830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f3831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Context f3832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private j f3833o;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3823e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3824f = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3826h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f3827i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Handler f3828j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private HandlerThread f3829k = null;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1) {
                synchronized (t.f3817p) {
                    t.this.f();
                    t.this.f3828j.sendEmptyMessageDelayed(1, 10000L);
                }
                return;
            }
            if (i2 != 2) {
                return;
            }
            String string = message.getData().getString("df_cmd");
            v0.b.a("SmartPhoneTag_GameThermalMonitor", "dfCpuCmd: " + string);
            z.j.h(t.this.f3832n).b(new String[]{string}, null);
        }
    }

    private t(Context context) {
        this.f3832n = context;
        n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if ((this.f3830l.I1(this.f3831m) == null || this.f3830l.I1(this.f3831m).isEmpty()) && (this.f3830l.J1(this.f3831m) == null || this.f3830l.J1(this.f3831m).isEmpty())) {
            g();
        } else {
            h();
        }
    }

    private void g() {
        boolean z2;
        TreeMap<Float, Integer> treeMap;
        String strQ = com.xiaomi.joyose.utils.z.p(this.f3832n).q();
        String strH = com.xiaomi.joyose.utils.j.h("/data/system/mcd/df");
        TreeMap<Float, Integer> treeMap2 = new TreeMap<>();
        TreeMap<Float, Integer> treeMap3 = new TreeMap<>();
        TreeMap<Integer, String> treeMapH1 = this.f3830l.H1(this.f3831m);
        TreeMap<Integer, String> treeMapM1 = this.f3830l.M1(this.f3831m);
        TreeMap<Float, Integer> treeMap4 = new TreeMap<>();
        TreeMap<Float, Integer> treeMap5 = new TreeMap<>();
        TreeMap<Integer, String> treeMapN1 = this.f3830l.N1(this.f3831m);
        TreeMap<Integer, String> treeMapO1 = this.f3830l.O1(this.f3831m);
        this.f3824f = com.xiaomi.joyose.utils.q.b(this.f3832n, this.f3831m);
        if (o.d.g(this.f3832n).q(this.f3831m)) {
            this.f3824f = o.d.g(this.f3832n).j();
        }
        this.f3825g = com.xiaomi.joyose.utils.q.c(this.f3832n);
        p();
        if (this.f3830l.A1()) {
            k0.f.g().l((int) this.f3825g);
        }
        if ("MGAME".equals(strQ)) {
            if (treeMapM1 == null || treeMapM1.isEmpty()) {
                z2 = false;
            } else {
                Iterator<Integer> it = treeMapM1.keySet().iterator();
                z2 = false;
                while (it.hasNext()) {
                    Integer next = it.next();
                    Iterator<Integer> it2 = it;
                    if (this.f3824f == next.intValue()) {
                        this.f3820b.E(treeMapM1.get(next), treeMap3);
                        z2 = true;
                    }
                    it = it2;
                }
            }
            if (!z2) {
                treeMap3 = this.f3830l.G1(this.f3831m);
            }
            if (treeMap3 == null || treeMap3.isEmpty()) {
                treeMap3 = this.f3830l.E1();
            }
        } else {
            treeMap3 = null;
            z2 = false;
        }
        if ("TGAME".equals(strQ)) {
            if (treeMapH1 != null && !treeMapH1.isEmpty()) {
                for (Integer num : treeMapH1.keySet()) {
                    if (this.f3824f == num.intValue()) {
                        this.f3820b.E(treeMapH1.get(num), treeMap2);
                        z2 = true;
                    }
                }
            }
            if (!z2) {
                treeMap2 = this.f3830l.B1(this.f3831m);
            }
            if (treeMap2 == null || treeMap2.isEmpty()) {
                treeMap2 = this.f3830l.F1();
            }
            treeMap3 = treeMap2;
        }
        if (!com.xiaomi.joyose.utils.x.a(this.f3832n, "GPUTUNER_MIGL_STATUS", this.f3831m, true) && "com.miHoYo.Yuanshen#com.miHoYo.GenshinImpact#com.miHoYo.ys.mi#com.miHoYo.ys.bilibili".contains(this.f3831m)) {
            if ("MGAME".equals(strQ)) {
                if (treeMapO1 != null && !treeMapO1.isEmpty()) {
                    for (Integer num2 : treeMapO1.keySet()) {
                        if (this.f3824f == num2.intValue()) {
                            this.f3820b.E(treeMapO1.get(num2), treeMap5);
                            z2 = true;
                        }
                    }
                }
                if (!z2) {
                    treeMap5 = this.f3830l.G1(this.f3831m);
                }
                treeMap3 = (treeMap5 == null || treeMap5.isEmpty()) ? this.f3830l.E1() : treeMap5;
            }
            if ("TGAME".equals(strQ)) {
                if (treeMapN1 != null && !treeMapN1.isEmpty()) {
                    boolean z3 = z2;
                    for (Integer num3 : treeMapN1.keySet()) {
                        if (this.f3824f == num3.intValue()) {
                            this.f3820b.E(treeMapN1.get(num3), treeMap4);
                            z3 = true;
                        }
                    }
                    z2 = z3;
                }
                if (!z2) {
                    treeMap4 = this.f3830l.B1(this.f3831m);
                }
                treeMap3 = (treeMap4 == null || treeMap4.isEmpty()) ? this.f3830l.F1() : treeMap4;
            }
        }
        if (y.a(this.f3832n, "POWER_SAVE_MODE_OPEN", 0) == 1 && PowerSaveDynamicFps.f1014c) {
            try {
                Object objA1 = this.f3830l.a1("power_save_dynamic_fps_config");
                if ((objA1 instanceof HashMap) && (treeMap = (TreeMap) ((HashMap) objA1).get(this.f3831m)) != null && !treeMap.isEmpty()) {
                    try {
                        v0.b.a("SmartPhoneTag_GameThermalMonitor", "getAttribute: power save mode thermal dynamic success: \n" + treeMap);
                        treeMap3 = treeMap;
                    } catch (Exception e2) {
                        e = e2;
                        treeMap3 = treeMap;
                        v0.b.c("SmartPhoneTag_GameThermalMonitor", "power save mode thermal dynamic error: " + e.getMessage());
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        if (treeMap3 == null || treeMap3.isEmpty()) {
            this.f3823e = -1;
        } else {
            for (Float f2 : treeMap3.keySet()) {
                if (this.f3825g < f2.floatValue()) {
                    break;
                } else {
                    this.f3823e = treeMap3.get(f2).intValue();
                }
            }
        }
        if (!p.f3741q) {
            i();
        }
        v0.b.a("SmartPhoneTag_GameThermalMonitor", "thermalConfig: " + strQ + " curTemp: " + this.f3825g + " targetFps: " + this.f3824f + " dynamicTemp: " + treeMap3 + " dfContent: " + strH);
    }

    private void i() {
        int i2;
        int iB = e.c(this.f3832n).b(this.f3831m);
        if (iB != -1 && (iB < (i2 = this.f3823e) || i2 == 0)) {
            this.f3823e = iB;
        }
        if (this.f3823e != this.f3826h) {
            if (p.a.j(this.f3832n).k() || !com.xiaomi.joyose.enhance.a.p(this.f3832n).t(this.f3831m)) {
                com.xiaomi.joyose.utils.q.g(this.f3832n, this.f3831m, this.f3823e, 12);
                com.xiaomi.joyose.utils.k.f(this.f3832n, this.f3831m, this.f3823e, this.f3824f);
            }
            this.f3833o.a(this.f3823e, this.f3825g);
            if (this.f3830l.A1()) {
                k0.f.g().n(this.f3823e);
            }
            this.f3826h = this.f3823e;
        }
    }

    private void j() {
        this.f3826h = -1;
        com.xiaomi.joyose.utils.q.g(this.f3832n, null, -1, 13);
        this.f3827i = null;
    }

    public static t k(Context context) {
        if (f3818q == null) {
            f3818q = new t(context);
        }
        return f3818q;
    }

    private String m() {
        try {
            return Settings.System.getInt(this.f3832n.getContentResolver(), "speed_mode") == 1 ? "SPEEDON" : "SPEEDOFF";
        } catch (Settings.SettingNotFoundException e2) {
            v0.b.c("SmartPhoneTag_GameThermalMonitor", "speed_mode error" + e2);
            return "SPEEDOFF";
        }
    }

    private void n() {
        this.f3819a = k0.c.n(this.f3832n);
        this.f3830l = b0.r2(this.f3832n);
        this.f3820b = z.L(this.f3832n);
        this.f3821c = com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3832n);
        this.f3822d = com.xiaomi.joyose.smartop.gamebooster.control.k.v(this.f3832n);
        this.f3833o = j.e(this.f3832n);
        j();
    }

    private void o(String str) {
        com.xiaomi.joyose.utils.q.e();
        HandlerThread handlerThread = new HandlerThread("gameThermal_monitor_thread");
        this.f3829k = handlerThread;
        handlerThread.start();
        this.f3831m = str;
        this.f3828j = new a(this.f3829k.getLooper());
    }

    private void p() {
        List<String> listL3 = b0.r2(this.f3832n).L3();
        v0.b.a("SmartPhoneTag_GameThermalMonitor", "charge_enable: " + this.f3830l.i1() + " isCharge: " + this.f3822d.w());
        v0.b.a("SmartPhoneTag_GameThermalMonitor", "speedmode_enable: " + this.f3830l.x3() + " speedmode_switch: " + this.f3821c.B + " support_speedmode_games: " + listL3);
        if (this.f3830l.x3() && listL3.contains(this.f3831m) && this.f3821c.B.equals("SPEEDON")) {
            this.f3825g -= 1.0f;
        } else if (this.f3830l.i1() && this.f3822d.w()) {
            this.f3825g -= 2.0f;
        }
    }

    private void q(String str, TreeMap<Float, String> treeMap, float f2) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) {
            return;
        }
        try {
            this.f3823e = Integer.valueOf(strArrSplit[0]).intValue();
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_GameThermalMonitor", "parse mTargetLimitFps error : " + e2.toString());
        }
        if (strArrSplit.length == 2) {
            String str2 = strArrSplit[1];
            this.f3827i = str2.substring(1, str2.length() - 1);
            return;
        }
        ListIterator listIterator = new ArrayList(treeMap.entrySet()).listIterator(treeMap.size());
        while (listIterator.hasPrevious()) {
            Map.Entry entry = (Map.Entry) listIterator.previous();
            String[] strArrSplit2 = ((String) entry.getValue()).split("\\|");
            if (strArrSplit2 != null && strArrSplit2.length == 2 && ((Float) entry.getKey()).floatValue() <= f2) {
                String str3 = strArrSplit2[1];
                this.f3827i = str3.substring(1, str3.length() - 1);
                return;
            }
        }
    }

    private void r(String str, TreeMap<Float, String> treeMap) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split(",(?=([^\\']*\\'[^\\']*\\')*[^\\']*$)")) == null) {
            return;
        }
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(":");
            if (strArrSplit2.length == 2) {
                treeMap.put(Float.valueOf(strArrSplit2[0].trim()), strArrSplit2[1].trim());
            }
        }
    }

    private void v() {
        if (this.f3827i != null) {
            Message messageObtainMessage = this.f3828j.obtainMessage();
            messageObtainMessage.what = 2;
            Bundle bundle = new Bundle();
            bundle.putString("df_cmd", this.f3827i);
            messageObtainMessage.setData(bundle);
            this.f3828j.sendMessageDelayed(messageObtainMessage, 1000L);
        }
    }

    @Override // com.xiaomi.joyose.smartop.gamebooster.control.m
    public void a(int i2) {
        int iB = com.xiaomi.joyose.utils.q.b(this.f3832n, this.f3831m);
        this.f3824f = iB;
        com.xiaomi.joyose.utils.k.f(this.f3832n, this.f3831m, this.f3823e, iB);
        v0.b.a("targetFPSChange", "mPackageName: " + this.f3831m + ", mTargetLimitFps: " + this.f3823e + ", mTargetFps: " + this.f3824f);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ae  */
    public void h() {
        boolean z2;
        String strQ = com.xiaomi.joyose.utils.z.p(this.f3832n).q();
        TreeMap<Float, String> treeMap = new TreeMap<>();
        TreeMap<Float, String> treeMap2 = new TreeMap<>();
        TreeMap<Float, String> treeMap3 = new TreeMap<>();
        TreeMap<Float, String> treeMap4 = new TreeMap<>();
        TreeMap<Float, String> treeMap5 = new TreeMap<>();
        this.f3824f = com.xiaomi.joyose.utils.q.b(this.f3832n, this.f3831m);
        this.f3825g = com.xiaomi.joyose.utils.q.c(this.f3832n);
        p();
        boolean z3 = false;
        if ("TGAME".equals(strQ)) {
            l(this.f3830l.I1(this.f3831m), treeMap);
            if (this.f3830l.x3() && m().equals("SPEEDON")) {
                l(this.f3830l.K1(this.f3831m), treeMap3);
                if (!treeMap3.isEmpty()) {
                    z3 = true;
                }
            }
            if (z3) {
                treeMap = treeMap3;
            }
            treeMap5 = treeMap;
        }
        if ("MGAME".equals(strQ)) {
            l(this.f3830l.J1(this.f3831m), treeMap2);
            if (this.f3830l.x3() && m().equals("SPEEDON")) {
                l(this.f3830l.L1(this.f3831m), treeMap4);
                z2 = treeMap4.isEmpty() ? z3 : true;
            }
            if (z2) {
                treeMap2 = treeMap4;
            }
            treeMap5 = treeMap2;
            z3 = z2;
        }
        if (!treeMap5.isEmpty()) {
            float f2 = 0.0f;
            Iterator<Float> it = treeMap5.keySet().iterator();
            while (it.hasNext()) {
                float fFloatValue = it.next().floatValue();
                if (this.f3825g < fFloatValue) {
                    break;
                } else {
                    f2 = fFloatValue;
                }
            }
            q(treeMap5.get(Float.valueOf(f2)), treeMap5, f2);
        }
        if (!p.f3741q) {
            i();
            v();
        }
        v0.b.d("SmartPhoneTag_GameThermalMonitor", "thermalConfig: " + strQ + " SpeedFlag: " + z3 + " vir: " + this.f3825g + " limitFps: " + this.f3823e + " limitCpu: " + this.f3827i);
    }

    public void l(TreeMap<Integer, String> treeMap, TreeMap<Float, String> treeMap2) {
        if (treeMap == null || treeMap.isEmpty()) {
            this.f3827i = null;
        } else {
            r(treeMap.get(Integer.valueOf(this.f3824f)), treeMap2);
        }
    }

    public void s() {
        synchronized (f3817p) {
            Handler handler = this.f3828j;
            if (handler == null) {
                return;
            }
            if (handler.hasMessages(1)) {
                this.f3828j.removeMessages(1);
            }
            this.f3828j.sendEmptyMessage(1);
        }
    }

    public void t(String str) {
        HandlerThread handlerThread = this.f3829k;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a("SmartPhoneTag_GameThermalMonitor", "startWorkThread thread is alive, return");
            return;
        }
        o(str);
        com.xiaomi.joyose.utils.k.c(this.f3832n, str);
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3832n).K(this);
    }

    public void u(String str) {
        if (str.equals("com.lbe.security.miui")) {
            return;
        }
        if (this.f3829k != null) {
            if (this.f3828j.hasMessages(1)) {
                this.f3828j.removeMessages(1);
            }
            this.f3829k.quit();
            this.f3829k = null;
        }
        j();
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3832n).U(this);
        com.xiaomi.joyose.utils.k.i(this.f3832n, this.f3831m);
    }
}
