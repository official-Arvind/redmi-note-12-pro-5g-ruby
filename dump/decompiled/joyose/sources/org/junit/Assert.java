package org.junit;

import org.hamcrest.Matcher;
import org.hamcrest.MatcherAssert;
import org.junit.internal.ExactComparisonCriteria;
import org.junit.internal.InexactComparisonCriteria;

/* JADX INFO: loaded from: classes.dex */
public class Assert {
    protected Assert() {
    }

    public static void assertArrayEquals(String str, Object[] objArr, Object[] objArr2) {
        internalArrayEquals(str, objArr, objArr2);
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        if (equalsRegardingNull(obj, obj2)) {
            return;
        }
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            failNotEquals(str, obj, obj2);
        } else {
            if (str == null) {
                str = "";
            }
            throw new ComparisonFailure(str, (String) obj, (String) obj2);
        }
    }

    public static void assertFalse(String str, boolean z2) {
        assertTrue(str, !z2);
    }

    public static void assertNotEquals(String str, Object obj, Object obj2) {
        if (equalsRegardingNull(obj, obj2)) {
            failEquals(str, obj2);
        }
    }

    public static void assertNotNull(String str, Object obj) {
        assertTrue(str, obj != null);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            failSame(str);
        }
    }

    public static void assertNull(String str, Object obj) {
        if (obj == null) {
            return;
        }
        failNotNull(str, obj);
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        failNotSame(str, obj, obj2);
    }

    public static <T> void assertThat(T t2, Matcher<? super T> matcher) {
        assertThat("", t2, matcher);
    }

    public static void assertTrue(String str, boolean z2) {
        if (z2) {
            return;
        }
        fail(str);
    }

    private static boolean doubleIsDifferent(double d2, double d3, double d4) {
        return Double.compare(d2, d3) != 0 && Math.abs(d2 - d3) > d4;
    }

    private static boolean equalsRegardingNull(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return isEquals(obj, obj2);
    }

    public static void fail(String str) {
        if (str != null) {
            throw new AssertionError(str);
        }
        throw new AssertionError();
    }

    private static void failEquals(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + ". ";
        } else {
            str2 = "Values should be different. ";
        }
        fail(str2 + "Actual: " + obj);
    }

    private static void failNotEquals(String str, Object obj, Object obj2) {
        fail(format(str, obj, obj2));
    }

    private static void failNotNull(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected null, but was:<" + obj + ">");
    }

    private static void failNotSame(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    private static void failSame(String str) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected not same");
    }

    private static boolean floatIsDifferent(float f2, float f3, float f4) {
        return Float.compare(f2, f3) != 0 && Math.abs(f2 - f3) > f4;
    }

    static String format(String str, Object obj, Object obj2) {
        String str2 = "";
        if (str != null && !str.equals("")) {
            str2 = str + " ";
        }
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        if (strValueOf.equals(strValueOf2)) {
            return str2 + "expected: " + formatClassAndValue(obj, strValueOf) + " but was: " + formatClassAndValue(obj2, strValueOf2);
        }
        return str2 + "expected:<" + strValueOf + "> but was:<" + strValueOf2 + ">";
    }

    private static String formatClassAndValue(Object obj, String str) {
        return (obj == null ? "null" : obj.getClass().getName()) + "<" + str + ">";
    }

    private static void internalArrayEquals(String str, Object obj, Object obj2) {
        new ExactComparisonCriteria().arrayEquals(str, obj, obj2);
    }

    private static boolean isEquals(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    public static void assertArrayEquals(Object[] objArr, Object[] objArr2) {
        assertArrayEquals((String) null, objArr, objArr2);
    }

    public static void assertFalse(boolean z2) {
        assertFalse(null, z2);
    }

    public static void assertNotNull(Object obj) {
        assertNotNull(null, obj);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        assertNotSame(null, obj, obj2);
    }

    public static void assertNull(Object obj) {
        assertNull(null, obj);
    }

    public static void assertSame(Object obj, Object obj2) {
        assertSame(null, obj, obj2);
    }

    public static <T> void assertThat(String str, T t2, Matcher<? super T> matcher) {
        MatcherAssert.assertThat(str, t2, matcher);
    }

    public static void assertTrue(boolean z2) {
        assertTrue(null, z2);
    }

    public static void assertArrayEquals(String str, boolean[] zArr, boolean[] zArr2) {
        internalArrayEquals(str, zArr, zArr2);
    }

    public static void assertNotEquals(Object obj, Object obj2) {
        assertNotEquals((String) null, obj, obj2);
    }

    public static void fail() {
        fail(null);
    }

    public static void assertArrayEquals(boolean[] zArr, boolean[] zArr2) {
        assertArrayEquals((String) null, zArr, zArr2);
    }

    public static void assertNotEquals(String str, long j2, long j3) {
        if (j2 == j3) {
            failEquals(str, Long.valueOf(j3));
        }
    }

    public static void assertArrayEquals(String str, byte[] bArr, byte[] bArr2) {
        internalArrayEquals(str, bArr, bArr2);
    }

    public static void assertEquals(Object obj, Object obj2) {
        assertEquals((String) null, obj, obj2);
    }

    public static void assertNotEquals(long j2, long j3) {
        assertNotEquals((String) null, j2, j3);
    }

    public static void assertArrayEquals(byte[] bArr, byte[] bArr2) {
        assertArrayEquals((String) null, bArr, bArr2);
    }

    public static void assertEquals(String str, double d2, double d3, double d4) {
        if (doubleIsDifferent(d2, d3, d4)) {
            failNotEquals(str, Double.valueOf(d2), Double.valueOf(d3));
        }
    }

    public static void assertNotEquals(String str, double d2, double d3, double d4) {
        if (doubleIsDifferent(d2, d3, d4)) {
            return;
        }
        failEquals(str, Double.valueOf(d3));
    }

    public static void assertArrayEquals(String str, char[] cArr, char[] cArr2) {
        internalArrayEquals(str, cArr, cArr2);
    }

    public static void assertArrayEquals(char[] cArr, char[] cArr2) {
        assertArrayEquals((String) null, cArr, cArr2);
    }

    public static void assertEquals(String str, float f2, float f3, float f4) {
        if (floatIsDifferent(f2, f3, f4)) {
            failNotEquals(str, Float.valueOf(f2), Float.valueOf(f3));
        }
    }

    public static void assertNotEquals(double d2, double d3, double d4) {
        assertNotEquals((String) null, d2, d3, d4);
    }

    public static void assertArrayEquals(String str, short[] sArr, short[] sArr2) {
        internalArrayEquals(str, sArr, sArr2);
    }

    public static void assertNotEquals(float f2, float f3, float f4) {
        assertNotEquals((String) null, f2, f3, f4);
    }

    public static void assertArrayEquals(short[] sArr, short[] sArr2) {
        assertArrayEquals((String) null, sArr, sArr2);
    }

    public static void assertEquals(long j2, long j3) {
        assertEquals((String) null, j2, j3);
    }

    public static void assertNotEquals(String str, float f2, float f3, float f4) {
        if (floatIsDifferent(f2, f3, f4)) {
            return;
        }
        failEquals(str, Float.valueOf(f3));
    }

    public static void assertArrayEquals(String str, int[] iArr, int[] iArr2) {
        internalArrayEquals(str, iArr, iArr2);
    }

    public static void assertEquals(String str, long j2, long j3) {
        if (j2 != j3) {
            failNotEquals(str, Long.valueOf(j2), Long.valueOf(j3));
        }
    }

    public static void assertArrayEquals(int[] iArr, int[] iArr2) {
        assertArrayEquals((String) null, iArr, iArr2);
    }

    @Deprecated
    public static void assertEquals(double d2, double d3) {
        assertEquals((String) null, d2, d3);
    }

    public static void assertArrayEquals(String str, long[] jArr, long[] jArr2) {
        internalArrayEquals(str, jArr, jArr2);
    }

    @Deprecated
    public static void assertEquals(String str, double d2, double d3) {
        fail("Use assertEquals(expected, actual, delta) to compare floating-point numbers");
    }

    public static void assertArrayEquals(long[] jArr, long[] jArr2) {
        assertArrayEquals((String) null, jArr, jArr2);
    }

    public static void assertEquals(double d2, double d3, double d4) {
        assertEquals((String) null, d2, d3, d4);
    }

    public static void assertArrayEquals(String str, double[] dArr, double[] dArr2, double d2) {
        new InexactComparisonCriteria(d2).arrayEquals(str, dArr, dArr2);
    }

    public static void assertEquals(float f2, float f3, float f4) {
        assertEquals((String) null, f2, f3, f4);
    }

    public static void assertArrayEquals(double[] dArr, double[] dArr2, double d2) {
        assertArrayEquals((String) null, dArr, dArr2, d2);
    }

    @Deprecated
    public static void assertEquals(String str, Object[] objArr, Object[] objArr2) {
        assertArrayEquals(str, objArr, objArr2);
    }

    public static void assertArrayEquals(String str, float[] fArr, float[] fArr2, float f2) {
        new InexactComparisonCriteria(f2).arrayEquals(str, fArr, fArr2);
    }

    @Deprecated
    public static void assertEquals(Object[] objArr, Object[] objArr2) {
        assertArrayEquals(objArr, objArr2);
    }

    public static void assertArrayEquals(float[] fArr, float[] fArr2, float f2) {
        assertArrayEquals((String) null, fArr, fArr2, f2);
    }
}
