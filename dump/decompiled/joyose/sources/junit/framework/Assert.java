package junit.framework;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class Assert {
    protected Assert() {
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return;
        }
        if (obj == null || !obj.equals(obj2)) {
            failNotEquals(str, obj, obj2);
        }
    }

    public static void assertFalse(String str, boolean z2) {
        assertTrue(str, !z2);
    }

    public static void assertNotNull(Object obj) {
        assertNotNull(null, obj);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            failSame(str);
        }
    }

    public static void assertNull(Object obj) {
        if (obj != null) {
            assertNull("Expected: <null> but was: " + obj.toString(), obj);
        }
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        failNotSame(str, obj, obj2);
    }

    public static void assertTrue(String str, boolean z2) {
        if (z2) {
            return;
        }
        fail(str);
    }

    public static void fail(String str) {
        if (str != null) {
            throw new a(str);
        }
        throw new a();
    }

    public static void failNotEquals(String str, Object obj, Object obj2) {
        fail(format(str, obj, obj2));
    }

    public static void failNotSame(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    public static void failSame(String str) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected not same");
    }

    public static String format(String str, Object obj, Object obj2) {
        String str2;
        if (str == null || str.length() <= 0) {
            str2 = "";
        } else {
            str2 = str + " ";
        }
        return str2 + "expected:<" + obj + "> but was:<" + obj2 + ">";
    }

    public static void assertFalse(boolean z2) {
        assertFalse(null, z2);
    }

    public static void assertNotNull(String str, Object obj) {
        assertTrue(str, obj != null);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        assertNotSame(null, obj, obj2);
    }

    public static void assertNull(String str, Object obj) {
        assertTrue(str, obj == null);
    }

    public static void assertSame(Object obj, Object obj2) {
        assertSame(null, obj, obj2);
    }

    public static void assertTrue(boolean z2) {
        assertTrue(null, z2);
    }

    public static void assertEquals(Object obj, Object obj2) {
        assertEquals((String) null, obj, obj2);
    }

    public static void fail() {
        fail(null);
    }

    public static void assertEquals(String str, String str2, String str3) {
        if (str2 == null && str3 == null) {
            return;
        }
        if (str2 == null || !str2.equals(str3)) {
            if (str == null) {
                str = "";
            }
            throw new c(str, str2, str3);
        }
    }

    public static void assertEquals(String str, String str2) {
        assertEquals((String) null, str, str2);
    }

    public static void assertEquals(String str, double d2, double d3, double d4) {
        if (Double.compare(d2, d3) != 0 && Math.abs(d2 - d3) > d4) {
            failNotEquals(str, new Double(d2), new Double(d3));
        }
    }

    public static void assertEquals(double d2, double d3, double d4) {
        assertEquals((String) null, d2, d3, d4);
    }

    public static void assertEquals(String str, float f2, float f3, float f4) {
        if (Float.compare(f2, f3) != 0 && Math.abs(f2 - f3) > f4) {
            failNotEquals(str, new Float(f2), new Float(f3));
        }
    }

    public static void assertEquals(float f2, float f3, float f4) {
        assertEquals((String) null, f2, f3, f4);
    }

    public static void assertEquals(String str, long j2, long j3) {
        assertEquals(str, Long.valueOf(j2), Long.valueOf(j3));
    }

    public static void assertEquals(long j2, long j3) {
        assertEquals((String) null, j2, j3);
    }

    public static void assertEquals(String str, boolean z2, boolean z3) {
        assertEquals(str, Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public static void assertEquals(boolean z2, boolean z3) {
        assertEquals((String) null, z2, z3);
    }

    public static void assertEquals(String str, byte b2, byte b3) {
        assertEquals(str, Byte.valueOf(b2), Byte.valueOf(b3));
    }

    public static void assertEquals(byte b2, byte b3) {
        assertEquals((String) null, b2, b3);
    }

    public static void assertEquals(String str, char c2, char c3) {
        assertEquals(str, Character.valueOf(c2), Character.valueOf(c3));
    }

    public static void assertEquals(char c2, char c3) {
        assertEquals((String) null, c2, c3);
    }

    public static void assertEquals(String str, short s2, short s3) {
        assertEquals(str, Short.valueOf(s2), Short.valueOf(s3));
    }

    public static void assertEquals(short s2, short s3) {
        assertEquals((String) null, s2, s3);
    }

    public static void assertEquals(String str, int i2, int i3) {
        assertEquals(str, Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static void assertEquals(int i2, int i3) {
        assertEquals((String) null, i2, i3);
    }
}
