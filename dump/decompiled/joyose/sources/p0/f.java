package p0;

import android.content.Context;
import c0.b0;
import com.miui.misight.mievent.MiSight;
import com.xiaomi.joyose.utils.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static f f3612m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k0.c f3613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f3614b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f3617e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f3620h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f3615c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f3616d = {24, 30, 45, 60, 90, 120};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3618f = -1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3619g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<Integer, Integer> f3621i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3622j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f3623k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f3624l = null;

    private f(Context context) throws Throwable {
        this.f3617e = context;
        g();
    }

    private boolean a(int i2) {
        String strH = com.xiaomi.joyose.utils.x.h(this.f3617e, "TARGET_FPS_" + this.f3620h, "7");
        if (!strH.equals("7")) {
            return Math.abs(Integer.parseInt(strH) - i2) > 1;
        }
        for (int i3 : this.f3616d) {
            if (Math.abs(i3 - i2) > 1) {
                return true;
            }
        }
        return false;
    }

    private void b() throws Throwable {
        this.f3623k = new int[this.f3614b.Z3().length];
        this.f3624l = new int[this.f3614b.Z3().length];
        for (int i2 = 0; i2 < this.f3614b.Z3().length; i2++) {
            try {
                List<String> listE = com.xiaomi.joyose.utils.h.e(this.f3617e, this.f3614b.Z3()[i2]);
                this.f3623k[i2] = Integer.parseInt(listE.get(listE.size() - 1));
            } catch (NumberFormatException unused) {
                this.f3623k[i2] = 0;
                v0.b.d("SmartPhoneTag_MiEventController", " number format error");
                return;
            }
        }
    }

    private int[] c(Context context) {
        int length = this.f3614b.Z3().length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            try {
                iArr[i2] = Integer.parseInt(com.xiaomi.joyose.utils.h.f(context, this.f3614b.Z3()[i2]));
            } catch (NumberFormatException e2) {
                iArr[i2] = 0;
                e2.printStackTrace();
                v0.b.c("SmartPhoneTag_MiEventController", " number format error" + e2);
            }
        }
        return iArr;
    }

    private int d() {
        try {
            String[] strArrSplit = com.xiaomi.joyose.utils.j.h("data/system/mcd/df").split(" ");
            if (strArrSplit == null || strArrSplit.length != 2) {
                return 0;
            }
            return (int) Float.parseFloat(strArrSplit[1]);
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiEventController", "getDFNum Exception, " + e2.getMessage());
            return 0;
        }
    }

    public static f e(Context context) {
        if (f3612m == null) {
            f3612m = new f(context);
        }
        return f3612m;
    }

    private void g() throws Throwable {
        this.f3613a = k0.c.n(this.f3617e);
        this.f3614b = b0.r2(this.f3617e);
        b();
    }

    private int i(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            this.f3621i.put(Integer.valueOf(iIntValue), Integer.valueOf(this.f3621i.getOrDefault(Integer.valueOf(iIntValue), 0).intValue() + 1));
        }
        int i2 = -1;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, Integer> entry : this.f3621i.entrySet()) {
            int iIntValue2 = entry.getValue().intValue();
            if (iIntValue2 > i2) {
                arrayList.clear();
                arrayList.add(entry.getKey());
                i2 = iIntValue2;
            } else if (iIntValue2 == i2) {
                arrayList.add(entry.getKey());
            }
        }
        if (i2 < 7) {
            return 0;
        }
        return ((Integer) arrayList.get(0)).intValue();
    }

    private void k() {
        if (com.xiaomi.joyose.smartop.gamebooster.control.o.g(this.f3617e).b()) {
            v0.b.c("SmartPhoneTag_MiEventController", "cpu online error , return");
            return;
        }
        int i2 = (int) (((this.f3618f * 10.0f) + 5.0f) / 10.0f);
        int[] iArrC = c(this.f3617e);
        for (int i3 = 0; i3 < iArrC.length; i3++) {
            int length = iArrC.length;
            int[] iArr = this.f3623k;
            if (length != iArr.length) {
                return;
            }
            if (iArrC[i3] == iArr[i3]) {
                v0.b.d("SmartPhoneTag_MiEventController", "CurFreqArr==maxFreqArr I IS " + i3 + " maxFreq is " + this.f3623k[i3] + " curFreq is " + iArrC[i3]);
                int[] iArr2 = this.f3624l;
                iArr2[i3] = iArr2[i3] + 1;
            }
        }
        if (this.f3619g >= 12) {
            for (int i4 : this.f3624l) {
                if (i4 > 9) {
                    com.xiaomi.joyose.smartop.gamebooster.control.o.k(MiSight.constructEvent(902053002, "packageName", this.f3620h, "targetFPS", Integer.valueOf(com.xiaomi.joyose.utils.i.d(this.f3617e)), "realTargetFPS", Integer.valueOf(d()), "currentFPS", Integer.valueOf(i2), "boosterPolicy", this.f3613a.b("/sys/module/migt/parameters/boost_policy"), "governorInfo", this.f3613a.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_governor").toString(), "currentGPUFreq", this.f3613a.k(), "perfMode", z.p(this.f3617e).q(), "virtualSensorTemp", this.f3613a.t(), "currentCPUFreq", this.f3613a.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_cur_freq").toString(), "glkMax", this.f3613a.b("/sys/module/migt/parameters/glk_maxfreq"), "scaling_min_freq", this.f3613a.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_min_freq").toString(), "displayRefreshRate", Float.valueOf(this.f3613a.m(this.f3617e))));
                    this.f3619g = 0;
                    Arrays.fill(this.f3624l, 0);
                    return;
                }
            }
            Arrays.fill(this.f3624l, 0);
            this.f3619g = 0;
        }
        this.f3619g++;
        if (this.f3615c.size() < 12) {
            this.f3615c.add(Integer.valueOf(i2));
            return;
        }
        int i5 = i(this.f3615c);
        if (i5 == 0) {
            this.f3615c.clear();
            return;
        }
        int iD = d();
        if (Math.abs(iD - i5) > 1) {
            if (i5 > iD && iD != 0) {
                com.xiaomi.joyose.smartop.gamebooster.control.o.g(this.f3617e).j(iD, i5);
                this.f3615c.clear();
                this.f3621i.clear();
                return;
            } else if (Math.abs(com.xiaomi.joyose.utils.i.d(this.f3617e) - i5) > 1 && a(i5)) {
                this.f3622j = true;
            }
        }
        if (this.f3622j) {
            com.xiaomi.joyose.smartop.gamebooster.control.o.k(MiSight.constructEvent(902052011, "PackageName", this.f3620h, "dynamicFps", Integer.valueOf(i5), "targetFPS", Integer.valueOf(com.xiaomi.joyose.utils.q.b(this.f3617e, this.f3620h)), "realTargetFPS", Integer.valueOf(d()), "currentFPS", Integer.valueOf(i2), "boosterPolicy", this.f3613a.b("/sys/module/migt/parameters/boost_policy"), "governorInfo", this.f3613a.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_governor").toString(), "currentGPUFreq", this.f3613a.k(), "perfMode", z.p(this.f3617e).q(), "virtualSensorTemp", this.f3613a.t(), "currentCPUFreq", this.f3613a.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_cur_freq").toString(), "glkMax", this.f3613a.b("/sys/module/migt/parameters/glk_maxfreq"), "scalingMinFreq", this.f3613a.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_min_freq").toString(), "displayRefreshRate", Float.valueOf(this.f3613a.m(this.f3617e))));
        }
        this.f3622j = false;
        this.f3615c.clear();
        this.f3621i.clear();
    }

    public String f() {
        return this.f3620h;
    }

    public void h(float f2) {
        if (!this.f3614b.y4()) {
            v0.b.d("SmartPhoneTag_MiEventController", "MiSight is closed , return ");
        } else {
            this.f3618f = f2;
            k();
        }
    }

    public void j(String str) {
        this.f3620h = str;
    }
}
