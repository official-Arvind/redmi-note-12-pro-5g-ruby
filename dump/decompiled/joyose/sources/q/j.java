package q;

import com.google.protobuf.Reader;
import java.util.Arrays;
import s.k;

/* JADX INFO: loaded from: classes.dex */
public class j extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a[] f3896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3897g;

    public j(String str, String str2, String str3) {
        super(str, str2);
        this.f3897g = false;
        if (str3 == null) {
            return;
        }
        String[] strArrSplit = str3.split("\\|");
        a[] aVarArr = new a[strArrSplit.length];
        this.f3896f = aVarArr;
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            aVarArr[i2] = a.a(strArrSplit[i2]);
        }
    }

    @Override // q.b
    public a a(int i2) {
        if (i2 == 0) {
            return a.c();
        }
        a[] aVarArr = null;
        if (i2 == 4) {
            aVarArr = this.f3896f;
        } else if (i2 == 1) {
            aVarArr = this.f3876a;
        } else if (i2 == 2) {
            aVarArr = this.f3877b;
        }
        if (aVarArr == null) {
            return a.c();
        }
        int length = this.f3880e;
        if (length < 0 || length >= aVarArr.length) {
            length = aVarArr.length - 1;
        }
        return length < 0 ? a.c() : aVarArr[length];
    }

    @Override // q.b
    public boolean b() {
        return this.f3897g;
    }

    @Override // q.b
    public int d() {
        int i2;
        a[] aVarArr = this.f3896f;
        if (aVarArr == null || (i2 = this.f3880e) < 0 || i2 >= aVarArr.length) {
            return -1;
        }
        return aVarArr[i2].e();
    }

    @Override // q.b
    public boolean i() {
        return true;
    }

    @Override // q.b
    public void j(int i2) {
        com.xiaomi.joyose.enhance.f fVar = this.f3878c;
        if (fVar == null || i2 < 0) {
            return;
        }
        int length = Reader.READ_DONE;
        if (fVar instanceof s.f) {
            length = this.f3876a.length;
        } else if (fVar instanceof k) {
            length = this.f3877b.length;
        } else if (fVar instanceof s.c) {
            length = this.f3896f.length;
        }
        this.f3880e = Math.min(length - 1, i2);
        v0.b.a("NovaTekFreeBean", "target index: " + i2 + ", adjust final index: " + this.f3880e);
    }

    @Override // q.b
    public void k(boolean z2) {
        this.f3897g = z2;
    }

    @Override // q.b
    public String toString() {
        return "NovatekFreeBean{fiAndSrConfig=" + Arrays.toString(this.f3896f) + super.toString() + '}';
    }
}
