package com.ot.pubsub.g;

import com.ot.pubsub.util.v;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f593a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f594b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f595c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f596d = "projectid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f597e = "topic";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f598f = "eventName";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f599g = "data";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f600h = "attributes";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f601i = "needGzipAndEncrypt";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f602j = "NetworkAccessManager";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f603k = "ot_pubsub";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f604l = "ot_pubsub_netaccess_%s";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static SimpleDateFormat f605m = new SimpleDateFormat(v.f906g);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile boolean f606n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile boolean f607o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f608p = true;

    public static boolean a() {
        return f608p;
    }

    private static String d() {
        return com.ot.pubsub.util.b.a().getFilesDir().getAbsolutePath() + File.separator + f603k;
    }

    public static void a(boolean z2) {
        f608p = z2;
    }

    public static synchronized void b(boolean z2) {
        try {
            File file = new File(d());
            if (file.exists() && file.isDirectory()) {
                String str = String.format(f604l, f605m.format(new Date()));
                File[] fileArrListFiles = file.listFiles();
                for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
                    if (fileArrListFiles[i2].isFile() && (z2 || !fileArrListFiles[i2].getName().equalsIgnoreCase(str))) {
                        fileArrListFiles[i2].delete();
                    }
                }
                if (file.listFiles().length == 0) {
                    f606n = false;
                }
                return;
            }
            f606n = false;
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f602j, "cta removeObsoleteEvent error: " + e2.toString());
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void c(String str, String str2, String str3, String str4, Map<String, String> map, boolean z2) {
        FileWriter fileWriter;
        File file = new File(d(), String.format(f604l, f605m.format(new Date())));
        BufferedWriter bufferedWriter = null;
        try {
            if (!file.exists()) {
                if (file.getParentFile().exists()) {
                    file.createNewFile();
                } else {
                    new File(file.getParentFile().getAbsolutePath()).mkdirs();
                    file.createNewFile();
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("projectid", str);
            jSONObject.put("topic", str2);
            jSONObject.put("eventName", str3);
            jSONObject.put("data", str4);
            jSONObject.put(f600h, com.ot.pubsub.util.c.a(map));
            jSONObject.put(f601i, z2);
            byte[] bArrA = c.a(jSONObject.toString());
            fileWriter = new FileWriter(file, true);
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.write(com.ot.pubsub.c.c.a(bArrA));
                        bufferedWriter2.newLine();
                        f606n = true;
                        com.ot.pubsub.util.i.a(bufferedWriter2);
                    } catch (Exception e2) {
                        e = e2;
                        bufferedWriter = bufferedWriter2;
                        com.ot.pubsub.util.j.b(f602j, "cta doSaveData error: " + e.toString());
                        e.printStackTrace();
                        com.ot.pubsub.util.i.a(bufferedWriter);
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        com.ot.pubsub.util.i.a(bufferedWriter);
                        com.ot.pubsub.util.i.a(fileWriter);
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
            fileWriter = null;
        } catch (Throwable th3) {
            th = th3;
            fileWriter = null;
        }
        com.ot.pubsub.util.i.a(fileWriter);
    }

    public static void a(String str, String str2, String str3, String str4, Map<String, String> map, boolean z2) {
        com.ot.pubsub.util.e.a(new j(str, str2, str3, str4, map, z2));
    }

    public static synchronized void a(com.ot.pubsub.a.c cVar) {
        if (!c()) {
            com.ot.pubsub.util.j.a(f602j, "analytics is publishing or no cache can be found，skip it!");
        } else if (!a()) {
            com.ot.pubsub.util.j.a(f602j, "network is unaccessable, cta");
        } else {
            f607o = true;
            com.ot.pubsub.util.e.a(new k(cVar));
        }
    }

    public static synchronized List<JSONObject> b() {
        FileReader fileReader;
        Exception e2;
        BufferedReader bufferedReader;
        File file = new File(d(), String.format(f604l, f605m.format(new Date())));
        BufferedReader bufferedReader2 = null;
        if (!file.exists()) {
            return null;
        }
        List<JSONObject> arrayList = new ArrayList<>();
        try {
            fileReader = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            arrayList.add(new JSONObject(c.a(com.ot.pubsub.c.c.a(line))));
                        } catch (Exception e3) {
                            e2 = e3;
                            com.ot.pubsub.util.j.b(f602j, "cta getCacheData error: " + e2.toString());
                            e2.printStackTrace();
                            com.ot.pubsub.util.i.a(bufferedReader);
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        com.ot.pubsub.util.i.a(bufferedReader2);
                        com.ot.pubsub.util.i.a(fileReader);
                        throw th;
                    }
                }
                com.ot.pubsub.util.i.a(bufferedReader);
            } catch (Exception e4) {
                e2 = e4;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                com.ot.pubsub.util.i.a(bufferedReader2);
                com.ot.pubsub.util.i.a(fileReader);
                throw th;
            }
        } catch (Exception e5) {
            fileReader = null;
            e2 = e5;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
        }
        com.ot.pubsub.util.i.a(fileReader);
        if (arrayList.size() > 100) {
            arrayList = arrayList.subList(arrayList.size() - 100, arrayList.size());
        }
        if (arrayList.size() > 0) {
            f606n = true;
        }
        return arrayList;
    }

    public static boolean c() {
        return !f607o && f606n;
    }
}
