package org.junit.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import org.junit.Assert;

/* JADX INFO: loaded from: classes.dex */
public abstract class ComparisonCriteria {
    private int assertArraysAreSameLength(Object obj, Object obj2, String str) {
        if (obj == null) {
            Assert.fail(str + "expected array was null");
        }
        if (obj2 == null) {
            Assert.fail(str + "actual array was null");
        }
        int length = Array.getLength(obj2);
        int length2 = Array.getLength(obj);
        if (length != length2) {
            Assert.fail(str + "array lengths differed, expected.length=" + length2 + " actual.length=" + length);
        }
        return length2;
    }

    private boolean isArray(Object obj) {
        return obj != null && obj.getClass().isArray();
    }

    public void arrayEquals(String str, Object obj, Object obj2) {
        if (obj != obj2) {
            if (Arrays.deepEquals(new Object[]{obj}, new Object[]{obj2})) {
                return;
            }
            String str2 = str == null ? "" : str + ": ";
            int iAssertArraysAreSameLength = assertArraysAreSameLength(obj, obj2, str2);
            for (int i2 = 0; i2 < iAssertArraysAreSameLength; i2++) {
                Object obj3 = Array.get(obj, i2);
                Object obj4 = Array.get(obj2, i2);
                if (isArray(obj3) && isArray(obj4)) {
                    try {
                        arrayEquals(str, obj3, obj4);
                    } catch (ArrayComparisonFailure e2) {
                        e2.addDimension(i2);
                        throw e2;
                    }
                } else {
                    try {
                        assertElementsEqual(obj3, obj4);
                    } catch (AssertionError e3) {
                        throw new ArrayComparisonFailure(str2, e3, i2);
                    }
                }
            }
        }
    }

    protected abstract void assertElementsEqual(Object obj, Object obj2);
}
