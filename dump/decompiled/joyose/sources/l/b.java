package l;

import com.xiaomi.joyose.enhance.f;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f3261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f3262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f3264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f3265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f3266l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f3267m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3268n;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3273e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f3274f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f3275g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f3276h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f3277i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f3278j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f3279k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f3280l;

        public a m(int i2) {
            this.f3270b = i2;
            return this;
        }

        public a n(int i2) {
            this.f3271c = i2;
            return this;
        }

        public a o(int i2) {
            this.f3272d = i2;
            return this;
        }

        public a p(int i2) {
            this.f3273e = i2;
            return this;
        }

        public b q() {
            return new b(this);
        }

        public a r(String str) {
            this.f3279k = str;
            return this;
        }

        public a s(float f2) {
            this.f3277i = f2;
            return this;
        }

        public a t(float f2) {
            this.f3276h = f2;
            return this;
        }

        public a u(String str) {
            this.f3269a = str;
            return this;
        }

        public a v(String str) {
            this.f3278j = str;
            return this;
        }

        public a w(float f2) {
            this.f3275g = f2;
            return this;
        }

        public a x(float f2) {
            this.f3274f = f2;
            return this;
        }

        public a y(String str) {
            this.f3280l = str;
            return this;
        }
    }

    private b(a aVar) {
        this.f3255a = aVar.f3269a;
        this.f3256b = aVar.f3270b;
        this.f3257c = aVar.f3271c;
        this.f3258d = aVar.f3272d;
        this.f3259e = aVar.f3273e;
        this.f3260f = aVar.f3274f;
        this.f3261g = aVar.f3275g;
        this.f3262h = aVar.f3276h;
        this.f3263i = aVar.f3277i;
        this.f3265k = aVar.f3279k;
        this.f3266l = aVar.f3280l;
        this.f3264j = aVar.f3278j;
    }

    public int a() {
        return this.f3256b;
    }

    public int b() {
        return this.f3257c;
    }

    public String c() {
        return this.f3265k;
    }

    public float d() {
        return this.f3263i;
    }

    public float e() {
        return this.f3262h;
    }

    public String f() {
        return this.f3255a;
    }

    public String g() {
        return this.f3264j;
    }

    public int h() {
        return this.f3268n;
    }

    public f i() {
        return this.f3267m;
    }

    public float j() {
        return this.f3261g;
    }

    public float k() {
        return this.f3260f;
    }

    public String l() {
        return this.f3266l;
    }

    public int m() {
        return this.f3258d;
    }

    public int n() {
        return this.f3259e;
    }

    public void o(int i2) {
        this.f3268n = i2;
    }

    public void p(f fVar) {
        this.f3267m = fVar;
    }

    public String toString() {
        return "FrcGameBean{packageName='" + this.f3255a + "', FHDDynamicFps=" + this.f3256b + ", FHDTargetFps=" + this.f3257c + ", WQHDDynamicFps=" + this.f3258d + ", WQHDTargetFps=" + this.f3259e + ", tgameThreshold=" + this.f3260f + ", tgameRecoveryThreshold=" + this.f3261g + ", mgameThreshold=" + this.f3262h + ", mgameRecoveryThreshold=" + this.f3263i + ", scaleSize='" + this.f3264j + "', interpolatedFactor='" + this.f3265k + "', upscaleRatio='" + this.f3266l + "', mStrategy=" + this.f3267m + ", mStatus=" + this.f3268n + '}';
    }
}
