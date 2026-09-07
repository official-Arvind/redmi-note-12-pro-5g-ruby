package com.xiaomi.onetrack;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.m;
import com.xiaomi.onetrack.d.d;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.ad;
import com.xiaomi.onetrack.util.b;
import com.xiaomi.onetrack.util.l;
import com.xiaomi.onetrack.util.q;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CrashAnalysis {
    public static final String ANR_CRASH = "anr";
    public static final String JAVA_CRASH = "java";
    public static final String NATIVE_CRASH = "native";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1761a = "CrashAnalysis";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1762b = "backtrace feature id:\n\t";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1763c = "error reason:\n\t";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1764d = "Crash time: '";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f1765e = ".xcrash";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f1766f = 604800000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f1767g = 256000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f1768h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f1769i = 20;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f1770j = "@[0-9a-fA-F]{1,10}";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f1771k = "\\$[0-9a-fA-F]{1,10}@[0-9a-fA-F]{1,10}";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f1772l = "0x[0-9a-fA-F]{1,10}";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f1773m = "\\d+[B,KB,MB]*";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f1774n = "((java:)|(length=)|(index=)|(Index:)|(Size:))\\d+";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f1775o = 20;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final boolean f1776p = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile CrashAnalysis f1777s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final FileProcessor[] f1778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m f1779r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f1780t;

    private CrashAnalysis(Context context, m mVar) {
        try {
            Object objNewInstance = Class.forName("xcrash.XCrash$InitParameters").getConstructor(new Class[0]).newInstance(new Object[0]);
            Boolean bool = Boolean.FALSE;
            a(objNewInstance, "setNativeDumpAllThreads", bool);
            a(objNewInstance, "setLogDir", getCrashPath());
            a(objNewInstance, "setNativeDumpMap", bool);
            a(objNewInstance, "setNativeDumpFds", bool);
            a(objNewInstance, "setJavaDumpAllThreads", bool);
            Class.forName("xcrash.XCrash").getDeclaredMethod("init", Context.class, objNewInstance.getClass()).invoke(null, context.getApplicationContext(), objNewInstance);
            q.a(f1761a, "XCrash init success");
            this.f1780t = true;
        } catch (Throwable th) {
            q.c(f1761a, "XCrash init failed: ", th);
        }
        this.f1779r = mVar;
        this.f1778q = new FileProcessor[]{new FileProcessor("java"), new FileProcessor(ANR_CRASH), new FileProcessor(NATIVE_CRASH)};
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str, String str2) {
        String strB;
        int iIndexOf;
        int iIndexOf2;
        if (TextUtils.isEmpty(str)) {
            return "uncategoried";
        }
        try {
            if (str2.equals(ANR_CRASH)) {
                int iIndexOf3 = str.indexOf(" tid=1 ");
                if (iIndexOf3 == -1 || (iIndexOf = str.indexOf("\n  at ", iIndexOf3)) == -1 || (iIndexOf2 = str.indexOf(10, iIndexOf + 6)) == -1) {
                    return "uncategoried";
                }
                strB = str.substring(iIndexOf + 2, iIndexOf2);
            } else {
                int iIndexOf4 = str.indexOf(f1763c);
                if (iIndexOf4 != -1) {
                    int i2 = iIndexOf4 + 15;
                    int iIndexOf5 = str.indexOf("\n\n", i2);
                    if (iIndexOf5 == -1) {
                        return "uncategoried";
                    }
                    strB = str.substring(i2, iIndexOf5);
                } else {
                    if (!str2.equals(NATIVE_CRASH)) {
                        return "uncategoried";
                    }
                    strB = b.b(str);
                    if (TextUtils.isEmpty(strB)) {
                        return "uncategoried";
                    }
                }
            }
            return strB;
        } catch (Exception e2) {
            q.b(f1761a, "getErrorReasonString error: " + e2.toString());
            return "uncategoried";
        }
    }

    public static String calculateJavaDigest(String str) {
        String[] strArrSplit = str.replaceAll("\\t", "").split("\\n");
        StringBuilder sb = new StringBuilder();
        int iMin = Math.min(strArrSplit.length, 20);
        for (int i2 = 0; i2 < iMin; i2++) {
            strArrSplit[i2] = strArrSplit[i2].replaceAll(f1774n, "$1XX").replaceAll("\\$[0-9a-fA-F]{1,10}@[0-9a-fA-F]{1,10}|@[0-9a-fA-F]{1,10}|0x[0-9a-fA-F]{1,10}", "XX").replaceAll(f1773m, "");
        }
        for (int i3 = 0; i3 < iMin && (!strArrSplit[i3].contains("...") || !strArrSplit[i3].contains("more")); i3++) {
            sb.append(strArrSplit[i3]);
            sb.append('\n');
        }
        return d.h(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, String str2) {
        int i2;
        int iIndexOf;
        String strSubstring;
        int iIndexOf2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            if (str2.equals(ANR_CRASH)) {
                int iIndexOf3 = str.indexOf(" tid=1 ");
                if (iIndexOf3 == -1 || (iIndexOf2 = str.indexOf("\n\n", iIndexOf3)) == -1) {
                    return "";
                }
                strSubstring = calculateJavaDigest(str.substring(iIndexOf3, iIndexOf2));
            } else {
                int iIndexOf4 = str.indexOf(f1762b);
                if (iIndexOf4 == -1 || (iIndexOf = str.indexOf("\n\n", (i2 = iIndexOf4 + 23))) == -1) {
                    return "";
                }
                strSubstring = str.substring(i2, iIndexOf);
            }
            return strSubstring;
        } catch (Exception e2) {
            q.b(f1761a, "calculateFeatureId error: " + e2.toString());
            return "";
        }
    }

    private void e() throws Throwable {
        for (FileProcessor fileProcessor : this.f1778q) {
            fileProcessor.a();
        }
    }

    public static String getCrashPath() {
        return l.a();
    }

    public static CrashAnalysis getInstance(Context context, m mVar) {
        if (f1777s == null) {
            synchronized (CrashAnalysis.class) {
                if (f1777s == null) {
                    f1777s = new CrashAnalysis(context, mVar);
                }
            }
        }
        return f1777s;
    }

    public boolean isSupport() {
        return this.f1780t;
    }

    private class FileProcessor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<File> f1782a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f1783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f1784c;

        FileProcessor(String str) {
            this.f1784c = str;
            this.f1783b = str + CrashAnalysis.f1765e;
        }

        boolean a(File file) {
            if (!file.getName().contains(this.f1783b)) {
                return false;
            }
            this.f1782a.add(file);
            return true;
        }

        private String a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split("__");
            if (strArrSplit.length != 2) {
                return null;
            }
            String[] strArrSplit2 = strArrSplit[0].split("_");
            if (strArrSplit2.length == 3) {
                return strArrSplit2[2];
            }
            return null;
        }

        void a() throws Throwable {
            for (int i2 = 0; i2 < this.f1782a.size(); i2++) {
                String absolutePath = this.f1782a.get(i2).getAbsoluteFile().getAbsolutePath();
                String strA = a(absolutePath);
                String[] strArrA = l.a(absolutePath, CrashAnalysis.f1767g);
                q.a(CrashAnalysis.f1761a, "crash content size: " + strArrA[1].length());
                if (!TextUtils.isEmpty(strArrA[1]) && CrashAnalysis.this.f1779r != null) {
                    String strD = CrashAnalysis.d(strArrA[1], this.f1784c);
                    String strC = CrashAnalysis.c(strArrA[1], this.f1784c);
                    long jD = CrashAnalysis.d(strArrA[1]);
                    Map<String, Object> mapC = CrashAnalysis.c(strArrA[0]);
                    q.a(CrashAnalysis.f1761a, "fileName: " + absolutePath);
                    q.a(CrashAnalysis.f1761a, "feature id: " + strD);
                    q.a(CrashAnalysis.f1761a, "error: " + strC);
                    q.a(CrashAnalysis.f1761a, "crashTimeStamp: " + jD);
                    StringBuilder sb = new StringBuilder();
                    sb.append("dynamicCommonProperty: ");
                    sb.append(mapC == null ? "" : mapC.toString());
                    q.a(CrashAnalysis.f1761a, sb.toString());
                    CrashAnalysis.this.f1779r.a(strArrA[1], strC, this.f1784c, strA, strD, jD, mapC);
                    l.a(new File(absolutePath));
                    q.a(CrashAnalysis.f1761a, "remove reported crash file");
                }
            }
        }
    }

    private long b() {
        long jC = ab.c();
        if (jC == 0) {
            q.a(f1761a, "no ticket data found, return max count");
            return 10L;
        }
        long jB = ad.b();
        if (jC / 100 != jB) {
            q.a(f1761a, "no today's ticket, return max count");
            return 10L;
        }
        long j2 = jC - (jB * 100);
        q.a(f1761a, "today's remain ticket is " + j2);
        return j2;
    }

    static void a(Context context) {
        try {
            com.xiaomi.onetrack.f.a.a(context.getApplicationContext());
            Class.forName("xcrash.XCrash").getDeclaredMethod("initHooker", Context.class, String.class).invoke(null, context.getApplicationContext(), getCrashPath());
            q.a(f1761a, "registerHook succeeded");
        } catch (Throwable th) {
            q.c(f1761a, "registerHook failed: ", th);
        }
    }

    private void a() {
        try {
            if (d()) {
                e();
            } else {
                q.a(f1761a, "no crash file found");
            }
        } catch (Throwable th) {
            q.b(f1761a, "processCrash error: ", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long d(String str) {
        int i2;
        int iIndexOf;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            int iIndexOf2 = str.indexOf(f1764d);
            if (iIndexOf2 == -1 || (iIndexOf = str.indexOf("'\n", (i2 = iIndexOf2 + 13))) == -1) {
                return 0L;
            }
            return b.a(str.substring(i2, iIndexOf));
        } catch (Exception e2) {
            q.b(f1761a, "getCrashTimeStamp error: " + e2.toString());
            return 0L;
        }
    }

    private void a(Object obj, String str, Object obj2) throws IllegalAccessException, InvocationTargetException {
        obj.getClass().getDeclaredMethod(str, obj2.getClass() == Boolean.class ? Boolean.TYPE : obj2.getClass()).invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> c(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str.substring(1));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.opt(next));
                }
            } catch (Exception e2) {
                q.b(f1761a, "getDynamicCommonProperty error：", e2);
            }
        }
        return map;
    }

    private boolean d() {
        boolean z2;
        Iterator<File> it;
        List<File> listC = c();
        long jB = b();
        if (listC == null || listC.size() <= 0) {
            z2 = false;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jB2 = ab.b();
            long j2 = 604800000;
            if (jB2 > jCurrentTimeMillis) {
                jB2 = jCurrentTimeMillis - 604800000;
            }
            Iterator<File> it2 = listC.iterator();
            long j3 = 0;
            long j4 = 0;
            boolean z3 = false;
            while (it2.hasNext()) {
                File next = it2.next();
                long jLastModified = next.lastModified();
                if (jLastModified < jCurrentTimeMillis - j2 || jLastModified > jCurrentTimeMillis) {
                    it = it2;
                    q.a(f1761a, "remove obsolete crash files: " + next.getName());
                    l.a(next);
                } else {
                    if (jLastModified <= jB2) {
                        q.a(f1761a, "found already reported crash file, ignore");
                    } else if (jB > j3) {
                        FileProcessor[] fileProcessorArr = this.f1778q;
                        int length = fileProcessorArr.length;
                        int i2 = 0;
                        while (i2 < length) {
                            Iterator<File> it3 = it2;
                            if (fileProcessorArr[i2].a(next)) {
                                q.a(f1761a, "find crash file:" + next.getName());
                                jB--;
                                if (j4 < jLastModified) {
                                    j4 = jLastModified;
                                }
                                z3 = true;
                            }
                            i2++;
                            it2 = it3;
                        }
                    }
                    it = it2;
                }
                it2 = it;
                j2 = 604800000;
                j3 = 0;
            }
            if (j4 > j3) {
                ab.c(j4);
            }
            z2 = z3;
        }
        if (z2) {
            a(jB);
        }
        return z2;
    }

    private void a(long j2) {
        ab.d((ad.b() * 100) + j2);
    }

    private List<File> c() {
        File[] fileArrListFiles = new File(getCrashPath()).listFiles();
        if (fileArrListFiles == null) {
            q.a(f1761a, "this path does not denote a directory, or if an I/O error occurs.");
            return null;
        }
        List<File> listAsList = Arrays.asList(fileArrListFiles);
        Collections.sort(listAsList, new Comparator<File>() { // from class: com.xiaomi.onetrack.CrashAnalysis.1
            @Override // java.util.Comparator
            public int compare(File file, File file2) {
                return (int) (file.lastModified() - file2.lastModified());
            }
        });
        int size = listAsList.size();
        if (size <= 20) {
            return listAsList;
        }
        int i2 = size - 20;
        for (int i3 = 0; i3 < i2; i3++) {
            l.a(listAsList.get(i3));
        }
        return listAsList.subList(i2, size);
    }
}
