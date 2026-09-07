package org.tensorflow;

/* JADX INFO: loaded from: classes.dex */
public final class TensorFlow {
    static {
        init();
    }

    private TensorFlow() {
    }

    static void init() {
        NativeLibrary.load();
    }

    private static native void libraryDelete(long j2);

    private static native long libraryLoad(String str);

    private static native byte[] libraryOpList(long j2);

    public static byte[] loadLibrary(String str) {
        try {
            long jLibraryLoad = libraryLoad(str);
            try {
                return libraryOpList(jLibraryLoad);
            } finally {
                libraryDelete(jLibraryLoad);
            }
        } catch (RuntimeException e2) {
            throw new UnsatisfiedLinkError(e2.getMessage());
        }
    }

    public static native byte[] registeredOpList();

    public static native String version();
}
