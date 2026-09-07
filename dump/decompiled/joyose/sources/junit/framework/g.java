package junit.framework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected List<e> f3074a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<e> f3075b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<f> f3076c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f3077d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3078e = false;

    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TestCase f3079a;

        a(TestCase testCase) {
            this.f3079a = testCase;
        }

        @Override // junit.framework.d
        public void a() {
            this.f3079a.runBare();
        }
    }

    private synchronized List<f> d() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f3076c);
        return arrayList;
    }

    public synchronized void a(Test test, Throwable th) {
        this.f3075b.add(new e(test, th));
        Iterator<f> it = d().iterator();
        while (it.hasNext()) {
            it.next().addError(test, th);
        }
    }

    public synchronized void b(Test test, junit.framework.a aVar) {
        this.f3074a.add(new e(test, aVar));
        Iterator<f> it = d().iterator();
        while (it.hasNext()) {
            it.next().addFailure(test, aVar);
        }
    }

    public synchronized void c(f fVar) {
        this.f3076c.add(fVar);
    }

    public void e(Test test) {
        Iterator<f> it = d().iterator();
        while (it.hasNext()) {
            it.next().endTest(test);
        }
    }

    protected void f(TestCase testCase) {
        i(testCase);
        g(testCase, new a(testCase));
        e(testCase);
    }

    public void g(Test test, d dVar) {
        try {
            dVar.a();
        } catch (ThreadDeath e2) {
            throw e2;
        } catch (junit.framework.a e3) {
            b(test, e3);
        } catch (Throwable th) {
            a(test, th);
        }
    }

    public synchronized boolean h() {
        return this.f3078e;
    }

    public void i(Test test) {
        int iCountTestCases = test.countTestCases();
        synchronized (this) {
            this.f3077d += iCountTestCases;
        }
        Iterator<f> it = d().iterator();
        while (it.hasNext()) {
            it.next().startTest(test);
        }
    }
}
