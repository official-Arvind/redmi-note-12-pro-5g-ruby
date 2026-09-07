package com.xiaomi.onetrack.c;

import com.ot.pubsub.util.v;
import com.xiaomi.onetrack.OneTrack;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f2265a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f2266b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f2267c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f2268d = "eventName";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2269e = "data";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2270f = "NetworkAccessManager";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2271g = "networkAccess";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f2272h = "onetrack_netaccess_%s";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f2274j = 10485760;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static SimpleDateFormat f2273i = new SimpleDateFormat(v.f906g);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f2275k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f2276l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile boolean f2277m = false;

    public static boolean a() {
        return f2275k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void c(String str, String str2) {
        File file = new File(e(), String.format(f2272h, f2273i.format(new Date())));
        try {
            if (!file.exists()) {
                if (file.getParentFile().exists()) {
                    file.createNewFile();
                } else {
                    new File(file.getParentFile().getAbsolutePath()).mkdirs();
                    file.createNewFile();
                }
                a(file, str, str2);
                com.xiaomi.onetrack.util.q.a(f2270f, "cache file size: " + file.length() + " bytes");
            } else if (file.length() < f2274j) {
                a(file, str, str2);
                com.xiaomi.onetrack.util.q.a(f2270f, "cache file size: " + file.length() + " bytes");
            } else {
                com.xiaomi.onetrack.util.q.a(f2270f, "cache file reach max size, ignore!");
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2270f, "cta doSaveData error: " + e2.getMessage());
        }
    }

    private static String e() {
        return com.xiaomi.onetrack.f.a.a().getFilesDir().getAbsolutePath() + File.separator + f2271g;
    }

    public static void a(boolean z2) {
        f2275k = z2;
    }

    public static boolean b() {
        return !new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ".ot_net_disallowed").exists();
    }

    public static boolean d() {
        return !f2277m && f2276l;
    }

    public static void a(String str, String str2) {
        com.xiaomi.onetrack.util.i.a(new j(str, str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.FileWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private static void a(File file, String str, String str2) throws Throwable {
        BufferedWriter bufferedWriter = null;
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventName", str);
                jSONObject.put("data", (Object) str2);
                byte[] bArrA = c.a(jSONObject.toString());
                str2 = new FileWriter(file, true);
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(str2);
                    try {
                        bufferedWriter2.write(com.xiaomi.onetrack.d.c.a(bArrA));
                        bufferedWriter2.newLine();
                        f2276l = true;
                        com.xiaomi.onetrack.util.n.a(bufferedWriter2);
                        str2 = str2;
                    } catch (Exception e2) {
                        e = e2;
                        bufferedWriter = bufferedWriter2;
                        com.xiaomi.onetrack.util.q.b(f2270f, "writeData error: " + e.getMessage());
                        com.xiaomi.onetrack.util.n.a(bufferedWriter);
                        str2 = str2;
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        com.xiaomi.onetrack.util.n.a(bufferedWriter);
                        com.xiaomi.onetrack.util.n.a((Closeable) str2);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
            str2 = 0;
        } catch (Throwable th3) {
            th = th3;
            str2 = 0;
        }
        com.xiaomi.onetrack.util.n.a((Closeable) str2);
    }

    public static void b(boolean z2) {
        File file = new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ".ot_net_allowed");
        File file2 = new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ".ot_net_disallowed");
        try {
            if (z2) {
                file.createNewFile();
                if (file2.exists()) {
                    file2.delete();
                }
            } else {
                file2.createNewFile();
                if (file.exists()) {
                    file.delete();
                }
            }
        } catch (IOException e2) {
            com.xiaomi.onetrack.util.q.b(f2270f, "setNetworkAccessStateEnabled: " + z2 + "failed ", e2);
        }
    }

    public static synchronized void c(boolean z2) {
        try {
            File file = new File(e());
            if (file.exists() && file.isDirectory()) {
                String str = String.format(f2272h, f2273i.format(new Date()));
                File[] fileArrListFiles = file.listFiles();
                for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
                    if (fileArrListFiles[i2].isFile() && (z2 || !fileArrListFiles[i2].getName().equalsIgnoreCase(str))) {
                        fileArrListFiles[i2].delete();
                    }
                }
                if (file.listFiles().length == 0) {
                    f2276l = false;
                }
                return;
            }
            f2276l = false;
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2270f, "cta removeObsoleteEvent error: " + e2.getMessage());
        }
    }

    public static synchronized void a(com.xiaomi.onetrack.api.j jVar) {
        if (d()) {
            if (jVar != null && b() && !OneTrack.isDisable()) {
                f2277m = true;
                com.xiaomi.onetrack.util.i.a(new k(jVar));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    public static synchronized List<JSONObject> c() {
        Exception e2;
        BufferedReader bufferedReader;
        FileReader fileReader = null;
        File file = new File(e(), String.format(f2272h, f2273i.format(new Date())));
        ?? r4 = 0;
        r4 = 0;
        if (!file.exists()) {
            return null;
        }
        try {
            List<JSONObject> arrayList = new ArrayList<>();
            try {
                fileReader = new FileReader(file);
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            arrayList.add(new JSONObject(c.a(com.xiaomi.onetrack.d.c.a(line))));
                        } catch (Exception e3) {
                            e2 = e3;
                            com.xiaomi.onetrack.util.q.b(f2270f, "cta getCacheData error: " + e2.getMessage());
                            com.xiaomi.onetrack.util.n.a(bufferedReader);
                        }
                    }
                    com.xiaomi.onetrack.util.n.a(bufferedReader);
                } catch (Exception e4) {
                    e2 = e4;
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                    com.xiaomi.onetrack.util.n.a((Closeable) r4);
                    com.xiaomi.onetrack.util.n.a(fileReader);
                    throw th;
                }
            } catch (Exception e5) {
                fileReader = null;
                e2 = e5;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                fileReader = null;
            }
            com.xiaomi.onetrack.util.n.a(fileReader);
            if (arrayList.size() > 200) {
                arrayList = arrayList.subList(arrayList.size() - com.ot.pubsub.i.a.f691a, arrayList.size());
            }
            if (arrayList.size() > 0) {
                f2276l = true;
            }
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            r4 = file;
        }
    }
}
