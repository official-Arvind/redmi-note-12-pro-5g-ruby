package org.tensorflow.contrib.android;

/* JADX INFO: loaded from: classes.dex */
public class RunStats implements AutoCloseable {
    private static byte[] fullTraceRunOptions = {8, 3};
    private long nativeHandle = allocate();

    private static native void add(long j2, byte[] bArr);

    private static native long allocate();

    private static native void delete(long j2);

    public static byte[] runOptions() {
        return fullTraceRunOptions;
    }

    private static native String summary(long j2);

    public synchronized void add(byte[] bArr) {
        add(this.nativeHandle, bArr);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        long j2 = this.nativeHandle;
        if (j2 != 0) {
            delete(j2);
        }
        this.nativeHandle = 0L;
    }

    public synchronized String summary() {
        return summary(this.nativeHandle);
    }
}
