package junit.framework;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Test f3072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Throwable f3073b;

    public e(Test test, Throwable th) {
        this.f3072a = test;
        this.f3073b = th;
    }

    public String toString() {
        return this.f3072a + ": " + this.f3073b.getMessage();
    }
}
