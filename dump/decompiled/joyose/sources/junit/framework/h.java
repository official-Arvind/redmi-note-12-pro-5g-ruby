package junit.framework;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.junit.internal.MethodSorter;

/* JADX INFO: loaded from: classes.dex */
public class h implements Test {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector<Test> f3082b = new Vector<>(10);

    static class a extends TestCase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3083a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2) {
            super(str);
            this.f3083a = str2;
        }

        @Override // junit.framework.TestCase
        protected void runTest() {
            TestCase.fail(this.f3083a);
        }
    }

    public h() {
    }

    private void b(Method method, List<String> list, Class<?> cls) {
        String name = method.getName();
        if (list.contains(name)) {
            return;
        }
        if (h(method)) {
            list.add(name);
            a(d(cls, name));
        } else if (i(method)) {
            a(n("Test method isn't public: " + method.getName() + "(" + cls.getCanonicalName() + ")"));
        }
    }

    private void c(Class<?> cls) {
        this.f3081a = cls.getName();
        try {
            g(cls);
            if (!Modifier.isPublic(cls.getModifiers())) {
                a(n("Class " + cls.getName() + " is not public"));
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Class<?> superclass = cls; Test.class.isAssignableFrom(superclass); superclass = superclass.getSuperclass()) {
                for (Method method : MethodSorter.getDeclaredMethods(superclass)) {
                    b(method, arrayList, cls);
                }
            }
            if (this.f3082b.size() == 0) {
                a(n("No tests found in " + cls.getName()));
            }
        } catch (NoSuchMethodException unused) {
            a(n("Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()"));
        }
    }

    public static Test d(Class<?> cls, String str) {
        Object objNewInstance;
        try {
            Constructor<?> constructorG = g(cls);
            try {
                if (constructorG.getParameterTypes().length == 0) {
                    objNewInstance = constructorG.newInstance(new Object[0]);
                    if (objNewInstance instanceof TestCase) {
                        ((TestCase) objNewInstance).setName(str);
                    }
                } else {
                    objNewInstance = constructorG.newInstance(str);
                }
                return (Test) objNewInstance;
            } catch (IllegalAccessException e2) {
                return n("Cannot access test case: " + str + " (" + e(e2) + ")");
            } catch (InstantiationException e3) {
                return n("Cannot instantiate test case: " + str + " (" + e(e3) + ")");
            } catch (InvocationTargetException e4) {
                return n("Exception in constructor: " + str + " (" + e(e4.getTargetException()) + ")");
            }
        } catch (NoSuchMethodException unused) {
            return n("Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()");
        }
    }

    private static String e(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static Constructor<?> g(Class<?> cls) {
        try {
            return cls.getConstructor(String.class);
        } catch (NoSuchMethodException unused) {
            return cls.getConstructor(new Class[0]);
        }
    }

    private boolean h(Method method) {
        return i(method) && Modifier.isPublic(method.getModifiers());
    }

    private boolean i(Method method) {
        return method.getParameterTypes().length == 0 && method.getName().startsWith("test") && method.getReturnType().equals(Void.TYPE);
    }

    public static Test n(String str) {
        return new a("warning", str);
    }

    public void a(Test test) {
        this.f3082b.add(test);
    }

    @Override // junit.framework.Test
    public int countTestCases() {
        Iterator<Test> it = this.f3082b.iterator();
        int iCountTestCases = 0;
        while (it.hasNext()) {
            iCountTestCases += it.next().countTestCases();
        }
        return iCountTestCases;
    }

    public String f() {
        return this.f3081a;
    }

    public void j(Test test, g gVar) {
        test.run(gVar);
    }

    public void k(String str) {
        this.f3081a = str;
    }

    public Test l(int i2) {
        return this.f3082b.get(i2);
    }

    public int m() {
        return this.f3082b.size();
    }

    @Override // junit.framework.Test
    public void run(g gVar) {
        for (Test test : this.f3082b) {
            if (gVar.h()) {
                return;
            } else {
                j(test, gVar);
            }
        }
    }

    public String toString() {
        return f() != null ? f() : super.toString();
    }

    public h(Class<?> cls) {
        c(cls);
    }

    public h(String str) {
        k(str);
    }
}
