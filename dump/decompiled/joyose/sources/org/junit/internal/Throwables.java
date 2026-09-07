package org.junit.internal;

/* JADX INFO: loaded from: classes.dex */
public final class Throwables {
    private Throwables() {
    }

    private static <T extends Throwable> void rethrow(Throwable th) throws Throwable {
        throw th;
    }

    public static Exception rethrowAsException(Throwable th) throws Throwable {
        rethrow(th);
        return null;
    }
}
