package j0;

/* JADX INFO: loaded from: classes.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f3049a;

    private c() {
    }

    public static c a() {
        if (f3049a == null) {
            synchronized (c.class) {
                if (f3049a == null) {
                    f3049a = new c();
                }
            }
        }
        return f3049a;
    }

    @Override // j0.a
    public void onScenarioChanged(String str, boolean z2) {
        if (z2) {
            return;
        }
        a0.d.e().i(str);
    }
}
