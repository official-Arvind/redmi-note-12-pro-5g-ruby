package c0;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<e0> f187a = new ArrayList();

    public void a(e0 e0Var) {
        this.f187a.add(e0Var);
    }

    public boolean b(int i2) {
        for (e0 e0Var : this.f187a) {
            if (e0Var.c() == i2) {
                return e0Var.f();
            }
        }
        return false;
    }

    public void c(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("dump BoosterSceneConfig:");
        Iterator<e0> it = this.f187a.iterator();
        while (it.hasNext()) {
            printWriter.println("the scene config is " + it.next().toString());
        }
        printWriter.println("dump BoosterSceneConfig end!");
    }

    public Map<String, List<a>> d(int i2) {
        for (e0 e0Var : this.f187a) {
            if (e0Var.c() == i2) {
                return e0Var.b();
            }
        }
        return null;
    }

    public e0 e(int i2) {
        List<e0> list = this.f187a;
        if (list == null) {
            return null;
        }
        for (e0 e0Var : list) {
            if (i2 == e0Var.c()) {
                return e0Var;
            }
        }
        return null;
    }

    public int f(int i2) {
        for (e0 e0Var : this.f187a) {
            if (e0Var.c() == i2) {
                return e0Var.d();
            }
        }
        return -1;
    }

    public String g() {
        if (this.f187a.size() <= 0) {
            return null;
        }
        int[] iArr = new int[this.f187a.size()];
        for (int i2 = 0; i2 < this.f187a.size(); i2++) {
            iArr[i2] = this.f187a.get(i2).c();
        }
        String string = Arrays.toString(iArr);
        return string.substring(1, string.length() - 1);
    }

    public void h() {
        this.f187a.clear();
    }
}
