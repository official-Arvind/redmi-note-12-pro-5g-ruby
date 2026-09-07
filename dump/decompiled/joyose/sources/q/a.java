package q;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static a f3866j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f3867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f3868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f3869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f3870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f3871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f3872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f3873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean[] f3874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3875i;

    private a(float[] fArr, int[] iArr, String[] strArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5) {
        if (strArr == null) {
            return;
        }
        this.f3867a = fArr;
        this.f3868b = iArr;
        this.f3869c = strArr;
        this.f3870d = fArr2;
        this.f3871e = fArr3;
        this.f3872f = fArr4;
        this.f3873g = fArr5;
        this.f3874h = new boolean[strArr.length];
    }

    public static a a(String str) {
        String[] strArr;
        String[] strArrSplit = str.split("&");
        int length = strArrSplit.length;
        int[] iArr = new int[length];
        float[] fArr = new float[length];
        float[] fArr2 = new float[length];
        float[] fArr3 = new float[length];
        float[] fArr4 = new float[length];
        float[] fArr5 = new float[length];
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].split("#");
            if (strArrSplit2.length != 7) {
                strArr = null;
                return new a(fArr, iArr, strArr, fArr2, fArr3, fArr4, fArr5);
            }
            fArr[i2] = Float.parseFloat(strArrSplit2[0]);
            iArr[i2] = Integer.parseInt(strArrSplit2[1]);
            strArr2[i2] = i.c(strArrSplit2[2]);
            fArr2[i2] = Float.parseFloat(strArrSplit2[3]);
            fArr3[i2] = Float.parseFloat(strArrSplit2[4]);
            fArr4[i2] = Float.parseFloat(strArrSplit2[5]);
            fArr5[i2] = Float.parseFloat(strArrSplit2[6]);
        }
        strArr = strArr2;
        return new a(fArr, iArr, strArr, fArr2, fArr3, fArr4, fArr5);
    }

    public static a b(String str) {
        String[] strArr;
        String[] strArrSplit = str.split("&");
        int length = strArrSplit.length;
        int[] iArr = new int[length];
        float[] fArr = new float[length];
        float[] fArr2 = new float[length];
        float[] fArr3 = new float[length];
        float[] fArr4 = new float[length];
        float[] fArr5 = new float[length];
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].split("#");
            if (strArrSplit2.length != 7) {
                strArr = null;
                return new a(fArr, iArr, strArr, fArr2, fArr3, fArr4, fArr5);
            }
            fArr[i2] = Float.parseFloat(strArrSplit2[0]);
            iArr[i2] = Integer.parseInt(strArrSplit2[1]);
            strArr2[i2] = strArrSplit2[2];
            fArr2[i2] = Float.parseFloat(strArrSplit2[3]);
            fArr3[i2] = Float.parseFloat(strArrSplit2[4]);
            fArr4[i2] = Float.parseFloat(strArrSplit2[5]);
            fArr5[i2] = Float.parseFloat(strArrSplit2[6]);
        }
        strArr = strArr2;
        return new a(fArr, iArr, strArr, fArr2, fArr3, fArr4, fArr5);
    }

    public static a c() {
        if (f3866j == null) {
            synchronized (a.class) {
                if (f3866j == null) {
                    f3866j = new a();
                }
            }
        }
        return f3866j;
    }

    public int d() {
        return this.f3875i;
    }

    public int e() {
        int i2;
        float[] fArr;
        String[] strArr = this.f3869c;
        if (strArr == null || (i2 = this.f3875i) < 0 || i2 >= strArr.length || (fArr = this.f3867a) == null) {
            return -1;
        }
        return ((int) Math.ceil(fArr[i2])) - 1;
    }

    public boolean[] f() {
        return this.f3874h;
    }

    public float[] g() {
        return this.f3873g;
    }

    public float[] h() {
        return this.f3872f;
    }

    public String i() {
        int i2;
        String[] strArr = this.f3869c;
        return (strArr == null || (i2 = this.f3875i) < 0 || i2 >= strArr.length) ? "" : strArr[i2];
    }

    public float j() {
        int i2;
        float[] fArr;
        String[] strArr = this.f3869c;
        if (strArr == null || (i2 = this.f3875i) < 0 || i2 >= strArr.length || (fArr = this.f3867a) == null) {
            return -1.0f;
        }
        return fArr[i2];
    }

    public int k() {
        String[] strArr = this.f3869c;
        if (strArr == null) {
            return 0;
        }
        return strArr.length;
    }

    public int l() {
        int i2;
        int[] iArr;
        String[] strArr = this.f3869c;
        if (strArr == null || (i2 = this.f3875i) < 0 || i2 >= strArr.length || (iArr = this.f3868b) == null) {
            return -1;
        }
        return iArr[i2];
    }

    public float[] m() {
        return this.f3871e;
    }

    public float[] n() {
        return this.f3870d;
    }

    public void o(int i2) {
        this.f3875i = i2;
    }

    public String toString() {
        return "GameConfig{dynamicFps=" + Arrays.toString(this.f3867a) + ", targetFps=" + Arrays.toString(this.f3868b) + ", params=" + Arrays.toString(this.f3869c) + ", tgameThresholds=" + Arrays.toString(this.f3870d) + ", tgameRecoveryThresholds=" + Arrays.toString(this.f3871e) + ", mgameThresholds=" + Arrays.toString(this.f3872f) + ", mgameRecoveryThresholds=" + Arrays.toString(this.f3873g) + ", isHighTemp=" + Arrays.toString(this.f3874h) + ", mCurIndex=" + this.f3875i + '}';
    }

    private a() {
    }
}
