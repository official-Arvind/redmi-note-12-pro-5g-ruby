package z;

import android.content.Context;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f4392g = "SmartPhoneTag_" + j.class.getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f4393h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static j f4394i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f4396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4397c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4398d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4399e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4400f = "";

    private j(Context context) {
        this.f4395a = context;
        this.f4396b = k.j(context);
    }

    private static String a(String str) {
        return str.replaceAll("glk#", "").replaceAll("MM", "/sys/module/migt/parameters/glk_minfreq").replaceAll("MA", "/sys/module/migt/parameters/glk_maxfreq").replaceAll("BI", "/sys/module/migt/parameters/force_stask_to_big").replaceAll("WA", "/sys/module/migt/parameters/glk_freq_limit_walt").replaceAll("RE", "/sys/module/migt/parameters/force_reset_runtime").replaceAll("BE", "/sys/module/migt/parameters/glk_fbreak_enable").replaceAll("MF", "/sys/module/migt/parameters/migt_freq").replaceAll("BP", "/sys/module/migt/parameters/boost_policy").replaceAll("GD", "/sys/module/migt/parameters/glk_disable").replaceAll("RM", "/sys/module/migt/parameters/re_marking_ai_task").replaceAll("FR", "/sys/module/migt/parameters/flt_report").replaceAll("MS", "/sys/module/migt/parameters/glk_ms").replaceAll("SCN", "/sys/module/migt/parameters/stask_candidate_num").replaceAll("FPM", "/sys/module/migt/parameters/fas_power_mod");
    }

    private String c(String str) {
        String strConcat = str.replaceAll("raf", com.xiaomi.joyose.smartop.gamebooster.control.d.f1266a).concat(String.valueOf(com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f4395a).r()));
        v0.b.a(f4392g, "GET SmallWindow START CMD: " + strConcat);
        return strConcat;
    }

    private String d(String str) {
        String[] strArrSplit = str.split("#");
        if (strArrSplit.length != 2) {
            return null;
        }
        String str2 = strArrSplit[1];
        String str3 = "/sys/devices/system/cpu/bus_dcvs/DDR/soc:qcom,memlat:ddr:gold/max_freq#" + str2 + ";/sys/devices/system/cpu/bus_dcvs/DDR/soc:qcom,memlat:ddr:prime-latfloor/max_freq#" + str2 + ";/sys/devices/system/cpu/bus_dcvs/DDR/soc:qcom,memlat:ddr:prime/max_freq#" + str2 + ";";
        v0.b.a(f4392g, "Get DDR limit CMD : " + str3);
        return str3;
    }

    private String e() {
        String strConcat = com.xiaomi.joyose.smartop.gamebooster.control.d.f1266a.concat("#0");
        v0.b.a(f4392g, "GET SmallWindow End CMD: " + strConcat);
        return strConcat;
    }

    private String f(String str) {
        String strF = e0.a.j(this.f4395a).f(str);
        v0.b.a(f4392g, "generateSWAction: " + strF);
        return strF;
    }

    private String g(String str) {
        String strG = e0.a.j(this.f4395a).g();
        v0.b.a(f4392g, "generateSWEndAction: " + strG);
        return strG;
    }

    public static j h(Context context) {
        if (f4394i == null) {
            f4394i = new j(context);
        }
        return f4394i;
    }

    private static void j(String str) {
        y0.f.e("mcd.extra.params", "sudebug sched " + str);
        y0.f.e("ctl.start", "mcd_init");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v17 */
    public int b(String[] strArr, String str) {
        boolean z2;
        int iIntValue;
        v0.b.a(f4392g, "gameBoosterRun: " + Arrays.toString(strArr));
        synchronized (f4393h) {
            int i2 = -1;
            if (strArr != null) {
                if (strArr.length != 0) {
                    try {
                        File file = new File("/data/system/whetstone/perf_data");
                        for (int i3 = 10; file.exists() && i3 > 0; i3--) {
                            try {
                                try {
                                    Thread.sleep(100L);
                                    v0.b.h(f4392g, "wait for file delete");
                                } catch (Exception e2) {
                                    e = e2;
                                    v0.b.c(f4392g, e.toString());
                                    e.printStackTrace();
                                    return i2;
                                }
                            } catch (Throwable unused) {
                                return i2;
                            }
                        }
                        if (file.exists()) {
                            file.delete();
                            v0.b.c(f4392g, "error! perf_data file still exist! delete it!");
                        }
                        file.createNewFile();
                        FileOutputStream fileOutputStream = null;
                        int length = strArr.length;
                        ?? r8 = 0;
                        int iF = -1;
                        int i4 = 0;
                        while (i4 < length) {
                            try {
                                String strD = strArr[i4];
                                if (strD.startsWith("perflock")) {
                                    iF = this.f4396b.d(strD);
                                    if (iF == i2) {
                                        v0.b.c(f4392g, "perflock boost failed");
                                    }
                                } else if (!strD.startsWith("perfhint")) {
                                    int i5 = 2;
                                    if (strD.startsWith("motor")) {
                                        String[] strArrSplit = strD.split("#");
                                        if (strArrSplit != null && strArrSplit.length >= 2) {
                                            h0.c cVarJ = h0.c.j(this.f4395a);
                                            if (strArrSplit.length == 2) {
                                                if ("motor".equals(strArrSplit[r8])) {
                                                    cVarJ.k(h0.c.f2988j, Integer.valueOf(strArrSplit[1]).intValue());
                                                }
                                            } else if (strArrSplit.length == 3) {
                                                if ("motor".equals(strArrSplit[r8]) && (iIntValue = Integer.valueOf(strArrSplit[1]).intValue()) > 0) {
                                                    cVarJ.k(h0.c.f2988j, iIntValue);
                                                }
                                                if ("light".equals(strArrSplit[2])) {
                                                    cVarJ.k(h0.c.f2989k, r8);
                                                }
                                            }
                                        }
                                        v0.b.c(f4392g, "the motor config params error!");
                                        return iF;
                                    }
                                    if (!strD.startsWith("gun_motor")) {
                                        if (strD.startsWith("vsf")) {
                                            String[] strArrSplit2 = strD.split("#");
                                            if (strArrSplit2.length == 2) {
                                                q0.h.q(this.f4395a, Integer.parseInt(strArrSplit2[1]));
                                            }
                                        } else if (strD.startsWith("rebind_tid#")) {
                                            String[] strArrSplit3 = strD.split("#");
                                            if (strArrSplit3.length == 2) {
                                                com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4395a).P(strArrSplit3[1]);
                                            }
                                        } else if (!strD.startsWith("setprop#")) {
                                            if (strD.startsWith("glk#")) {
                                                strD = a(strD);
                                            } else if (strD.startsWith("swe")) {
                                                strD = g(strD);
                                            } else if (strD.startsWith("sw")) {
                                                strD = f(strD);
                                            } else if (strD.startsWith("rafe")) {
                                                strD = e();
                                            } else if (strD.startsWith("raf")) {
                                                strD = c(strD);
                                            } else if (strD.startsWith("DDR")) {
                                                strD = d(strD);
                                            }
                                            if (fileOutputStream == null) {
                                                try {
                                                    fileOutputStream = new FileOutputStream(file);
                                                } catch (FileNotFoundException e3) {
                                                    String str2 = f4392g;
                                                    v0.b.c(str2, "EACCES error, e: " + e3.getMessage());
                                                    v0.b.f(str2, "EACCES error, e: " + e3.getMessage());
                                                    Thread.sleep(500L);
                                                    fileOutputStream = new FileOutputStream(file);
                                                }
                                            }
                                            String str3 = strD + "\r\n";
                                            String[] strArrSplit4 = str3.split(";");
                                            int length2 = strArrSplit4.length;
                                            int i6 = 0;
                                            while (true) {
                                                if (i6 >= length2) {
                                                    fileOutputStream.write(str3.getBytes());
                                                    break;
                                                }
                                                String[] strArrSplit5 = strArrSplit4[i6].split("#");
                                                if (strArrSplit5.length == i5) {
                                                    StringBuilder sb = new StringBuilder("echo ");
                                                    z2 = true;
                                                    sb.append(strArrSplit5[1]);
                                                    sb.append(" > ");
                                                    sb.append(strArrSplit5[0]);
                                                    if (sb.length() > 127) {
                                                        String str4 = f4392g;
                                                        v0.b.c(str4, "COMMAND too long,length: " + sb.length());
                                                        v0.b.f(str4, "COMMAND too long,length: " + sb.length() + ",cmd: " + ((Object) sb));
                                                        break;
                                                    }
                                                } else {
                                                    z2 = true;
                                                }
                                                i6++;
                                                i5 = 2;
                                            }
                                        } else {
                                            String[] strArrSplit6 = strD.split("#");
                                            if (strArrSplit6.length >= 3 && strArrSplit6.length % 2 == 1) {
                                                for (int i7 = 1; i7 < strArrSplit6.length; i7 += 2) {
                                                    String str5 = strArrSplit6[i7];
                                                    String str6 = strArrSplit6[i7 + 1];
                                                    v0.b.a(f4392g, "setprop " + str5 + " " + str6);
                                                    y0.f.e(str5, str6);
                                                }
                                            }
                                        }
                                    } else if (str != null) {
                                        String[] strArrSplit7 = strD.split("#");
                                        if (strArrSplit7.length != 3) {
                                            v0.b.a(f4392g, "The cloud game motor params error!");
                                            return iF;
                                        }
                                        int iIntValue2 = Integer.valueOf(strArrSplit7[1]).intValue();
                                        h0.c cVarJ2 = h0.c.j(this.f4395a);
                                        JSONObject jSONObject = new JSONObject(str);
                                        int iOptInt = jSONObject.optInt("effectId", r8);
                                        int iOptInt2 = jSONObject.optInt("strength", r8);
                                        boolean zOptBoolean = jSONObject.optBoolean("loop", r8);
                                        if (iOptInt2 != 0) {
                                            iIntValue2 = iOptInt2;
                                        }
                                        if (zOptBoolean) {
                                            cVarJ2.l(iOptInt, iIntValue2);
                                        } else {
                                            cVarJ2.m(iOptInt, iIntValue2);
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    v0.b.d("PERFHINT", "GameBoosterRun recogine the PERFHINT CMD IS: " + strD);
                                    iF = this.f4396b.f(strD);
                                }
                                i4++;
                                i2 = -1;
                                r8 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                i2 = iF;
                                v0.b.c(f4392g, e.toString());
                                e.printStackTrace();
                                return i2;
                            } catch (Throwable unused2) {
                                i2 = iF;
                                return i2;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                            j("/data/system/whetstone/perf_data");
                        }
                        return iF;
                    } catch (Exception e5) {
                        e = e5;
                        i2 = -1;
                    } catch (Throwable unused3) {
                        i2 = -1;
                    }
                }
            }
            return -1;
        }
    }

    public void i(int i2) {
        int iG = this.f4396b.g(i2);
        v0.b.c(f4392g, "RELEASE RET: " + iG);
    }
}
