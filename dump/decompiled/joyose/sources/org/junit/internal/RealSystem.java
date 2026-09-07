package org.junit.internal;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes.dex */
public class RealSystem implements JUnitSystem {
    @Override // org.junit.internal.JUnitSystem
    @Deprecated
    public void exit(int i2) {
        System.exit(i2);
    }

    @Override // org.junit.internal.JUnitSystem
    public PrintStream out() {
        return System.out;
    }
}
