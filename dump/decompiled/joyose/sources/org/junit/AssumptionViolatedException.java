package org.junit;

import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes.dex */
public class AssumptionViolatedException extends org.junit.internal.AssumptionViolatedException {
    private static final long serialVersionUID = 1;

    public <T> AssumptionViolatedException(T t2, Matcher<T> matcher) {
        super((Object) t2, (Matcher<?>) matcher);
    }

    public <T> AssumptionViolatedException(String str, T t2, Matcher<T> matcher) {
        super(str, t2, matcher);
    }

    public AssumptionViolatedException(String str) {
        super(str);
    }

    public AssumptionViolatedException(String str, Throwable th) {
        super(str, th);
    }
}
