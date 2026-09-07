package j;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q.a[] f3013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q.a[] f3014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k.a f3015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3018f;

    private void e(int i2, String str) {
        q.a[] aVarArr;
        if (str != null) {
            if (i2 == 1 || i2 == 2) {
                String[] strArrSplit = str.split("\\|");
                if (i2 == 1) {
                    aVarArr = new q.a[strArrSplit.length];
                    this.f3013a = aVarArr;
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    aVarArr = new q.a[strArrSplit.length];
                    this.f3014b = aVarArr;
                }
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    aVarArr[i3] = q.a.b(strArrSplit[i3]);
                }
                this.f3018f = i2 | this.f3018f;
            }
        }
    }

    public q.a a(int i2) {
        q.a[] aVarArr;
        q.a aVarC = q.a.c();
        if (!d(i2)) {
            return aVarC;
        }
        if (i2 == 1) {
            q.a[] aVarArr2 = this.f3013a;
            return aVarArr2 != null ? aVarArr2[this.f3017e] : aVarC;
        }
        if (i2 == 2) {
            q.a[] aVarArr3 = this.f3014b;
            return aVarArr3 != null ? aVarArr3[this.f3017e] : aVarC;
        }
        if (i2 != 4) {
            return aVarC;
        }
        q.a[] aVarArr4 = this.f3013a;
        if (aVarArr4 == null || (aVarArr = this.f3014b) == null) {
            if (aVarArr4 != null) {
                return aVarArr4[this.f3017e];
            }
            q.a[] aVarArr5 = this.f3014b;
            return aVarArr5 != null ? aVarArr5[this.f3017e] : aVarC;
        }
        int i3 = this.f3017e;
        q.a aVar = aVarArr4[i3];
        q.a aVar2 = aVarArr[i3];
        float[] fArrN = aVar.n();
        float[] fArrN2 = aVar2.n();
        return fArrN[fArrN.length - 1] >= fArrN2[fArrN2.length - 1] ? aVar : aVar2;
    }

    public int b() {
        return this.f3016d;
    }

    public k.a c() {
        return this.f3015c;
    }

    public boolean d(int i2) {
        if (i2 == 4) {
            return d(1) && d(2);
        }
        return (this.f3018f & i2) == i2;
    }

    public void f(String str) {
        e(1, str);
    }

    public void g(String str) {
        e(2, str);
    }

    public void h(int i2, int i3) {
        int length;
        if (this.f3015c == null || i2 < 0 || !d(i3)) {
            return;
        }
        if (i3 == 1) {
            length = this.f3013a.length;
        } else if (i3 == 2) {
            length = this.f3014b.length;
        } else if (i3 != 4) {
            return;
        } else {
            length = Math.min(this.f3013a.length, this.f3014b.length);
        }
        this.f3017e = Math.min(length - 1, i2);
        v0.b.a("Bean", "target index: " + i2 + ", adjust final index: " + this.f3017e);
    }

    public void i(int i2) {
        this.f3016d = i2;
    }

    public void j(k.a aVar) {
        this.f3015c = aVar;
    }

    public String toString() {
        return "Bean{fiConfig=" + Arrays.toString(this.f3013a) + ", srConfig=" + Arrays.toString(this.f3014b) + ", realEnhanceStatus=" + this.f3016d + ", mCurIndex=" + this.f3017e + '}';
    }
}
