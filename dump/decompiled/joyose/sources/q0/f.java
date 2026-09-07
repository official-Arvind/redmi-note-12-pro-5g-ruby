package q0;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.DecimalFormat;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f3939a = Pattern.compile("(\\w+?):\\s+(\\d+?)\\s.*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f3940b = Pattern.compile("\\d+\\s+(\\d+?)\\s.*");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f3941c = Pattern.compile(".*\\s+(\\d+?)\\s+(\\d+?)\\s+(\\d+?)\\s+(\\d+?)\\s+(\\d+?)\\s+(\\d+?)\\s*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f3942d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f3943e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static double f3944f = -1.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static double f3945g = -1.0d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static double f3946h = -1.0d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static double f3947i = -1.0d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static double f3948j = -1.0d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static double f3949k = -1.0d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static long f3950l = -1;

    public static void a() {
        f3942d = -1;
        f3944f = -1.0d;
        f3945g = -1.0d;
        f3946h = -1.0d;
        f3947i = -1.0d;
        f3948j = -1.0d;
        f3949k = -1.0d;
        f3950l = -1L;
        f3943e = -1;
    }

    private static List<String> b(String str) throws Throwable {
        StringBuilder sb;
        File file = new File(str);
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                arrayList.add(line);
                            } else {
                                try {
                                    break;
                                } catch (IOException e2) {
                                    e = e2;
                                    sb = new StringBuilder();
                                    sb.append("getMemInfoByPath : ");
                                    sb.append(e.getMessage());
                                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                                }
                            }
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            bufferedReader = bufferedReader2;
                            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPath : " + e.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e4) {
                                    e = e4;
                                    sb = new StringBuilder();
                                    sb.append("getMemInfoByPath : ");
                                    sb.append(e.getMessage());
                                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            bufferedReader = bufferedReader2;
                            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPath : " + e.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e6) {
                                    e = e6;
                                    sb = new StringBuilder();
                                    sb.append("getMemInfoByPath : ");
                                    sb.append(e.getMessage());
                                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e7) {
                                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPath : " + e7.getMessage());
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e8) {
                e = e8;
            } catch (Exception e9) {
                e = e9;
            }
        }
        return arrayList;
    }

    private static void c(int[] iArr) throws Throwable {
        BufferedReader bufferedReader;
        Exception e2;
        FileNotFoundException e3;
        StringBuilder sb;
        f3942d = 0;
        for (int i2 : iArr) {
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(MessageFormat.format("/proc/{0}/statm", i2 + "")))));
                try {
                    try {
                        Matcher matcher = f3940b.matcher(bufferedReader.readLine());
                        if (matcher.matches()) {
                            f3942d += Integer.parseInt(matcher.group(1));
                        }
                        try {
                            bufferedReader.close();
                        } catch (IOException e4) {
                            e = e4;
                            sb = new StringBuilder();
                            sb.append("getMemInfoByPid : ");
                            sb.append(e.getMessage());
                            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e5) {
                                v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPid : " + e5.getMessage());
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e6) {
                    e3 = e6;
                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPid : " + e3.getMessage());
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e7) {
                            e = e7;
                            sb = new StringBuilder();
                            sb.append("getMemInfoByPid : ");
                            sb.append(e.getMessage());
                            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                        }
                    }
                } catch (Exception e8) {
                    e2 = e8;
                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPid : " + e2.getMessage());
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e9) {
                            e = e9;
                            sb = new StringBuilder();
                            sb.append("getMemInfoByPid : ");
                            sb.append(e.getMessage());
                            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                        }
                    }
                }
            } catch (FileNotFoundException e10) {
                bufferedReader = null;
                e3 = e10;
            } catch (Exception e11) {
                bufferedReader = null;
                e2 = e11;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        f3942d = (f3942d * 4) / 1024;
    }

    private static int d() throws Throwable {
        List<String> listB = b("/proc/pagetypeinfo");
        if (listB.size() <= 2) {
            return -1;
        }
        String str = listB.get(listB.size() - 2);
        String str2 = listB.get(listB.size() - 1);
        Pattern pattern = f3941c;
        Matcher matcher = pattern.matcher(str);
        Matcher matcher2 = pattern.matcher(str2);
        if (!str.contains("DMA") || !matcher.matches()) {
            return -1;
        }
        int i2 = Integer.parseInt(matcher.group(1)) + 0;
        int i3 = Integer.parseInt(matcher.group(1)) + Integer.parseInt(matcher.group(2)) + Integer.parseInt(matcher.group(3)) + Integer.parseInt(matcher.group(4)) + Integer.parseInt(matcher.group(5)) + Integer.parseInt(matcher.group(6)) + 0;
        if (!str2.contains("Normal") || !matcher2.matches()) {
            return -1;
        }
        int i4 = i2 + Integer.parseInt(matcher.group(1));
        int i5 = i3 + Integer.parseInt(matcher.group(1)) + Integer.parseInt(matcher.group(2)) + Integer.parseInt(matcher.group(3)) + Integer.parseInt(matcher.group(4)) + Integer.parseInt(matcher.group(5)) + Integer.parseInt(matcher.group(6));
        if (i5 > 0) {
            return (i4 * 100) / i5;
        }
        return -1;
    }

    public static void e(JSONArray jSONArray) throws Throwable {
        try {
            double d2 = f3944f;
            if (d2 != -1.0d && f3945g != -1.0d) {
                jSONArray.put(d2).put(f3945g);
                return;
            }
            Map<String, Integer> mapG = g();
            DecimalFormat decimalFormat = new DecimalFormat("#.00");
            if (mapG.containsKey("MemTotal")) {
                double d3 = Double.parseDouble(decimalFormat.format(((double) mapG.get("MemTotal").intValue()) / 1048576.0d));
                f3944f = d3;
                jSONArray.put(d3);
            } else {
                jSONArray.put(-1.0d);
            }
            if (!mapG.containsKey("SwapTotal")) {
                jSONArray.put(-1.0d);
                return;
            }
            double d4 = Double.parseDouble(decimalFormat.format(((double) mapG.get("SwapTotal").intValue()) / 1048576.0d));
            f3945g = d4;
            jSONArray.put(d4);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "JSONException : " + e2.getMessage());
        }
    }

    public static void f(JSONObject jSONObject, Context context, int[] iArr) throws Throwable {
        f3943e = d();
        c(iArr);
        Map<String, Integer> mapG = g();
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        try {
            if (mapG.containsKey("MemAvailable")) {
                double d2 = Double.parseDouble(decimalFormat.format(((double) mapG.get("MemAvailable").intValue()) / 1048576.0d));
                f3946h = d2;
                jSONObject.put("pmAvi", d2);
            } else {
                jSONObject.put("pmAvi", -1.0d);
            }
            if (mapG.containsKey("Cached")) {
                double d3 = Double.parseDouble(decimalFormat.format(((double) mapG.get("Cached").intValue()) / 1048576.0d));
                f3947i = d3;
                jSONObject.put("pmChe", d3);
            } else {
                jSONObject.put("pmChe", -1.0d);
            }
            if (mapG.containsKey("SwapCached")) {
                double d4 = Double.parseDouble(decimalFormat.format(((double) mapG.get("SwapCached").intValue()) / 1048576.0d));
                f3948j = d4;
                jSONObject.put("pmSch", d4);
            } else {
                jSONObject.put("pmSch", -1.0d);
            }
            if (mapG.containsKey("SwapFree")) {
                double d5 = Double.parseDouble(decimalFormat.format(((double) mapG.get("SwapFree").intValue()) / 1048576.0d));
                f3949k = d5;
                jSONObject.put("pmSfe", d5);
            } else {
                jSONObject.put("pmSfe", -1.0d);
            }
            jSONObject.put("pmAm", f3942d);
            jSONObject.put("pmPcs", f3943e);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemoryInfoValue JSONException : " + e2.getMessage());
        }
        v0.b.a("SmartPhoneTag_MemoryMonitorHelper", "MemoryResult mMemAvailable : " + f3946h + ", mMemCached : " + f3947i + ", mMemSwapCached : " + f3948j + ", mMemSwapFree : " + f3949k + ", mAppMem : " + f3942d + ", mMemPiecesPercent : " + f3943e + ", mMemDDRFreq : " + f3950l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.BufferedReader] */
    private static Map<String, Integer> g() throws Throwable {
        StringBuilder sb;
        File file = new File("/proc/meminfo");
        HashMap map = new HashMap();
        if (file.exists()) {
            ?? r4 = 0;
            ?? Matches = 0;
            BufferedReader bufferedReader = null;
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                    while (true) {
                        try {
                            String line = bufferedReader3.readLine();
                            if (line != null) {
                                Matcher matcher = f3939a.matcher(line);
                                Matches = matcher.matches();
                                if (Matches != 0) {
                                    Matches = matcher.group(1);
                                    map.put(Matches, Integer.valueOf(Integer.parseInt(matcher.group(2))));
                                }
                            } else {
                                try {
                                    break;
                                } catch (IOException e2) {
                                    e = e2;
                                    sb = new StringBuilder();
                                    sb.append("getMemInfoByPath : ");
                                    sb.append(e.getMessage());
                                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                                }
                            }
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            bufferedReader = bufferedReader3;
                            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPath : " + e.getMessage());
                            r4 = bufferedReader;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    r4 = bufferedReader;
                                } catch (IOException e4) {
                                    e = e4;
                                    sb = new StringBuilder();
                                    sb.append("getMemInfoByPath : ");
                                    sb.append(e.getMessage());
                                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            bufferedReader2 = bufferedReader3;
                            v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPath : " + e.getMessage());
                            r4 = bufferedReader2;
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                    r4 = bufferedReader2;
                                } catch (IOException e6) {
                                    e = e6;
                                    sb = new StringBuilder();
                                    sb.append("getMemInfoByPath : ");
                                    sb.append(e.getMessage());
                                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", sb.toString());
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            r4 = bufferedReader3;
                            if (r4 != 0) {
                                try {
                                    r4.close();
                                } catch (IOException e7) {
                                    v0.b.c("SmartPhoneTag_MemoryMonitorHelper", "getMemInfoByPath : " + e7.getMessage());
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader3.close();
                    r4 = Matches;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e8) {
                e = e8;
            } catch (Exception e9) {
                e = e9;
            }
        }
        return map;
    }
}
