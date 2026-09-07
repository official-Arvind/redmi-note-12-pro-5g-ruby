package s0;

import android.content.Context;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static a f4033k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Object f4034l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f4035m = {30, 60, 90, 120, 144};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f4037b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4038c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4039d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4040e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4041f = 60;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4042g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4043h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f4044i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4045j = 0;

    /* JADX INFO: renamed from: s0.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0043a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4046a;

        static {
            int[] iArr = new int[b.values().length];
            f4046a = iArr;
            try {
                iArr[b.FastUp.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4046a[b.FastDown1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4046a[b.FastDown2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4046a[b.Stable.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4046a[b.None.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    enum b {
        None,
        FastUp,
        FastDown1,
        FastDown2,
        Stable
    }

    private a(Context context) {
        this.f4036a = context;
        f();
    }

    private void a(int i2, b bVar) {
        this.f4041f = i2;
        int i3 = C0043a.f4046a[bVar.ordinal()];
        if (i3 == 1) {
            v0.b.a("SmartGamingGameAdaptiveFpsAlgorithm", "fpsctrl: execute fast up rule: " + this.f4041f);
        } else if (i3 == 2) {
            v0.b.a("SmartGamingGameAdaptiveFpsAlgorithm", "fpsctrl: execute fast down rule1: " + this.f4041f);
        } else if (i3 == 3) {
            v0.b.a("SmartGamingGameAdaptiveFpsAlgorithm", "fpsctrl: execute fast down rule2: " + this.f4041f);
        } else {
            if (i3 != 4) {
                if (i3 != 5) {
                    v0.b.c("SmartGamingGameAdaptiveFpsAlgorithm", "unknown fps rule reached");
                    return;
                }
                int i4 = (this.f4038c + 1) % 10;
                this.f4038c = i4;
                if (i4 == 0) {
                    v0.b.a("SmartGamingGameAdaptiveFpsAlgorithm", "fpsctrl: keep target: " + this.f4041f);
                    b();
                    return;
                }
                return;
            }
            v0.b.a("SmartGamingGameAdaptiveFpsAlgorithm", "fpsctrl: execute stable rule: " + this.f4041f);
        }
        b();
        this.f4038c = (this.f4038c + 1) % 10;
    }

    private void b() {
        String str = "fpsctrl: mWindowAvgFps: ";
        for (int i2 = this.f4038c + 1; i2 <= this.f4038c + 10; i2++) {
            str = str + this.f4037b[i2 % 10] + ",";
        }
        v0.b.a("SmartGamingGameAdaptiveFpsAlgorithm", "fpsctrl: curwindow: " + this.f4038c + ", curAvg: " + this.f4037b[this.f4038c]);
        v0.b.a("SmartGamingGameAdaptiveFpsAlgorithm", str);
    }

    private int c() {
        this.f4039d = 3;
        this.f4045j -= 4;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = f4035m[i2];
            if (i3 >= this.f4045j) {
                return i3;
            }
        }
        return f4035m[4];
    }

    private int d(int i2, int i3, int i4) {
        for (int i5 = 0; i5 < 5; i5++) {
            int i6 = f4035m[i5];
            int i7 = i2 - i6;
            if ((i7 > 0 && i7 <= i4) || (i7 < 0 && i7 >= (-i3))) {
                return i6;
            }
        }
        return 0;
    }

    public static a e(Context context) {
        if (f4033k == null) {
            synchronized (f4034l) {
                if (f4033k == null) {
                    f4033k = new a(context);
                }
            }
        }
        return f4033k;
    }

    private void f() {
        Arrays.fill(this.f4037b, 0);
        this.f4041f = 60;
        this.f4038c = 0;
        this.f4039d = 0;
        this.f4040e = 0;
        this.f4042g = 0;
        this.f4043h = 0;
    }

    private boolean g() {
        int i2 = this.f4038c;
        int i3 = (i2 + 1) % 10;
        int[] iArr = new int[2];
        int i4 = 0;
        for (int i5 = ((i2 + 10) - 1) % 10; i5 != i3; i5 = (i5 + 1) % 10) {
            int i6 = this.f4037b[i5];
            if (i6 == 0 || i6 >= this.f4041f - 2) {
                return false;
            }
            iArr[i4] = d(i6, 2, 2);
            i4++;
        }
        int i7 = iArr[0];
        if (i7 <= 0 || i7 != iArr[1]) {
            return false;
        }
        this.f4045j = i7;
        return true;
    }

    private boolean h() {
        int i2 = this.f4038c;
        int i3 = (i2 + 1) % 10;
        int i4 = 0;
        for (int i5 = ((i2 + 10) - 2) % 10; i5 != i3; i5 = (i5 + 1) % 10) {
            int i6 = this.f4037b[i5];
            if (i6 == 0 || i6 >= this.f4041f - 2) {
                return false;
            }
            if (i4 == 0) {
                i4 = i6;
            } else if (i4 != i6) {
                return false;
            }
        }
        this.f4045j = i4;
        return i4 != this.f4041f;
    }

    private boolean i() {
        int i2 = this.f4038c;
        int i3 = (i2 + 1) % 10;
        int i4 = 0;
        for (int i5 = ((i2 + 10) - 1) % 10; i5 != i3; i5 = (i5 + 1) % 10) {
            int i6 = this.f4037b[i5];
            if (i6 == 0 || i6 < this.f4041f) {
                return false;
            }
            i4 += i6;
        }
        int i7 = i4 / 2;
        this.f4045j = i7;
        if (i7 >= this.f4041f + 8) {
            return true;
        }
        int i8 = 0;
        for (int i9 = ((this.f4038c + 10) - 4) % 10; i9 != i3; i9 = (i9 + 1) % 10) {
            int i10 = this.f4037b[i9];
            if (i10 == 0 || i10 < this.f4041f + 2) {
                return false;
            }
            i8 += i10;
        }
        int i11 = i8 / 5;
        this.f4045j = i11;
        return i11 >= this.f4041f + 5;
    }

    private boolean j() {
        int i2;
        HashMap map = new HashMap();
        int i3 = 150;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= 10) {
                i2 = 0;
                break;
            }
            int i6 = this.f4037b[i4];
            int i7 = this.f4041f;
            if (i6 > i7) {
                i5++;
                if (i6 < i3) {
                    i3 = i6;
                }
            } else if (i6 == i7) {
                continue;
            } else {
                map.put(Integer.valueOf(i6), Integer.valueOf(((Integer) map.getOrDefault(Integer.valueOf(this.f4037b[i4]), 0)).intValue() + 1));
                if (((Integer) map.get(Integer.valueOf(this.f4037b[i4]))).intValue() >= 8) {
                    i2 = this.f4037b[i4];
                    break;
                }
            }
            i4++;
        }
        if (i5 < 5) {
            i3 = i2;
        }
        if (i3 == 0) {
            return false;
        }
        int iD = d(i3, 1, 4);
        int i8 = this.f4041f;
        if (iD == i8) {
            return false;
        }
        this.f4045j = i3;
        return i3 != i8;
    }

    private void k() {
        int i2;
        int[] iArr = this.f4037b;
        int i3 = this.f4038c;
        iArr[i3] = this.f4040e;
        if (i3 % 2 != 0) {
            a(this.f4041f, b.None);
            return;
        }
        if (i()) {
            a(c(), b.FastUp);
            return;
        }
        int i4 = this.f4039d;
        if (i4 > 0) {
            this.f4039d = i4 - 1;
        }
        if (this.f4039d == 0 && g()) {
            a(this.f4045j, b.FastDown1);
            return;
        }
        if (this.f4039d == 0 && h()) {
            a(this.f4045j, b.FastDown2);
        } else if (!j() || (i2 = this.f4045j) == 0) {
            a(this.f4041f, b.None);
        } else {
            a(i2, b.Stable);
        }
    }

    public int l(int i2) {
        if (i2 > 125000 || i2 < 1500) {
            return this.f4041f;
        }
        int i3 = this.f4042g + 1;
        this.f4042g = i3;
        int i4 = this.f4043h + i2;
        this.f4043h = i4;
        if (i3 == 30) {
            int iRound = Math.round(1000000.0f / (i4 / 30));
            this.f4040e = iRound;
            this.f4042g = 0;
            this.f4043h = 0;
            if (iRound < 150) {
                k();
            } else {
                v0.b.a("SmartGamingGameAdaptiveFpsAlgorithm", "fpsctrl: skip dirty source fps: " + this.f4040e);
            }
        }
        return this.f4041f;
    }
}
