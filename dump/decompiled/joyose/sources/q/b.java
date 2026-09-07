package q;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected a[] f3876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a[] f3877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected com.xiaomi.joyose.enhance.f f3878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f3880e;

    public b(String str, String str2) {
        h(1, str);
        h(2, str2);
    }

    private void h(int i2, String str) {
        a[] aVarArr;
        if (str == null) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        if (i2 == 1) {
            aVarArr = new a[strArrSplit.length];
            this.f3876a = aVarArr;
        } else {
            aVarArr = new a[strArrSplit.length];
            this.f3877b = aVarArr;
        }
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            aVarArr[i3] = a.a(strArrSplit[i3]);
        }
    }

    public a a(int i2) {
        return i2 == 1 ? this.f3876a[this.f3880e] : this.f3877b[this.f3880e];
    }

    public boolean b() {
        return true;
    }

    public int c() {
        int i2;
        a[] aVarArr = this.f3876a;
        if (aVarArr == null || (i2 = this.f3880e) < 0 || i2 >= aVarArr.length) {
            return -1;
        }
        return aVarArr[i2].e();
    }

    public int d() {
        int i2;
        a[] aVarArr = this.f3877b;
        if (aVarArr == null || (i2 = this.f3880e) < 0 || i2 >= aVarArr.length) {
            return -1;
        }
        return aVarArr[i2].e();
    }

    public int e() {
        return this.f3879d;
    }

    public com.xiaomi.joyose.enhance.f f() {
        return this.f3878c;
    }

    public int g() {
        int i2;
        a[] aVarArr = this.f3876a;
        if (aVarArr == null || (i2 = this.f3880e) < 0 || i2 >= aVarArr.length) {
            return -1;
        }
        return aVarArr[i2].l();
    }

    public boolean i() {
        if (this.f3877b == null) {
            return false;
        }
        int i2 = 0;
        while (true) {
            a[] aVarArr = this.f3877b;
            if (i2 >= aVarArr.length) {
                return false;
            }
            if (aVarArr[i2].e() > 0) {
                return true;
            }
            i2++;
        }
    }

    public void j(int i2) {
        com.xiaomi.joyose.enhance.f fVar = this.f3878c;
        if (fVar == null || i2 < 0) {
            return;
        }
        this.f3880e = Math.min((fVar instanceof s.f ? this.f3876a.length : this.f3877b.length) - 1, i2);
        v0.b.a("NovaTekBean", "target index: " + i2 + ", adjust final index: " + this.f3880e);
    }

    public void k(boolean z2) {
    }

    public void l(int i2) {
        this.f3879d = i2;
    }

    public void m(com.xiaomi.joyose.enhance.f fVar) {
        this.f3878c = fVar;
    }

    public String toString() {
        return "NovaTekBean{fiConfig=" + Arrays.toString(this.f3876a) + ", srConfig=" + Arrays.toString(this.f3877b) + ", realEnhanceStatus=" + this.f3879d + ", mCurIndex=" + this.f3880e + '}';
    }
}
