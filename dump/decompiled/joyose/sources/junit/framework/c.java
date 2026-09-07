package junit.framework;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3071b;

    public c(String str, String str2, String str3) {
        super(str);
        this.f3070a = str2;
        this.f3071b = str3;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return new b(20, this.f3070a, this.f3071b).b(super.getMessage());
    }
}
