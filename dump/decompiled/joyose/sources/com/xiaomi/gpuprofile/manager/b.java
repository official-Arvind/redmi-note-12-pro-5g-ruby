package com.xiaomi.gpuprofile.manager;

import android.content.Context;
import android.util.Log;
import c0.b0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final FilenameFilter f1004a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final FilenameFilter f1005b = new C0010b();

    class a implements FilenameFilter {
        a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith("-gpu");
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.gpuprofile.manager.b$b, reason: collision with other inner class name */
    class C0010b implements FilenameFilter {
        C0010b() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith("-cpu");
        }
    }

    public enum c {
        eProfileTypeCpu,
        eProfileTypeGpu
    }

    private static void a(Context context, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        InputStream inputStream = null;
        fileOutputStreamI = null;
        FileOutputStream fileOutputStreamI = null;
        InputStream inputStream2 = null;
        try {
            try {
                InputStream inputStreamC = m(str2) ? d.b.c(context, o(str2)) : d.c.g(str2);
                try {
                    fileOutputStreamI = d.c.i(str);
                    d.c.c(fileOutputStreamI, inputStreamC);
                    if (inputStreamC != null) {
                        try {
                            inputStreamC.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (fileOutputStreamI != null) {
                        fileOutputStreamI.close();
                    }
                } catch (IOException unused2) {
                    FileOutputStream fileOutputStream3 = fileOutputStreamI;
                    inputStream2 = inputStreamC;
                    fileOutputStream2 = fileOutputStream3;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (fileOutputStream2 == null) {
                    } else {
                        fileOutputStream2.close();
                    }
                } catch (Throwable th) {
                    FileOutputStream fileOutputStream4 = fileOutputStreamI;
                    inputStream = inputStreamC;
                    th = th;
                    fileOutputStream = fileOutputStream4;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (fileOutputStream == null) {
                        throw th;
                    }
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        throw th;
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } catch (IOException unused5) {
            fileOutputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }

    static boolean b(Context context, String str, String str2, FilenameFilter filenameFilter) {
        Log.d("ProfileManager", "extract from: [" + str2 + "]");
        Log.d("ProfileManager", "extract to: [" + str + "]");
        return m(str2) ? d.b.b(context, o(str2), str, filenameFilter) : d.c.a(str, str2, filenameFilter);
    }

    static List<String> c(Context context, c cVar) {
        ArrayList arrayList = new ArrayList();
        FilenameFilter filenameFilter = f1004a;
        if (cVar == c.eProfileTypeCpu) {
            filenameFilter = f1005b;
        }
        Iterator<String> it = n(context, k(context, null, true), filenameFilter).iterator();
        while (it.hasNext()) {
            arrayList.add(h(it.next()));
        }
        Iterator<String> it2 = n(context, k(context, null, false), filenameFilter).iterator();
        while (it2.hasNext()) {
            String strH = h(it2.next());
            if (!arrayList.contains(strH)) {
                arrayList.add(strH);
            }
        }
        v0.b.a("ProfileManager", "getAllPackages, " + arrayList);
        return arrayList;
    }

    private static String d(String str) {
        return str + "-gpu";
    }

    static InputStream e(Context context, String str) {
        return f(context, str, false);
    }

    static InputStream f(Context context, String str, boolean z2) {
        try {
            return z2 ? d.b.c(context, o(k(context, str, true))) : d.c.g(k(context, str, false));
        } catch (IOException unused) {
            return null;
        }
    }

    static OutputStream g(Context context, String str) {
        return d.c.i(j(context, str));
    }

    static String h(String str) {
        return str.substring(0, str.indexOf("-gpu"));
    }

    private static String i(Context context) {
        return j(context, null);
    }

    static String j(Context context, String str) {
        return k(context, str, false);
    }

    static String k(Context context, String str, boolean z2) {
        String str2;
        String str3;
        String strV3 = b0.r2(context).V3();
        if (z2) {
            if (strV3 == null || strV3.isEmpty()) {
                str3 = "";
            } else {
                str3 = strV3 + File.separator;
            }
            str2 = "asset://" + str3 + "profiles";
        } else {
            str2 = context.getApplicationInfo().deviceProtectedDataDir + File.separator + "profiles";
        }
        if (str == null) {
            return str2;
        }
        return str2 + File.separator + d(str);
    }

    static File[] l(Context context) {
        return d.c.h(i(context), f1004a);
    }

    private static boolean m(String str) {
        return str.startsWith("asset://");
    }

    private static List<String> n(Context context, String str, FilenameFilter filenameFilter) {
        return m(str) ? d.b.d(context, o(str), filenameFilter) : d.c.j(str, filenameFilter);
    }

    private static String o(String str) {
        return str.startsWith("asset://") ? str.substring(8) : str;
    }

    static void p(Context context, String str) throws Throwable {
        a(context, j(context, str), k(context, str, true));
    }
}
