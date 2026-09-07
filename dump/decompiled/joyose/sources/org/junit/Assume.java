package org.junit;

import java.util.Arrays;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes.dex */
public class Assume {
    public static void assumeFalse(boolean z2) {
        assumeTrue(!z2);
    }

    public static void assumeNoException(Throwable th) {
        assumeThat(th, CoreMatchers.nullValue());
    }

    public static void assumeNotNull(Object... objArr) {
        assumeThat(Arrays.asList(objArr), CoreMatchers.everyItem(CoreMatchers.notNullValue()));
    }

    public static <T> void assumeThat(T t2, Matcher<T> matcher) {
        if (!matcher.matches(t2)) {
            throw new AssumptionViolatedException(t2, matcher);
        }
    }

    public static void assumeTrue(boolean z2) {
        assumeThat(Boolean.valueOf(z2), CoreMatchers.is(Boolean.TRUE));
    }

    public static void assumeFalse(String str, boolean z2) {
        assumeTrue(str, !z2);
    }

    public static void assumeNoException(String str, Throwable th) {
        assumeThat(str, th, CoreMatchers.nullValue());
    }

    public static void assumeTrue(String str, boolean z2) {
        if (!z2) {
            throw new AssumptionViolatedException(str);
        }
    }

    public static <T> void assumeThat(String str, T t2, Matcher<T> matcher) {
        if (!matcher.matches(t2)) {
            throw new AssumptionViolatedException(str, t2, matcher);
        }
    }
}
