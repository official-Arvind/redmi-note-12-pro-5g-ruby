package com.xiaomi.joyose.utils;

import android.content.Context;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.MessageFormat;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int[] f1655a = {0, 4, 7};

    public static String a(String str) throws Throwable {
        String strK = k(str);
        if (!"error".equals(strK)) {
            return strK;
        }
        return b(new String[]{"sh", "-c", "cat " + str});
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        r0.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.lang.String[] r6) {
        /*
            java.lang.String r0 = "\n"
            java.lang.String r1 = "error"
            int r2 = r6.length
            r3 = 0
        L6:
            if (r3 >= r2) goto Ld
            r4 = r6[r3]
            int r3 = r3 + 1
            goto L6
        Ld:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            java.lang.Process r6 = r3.exec(r6)     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            java.io.InputStream r5 = r6.getInputStream()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            r4.<init>(r5)     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            r3.<init>(r4)     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
        L28:
            java.lang.String r4 = r3.readLine()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40
            if (r4 == 0) goto L35
            r2.append(r4)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40
            r2.append(r0)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40
            goto L28
        L35:
            r3.close()     // Catch: java.io.IOException -> L39 java.lang.Exception -> L97 java.lang.InterruptedException -> L98
            goto L50
        L39:
            r0 = move-exception
        L3a:
            r0.printStackTrace()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            goto L50
        L3e:
            r6 = move-exception
            goto L8e
        L40:
            r4 = move-exception
            r2.append(r1)     // Catch: java.lang.Throwable -> L3e
            r2.append(r0)     // Catch: java.lang.Throwable -> L3e
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L3e
            r3.close()     // Catch: java.io.IOException -> L4e java.lang.Exception -> L97 java.lang.InterruptedException -> L98
            goto L50
        L4e:
            r0 = move-exception
            goto L3a
        L50:
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            java.io.InputStream r4 = r6.getErrorStream()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            r3.<init>(r4)     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            r0.<init>(r3)     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
        L5e:
            java.lang.String r3 = r0.readLine()     // Catch: java.lang.Throwable -> L6e java.io.IOException -> L78
            if (r3 == 0) goto L65
            goto L5e
        L65:
            r0.close()     // Catch: java.io.IOException -> L69 java.lang.Exception -> L97 java.lang.InterruptedException -> L98
            goto L7e
        L69:
            r0 = move-exception
        L6a:
            r0.printStackTrace()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            goto L7e
        L6e:
            r6 = move-exception
            r0.close()     // Catch: java.io.IOException -> L73 java.lang.Exception -> L97 java.lang.InterruptedException -> L98
            goto L77
        L73:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
        L77:
            throw r6     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
        L78:
            r0.close()     // Catch: java.io.IOException -> L7c java.lang.Exception -> L97 java.lang.InterruptedException -> L98
            goto L7e
        L7c:
            r0 = move-exception
            goto L6a
        L7e:
            int r6 = r6.waitFor()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            if (r6 != 0) goto L8d
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            java.lang.String r6 = r6.trim()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
            return r6
        L8d:
            return r1
        L8e:
            r3.close()     // Catch: java.io.IOException -> L92 java.lang.Exception -> L97 java.lang.InterruptedException -> L98
            goto L96
        L92:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
        L96:
            throw r6     // Catch: java.lang.Exception -> L97 java.lang.InterruptedException -> L98 java.io.IOException -> L9d
        L97:
            return r1
        L98:
            r6 = move-exception
            r6.printStackTrace()
            return r1
        L9d:
            r6 = move-exception
            r6.printStackTrace()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.joyose.utils.h.b(java.lang.String[]):java.lang.String");
    }

    public static String[] c(Context context) throws Throwable {
        String strB = k0.c.n(context).b("/sys/module/migt/parameters/glk_maxfreq");
        if (strB == null) {
            return null;
        }
        return strB.split(",");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    public static int[] d() {
        int i2;
        String strH = j.h("/sys/devices/system/cpu/present");
        if (strH != null) {
            String[] strArrSplit = strH.split("-");
            if (strArrSplit.length == 2 && strArrSplit[1].matches("[0-9]+")) {
                i2 = Integer.parseInt(strArrSplit[1]) + 1;
            } else {
                i2 = -1;
            }
        } else {
            i2 = -1;
        }
        String strH2 = j.h("/sys/devices/system/cpu/online");
        if (strH2 != null) {
            return j(strH2, i2);
        }
        return null;
    }

    public static List<String> e(Context context, int i2) throws Throwable {
        String strB = k0.c.n(context).b(MessageFormat.format("sys/devices/system/cpu/cpu{0}/cpufreq/scaling_available_frequencies", Integer.valueOf(i2)));
        if (strB == null) {
            return null;
        }
        return Arrays.asList(strB.split(" "));
    }

    public static String f(Context context, int i2) throws Throwable {
        String strB = k0.c.n(context).b(MessageFormat.format("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_cur_freq", Integer.valueOf(i2)));
        if (strB == null) {
            return null;
        }
        return strB;
    }

    public static String g(Context context, int i2) throws Throwable {
        String strB = k0.c.n(context).b(MessageFormat.format("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_max_freq", Integer.valueOf(i2)));
        if (strB == null) {
            return null;
        }
        return strB;
    }

    public static String h(Context context) {
        return k0.c.n(context).b("/proc/sys/walt/sched_asymcap_boost").trim();
    }

    public static String i(int i2) {
        return a(MessageFormat.format("/sys/devices/system/cpu/cpufreq/policy{0}/walt/target_loads", Integer.valueOf(i2)));
    }

    public static int[] j(String str, int i2) {
        int[] iArr = new int[i2];
        if (str != null && !str.equals("")) {
            for (String str2 : str.split(",")) {
                try {
                    String[] strArrSplit = str2.split("-");
                    if (strArrSplit.length == 1) {
                        iArr[Integer.parseInt(strArrSplit[0])] = 1;
                    } else if (strArrSplit.length == 2) {
                        for (int i3 = Integer.parseInt(strArrSplit[0]); i3 <= Integer.parseInt(strArrSplit[1]); i3++) {
                            iArr[i3] = 1;
                        }
                    } else {
                        v0.b.c("SmartPhoneTag_DCSUtils", "something error");
                    }
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
        }
        return iArr;
    }

    private static String k(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                }
                bufferedReader2.close();
                String strTrim = sb.toString().trim();
                try {
                    bufferedReader2.close();
                } catch (IOException unused) {
                }
                return strTrim;
            } catch (FileNotFoundException unused2) {
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return "error";
            } catch (IOException unused4) {
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused5) {
                    }
                }
                return "error";
            } catch (Exception unused6) {
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused7) {
                    }
                }
                return "error";
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused8) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused9) {
        } catch (IOException unused10) {
        } catch (Exception unused11) {
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
