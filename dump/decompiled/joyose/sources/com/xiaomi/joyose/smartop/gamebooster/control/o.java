package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.os.FileObserver;
import c0.b0;
import com.miui.misight.mievent.MiEvent;
import com.miui.misight.mievent.MiSight;
import com.xiaomi.joyose.utils.v;
import com.xiaomi.joyose.utils.z;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f1452g = System.currentTimeMillis();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f1453h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static o f1454i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f1455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k0.c f1456b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f1458d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1457c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f1459e = new a("/sys/devices/system/cpu/cpufreq/policy0/walt/target_loads");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f1460f = null;

    class a extends FileObserver {
        public a(String str) {
            super(str, 4095);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i2, String str) {
            if (i2 == 2) {
                try {
                    Thread.sleep(200L);
                    o.g(o.this.f1458d).f(o.this.f1458d);
                } catch (InterruptedException e2) {
                    v0.b.c("SmartPhoneTag_MiEventController", "observer error " + e2.getMessage());
                    e2.printStackTrace();
                }
            }
        }
    }

    private o(Context context) throws Throwable {
        this.f1458d = context;
        this.f1455a = b0.r2(context);
        this.f1456b = k0.c.n(this.f1458d);
        h();
    }

    private boolean e(String str) {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length == 1) {
            return false;
        }
        int length = (strArrSplit.length * 2) - 1;
        int i2 = 0;
        for (String str2 : strArrSplit) {
            if (str2.equals("0")) {
                i2++;
            } else {
                if (str2.split(":").length != 2) {
                    return false;
                }
                i2 += 2;
            }
        }
        return i2 == length;
    }

    public static o g(Context context) {
        if (f1454i == null) {
            f1454i = new o(context);
        }
        return f1454i;
    }

    private void h() throws Throwable {
        try {
            if (b()) {
                return;
            }
            this.f1460f = new int[this.f1455a.Z3().length];
            for (int i2 = 0; i2 < this.f1455a.Z3().length; i2++) {
                List<String> listE = com.xiaomi.joyose.utils.h.e(this.f1458d, this.f1455a.Z3()[i2]);
                v0.b.d("SmartPhoneTag_MiEventController", "cpuAvailableFreqList is " + listE);
                this.f1460f[i2] = Integer.parseInt(listE.get(listE.size() + (-1)));
                v0.b.d("SmartPhoneTag_MiEventController", "CPU max i is " + this.f1460f[i2]);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            v0.b.c("SmartPhoneTag_MiEventController", "miEvent getScalingMax error");
        }
    }

    public static void k(MiEvent miEvent) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f1452g == 0) {
            f1452g = jCurrentTimeMillis;
        }
        float f2 = jCurrentTimeMillis - f1452g;
        v0.b.d("SmartPhoneTag_MiEventController", "miEv track " + miEvent.getEventId() + miEvent.getMiEventStr());
        if (!f1453h && f2 <= 600000.0f) {
            v0.b.c("SmartPhoneTag_MiEventController", "Track ID " + miEvent.getEventId() + " track time interval is too short " + f2);
            return;
        }
        f1452g = jCurrentTimeMillis;
        MiSight.sendEvent(miEvent);
        v0.b.d("SmartPhoneTag_MiEventController", "[OPT-TF-GAME] track " + miEvent.getEventId());
        f1453h = false;
    }

    public boolean b() {
        try {
            int[] iArrD = com.xiaomi.joyose.utils.h.d();
            if (iArrD == null) {
                v0.b.c("SmartPhoneTag_MiEventController", "cpuOnline error");
                return false;
            }
            for (int i2 : iArrD) {
                if (i2 == 0) {
                    v0.b.a("SmartPhoneTag_MiEventController", "cpu is pause ,info " + Arrays.toString(iArrD));
                    k(MiSight.constructEvent(902052240, "packageName", p0.f.e(this.f1458d).f(), "boosterPolicy", this.f1456b.b("/sys/module/migt/parameters/boost_policy"), "perfMode", z.p(this.f1458d).q(), "virtualSensorTemp", this.f1456b.t(), "cloudVersion", this.f1455a.j1()));
                    this.f1457c = true;
                    return true;
                }
            }
            if (this.f1457c) {
                this.f1457c = false;
            }
            return false;
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiEventController", " " + e2.getMessage());
        }
    }

    public boolean c() throws Throwable {
        if (!this.f1455a.y4() || this.f1457c) {
            v0.b.a("SmartPhoneTag_MiEventController", "misight is closed, return");
            return false;
        }
        int i2 = Integer.parseInt(k0.c.n(this.f1458d).t());
        if (z.p(this.f1458d).q().equals("TGAME") && i2 / 1000 > 48) {
            v0.b.a("SmartPhoneTag_MiEventController", "TGAME temp is " + i2 + " , return");
            return false;
        }
        if (z.p(this.f1458d).q().equals("MGAME") && i2 / 1000 > 46) {
            v0.b.a("SmartPhoneTag_MiEventController", "MGAME temp is " + i2 + " , return");
            return false;
        }
        for (int i3 = 0; i3 < this.f1460f.length; i3++) {
            try {
                String strG = com.xiaomi.joyose.utils.h.g(this.f1458d, this.f1455a.Z3()[i3]);
                if (strG == null || strG.equals("")) {
                    strG = "0";
                }
                if (Integer.parseInt(strG) != this.f1460f[i3]) {
                    return true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                v0.b.c("SmartPhoneTag_MiEventController", "SCALING_MAX_CHANGED Exception");
            }
        }
        return false;
    }

    public void d() {
        if (this.f1455a.j1() == null || this.f1455a.j1().equals("")) {
            k(MiSight.constructEvent(902052001, "cloudVersion", 1));
        }
    }

    public void f(Context context) {
        if (v.a() == 1) {
            v0.b.a("SmartPhoneTag_MiEventController", " is MTK plantform ");
            return;
        }
        if (!this.f1455a.y4() || this.f1457c) {
            v0.b.a("SmartPhoneTag_MiEventController", "misight is closed, return");
            return;
        }
        if (b()) {
            return;
        }
        String strH = com.xiaomi.joyose.utils.h.h(context);
        int[] iArrZ3 = this.f1455a.Z3();
        int length = iArrZ3.length;
        String[] strArr = new String[length];
        try {
            if (strH.equals("1")) {
                for (int i2 = 0; i2 < length; i2++) {
                    String strI = com.xiaomi.joyose.utils.h.i(iArrZ3[i2]);
                    strArr[i2] = strI;
                    if (!e(strI)) {
                        v0.b.a("SmartPhoneTag_MiEventController", "targetload error cpu : " + iArrZ3[i2] + " ,info : " + strArr[i2]);
                        k(MiSight.constructEvent(902051134, "packageName", p0.f.e(context).f(), "boosterPolicy", this.f1456b.b("/sys/module/migt/parameters/boost_policy"), "perfMode", z.p(context).q(), "virtualSensorTemp", this.f1456b.t(), "targetLoadBoost", strH, "targetLoadValue", strArr[i2], "cloudVersion", this.f1455a.j1()));
                        return;
                    }
                }
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiEventController", "Error 902051134 " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public void i(float f2) {
        try {
            Context context = this.f1458d;
            k(MiSight.constructEvent(902053011, "packageName", p0.f.e(this.f1458d).f(), "boosterPolicy", this.f1456b.b("/sys/module/migt/parameters/boost_policy"), "perfMode", z.p(this.f1458d).q(), "virtualSensorTemp", this.f1456b.t(), "errorPower", Float.valueOf(f2), "glkMax", this.f1456b.b("/sys/module/migt/parameters/glk_maxfreq"), "glkMin", this.f1456b.b("/sys/module/migt/parameters/glk_minfreq"), "curScalingMin", this.f1456b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_min_freq").toString(), "curScalingMax", this.f1456b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_max_freq").toString(), "displayRefreshRate", Float.valueOf(this.f1456b.m(this.f1458d)), "targetFps", Integer.valueOf(com.xiaomi.joyose.utils.q.b(context, p0.f.e(context).f())), "currentCPUFreq", this.f1456b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_cur_freq").toString(), "governorInfo", this.f1456b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_governor").toString(), "cloudVersion", this.f1455a.j1()));
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiEventController", "isBatteryError error " + e2.getMessage());
        }
    }

    public void j(int i2, int i3) {
        try {
            k(MiSight.constructEvent(902052010, "packageName", p0.f.e(this.f1458d).f(), "boosterPolicy", this.f1456b.b("/sys/module/migt/parameters/boost_policy"), "virtualSensorTemp", this.f1456b.t(), "perfMode", z.p(this.f1458d).q(), "governorInfo", this.f1456b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_governor").toString(), "dfNum", String.valueOf(i2), "currentFPS", Integer.valueOf(i3), "cloudVersion", this.f1455a.j1()));
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiEventController", "isDynamicFPSError error " + e2.getMessage());
        }
    }
}
