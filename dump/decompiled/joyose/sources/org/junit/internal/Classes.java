package org.junit.internal;

/* JADX INFO: loaded from: classes.dex */
public class Classes {
    public static Class<?> getClass(String str) {
        return Class.forName(str, true, Thread.currentThread().getContextClassLoader());
    }
}
