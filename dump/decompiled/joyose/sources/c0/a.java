package c0;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f76a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f77b;

    public a(String str, String str2) {
        this.f76a = str;
        this.f77b = str2;
    }

    public boolean a() {
        return this.f76a.equals("block");
    }

    public boolean b() {
        return this.f76a.equals("restore");
    }

    public boolean c() {
        return this.f76a.equals("tmp");
    }

    public String toString() {
        return "the permission = " + this.f76a + " the cmd = " + this.f77b;
    }
}
