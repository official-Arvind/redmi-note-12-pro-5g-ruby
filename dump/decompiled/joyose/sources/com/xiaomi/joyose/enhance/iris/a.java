package com.xiaomi.joyose.enhance.iris;

import com.xiaomi.joyose.enhance.f;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f1068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f1069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f1070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f1071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f1072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f1073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int[] f1074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int[] f1075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int[] f1076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private f f1077o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1079q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1080r;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1078p = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1081s = 1;

    /* JADX INFO: renamed from: com.xiaomi.joyose.enhance.iris.a$a, reason: collision with other inner class name */
    public static final class C0011a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1083b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1084c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1085d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1086e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f1087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f1088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f1089h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f1090i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int[] f1091j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int[] f1092k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f1093l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int[] f1094m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int[] f1095n;

        public C0011a A(int i2) {
            this.f1086e = i2;
            return this;
        }

        public C0011a B(float f2) {
            this.f1088g = f2;
            return this;
        }

        public C0011a C(float f2) {
            this.f1087f = f2;
            return this;
        }

        public a o() {
            if (this.f1094m.length > 1 && !IrisEnhanceContext.f1053m.contains(this.f1082a)) {
                IrisEnhanceContext.f1053m.add(this.f1082a);
            }
            return new a(this);
        }

        public C0011a p(int i2) {
            this.f1083b = i2;
            return this;
        }

        public C0011a q(int i2) {
            this.f1084c = i2;
            return this;
        }

        public C0011a r(int[] iArr) {
            this.f1094m = iArr;
            return this;
        }

        public C0011a s(String str) {
            this.f1082a = str;
            return this;
        }

        public C0011a t(int[] iArr) {
            this.f1092k = iArr;
            return this;
        }

        public C0011a u(int[] iArr) {
            this.f1093l = iArr;
            return this;
        }

        public C0011a v(float f2) {
            this.f1090i = f2;
            return this;
        }

        public C0011a w(float f2) {
            this.f1089h = f2;
            return this;
        }

        public C0011a x(int[] iArr) {
            this.f1091j = iArr;
            return this;
        }

        public C0011a y(int[] iArr) {
            this.f1095n = iArr;
            return this;
        }

        public C0011a z(int i2) {
            this.f1085d = i2;
            return this;
        }
    }

    public a(C0011a c0011a) {
        this.f1079q = false;
        this.f1080r = false;
        this.f1063a = c0011a.f1082a;
        this.f1064b = c0011a.f1083b;
        this.f1065c = c0011a.f1084c;
        this.f1066d = c0011a.f1085d;
        this.f1067e = c0011a.f1086e;
        this.f1072j = c0011a.f1091j;
        this.f1073k = c0011a.f1092k;
        this.f1074l = c0011a.f1093l;
        this.f1075m = c0011a.f1094m;
        this.f1076n = c0011a.f1095n;
        this.f1068f = c0011a.f1087f;
        this.f1069g = c0011a.f1088g;
        this.f1070h = c0011a.f1089h;
        this.f1071i = c0011a.f1090i;
        if (c0011a.f1093l.length > 1) {
            this.f1079q = true;
        }
        if (c0011a.f1091j.length > 1) {
            this.f1080r = true;
        }
    }

    public int a() {
        return this.f1064b;
    }

    public int b() {
        return this.f1065c;
    }

    public f c() {
        return this.f1077o;
    }

    public String d() {
        return this.f1063a;
    }

    public float e() {
        return this.f1071i;
    }

    public float f() {
        return this.f1070h;
    }

    public boolean g() {
        return this.f1078p;
    }

    public int[] h() {
        return this.f1072j;
    }

    public int[] i() {
        return this.f1076n;
    }

    public int j() {
        return this.f1066d;
    }

    public int k() {
        return this.f1067e;
    }

    public float l() {
        return this.f1069g;
    }

    public float m() {
        return this.f1068f;
    }

    public int[] n() {
        return this.f1075m;
    }

    public int[] o() {
        return this.f1073k;
    }

    public int[] p() {
        return this.f1074l;
    }

    public boolean q() {
        return this.f1079q;
    }

    public boolean r() {
        return this.f1080r;
    }

    public void s(f fVar) {
        this.f1077o = fVar;
    }

    public void t(int i2) {
        this.f1081s = i2;
    }

    public String toString() {
        return "IrisServiceBean{gamePackage='" + this.f1063a + "', dynamicFps=" + this.f1064b + ", dynamicFpsWhenSR=" + this.f1065c + ", targetFps=" + this.f1066d + ", targetFpsWhenSR=" + this.f1067e + ", tgameThreshold=" + this.f1068f + ", tgameRecoveryThreshold=" + this.f1069g + ", mgameThreshold=" + this.f1070h + ", mgameRecoveryThreshold=" + this.f1071i + ", sdr2hdrParams=" + Arrays.toString(this.f1072j) + ", iMVParams=" + Arrays.toString(this.f1073k) + ", iMVWithSRParams=" + Arrays.toString(this.f1074l) + ", eMVParams=" + Arrays.toString(this.f1075m) + ", superResolutionParams=" + Arrays.toString(this.f1076n) + ", enhanceStrategy=" + this.f1077o + ", pictureEnhancementStatus=" + this.f1078p + ", isFrameInsertWithSuperResolution=" + this.f1079q + ", isNeedSDR2HDR=" + this.f1080r + ", frameInsertingOrSuperResolution=" + this.f1081s + '}';
    }

    public void u(boolean z2) {
        this.f1078p = z2;
    }
}
