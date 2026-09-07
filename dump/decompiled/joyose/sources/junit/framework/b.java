package junit.framework;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3069e;

    public b(int i2, String str, String str2) {
        this.f3065a = i2;
        this.f3066b = str;
        this.f3067c = str2;
    }

    private boolean a() {
        return this.f3066b.equals(this.f3067c);
    }

    private String c(String str) {
        String str2 = "[" + str.substring(this.f3068d, (str.length() - this.f3069e) + 1) + "]";
        if (this.f3068d > 0) {
            str2 = d() + str2;
        }
        if (this.f3069e <= 0) {
            return str2;
        }
        return str2 + e();
    }

    private String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3068d > this.f3065a ? "..." : "");
        sb.append(this.f3066b.substring(Math.max(0, this.f3068d - this.f3065a), this.f3068d));
        return sb.toString();
    }

    private String e() {
        int iMin = Math.min((this.f3066b.length() - this.f3069e) + 1 + this.f3065a, this.f3066b.length());
        StringBuilder sb = new StringBuilder();
        String str = this.f3066b;
        sb.append(str.substring((str.length() - this.f3069e) + 1, iMin));
        sb.append((this.f3066b.length() - this.f3069e) + 1 < this.f3066b.length() - this.f3065a ? "..." : "");
        return sb.toString();
    }

    private void f() {
        this.f3068d = 0;
        int iMin = Math.min(this.f3066b.length(), this.f3067c.length());
        while (true) {
            int i2 = this.f3068d;
            if (i2 >= iMin || this.f3066b.charAt(i2) != this.f3067c.charAt(this.f3068d)) {
                return;
            } else {
                this.f3068d++;
            }
        }
    }

    private void g() {
        int length = this.f3066b.length() - 1;
        int length2 = this.f3067c.length() - 1;
        while (true) {
            int i2 = this.f3068d;
            if (length2 < i2 || length < i2 || this.f3066b.charAt(length) != this.f3067c.charAt(length2)) {
                break;
            }
            length2--;
            length--;
        }
        this.f3069e = this.f3066b.length() - length;
    }

    public String b(String str) {
        if (this.f3066b == null || this.f3067c == null || a()) {
            return Assert.format(str, this.f3066b, this.f3067c);
        }
        f();
        g();
        return Assert.format(str, c(this.f3066b), c(this.f3067c));
    }
}
