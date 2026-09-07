package junit.framework;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public abstract class TestCase extends Assert implements Test {
    private String fName;

    public TestCase() {
        this.fName = null;
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        Assert.assertEquals(str, obj, obj2);
    }

    public static void assertFalse(String str, boolean z2) {
        Assert.assertFalse(str, z2);
    }

    public static void assertNotNull(Object obj) {
        Assert.assertNotNull(obj);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        Assert.assertNotSame(str, obj, obj2);
    }

    public static void assertNull(Object obj) {
        Assert.assertNull(obj);
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        Assert.assertSame(str, obj, obj2);
    }

    public static void assertTrue(String str, boolean z2) {
        Assert.assertTrue(str, z2);
    }

    public static void fail(String str) {
        Assert.fail(str);
    }

    public static void failNotEquals(String str, Object obj, Object obj2) {
        Assert.failNotEquals(str, obj, obj2);
    }

    public static void failNotSame(String str, Object obj, Object obj2) {
        Assert.failNotSame(str, obj, obj2);
    }

    public static void failSame(String str) {
        Assert.failSame(str);
    }

    public static String format(String str, Object obj, Object obj2) {
        return Assert.format(str, obj, obj2);
    }

    @Override // junit.framework.Test
    public int countTestCases() {
        return 1;
    }

    protected g createResult() {
        return new g();
    }

    public String getName() {
        return this.fName;
    }

    public g run() {
        g gVarCreateResult = createResult();
        run(gVarCreateResult);
        return gVarCreateResult;
    }

    public void runBare() {
        setUp();
        try {
            runTest();
            try {
                tearDown();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                tearDown();
            } catch (Throwable unused) {
            }
        }
        if (th != null) {
            throw th;
        }
    }

    protected void runTest() throws Throwable {
        assertNotNull("TestCase.fName cannot be null", this.fName);
        Method method = null;
        try {
            method = getClass().getMethod(this.fName, null);
        } catch (NoSuchMethodException unused) {
            fail("Method \"" + this.fName + "\" not found");
        }
        if (!Modifier.isPublic(method.getModifiers())) {
            fail("Method \"" + this.fName + "\" should be public");
        }
        try {
            method.invoke(this, new Object[0]);
        } catch (IllegalAccessException e2) {
            e2.fillInStackTrace();
            throw e2;
        } catch (InvocationTargetException e3) {
            e3.fillInStackTrace();
            throw e3.getTargetException();
        }
    }

    public void setName(String str) {
        this.fName = str;
    }

    protected void setUp() {
    }

    protected void tearDown() {
    }

    public String toString() {
        return getName() + "(" + getClass().getName() + ")";
    }

    public static void assertEquals(Object obj, Object obj2) {
        Assert.assertEquals(obj, obj2);
    }

    public static void assertFalse(boolean z2) {
        Assert.assertFalse(z2);
    }

    public static void assertNotNull(String str, Object obj) {
        Assert.assertNotNull(str, obj);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        Assert.assertNotSame(obj, obj2);
    }

    public static void assertNull(String str, Object obj) {
        Assert.assertNull(str, obj);
    }

    public static void assertSame(Object obj, Object obj2) {
        Assert.assertSame(obj, obj2);
    }

    public static void assertTrue(boolean z2) {
        Assert.assertTrue(z2);
    }

    public static void fail() {
        Assert.fail();
    }

    public TestCase(String str) {
        this.fName = str;
    }

    public static void assertEquals(String str, String str2, String str3) {
        Assert.assertEquals(str, str2, str3);
    }

    @Override // junit.framework.Test
    public void run(g gVar) {
        gVar.f(this);
    }

    public static void assertEquals(String str, String str2) {
        Assert.assertEquals(str, str2);
    }

    public static void assertEquals(String str, double d2, double d3, double d4) {
        Assert.assertEquals(str, d2, d3, d4);
    }

    public static void assertEquals(double d2, double d3, double d4) {
        Assert.assertEquals(d2, d3, d4);
    }

    public static void assertEquals(String str, float f2, float f3, float f4) {
        Assert.assertEquals(str, f2, f3, f4);
    }

    public static void assertEquals(float f2, float f3, float f4) {
        Assert.assertEquals(f2, f3, f4);
    }

    public static void assertEquals(String str, long j2, long j3) {
        Assert.assertEquals(str, j2, j3);
    }

    public static void assertEquals(long j2, long j3) {
        Assert.assertEquals(j2, j3);
    }

    public static void assertEquals(String str, boolean z2, boolean z3) {
        Assert.assertEquals(str, z2, z3);
    }

    public static void assertEquals(boolean z2, boolean z3) {
        Assert.assertEquals(z2, z3);
    }

    public static void assertEquals(String str, byte b2, byte b3) {
        Assert.assertEquals(str, b2, b3);
    }

    public static void assertEquals(byte b2, byte b3) {
        Assert.assertEquals(b2, b3);
    }

    public static void assertEquals(String str, char c2, char c3) {
        Assert.assertEquals(str, c2, c3);
    }

    public static void assertEquals(char c2, char c3) {
        Assert.assertEquals(c2, c3);
    }

    public static void assertEquals(String str, short s2, short s3) {
        Assert.assertEquals(str, s2, s3);
    }

    public static void assertEquals(short s2, short s3) {
        Assert.assertEquals(s2, s3);
    }

    public static void assertEquals(String str, int i2, int i3) {
        Assert.assertEquals(str, i2, i3);
    }

    public static void assertEquals(int i2, int i3) {
        Assert.assertEquals(i2, i3);
    }
}
