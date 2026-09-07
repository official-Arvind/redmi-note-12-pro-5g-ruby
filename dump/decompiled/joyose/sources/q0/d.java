package q0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int[] f3921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long[] f3922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f3923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long[] f3924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long[] f3925g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static List<String> f3934p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f3919a = Pattern.compile(" [0-9]+");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f3920b = Pattern.compile("cpu([0-9]+) ");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static JSONArray f3926h = new JSONArray();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static JSONArray f3927i = new JSONArray();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static JSONArray f3928j = new JSONArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f3929k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f3930l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f3931m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static long f3932n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static long f3933o = -1;

    static {
        ArrayList arrayList = new ArrayList();
        f3934p = arrayList;
        arrayList.add("MSM8998");
        f3934p.add("SDM845");
        f3934p.add("SDM710");
    }

    public static void a() {
        f3926h = new JSONArray();
        f3927i = new JSONArray();
        f3928j = new JSONArray();
        f3929k = -1;
        f3930l = -1;
        f3931m = -1;
        f3932n = -1L;
        f3933o = -1L;
    }

    private static void b() throws Throwable {
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < f3930l; i4++) {
            if (((1 << i4) & f3929k) != 0) {
                if (i2 == -1) {
                    i2 = i4;
                    i3 = i2;
                } else {
                    i3 = i4;
                }
            }
        }
        String str = MessageFormat.format("/sys/devices/system/cpu/cpu{0,number}/cpufreq/scaling_cur_freq", Integer.valueOf(i2));
        String str2 = MessageFormat.format("/sys/devices/system/cpu/cpu{0,number}/cpufreq/scaling_cur_freq", Integer.valueOf(i3));
        String strD = d(str);
        String strD2 = d(str2);
        if (strD != null) {
            try {
                if (strD.matches("[0-9]+")) {
                    f3932n = Long.parseLong(d(str)) / 10000;
                }
            } catch (Exception e2) {
                v0.b.c("SmartPhoneTag_CpuMonitorHelper", "getCpuFrequencyInfo Exception : " + e2.getMessage());
                return;
            }
        }
        if (strD2 == null || !strD2.matches("[0-9]+")) {
            return;
        }
        f3933o = Long.parseLong(d(str2)) / 10000;
    }

    public static void c(JSONArray jSONArray) throws Throwable {
        int i2 = f3930l;
        if (i2 != -1) {
            jSONArray.put(i2);
            return;
        }
        String strD = d("/sys/devices/system/cpu/present");
        if (strD != null) {
            String[] strArrSplit = strD.split("-");
            if (strArrSplit.length == 2 && strArrSplit[1].matches("[0-9]+")) {
                int i3 = Integer.parseInt(strArrSplit[1]) + 1;
                f3930l = i3;
                f3931m = i3 + 1;
            }
        }
        jSONArray.put(f3930l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    private static String d(String str) throws Throwable {
        BufferedReader bufferedReader;
        StringBuilder sb;
        File file = new File(str);
        ?? Exists = file.exists();
        String line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        ?? r3 = 0;
        try {
            if (Exists != 0) {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                    try {
                        line = bufferedReader.readLine();
                        try {
                            bufferedReader.close();
                            Exists = bufferedReader;
                        } catch (IOException e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("getCpuInfoByPath : ");
                            sb.append(e.getMessage());
                            v0.b.c("SmartPhoneTag_CpuMonitorHelper", sb.toString());
                        }
                    } catch (FileNotFoundException e3) {
                        e = e3;
                        v0.b.c("SmartPhoneTag_CpuMonitorHelper", "getCpuInfoByPath : " + e.getMessage());
                        Exists = bufferedReader;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            } catch (IOException e4) {
                                e = e4;
                                sb = new StringBuilder();
                                sb.append("getCpuInfoByPath : ");
                                sb.append(e.getMessage());
                                v0.b.c("SmartPhoneTag_CpuMonitorHelper", sb.toString());
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                        v0.b.c("SmartPhoneTag_CpuMonitorHelper", "getCpuInfoByPath : " + e.getMessage());
                        Exists = bufferedReader;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            } catch (IOException e6) {
                                e = e6;
                                sb = new StringBuilder();
                                sb.append("getCpuInfoByPath : ");
                                sb.append(e.getMessage());
                                v0.b.c("SmartPhoneTag_CpuMonitorHelper", sb.toString());
                            }
                        }
                    }
                } catch (FileNotFoundException e7) {
                    e = e7;
                    bufferedReader = null;
                } catch (Exception e8) {
                    e = e8;
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (IOException e9) {
                            v0.b.c("SmartPhoneTag_CpuMonitorHelper", "getCpuInfoByPath : " + e9.getMessage());
                        }
                    }
                    throw th;
                }
            }
            return line;
        } catch (Throwable th2) {
            th = th2;
            r3 = Exists;
        }
    }

    public static void e(JSONObject jSONObject) throws Throwable {
        g();
        b();
        f();
        h();
        try {
            jSONObject.put("pcOln", f3929k);
            jSONObject.put("pcFq0", f3932n);
            jSONObject.put("pcFq1", f3933o);
            jSONObject.put("pcLod", f3926h);
            jSONObject.put("pcPnt", f3927i);
            jSONObject.put("pcTsk", f3928j);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_CpuMonitorHelper", "getCpuInfoValue JSONException : " + e2.getMessage());
        }
        v0.b.a("SmartPhoneTag_CpuMonitorHelper", "CpuResult mCpuOnline : " + f3929k + ", mCpuFrequency0 : " + f3932n + ", mCpuFrequency1 : " + f3933o + ", mCpuLoadArray : " + f3926h + ", mProcCpuPercent : " + f3927i + ", mTaskCpuIndex : " + f3928j);
    }

    private static void f() throws Throwable {
        StringBuilder sb;
        File file = new File("/proc/stat");
        if (!file.exists()) {
            return;
        }
        BufferedReader bufferedReader = null;
        int i2 = f3931m;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            try {
                                break;
                            } catch (IOException e2) {
                                e = e2;
                                sb = new StringBuilder();
                                sb.append("getCpuLoadInfo : ");
                                sb.append(e.getMessage());
                                v0.b.c("SmartPhoneTag_CpuMonitorHelper", sb.toString());
                            }
                        } else if (line.startsWith("cpu")) {
                            Matcher matcher = f3920b.matcher(line);
                            int i3 = matcher.find() ? Integer.parseInt(matcher.group(1)) + 1 : 0;
                            Matcher matcher2 = f3919a.matcher(line);
                            int i4 = 0;
                            while (matcher2.find()) {
                                long j2 = Long.parseLong(matcher2.group(0).trim());
                                if (i4 == 3) {
                                    jArr[i3] = j2;
                                }
                                jArr2[i3] = jArr2[i3] + j2;
                                i4++;
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bufferedReader = bufferedReader2;
                        v0.b.c("SmartPhoneTag_CpuMonitorHelper", "getCpuLoadInfo : " + e.getMessage());
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e = e4;
                                sb = new StringBuilder();
                                sb.append("getCpuLoadInfo : ");
                                sb.append(e.getMessage());
                                v0.b.c("SmartPhoneTag_CpuMonitorHelper", sb.toString());
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e5) {
                                v0.b.c("SmartPhoneTag_CpuMonitorHelper", "getCpuLoadInfo : " + e5.getMessage());
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
            } catch (Exception e6) {
                e = e6;
            }
            if (f3924f != null && f3925g != null) {
                try {
                    f3926h = new JSONArray();
                    for (int i5 = 0; i5 < f3931m; i5++) {
                        if (i5 == 0 || ((1 << (i5 - 1)) & f3929k) != 0) {
                            if (i5 == 0) {
                                f3923e = jArr2[i5] - f3925g[i5];
                            }
                            f3926h.put(i5, (int) (100.0d - (((jArr[i5] - f3924f[i5]) * 100) / ((jArr2[i5] - f3925g[i5]) + 0.01d))));
                        }
                    }
                } catch (JSONException e7) {
                    v0.b.c("SmartPhoneTag_CpuMonitorHelper", "JSONException e : " + e7.getMessage());
                }
            }
            f3924f = jArr;
            f3925g = jArr2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void g() {
        f3929k = 0;
        try {
            String[] strArrSplit = d("/sys/devices/system/cpu/online").split(",");
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                String str = strArrSplit[i2];
                if (str.contains("-")) {
                    String[] strArrSplit2 = str.split("-");
                    int i3 = Integer.parseInt(strArrSplit2[1]);
                    for (int i4 = Integer.parseInt(strArrSplit2[0]); i4 <= i3; i4++) {
                        f3929k |= 1 << i4;
                    }
                } else {
                    f3929k = (1 << Integer.parseInt(strArrSplit[i2])) | f3929k;
                }
            }
        } catch (Exception e2) {
            f3929k = 0;
            v0.b.c("SmartPhoneTag_CpuMonitorHelper", "getCpuOnlineInfo " + e2.getMessage());
        }
    }

    private static void h() throws Throwable {
        if (f3921c != null) {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < f3921c.length; i2++) {
                try {
                    String strD = d(MessageFormat.format("/proc/{0}/stat", f3921c[i2] + ""));
                    if (strD != null) {
                        String[] strArrSplit = strD.split(" ");
                        long j2 = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16]);
                        int i3 = (int) (((j2 - f3922d[i2]) * 100) / (f3923e + 0.01d));
                        int i4 = Integer.parseInt(strArrSplit[38]);
                        f3922d[i2] = j2;
                        jSONArray.put(i2, i3);
                        int i5 = i2 + 1;
                        if (f3927i.length() < i5 || f3927i.getInt(i2) != jSONArray.getInt(i2)) {
                            f3927i = jSONArray;
                        }
                        jSONArray2.put(i2, i4);
                        if (f3928j.length() < i5 || f3928j.getInt(i2) != jSONArray2.getInt(i2)) {
                            f3928j = jSONArray2;
                        }
                    }
                } catch (Exception e2) {
                    v0.b.a("SmartPhoneTag_CpuMonitorHelper", "getProcCpuInfoByPids JSONException : " + e2.getMessage());
                    return;
                }
            }
        }
    }

    public static void i(int[] iArr) throws Throwable {
        String strD;
        if (f3930l == -1 && f3931m == -1 && (strD = d("/sys/devices/system/cpu/present")) != null) {
            String[] strArrSplit = strD.split("-");
            if (strArrSplit.length == 2 && strArrSplit[1].matches("[0-9]+")) {
                int i2 = Integer.parseInt(strArrSplit[1]) + 1;
                f3930l = i2;
                f3931m = i2 + 1;
            }
        }
        f3921c = iArr;
        if (iArr != null) {
            f3922d = new long[iArr.length];
        }
        f();
        h();
    }
}
