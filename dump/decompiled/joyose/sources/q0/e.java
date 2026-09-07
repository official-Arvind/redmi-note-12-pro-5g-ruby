package q0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f3935a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f3936b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f3937c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f3938d;

    public static void a() {
        f3935a = -1;
        f3936b = -1;
        f3937c = -1;
    }

    private static Long b() throws Throwable {
        String strC = c("/sys/class/kgsl/kgsl-3d0/gpuclk");
        if (strC == null || !strC.matches("[0-9]+")) {
            return 0L;
        }
        return Long.valueOf(Long.parseLong(strC));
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
    private static String c(String str) throws Throwable {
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
                            sb.append("getGpuInfoByPath : ");
                            sb.append(e.getMessage());
                            v0.b.c("SmartPhoneTag_GpuMonitorHelper", sb.toString());
                        }
                    } catch (FileNotFoundException e3) {
                        e = e3;
                        v0.b.c("SmartPhoneTag_GpuMonitorHelper", "getGpuInfoByPath : " + e.getMessage());
                        Exists = bufferedReader;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            } catch (IOException e4) {
                                e = e4;
                                sb = new StringBuilder();
                                sb.append("getGpuInfoByPath : ");
                                sb.append(e.getMessage());
                                v0.b.c("SmartPhoneTag_GpuMonitorHelper", sb.toString());
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                        v0.b.c("SmartPhoneTag_GpuMonitorHelper", "getGpuInfoByPath : " + e.getMessage());
                        Exists = bufferedReader;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            } catch (IOException e6) {
                                e = e6;
                                sb = new StringBuilder();
                                sb.append("getGpuInfoByPath : ");
                                sb.append(e.getMessage());
                                v0.b.c("SmartPhoneTag_GpuMonitorHelper", sb.toString());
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
                            v0.b.c("SmartPhoneTag_GpuMonitorHelper", "getGpuInfoByPath : " + e9.getMessage());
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

    public static void d(JSONObject jSONObject) {
        f3935a = (int) (b().longValue() / 1000000);
        f3936b = e();
        f3937c = f();
        try {
            jSONObject.put("pgClk", f3935a);
            jSONObject.put("pgLod", f3936b);
            jSONObject.put("pgPnt", f3937c);
        } catch (JSONException e2) {
            v0.b.a("SmartPhoneTag_GpuMonitorHelper", "getGpuInfoValue JSONException : " + e2.getMessage());
        }
        v0.b.a("SmartPhoneTag_GpuMonitorHelper", "GpuResult mCLK : " + f3935a + ", mLoad : " + f3936b + ", mPercent : " + f3937c);
    }

    private static int e() throws Throwable {
        if (f3938d == null) {
            if (new File("/sys/class/kgsl/kgsl-3d0/devfreq/gpu_load").exists()) {
                f3938d = "/sys/class/kgsl/kgsl-3d0/devfreq/gpu_load";
            } else {
                f3938d = "/sys/class/kgsl/kgsl-3d0/gpuload";
            }
        }
        String strC = c(f3938d);
        if (strC == null || !strC.matches("[0-9]+")) {
            return -1;
        }
        return Integer.parseInt(strC);
    }

    private static int f() throws Throwable {
        String strC = c("/sys/class/kgsl/kgsl-3d0/gpu_busy_percentage");
        if (strC != null) {
            String[] strArrSplit = strC.split(" ");
            if (strArrSplit[0].matches("[0-9]+")) {
                return Integer.parseInt(strArrSplit[0]);
            }
        }
        return -1;
    }
}
