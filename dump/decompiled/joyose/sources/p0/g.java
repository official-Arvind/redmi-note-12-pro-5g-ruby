package p0;

import android.content.Context;
import android.os.BatteryManager;
import c0.b0;
import com.xiaomi.joyose.utils.z;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static g B;
    private static Boolean C = Boolean.FALSE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f3625a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f3627c;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f3649y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c0.f f3626b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f3628d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f3629e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f3630f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String[] f3631g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f3632h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String[] f3633i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String[] f3634j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String[] f3635k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String[] f3636l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String[][] f3637m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String[] f3638n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f3639o = {0, 4, 7};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3640p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3641q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3642r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3643s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f3644t = -1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3645u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f3646v = -1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f3647w = -1.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f3648x = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Queue<Integer> f3650z = new ArrayDeque(5);
    private int A = 0;

    private g(Context context) {
        this.f3627c = context;
        i();
    }

    private int a() {
        float f2 = this.f3644t;
        if (f2 >= 0.0f && f2 > 120.0f) {
            this.f3644t = 120.0f;
            f2 = 120.0f;
        }
        float f3 = this.f3646v;
        int i2 = (f2 < f3 || f2 > this.f3647w) ? -1 : 0;
        if (f2 < f3) {
            i2 = 1;
        }
        if (f2 > this.f3647w) {
            i2 = 2;
        }
        v0.b.a("SmartPhoneTag_GameDCSMonitor", "curFps: " + f2 + " curFpsLocateInThesh: " + i2 + " mFpsThreshMin: " + this.f3646v + " maxFpsThesh: " + this.f3647w);
        return i2;
    }

    private int b() {
        String[][] strArr = this.f3637m;
        if (strArr == null || strArr.length == 0 || (strArr.length == 1 && strArr[0].length == 0)) {
            v0.b.a("SmartPhoneTag_GameDCSMonitor", "boost level arr is null,just return 0");
            return 0;
        }
        float f2 = this.f3644t;
        int i2 = Integer.parseInt(strArr[strArr.length - 1][1]);
        if (f2 >= 0.0f && f2 > 120.0f) {
            this.f3644t = 120.0f;
            f2 = 120.0f;
        }
        if (f2 <= Float.parseFloat(this.f3637m[0][0])) {
            int i3 = 1;
            while (true) {
                String[][] strArr2 = this.f3637m;
                if (i3 >= strArr2.length) {
                    break;
                }
                int i4 = i3 + 1;
                if (i4 < strArr2.length && f2 > Float.parseFloat(strArr2[i4][0]) && Float.parseFloat(this.f3637m[i3][0]) > f2) {
                    i2 = Integer.parseInt(this.f3637m[i3][1]);
                }
                i3 = i4;
            }
        } else {
            i2 = Integer.parseInt(this.f3637m[0][1]);
        }
        v0.b.d("SmartPhoneTag_GameDCSMonitor", "curFps: " + f2 + " boost level is : " + i2);
        return i2;
    }

    private boolean c(String[] strArr) {
        if (y.b.f4261a.contains(this.f3648x)) {
            boolean zContains = Arrays.asList(strArr).contains(Integer.toString(com.xiaomi.joyose.smartop.gamebooster.scenerecognize.a.b()));
            v0.b.a("SmartPhoneTag_GameDCSMonitor", "isYuanshen: " + zContains + " mBossRecognizer.getCurrentYSSceneId(): " + com.xiaomi.joyose.smartop.gamebooster.scenerecognize.a.b());
            return zContains;
        }
        int iD = com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3627c).s().d();
        boolean zContains2 = Arrays.asList(strArr).contains(Integer.toString(iD));
        v0.b.a("SmartPhoneTag_GameDCSMonitor", "isTgpa: " + zContains2 + " sceneIdTgpa: " + iD);
        return zContains2;
    }

    private int d() {
        return ((BatteryManager) this.f3627c.getSystemService("batterymanager")).getIntProperty(4);
    }

    private int e(String str, int i2) {
        String[] strArrSplit = str.split(",");
        if (strArrSplit == null) {
            return -1;
        }
        try {
            if (strArrSplit.length == 3) {
                return Integer.valueOf(strArrSplit[i2].trim()).intValue();
            }
            return -1;
        } catch (NumberFormatException e2) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", "getCpuFreqMaxRange Exception, " + e2.getMessage());
            return -1;
        }
    }

    private int[] f(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        int[] iArr = new int[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            iArr[i2] = Integer.valueOf(strArrSplit[i2]).intValue();
        }
        return iArr;
    }

    public static g h(Context context) {
        if (B == null) {
            B = new g(context);
        }
        return B;
    }

    private void i() {
        this.f3626b = new c0.f(this.f3627c);
        b0 b0VarR2 = b0.r2(this.f3627c);
        this.f3625a = b0VarR2;
        if (Arrays.equals(this.f3639o, b0VarR2.Z3())) {
            l();
        } else {
            C = Boolean.TRUE;
            m();
        }
    }

    private boolean j() {
        String str;
        String[] strArrSplit;
        TreeMap<Integer, String> treeMapD1 = z.p(this.f3627c).q().equals("TGAME") ? this.f3625a.D1(this.f3648x) : this.f3625a.C1(this.f3648x);
        if (treeMapD1 != null && !treeMapD1.isEmpty()) {
            int iD = d();
            try {
                for (Integer num : treeMapD1.keySet()) {
                    TreeMap treeMap = new TreeMap();
                    if (com.xiaomi.joyose.utils.q.b(this.f3627c, this.f3648x) == num.intValue() && (str = treeMapD1.get(num)) != null && (strArrSplit = str.split(",")) != null) {
                        int i2 = -1;
                        for (String str2 : strArrSplit) {
                            String[] strArrSplit2 = str2.split(":");
                            if (strArrSplit2.length == 2) {
                                treeMap.put(Integer.valueOf(strArrSplit2[0]), strArrSplit2[1]);
                                if (!strArrSplit2[1].equals("0")) {
                                    i2 = Integer.parseInt(strArrSplit2[1]);
                                }
                                if (i2 != -1 && strArrSplit2[1].equals("0")) {
                                    return iD < Integer.parseInt(strArrSplit2[0]);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                v0.b.c("SmartPhoneTag_GameDCSMonitor", "LowBattery Exception, " + e2.getMessage());
            }
        }
        return false;
    }

    private void l() {
        this.f3628d = com.xiaomi.joyose.utils.h.e(this.f3627c, 0);
        this.f3629e = com.xiaomi.joyose.utils.h.e(this.f3627c, 4);
        this.f3630f = com.xiaomi.joyose.utils.h.e(this.f3627c, 7);
    }

    private void m() {
        this.f3638n = new String[this.f3625a.Z3().length];
        for (int i2 = 0; i2 < this.f3625a.Z3().length; i2++) {
            this.f3638n[i2] = String.valueOf(com.xiaomi.joyose.utils.h.e(this.f3627c, this.f3625a.Z3()[i2]));
        }
    }

    private void n(int i2) throws Throwable {
        String[] strArrC = com.xiaomi.joyose.utils.h.c(this.f3627c);
        if (strArrC == null || strArrC.length != 3) {
            return;
        }
        String[] strArr = this.f3632h;
        if (strArr != null || strArr.length == 2) {
            this.f3640p = Integer.valueOf(strArrC[0]).intValue();
            this.f3641q = Integer.valueOf(strArrC[1]).intValue();
            this.f3642r = Integer.valueOf(strArrC[2]).intValue();
            if (i2 == 1) {
                r(e(this.f3632h[1], 0), e(this.f3632h[1], 1), e(this.f3632h[1], 2));
            } else if (i2 == 2) {
                p(e(this.f3632h[0], 0), e(this.f3632h[0], 1), e(this.f3632h[0], 2));
            }
        }
    }

    private void o(int i2) throws Throwable {
        String[] strArr;
        String[] strArrC = com.xiaomi.joyose.utils.h.c(this.f3627c);
        if (strArrC == null) {
            return;
        }
        int[] iArr = new int[strArrC.length];
        for (int i3 = 0; i3 < strArrC.length; i3++) {
            iArr[i3] = Integer.parseInt(strArrC[i3]);
        }
        if (strArrC.length != this.f3625a.Z3().length || (strArr = this.f3632h) == null || strArr.length != 3) {
            v0.b.a("SmartPhoneTag_GameDCSMonitor", " setActiondown length doesn't match return");
            return;
        }
        if (i2 > 0) {
            this.f3650z.offer(1);
            this.A++;
            String str = this.f3632h[1];
            if (com.xiaomi.joyose.utils.q.c(this.f3627c) < Float.parseFloat(this.f3636l[0])) {
                str = this.f3632h[2];
            }
            v0.b.d("SmartPhoneTag_GameDCSMonitor", " Glk MaxRange is " + str);
            int[] iArrF = f(str);
            if (iArrF == null) {
                return;
            }
            s(iArr, iArrF, i2);
            return;
        }
        if (i2 != -1) {
            this.f3650z.offer(0);
            this.A++;
            return;
        }
        if (this.A == 4) {
            Iterator<Integer> it = this.f3650z.iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                iIntValue += it.next().intValue();
            }
            if (iIntValue == -1 || iIntValue == 1) {
                v0.b.d("SmartPhoneTag_GameDCSMonitor", "IS DCS freq Error , return");
                return;
            }
        }
        this.f3650z.offer(-1);
        this.A++;
        q(iArr, this.f3632h[0].split(","));
    }

    private void p(int i2, int i3, int i4) {
        try {
            int i5 = this.f3640p;
            if (i5 > i2) {
                this.f3640p = Integer.valueOf(this.f3628d.get(this.f3628d.indexOf(Integer.toString(i5)) - 1)).intValue();
            }
            int i6 = this.f3641q;
            if (i6 > i3) {
                this.f3641q = Integer.valueOf(this.f3629e.get(this.f3629e.indexOf(Integer.toString(i6)) - 1)).intValue();
            }
            int i7 = this.f3642r;
            if (i7 > i4) {
                this.f3642r = Integer.valueOf(this.f3630f.get(this.f3630f.indexOf(Integer.toString(i7)) - 1)).intValue();
            }
        } catch (NumberFormatException e2) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", "setDCSFreqActionUp Exception, " + e2.getMessage());
        } catch (Exception e3) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", "DCS 1 : " + e3.getMessage());
            return;
        }
        z.j.h(this.f3627c).b(new String[]{"glk#MA#" + this.f3640p + "," + this.f3641q + "," + this.f3642r}, null);
        v0.b.a("SmartPhoneTag_GameDCSMonitor", "mCpu0CurFreq: " + this.f3640p + " mCpu4CurFreq " + this.f3641q + " mCpu7CurFreq " + this.f3642r);
    }

    private void q(int[] iArr, String[] strArr) {
        int length = strArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (!Arrays.asList(this.f3638n[i2].split(", ")).contains(String.valueOf(iArr[i2]))) {
                v0.b.d("SmartPhoneTag_GameDCSMonitor", "DCS down format error");
                return;
            }
            if (iArr[i2] > Integer.parseInt(strArr[i2])) {
                iArr2[i2] = Integer.parseInt((String) Arrays.asList(this.f3638n[i2].split(", ")).get(Arrays.asList(this.f3638n[i2].split(", ")).indexOf(Integer.toString(iArr[i2])) - 1));
            } else {
                iArr2[i2] = iArr[i2];
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("glk#MA#");
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (i3 >= i4) {
                sb.append(iArr2[i4]);
                String[] strArr2 = {sb.toString()};
                v0.b.d("SmartPhoneTag_GameDCSMonitor", " CPU dowm  currentGLK is " + Arrays.toString(iArr) + " cpuMinRange is " + Arrays.toString(strArr) + " final CPU set " + Arrays.toString(iArr2));
                z.j.h(this.f3627c).b(strArr2, null);
                return;
            }
            sb.append(iArr2[i3]);
            sb.append(",");
            i3++;
        }
    }

    private void r(int i2, int i3, int i4) {
        try {
            int i5 = this.f3640p;
            if (i5 < i2) {
                this.f3640p = Integer.valueOf(this.f3628d.get(this.f3628d.indexOf(Integer.toString(i5)) + 1)).intValue();
            }
            int i6 = this.f3641q;
            if (i6 < i3) {
                this.f3641q = Integer.valueOf(this.f3629e.get(this.f3629e.indexOf(Integer.toString(i6)) + 1)).intValue();
            }
            int i7 = this.f3642r;
            if (i7 < i4) {
                this.f3642r = Integer.valueOf(this.f3630f.get(this.f3630f.indexOf(Integer.toString(i7)) + 1)).intValue();
            }
        } catch (NumberFormatException e2) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", "setDCSFreqActionUp Exception, " + e2.getMessage());
        } catch (Exception e3) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", "DCS 1 : " + e3.getMessage());
            return;
        }
        z.j.h(this.f3627c).b(new String[]{"glk#MA#" + this.f3640p + "," + this.f3641q + "," + this.f3642r}, null);
        v0.b.a("SmartPhoneTag_GameDCSMonitor", "cpu0curfreq: " + this.f3640p + " cpu4curfreq " + this.f3641q + " cpu7curfreq " + this.f3642r);
    }

    private void s(int[] iArr, int[] iArr2, int i2) {
        int i3;
        if (iArr.length != iArr2.length) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", " action up length is not match,curmax is" + iArr.length + " cpuMaxRange is " + iArr2.length);
            return;
        }
        int length = iArr2.length;
        int[] iArr3 = new int[length];
        for (int i4 = 0; i4 < iArr2.length; i4++) {
            int i5 = iArr[i4];
            int i6 = iArr2[i4];
            if (i5 >= i6) {
                iArr3[i4] = i6;
            } else {
                if (!Arrays.asList(this.f3638n[i4].split(", ")).contains(String.valueOf(iArr[i4]))) {
                    v0.b.d("SmartPhoneTag_GameDCSMonitor", "DCS up format error");
                    return;
                }
                int iIndexOf = Arrays.asList(this.f3638n[i4].split(", ")).indexOf(Integer.toString(iArr[i4]));
                int i7 = i2;
                while (true) {
                    i3 = iIndexOf + i7;
                    if (i3 <= Arrays.asList(this.f3638n[i4].split(", ")).indexOf(Integer.toString(iArr2[i4]))) {
                        break;
                    } else {
                        i7--;
                    }
                }
                if (i7 > 0) {
                    iArr3[i4] = Integer.parseInt((String) Arrays.asList(this.f3638n[i4].split(", ")).get(i3));
                } else {
                    iArr3[i4] = iArr[i4];
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("glk#MA#");
        int i8 = 0;
        while (true) {
            int i9 = length - 1;
            if (i8 >= i9) {
                sb.append(iArr3[i9]);
                String string = sb.toString();
                v0.b.d("SmartPhoneTag_GameDCSMonitor", " CPU Boost level is " + i2 + " currentGLK is " + Arrays.toString(iArr) + " cpuMaxRange is " + Arrays.toString(iArr2) + " final CPU set" + Arrays.toString(iArr3));
                z.j.h(this.f3627c).b(new String[]{string}, null);
                return;
            }
            sb.append(iArr3[i8]);
            sb.append(",");
            i8++;
        }
    }

    private void u() throws Throwable {
        String[] strArr;
        int iB;
        TreeMap<String, TreeMap<String, String>> treeMapR1 = this.f3625a.r1(this.f3648x);
        if (B == null || treeMapR1 == null || treeMapR1.isEmpty()) {
            com.xiaomi.joyose.smartop.gamebooster.control.h.k(this.f3627c).q(5);
            return;
        }
        if (j()) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", "is Low battery ,just return " + d());
            return;
        }
        String[][] strArrB = this.f3626b.b(this.f3648x);
        int iB2 = com.xiaomi.joyose.utils.q.b(this.f3627c, this.f3648x);
        this.f3643s = iB2;
        if (Math.abs(iB2 - this.f3644t) > 15.0f) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", "FPS error , just return " + this.f3644t);
            return;
        }
        if (strArrB == null || strArrB.length < 4) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", " DcsCmdString is too short ");
            return;
        }
        this.f3649y = -1.0f;
        this.f3631g = strArrB[0];
        this.f3632h = strArrB[1];
        this.f3633i = strArrB[2];
        this.f3634j = strArrB[3];
        this.f3635k = strArrB[4];
        this.f3636l = strArrB[5];
        String[] strArr2 = strArrB[6];
        if (strArr2 != null) {
            this.f3637m = new String[strArr2.length][];
            for (int i2 = 0; i2 < strArr2.length; i2++) {
                this.f3637m[i2] = strArr2[i2].split("#");
            }
        }
        String[] strArr3 = this.f3631g;
        if ((strArr3 == null && this.f3637m == null) || ((strArr3 != null && strArr3.length != 2 && this.f3637m == null) || (strArr = this.f3634j) == null)) {
            v0.b.c("SmartPhoneTag_GameDCSMonitor", " DCSConfig is not match");
            return;
        }
        if (c(strArr)) {
            v0.b.d("SmartPhoneTag_GameDCSMonitor", " is disable scene");
            return;
        }
        int i3 = -5;
        try {
            if (C.booleanValue()) {
                iB = b();
            } else {
                this.f3646v = this.f3643s - Float.valueOf(this.f3631g[0]).floatValue();
                this.f3647w = this.f3643s - Float.valueOf(this.f3631g[1]).floatValue();
                iB = a();
            }
            if (iB == -5) {
                return;
            }
            try {
                String[] strArr4 = this.f3635k;
                if (strArr4 != null) {
                    this.f3649y = Float.valueOf(strArr4[0]).floatValue();
                }
                if (this.f3649y != -1.0f && com.xiaomi.joyose.utils.q.c(this.f3627c) >= this.f3649y) {
                    return;
                }
                this.f3645u = Integer.valueOf(this.f3633i[0]).intValue();
                com.xiaomi.joyose.smartop.gamebooster.control.h.k(this.f3627c).q(this.f3645u);
            } catch (NumberFormatException e2) {
                int i4 = iB;
                e = e2;
                i3 = i4;
                v0.b.c("SmartPhoneTag_GameDCSMonitor", "parseDCSCmdInfo Exception, " + e.getMessage());
                iB = i3;
            }
            if (C.booleanValue()) {
                o(iB);
            } else {
                n(iB);
            }
        } catch (NumberFormatException e3) {
            e = e3;
        }
    }

    public float g(String str) {
        if (this.f3648x.equals(str)) {
            return this.f3649y;
        }
        return -1.0f;
    }

    public void k(float f2) {
        this.f3644t = f2;
        u();
    }

    public void t(String str) {
        this.f3648x = str;
    }
}
