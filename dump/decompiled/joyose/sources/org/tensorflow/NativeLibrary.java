package org.tensorflow;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
final class NativeLibrary {
    private static final boolean DEBUG;
    private static final String JNI_LIBNAME = "tensorflow_jni";

    static {
        DEBUG = System.getProperty("org.tensorflow.NativeLibrary.DEBUG") != null;
    }

    private NativeLibrary() {
    }

    private static String architecture() {
        String lowerCase = System.getProperty("os.arch").toLowerCase();
        return lowerCase.equals("amd64") ? "x86_64" : lowerCase;
    }

    private static long copy(InputStream inputStream, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[1048576];
            long j2 = 0;
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 < 0) {
                    fileOutputStream.close();
                    inputStream.close();
                    return j2;
                }
                fileOutputStream.write(bArr, 0, i2);
                j2 += (long) i2;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            inputStream.close();
            throw th;
        }
    }

    private static File createTemporaryDirectory() {
        File file = new File(System.getProperty("java.io.tmpdir"));
        String str = "tensorflow_native_libraries-" + System.currentTimeMillis() + "-";
        for (int i2 = 0; i2 < 1000; i2++) {
            File file2 = new File(file, str + i2);
            if (file2.mkdir()) {
                return file2;
            }
        }
        throw new IllegalStateException("Could not create a temporary directory (tried to make " + str + "*) to extract TensorFlow native libraries.");
    }

    private static String extractResource(InputStream inputStream, String str, String str2) {
        File file = new File(str2, str);
        file.deleteOnExit();
        String string = file.toString();
        log("extracting native library to: " + string);
        log(String.format("copied %d bytes to %s", Long.valueOf(copy(inputStream, file)), string));
        return string;
    }

    private static boolean isLoaded() {
        try {
            TensorFlow.version();
            log("isLoaded: true");
            return true;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public static void load() {
        if (isLoaded() || tryLoadLibrary()) {
            return;
        }
        String strMapLibraryName = System.mapLibraryName(JNI_LIBNAME);
        String strMakeResourceName = makeResourceName(strMapLibraryName);
        log("jniResourceName: " + strMakeResourceName);
        InputStream resourceAsStream = NativeLibrary.class.getClassLoader().getResourceAsStream(strMakeResourceName);
        String strMaybeAdjustForMacOS = maybeAdjustForMacOS(System.mapLibraryName("tensorflow_framework"));
        String strMakeResourceName2 = makeResourceName(strMaybeAdjustForMacOS);
        log("frameworkResourceName: " + strMakeResourceName2);
        InputStream resourceAsStream2 = NativeLibrary.class.getClassLoader().getResourceAsStream(strMakeResourceName2);
        if (resourceAsStream == null) {
            throw new UnsatisfiedLinkError(String.format("Cannot find TensorFlow native library for OS: %s, architecture: %s. See https://github.com/tensorflow/tensorflow/tree/master/tensorflow/java/README.md for possible solutions (such as building the library from source). Additional information on attempts to find the native library can be obtained by adding org.tensorflow.NativeLibrary.DEBUG=1 to the system properties of the JVM.", os(), architecture()));
        }
        try {
            File fileCreateTemporaryDirectory = createTemporaryDirectory();
            fileCreateTemporaryDirectory.deleteOnExit();
            String string = fileCreateTemporaryDirectory.toString();
            if (resourceAsStream2 != null) {
                extractResource(resourceAsStream2, strMaybeAdjustForMacOS, string);
            } else {
                log(strMakeResourceName2 + " not found. This is fine assuming " + strMakeResourceName + " is not built to depend on it.");
            }
            System.load(extractResource(resourceAsStream, strMapLibraryName, string));
        } catch (IOException e2) {
            throw new UnsatisfiedLinkError(String.format("Unable to extract native library into a temporary file (%s)", e2.toString()));
        }
    }

    private static void log(String str) {
        if (DEBUG) {
            System.err.println("org.tensorflow.NativeLibrary: " + str);
        }
    }

    private static String makeResourceName(String str) {
        return "org/tensorflow/native/" + String.format("%s-%s/", os(), architecture()) + str;
    }

    private static String maybeAdjustForMacOS(String str) {
        if (!System.getProperty("os.name").contains("OS X") || NativeLibrary.class.getClassLoader().getResource(makeResourceName(str)) != null || !str.endsWith(".dylib")) {
            return str;
        }
        return str.substring(0, str.length() - 6) + ".so";
    }

    private static String os() {
        String lowerCase = System.getProperty("os.name").toLowerCase();
        if (lowerCase.contains("linux")) {
            return "linux";
        }
        if (lowerCase.contains("os x") || lowerCase.contains("darwin")) {
            return "darwin";
        }
        return lowerCase.contains("windows") ? "windows" : lowerCase.replaceAll("\\s", "");
    }

    private static boolean tryLoadLibrary() {
        try {
            System.loadLibrary(JNI_LIBNAME);
            return true;
        } catch (UnsatisfiedLinkError e2) {
            log("tryLoadLibraryFailed: " + e2.getMessage());
            return false;
        }
    }
}
