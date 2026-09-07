package junit.framework;

/* JADX INFO: loaded from: classes.dex */
public class a extends AssertionError {
    public a() {
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }

    public a(String str) {
        super(a(str));
    }
}
