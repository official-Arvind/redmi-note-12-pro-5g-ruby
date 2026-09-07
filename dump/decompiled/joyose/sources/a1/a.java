package a1;

import junit.framework.Assert;
import junit.framework.Test;
import junit.framework.g;

/* JADX INFO: loaded from: classes.dex */
public class a extends Assert implements Test {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Test f36a;

    public void a(g gVar) {
        this.f36a.run(gVar);
    }

    public Test b() {
        return this.f36a;
    }

    @Override // junit.framework.Test
    public int countTestCases() {
        return this.f36a.countTestCases();
    }

    @Override // junit.framework.Test
    public void run(g gVar) {
        a(gVar);
    }

    public String toString() {
        return this.f36a.toString();
    }
}
