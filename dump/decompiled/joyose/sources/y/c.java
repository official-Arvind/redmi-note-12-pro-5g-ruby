package y;

import miui.process.ForegroundInfo;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ForegroundInfo f4266a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4267b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4268c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4269d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4270e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4271f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4272g = false;

    private void g() {
        this.f4272g = this.f4271f;
        this.f4271f = false;
        this.f4267b = -1;
        this.f4268c = -1;
        this.f4269d = -1;
        this.f4270e = -1L;
    }

    public int a() {
        return this.f4269d;
    }

    public long b() {
        if (this.f4270e < 0) {
            return -1L;
        }
        return (System.currentTimeMillis() - this.f4270e) / 1000;
    }

    public String c() {
        ForegroundInfo foregroundInfo = this.f4266a;
        return foregroundInfo == null ? "" : foregroundInfo.mForegroundPackageName;
    }

    public int d() {
        return this.f4267b;
    }

    public int e() {
        return this.f4268c;
    }

    public boolean f() {
        ForegroundInfo foregroundInfo = this.f4266a;
        if (foregroundInfo == null || foregroundInfo.mForegroundPackageName == null) {
            return false;
        }
        v0.b.d("CurrentGameInfo", "isGaming, mSceneId = " + this.f4267b);
        if (this.f4272g && this.f4267b == -1) {
            return true;
        }
        String str = this.f4266a.mForegroundPackageName;
        str.hashCode();
        switch (str) {
            case "com.miHoYo.ys.bilibili":
            case "com.miHoYo.hkrpg":
            case "com.miHoYo.ys.mi":
            case "com.miHoYo.Yuanshen":
            case "com.miHoYo.GenshinImpact":
                if (this.f4270e >= 0) {
                    return System.currentTimeMillis() - this.f4270e >= 600000;
                }
                v0.b.c("CurrentGameInfo", "error foreground timestamp");
                return false;
            case "com.tencent.tmgp.sgame":
                return b.f4263c.contains(Integer.valueOf(this.f4267b));
            case "com.tencent.lolm":
                return b.f4264d.contains(Integer.valueOf(this.f4267b));
            case "com.tencent.tmgp.pubgmhd":
                return b.f4265e.contains(Integer.valueOf(this.f4267b));
            default:
                return false;
        }
    }

    public void h(int i2) {
        this.f4269d = i2;
    }

    public void i(ForegroundInfo foregroundInfo) {
        if (foregroundInfo == null) {
            g();
        }
        this.f4266a = foregroundInfo;
    }

    public void j(long j2) {
        this.f4270e = j2;
    }

    public void k(boolean z2) {
        this.f4271f = z2;
    }

    public void l(int i2, int i3) {
        ForegroundInfo foregroundInfo = this.f4266a;
        if (foregroundInfo == null || i2 != foregroundInfo.mForegroundUid) {
            v0.b.h("CurrentGameInfo", "background game update sceneid, ignore");
        } else {
            this.f4267b = i3;
        }
    }

    public void m(int i2, int i3) {
        ForegroundInfo foregroundInfo = this.f4266a;
        if (foregroundInfo == null || i2 != foregroundInfo.mForegroundUid) {
            v0.b.h("CurrentGameInfo", "background game update targetFps, ignore");
        } else {
            this.f4268c = i3;
        }
    }

    public String toString() {
        return "gameName: " + this.f4266a.mForegroundPackageName + ", sceneId: " + this.f4267b + ", tgpaTargetFps: " + this.f4268c + ", calculatedTargetFps: " + this.f4269d + ", duration: " + (System.currentTimeMillis() - this.f4270e) + "ms";
    }
}
