package x;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f4252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f4254f;

    public long a() {
        return this.f4254f;
    }

    public String b() {
        return this.f4251c;
    }

    public long c() {
        return this.f4253e;
    }

    public long d() {
        return (this.f4254f - this.f4253e) / 1000;
    }

    public String e() {
        return this.f4249a;
    }

    public long f() {
        return this.f4250b;
    }

    public String g() {
        return this.f4252d;
    }

    public void h() {
        this.f4249a = null;
        this.f4251c = null;
        this.f4252d = null;
        this.f4253e = 0L;
        this.f4254f = 0L;
    }

    public void i(long j2) {
        this.f4254f = j2;
    }

    public void j(String str) {
        this.f4251c = str;
    }

    public void k(long j2) {
        this.f4253e = j2;
    }

    public void l(String str) {
        this.f4249a = str;
    }

    public void m(long j2) {
        this.f4250b = j2;
    }

    public void n(String str) {
        this.f4252d = str;
    }

    public String toString() {
        return "{gameName='" + this.f4249a + "', packageSize=" + this.f4250b + ", downloadResult='" + this.f4251c + "', pauseReason='" + this.f4252d + "', downloadStartTime=" + this.f4253e + ", downloadEndTime=" + this.f4254f + '}';
    }
}
