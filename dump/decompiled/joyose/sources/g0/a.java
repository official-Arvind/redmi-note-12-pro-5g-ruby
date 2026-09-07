package g0;

import com.xiaomi.joyose.smartop.gamebooster.control.i;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f2965h = "SmartPhoneTag_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2972g;

    public a(String str) {
        this.f2966a = -2;
        this.f2967b = -2;
        this.f2968c = -2;
        this.f2969d = -2;
        this.f2970e = -2;
        this.f2971f = -2;
        this.f2972g = -2;
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length != 7) {
            v0.b.c(f2965h, "fstb cmd format error!");
            return;
        }
        this.f2966a = Integer.parseInt(strArrSplit[0]);
        this.f2967b = Integer.parseInt(strArrSplit[1]);
        this.f2968c = Integer.parseInt(strArrSplit[2]);
        this.f2969d = Integer.parseInt(strArrSplit[3]);
        this.f2970e = Integer.parseInt(strArrSplit[4]);
        this.f2971f = Integer.parseInt(strArrSplit[5]);
        this.f2972g = Integer.parseInt(strArrSplit[6]);
    }

    public boolean a(i iVar) {
        if (iVar == null) {
            return this.f2966a == -1 && this.f2967b == -1 && this.f2968c == -1 && this.f2969d == -1 && this.f2970e == -1 && this.f2971f == -1 && this.f2972g == -1;
        }
        return (this.f2966a == iVar.O() || this.f2966a == -1) && (this.f2967b == iVar.G() || this.f2967b == -1) && ((this.f2968c == iVar.L() || this.f2968c == -1) && ((this.f2969d == iVar.I() || this.f2969d == -1) && ((this.f2970e == iVar.J() || this.f2970e == -1) && ((this.f2971f == iVar.H() || this.f2971f == -1) && (this.f2972g == iVar.m() || this.f2972g == -1)))));
    }

    public String toString() {
        return "FstbCondition{mTargetFps='" + this.f2966a + "', mPictureQuality='" + this.f2967b + "', mSpecialEffects='" + this.f2968c + "', mResolution='" + this.f2969d + "', mRoleStroke='" + this.f2970e + "', mPictureStyle='" + this.f2971f + "', mAntiAliasing='" + this.f2972g + "'}";
    }
}
