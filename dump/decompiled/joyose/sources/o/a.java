package o;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.xiaomi.joyose.enhance.f f3425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3428d;

    public int a() {
        if (this.f3426b) {
            return this.f3428d;
        }
        return 0;
    }

    public int b() {
        return this.f3427c;
    }

    public com.xiaomi.joyose.enhance.f c() {
        return this.f3425a;
    }

    public String d() {
        com.xiaomi.joyose.enhance.f fVar = this.f3425a;
        return (fVar == null || fVar.equals("null")) ? "null" : c().getClass().getSimpleName();
    }

    public void e(int i2) {
        this.f3428d = i2;
    }

    public void f(boolean z2) {
        this.f3426b = z2;
    }

    public void g(int i2) {
        this.f3427c = i2;
    }

    public void h(com.xiaomi.joyose.enhance.f fVar) {
        this.f3425a = fVar;
    }

    public String toString() {
        return "EnhanceBean{Strategy=" + d() + ", PictureEnhance=" + this.f3426b + ", RealEnhanceStatus=" + this.f3427c + ", EnhanceStatus=" + a() + '}';
    }
}
