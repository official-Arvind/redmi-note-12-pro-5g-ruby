package com.xiaomi.joyose.utils;

import android.content.Context;
import android.system.ErrnoException;
import android.system.Os;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f1694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f1696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f1697d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f1698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f1700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f1701d;

        public a(String str, int i2, int i3, long j2) {
            this.f1698a = str;
            this.f1699b = i2;
            StringBuilder sb = new StringBuilder();
            boolean z2 = (i3 & 1) == 1;
            int i4 = (i3 >> 1) << 1;
            if (i4 == 2) {
                sb.append("frc frame insert");
            } else if (i4 == 4) {
                sb.append("iris frame insert");
            } else if (i4 == 6) {
                sb.append("frame insert and super resolution");
            } else if (i4 == 8) {
                sb.append("dynamic fps based pid");
            } else if (i4 == 10) {
                sb.append("dynamic fps based power");
            } else if (i4 == 12) {
                sb.append("dynamic fps base thermal");
            } else if (i4 == 14) {
                sb.append("dynamic fps in cgame");
            } else if (i4 == 16) {
                sb.append("excellent fps controller");
            }
            if (z2) {
                sb.append("(clear)");
            }
            this.f1700c = sb.toString();
            this.f1701d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j2));
        }

        public String toString() {
            return "MiDFState{gameName='" + this.f1698a + "', dfps=" + this.f1699b + ", reasonStr='" + this.f1700c + "', writeTimestamp='" + this.f1701d + "'}";
        }
    }

    public static a a() {
        String str = f1695b;
        if (str == null) {
            return null;
        }
        return new a(str, f1694a, f1696c, f1697d);
    }

    public static int b(Context context, String str) {
        String str2;
        if (x.j(context, "CALCULATE_TARGET_FPS_" + str)) {
            str2 = "CALCULATE_TARGET_FPS_" + str;
        } else {
            str2 = "TARGET_FPS_" + str;
        }
        return Integer.parseInt(x.h(context, str2, "60"));
    }

    public static float c(Context context) {
        String strT = k0.c.n(context).t();
        float f2 = 10000.0f;
        try {
            if (strT != null) {
                f2 = Float.parseFloat(strT.trim());
            } else {
                v0.b.c("SmartPhoneTag_MiDFUtils", "virtualThermal is NULL");
            }
        } catch (NumberFormatException e2) {
            v0.b.c("SmartPhoneTag_MiDFUtils", "virtualThermal parseFloat error, " + e2.getMessage());
        }
        return f2 / 1000.0f;
    }

    public static int d() {
        String[] strArrSplit;
        String strH = j.h("/data/system/mcd/df");
        if (strH == null || (strArrSplit = strH.split(" ")) == null) {
            return -1;
        }
        try {
            if (strArrSplit.length == 2) {
                return (int) Float.parseFloat(strArrSplit[1]);
            }
            return -1;
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiDFUtils", "readFpsInFile Exception, " + e2.getMessage());
            return -1;
        }
    }

    public static void e() {
        File file = new File("/data/system/mcd/df");
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0088 -> B:39:0x008b). Please report as a decompilation issue!!! */
    public static void f(Context context, String str, float f2, int i2) throws Throwable {
        com.xiaomi.joyose.smartop.gamebooster.control.b bVarA;
        boolean zG4 = c0.b0.r2(context).g4();
        ?? r2 = 0;
        com.xiaomi.joyose.smartop.gamebooster.control.b bVar = null;
        OutputStreamWriter outputStreamWriter = null;
        OutputStreamWriter outputStreamWriter2 = null;
        r2 = 0;
        try {
            try {
                try {
                    OutputStreamWriter outputStreamWriter3 = new OutputStreamWriter(new FileOutputStream("/data/system/mcd/df", false), "UTF-8");
                    try {
                        if (str != null) {
                            outputStreamWriter3.write(str + " " + f2);
                            int i3 = (int) f2;
                            p0.q.a(context).b(str, i3, 1);
                            bVarA = com.xiaomi.joyose.smartop.gamebooster.control.b.a(context);
                            bVarA.b(str, f2);
                            if (zG4) {
                                bVar = bVarA;
                                i.m(context, str, i3);
                                bVar = bVarA;
                            }
                        } else {
                            outputStreamWriter3.write("");
                        }
                        bVar = bVarA;
                        outputStreamWriter3.flush();
                        outputStreamWriter3.close();
                        Os.chmod("/data/system/mcd/df", 438);
                        f1694a = (int) f2;
                        f1695b = str;
                        f1696c = i2;
                        f1697d = System.currentTimeMillis();
                        outputStreamWriter3.close();
                        r2 = bVar;
                    } catch (ErrnoException e2) {
                        e = e2;
                        outputStreamWriter = outputStreamWriter3;
                        e.printStackTrace();
                        r2 = outputStreamWriter;
                        if (outputStreamWriter != null) {
                            outputStreamWriter.close();
                            r2 = outputStreamWriter;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        outputStreamWriter2 = outputStreamWriter3;
                        e.printStackTrace();
                        r2 = outputStreamWriter2;
                        if (outputStreamWriter2 != null) {
                            outputStreamWriter2.close();
                            r2 = outputStreamWriter2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r2 = outputStreamWriter3;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (ErrnoException e5) {
                e = e5;
            } catch (IOException e6) {
                e = e6;
            }
        } catch (IOException e7) {
            e7.printStackTrace();
            r2 = r2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static void g(Context context, String str, int i2, int i3) {
        boolean zG4 = c0.b0.r2(context).g4();
        ?? r2 = 0;
        com.xiaomi.joyose.smartop.gamebooster.control.b bVar = null;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        try {
            try {
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream("/data/system/mcd/df", false), "UTF-8");
                    try {
                        if (str != null) {
                            outputStreamWriter.write(str + " " + i2);
                            p0.q.a(context).b(str, i2, 1);
                            com.xiaomi.joyose.smartop.gamebooster.control.b bVarA = com.xiaomi.joyose.smartop.gamebooster.control.b.a(context);
                            bVarA.b(str, (float) i2);
                            if (zG4) {
                                i.m(context, str, i2);
                            }
                            bVar = bVarA;
                            if (c0.b0.r2(context).v3()) {
                                s0.d.d(str, i2);
                                bVar = bVarA;
                            }
                        } else {
                            outputStreamWriter.write("");
                        }
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                        Os.chmod("/data/system/mcd/df", 438);
                        f1694a = i2;
                        f1695b = str;
                        f1696c = i3;
                        f1697d = System.currentTimeMillis();
                        outputStreamWriter.close();
                        r2 = bVar;
                    } catch (ErrnoException e2) {
                        e = e2;
                        r2 = outputStreamWriter;
                        e.printStackTrace();
                        if (r2 != 0) {
                            r2.close();
                            r2 = r2;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        r2 = outputStreamWriter;
                        e.printStackTrace();
                        if (r2 != 0) {
                            r2.close();
                            r2 = r2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r2 = outputStreamWriter;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            } catch (ErrnoException e6) {
                e = e6;
            } catch (IOException e7) {
                e = e7;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
