package com.xiaomi.onetrack.api;

import android.os.Process;
import android.util.Log;
import com.xiaomi.onetrack.CrashAnalysis;
import java.io.File;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2083a = "OneTrackExceptionHandler";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2084c = "tombstone";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2085d = ".java.xcrash";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2086e = "backtrace feature id:\n\t";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2087f = "error reason:\n\t";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f2088h = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f2089b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m f2091i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Date f2090g = new Date();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2092j = 50;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2093k = 50;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2094l = com.ot.pubsub.i.a.f691a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2095m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2096n = true;

    public k(m mVar) {
        this.f2091i = mVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Log.d(com.xiaomi.onetrack.util.q.a(f2083a), "crash happened->stacktrace: " + th.getStackTrace());
        FutureTask futureTask = new FutureTask(new l(this, thread, th), null);
        com.xiaomi.onetrack.util.i.a(futureTask);
        try {
            futureTask.get(2L, TimeUnit.SECONDS);
        } catch (Exception e2) {
            Log.e(com.xiaomi.onetrack.util.q.a(f2083a), "handleException error :" + e2.getMessage());
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f2089b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public void a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler instanceof k) {
            return;
        }
        this.f2089b = defaultUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00d7 A[Catch: all -> 0x016a, Exception -> 0x016e, TryCatch #11 {Exception -> 0x016e, all -> 0x016a, blocks: (B:29:0x0097, B:31:0x00d7, B:32:0x00de, B:34:0x00e2, B:36:0x00e6, B:39:0x00f9, B:41:0x00fd, B:42:0x0108, B:44:0x010c, B:45:0x0117, B:47:0x0133, B:48:0x013f, B:50:0x0145, B:52:0x014b, B:38:0x00ea), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea A[Catch: all -> 0x016a, Exception -> 0x016e, TryCatch #11 {Exception -> 0x016e, all -> 0x016a, blocks: (B:29:0x0097, B:31:0x00d7, B:32:0x00de, B:34:0x00e2, B:36:0x00e6, B:39:0x00f9, B:41:0x00fd, B:42:0x0108, B:44:0x010c, B:45:0x0117, B:47:0x0133, B:48:0x013f, B:50:0x0145, B:52:0x014b, B:38:0x00ea), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd A[Catch: all -> 0x016a, Exception -> 0x016e, TryCatch #11 {Exception -> 0x016e, all -> 0x016a, blocks: (B:29:0x0097, B:31:0x00d7, B:32:0x00de, B:34:0x00e2, B:36:0x00e6, B:39:0x00f9, B:41:0x00fd, B:42:0x0108, B:44:0x010c, B:45:0x0117, B:47:0x0133, B:48:0x013f, B:50:0x0145, B:52:0x014b, B:38:0x00ea), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x010c A[Catch: all -> 0x016a, Exception -> 0x016e, TryCatch #11 {Exception -> 0x016e, all -> 0x016a, blocks: (B:29:0x0097, B:31:0x00d7, B:32:0x00de, B:34:0x00e2, B:36:0x00e6, B:39:0x00f9, B:41:0x00fd, B:42:0x0108, B:44:0x010c, B:45:0x0117, B:47:0x0133, B:48:0x013f, B:50:0x0145, B:52:0x014b, B:38:0x00ea), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0133 A[Catch: all -> 0x016a, Exception -> 0x016e, TryCatch #11 {Exception -> 0x016e, all -> 0x016a, blocks: (B:29:0x0097, B:31:0x00d7, B:32:0x00de, B:34:0x00e2, B:36:0x00e6, B:39:0x00f9, B:41:0x00fd, B:42:0x0108, B:44:0x010c, B:45:0x0117, B:47:0x0133, B:48:0x013f, B:50:0x0145, B:52:0x014b, B:38:0x00ea), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public void a(Thread thread, Throwable th) throws Throwable {
        File file;
        String string;
        String strA;
        Throwable th2;
        ?? r8;
        RandomAccessFile randomAccessFile;
        int i2;
        Map<String, Object> dynamicProperty;
        JSONObject jSONObjectA;
        Object obj;
        Date date = new Date();
        ?? r9 = 0;
        r9 = 0;
        r9 = 0;
        try {
            file = new File(String.format(Locale.US, "%s/%s_%020d_%s__%s%s", CrashAnalysis.getCrashPath(), f2084c, Long.valueOf(this.f2090g.getTime() * 1000), com.xiaomi.onetrack.util.b.a(com.xiaomi.onetrack.f.a.b()), com.xiaomi.onetrack.f.a.e(), f2085d));
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (Exception e2) {
                e = e2;
                com.xiaomi.onetrack.util.q.b(f2083a, "JavaCrashHandler createLogFile failed", e);
            }
        } catch (Exception e3) {
            e = e3;
            file = null;
        }
        try {
            try {
                try {
                    StringWriter stringWriter = new StringWriter();
                    try {
                        th.printStackTrace(new PrintWriter(stringWriter));
                        string = stringWriter.toString();
                        try {
                            strA = a(date, thread, string);
                        } catch (Exception e4) {
                            e = e4;
                            com.xiaomi.onetrack.util.q.b(f2083a, "JavaCrashHandler getEmergency failed", e);
                            strA = null;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        string = null;
                        com.xiaomi.onetrack.util.q.b(f2083a, "JavaCrashHandler getEmergency failed", e);
                        strA = null;
                        if (file != null) {
                            return;
                        }
                        try {
                            randomAccessFile = new RandomAccessFile(file, "rws");
                            try {
                                randomAccessFile.write((f2086e + CrashAnalysis.calculateJavaDigest(string) + "\n\n").getBytes("UTF-8"));
                                randomAccessFile.write((f2087f + th.toString() + "\n\n").getBytes("UTF-8"));
                                if (strA != null) {
                                    randomAccessFile.write(strA.getBytes("UTF-8"));
                                }
                                i2 = this.f2094l;
                                if (i2 <= 0) {
                                    randomAccessFile.write(com.xiaomi.onetrack.util.b.a(i2, this.f2092j, this.f2093k).getBytes("UTF-8"));
                                } else {
                                    randomAccessFile.write(com.xiaomi.onetrack.util.b.a(i2, this.f2092j, this.f2093k).getBytes("UTF-8"));
                                }
                                if (this.f2095m) {
                                    randomAccessFile.write(com.xiaomi.onetrack.util.b.f().getBytes("UTF-8"));
                                }
                                if (this.f2096n) {
                                    randomAccessFile.write(com.xiaomi.onetrack.util.b.e().getBytes("UTF-8"));
                                }
                                randomAccessFile.write(com.xiaomi.onetrack.util.b.d().getBytes("UTF-8"));
                                randomAccessFile.write("foreground:\nyes\n\n".getBytes("UTF-8"));
                                dynamicProperty = this.f2091i.b() != null ? this.f2091i.b().getDynamicProperty("onetrack_bug_report") : null;
                                jSONObjectA = com.xiaomi.onetrack.util.s.a(dynamicProperty, false);
                                obj = dynamicProperty;
                                if (jSONObjectA != null) {
                                    obj = dynamicProperty;
                                    StringBuilder sb = new StringBuilder();
                                    String str = com.xiaomi.onetrack.util.b.f2531l;
                                    sb.append(com.xiaomi.onetrack.util.b.f2531l);
                                    sb.append(jSONObjectA);
                                    sb.append("\n\n");
                                    randomAccessFile.write(sb.toString().getBytes("UTF-8"));
                                    obj = str;
                                }
                                obj = dynamicProperty;
                                randomAccessFile.close();
                                r9 = obj;
                            } catch (Exception e6) {
                                e = e6;
                                r9 = randomAccessFile;
                                com.xiaomi.onetrack.util.q.b(f2083a, "JavaCrashHandler write log file failed", e);
                                if (r9 != 0) {
                                    r9.close();
                                    r9 = r9;
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                r8 = randomAccessFile;
                                if (r8 != 0) {
                                    try {
                                        r8.close();
                                        throw th2;
                                    } catch (Exception e7) {
                                        com.xiaomi.onetrack.util.q.b(f2083a, "JavaCrashHandler close RandomAccessFile failed", e7);
                                        throw th2;
                                    }
                                }
                                throw th2;
                            }
                        } catch (Exception e8) {
                            e = e8;
                        }
                    }
                } catch (Exception e9) {
                    e = e9;
                }
                if (file != null) {
                    return;
                }
                randomAccessFile = new RandomAccessFile(file, "rws");
                randomAccessFile.write((f2086e + CrashAnalysis.calculateJavaDigest(string) + "\n\n").getBytes("UTF-8"));
                randomAccessFile.write((f2087f + th.toString() + "\n\n").getBytes("UTF-8"));
                if (strA != null) {
                    randomAccessFile.write(strA.getBytes("UTF-8"));
                }
                i2 = this.f2094l;
                if (i2 <= 0 || this.f2092j > 0 || this.f2093k > 0) {
                    randomAccessFile.write(com.xiaomi.onetrack.util.b.a(i2, this.f2092j, this.f2093k).getBytes("UTF-8"));
                }
                if (this.f2095m) {
                    randomAccessFile.write(com.xiaomi.onetrack.util.b.f().getBytes("UTF-8"));
                }
                if (this.f2096n) {
                    randomAccessFile.write(com.xiaomi.onetrack.util.b.e().getBytes("UTF-8"));
                }
                randomAccessFile.write(com.xiaomi.onetrack.util.b.d().getBytes("UTF-8"));
                randomAccessFile.write("foreground:\nyes\n\n".getBytes("UTF-8"));
                if (this.f2091i.b() != null) {
                }
                jSONObjectA = com.xiaomi.onetrack.util.s.a(dynamicProperty, false);
                obj = dynamicProperty;
                if (jSONObjectA != null && jSONObjectA.length() != 0) {
                    obj = dynamicProperty;
                    StringBuilder sb2 = new StringBuilder();
                    String str2 = com.xiaomi.onetrack.util.b.f2531l;
                    sb2.append(com.xiaomi.onetrack.util.b.f2531l);
                    sb2.append(jSONObjectA);
                    sb2.append("\n\n");
                    randomAccessFile.write(sb2.toString().getBytes("UTF-8"));
                    obj = str2;
                }
                obj = dynamicProperty;
                randomAccessFile.close();
                r9 = obj;
            } catch (Exception e10) {
                com.xiaomi.onetrack.util.q.b(f2083a, "JavaCrashHandler close RandomAccessFile failed", e10);
            }
        } catch (Throwable th4) {
            th2 = th4;
            r8 = r9;
        }
    }

    private String a(Date date, Thread thread, String str) {
        return com.xiaomi.onetrack.util.b.a(this.f2090g, date, "java", com.xiaomi.onetrack.f.a.e(), com.xiaomi.onetrack.util.b.a(com.xiaomi.onetrack.f.a.b())) + "pid: " + Process.myPid() + ", tid: " + Process.myTid() + ", name: " + thread.getName() + "  >>> " + com.xiaomi.onetrack.f.a.e() + " <<<\n\njava stacktrace:\n" + str + "\n";
    }
}
