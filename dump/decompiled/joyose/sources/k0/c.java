package k0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.view.WindowManager;
import com.xiaomi.joyose.utils.j;
import com.xiaomi.joyose.utils.v;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f3136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f3137f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f3139b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f3140c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SimpleDateFormat f3141d = new SimpleDateFormat("yyyyMMdd-HHmmss-SSS", Locale.CHINA);

    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("thermal_zone[0-9]+", file.getName());
        }
    }

    private c(Context context) {
        this.f3138a = context;
        h();
    }

    public static int a(List<Integer> list) {
        int i2;
        v0.b.a("SmartPhoneTag_DebugLogCollectUtils", "calculating targetFPS");
        if (list == null || list.size() == 0) {
            return -1;
        }
        int[] iArr = new int[121];
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            iArr[iIntValue] = iArr[iIntValue] + 1;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < 121; i5++) {
            int i6 = iArr[i5];
            if (i6 >= i4) {
                i3 = i5;
                i4 = i6;
            }
        }
        if (i3 <= 21) {
            i2 = 20;
        } else if (i3 <= 26) {
            i2 = 25;
        } else if (i3 <= 31) {
            i2 = 30;
        } else if (i3 <= 41) {
            i2 = 40;
        } else if (i3 <= 66) {
            i2 = 60;
        } else {
            i2 = i3 <= 94 ? 90 : 120;
        }
        v0.b.a("SmartPhoneTag_DebugLogCollectUtils", "calculatedTargetFPS: " + i2 + "\n");
        return i2;
    }

    public static boolean d(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return false;
            }
            for (File file2 : fileArrListFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    private void h() {
        String[] strArrE = j.e("/sys/devices/system/cpu/cpufreq");
        if (strArrE == null) {
            v0.b.c("SmartPhoneTag_DebugLogCollectUtils", "get clusters error");
            return;
        }
        for (String str : strArrE) {
            this.f3139b.add(str.substring(str.length() - 1));
        }
        v0.b.d("SmartPhoneTag_DebugLogCollectUtils", "clusters: " + this.f3139b);
    }

    public static c n(Context context) {
        if (f3136e == null) {
            synchronized (f3137f) {
                if (f3136e == null) {
                    f3136e = new c(context);
                }
            }
        }
        return f3136e;
    }

    private int s(String str) {
        try {
            return this.f3138a.getPackageManager().getApplicationInfo(str, 0).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    private String v(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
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
                    v0.b.c("SmartPhoneTag_DebugLogCollectUtils", "file not found!");
                    v0.b.a("SmartPhoneTag_DebugLogCollectUtils", "path is: " + str);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return "error";
                } catch (IOException unused4) {
                    bufferedReader = bufferedReader2;
                    v0.b.c("SmartPhoneTag_DebugLogCollectUtils", "io exception when read file ");
                    v0.b.a("SmartPhoneTag_DebugLogCollectUtils", "path is: " + str);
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
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused9) {
        } catch (IOException unused10) {
        } catch (Exception unused11) {
        }
    }

    public String b(String str) throws Throwable {
        String strV = v(str);
        if (!"error".equals(strV)) {
            return strV;
        }
        return e(new String[]{"sh", "-c", "cat " + str});
    }

    public Date c(String str) {
        try {
            return this.f3141d.parse(str);
        } catch (ParseException unused) {
            v0.b.c("SmartPhoneTag_DebugLogCollectUtils", "convertStringToDate ParseException");
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    public String e(String[] strArr) {
        for (String str : strArr) {
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                Process processExec = Runtime.getRuntime().exec(strArr);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                sb.append(line);
                                sb.append("\n");
                            } else {
                                try {
                                    break;
                                } catch (IOException e2) {
                                    e = e2;
                                    e.printStackTrace();
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                            throw th;
                        }
                    } catch (IOException e4) {
                        sb.append("error");
                        sb.append("\n");
                        e4.printStackTrace();
                        try {
                            bufferedReader.close();
                        } catch (IOException e5) {
                            e = e5;
                            e.printStackTrace();
                        }
                    }
                }
                bufferedReader.close();
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getErrorStream()));
                while (true) {
                    try {
                        try {
                            String line2 = bufferedReader2.readLine();
                            if (line2 != null) {
                                sb2.append(line2);
                                sb2.append("\n");
                            } else {
                                try {
                                    break;
                                } catch (IOException e6) {
                                    e = e6;
                                    e.printStackTrace();
                                }
                            }
                        } catch (IOException unused) {
                            sb2.append("error");
                            sb2.append("\n");
                            try {
                                bufferedReader2.close();
                            } catch (IOException e7) {
                                e = e7;
                                e.printStackTrace();
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                        throw th2;
                    }
                }
                bufferedReader2.close();
                if (processExec.waitFor() == 0) {
                    return sb.toString().trim();
                }
                v0.b.c("SmartPhoneTag_DebugLogCollectUtils", "exec shell cmd failed, error message: " + sb2.toString().trim());
                return "error";
            } catch (IOException e9) {
                v0.b.c("SmartPhoneTag_DebugLogCollectUtils", "exec shell cmd IOException");
                e9.printStackTrace();
                return "error";
            }
        } catch (InterruptedException e10) {
            v0.b.c("SmartPhoneTag_DebugLogCollectUtils", "exec shell cmd InterruptedException");
            e10.printStackTrace();
            return "error";
        } catch (Exception unused2) {
            return "error";
        }
    }

    public String f() {
        Intent intentA = com.xiaomi.joyose.utils.f.a(this.f3138a, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentA == null) {
            return "-1";
        }
        return ((intentA.getIntExtra("level", 0) / intentA.getIntExtra("scale", 100)) * 100.0f) + "%";
    }

    public List<String> g(String str) throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (String str2 : this.f3139b) {
            String str3 = MessageFormat.format(str, str2);
            v0.b.a("SmartPhoneTag_DebugLogCollectUtils", "getClusterCPUInfo, pathFormat: " + str + ", path: " + str3);
            arrayList.add(str2 + ":" + b(str3));
        }
        return arrayList;
    }

    List<String> i() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 10; i2++) {
            String str = "/sys/devices/system/cpu/cpu" + i2 + "/online";
            if (new File(str).exists()) {
                arrayList.add(j.h(str));
            } else {
                arrayList.add("-1");
            }
        }
        return arrayList;
    }

    public String j() {
        return j.k(v.a() == 0 ? "/sys/devices/system/cpu/bus_dcvs/DDR/cur_freq" : "/sys/devices/platform/10012000.dvfsrc/helio-dvfsrc/dvfsrc_force_vcore_dvfs_opp");
    }

    public String k() {
        return v.a() != 0 ? "-1" : j.k("/sys/class/kgsl/kgsl-3d0/gpuclk");
    }

    public String l() {
        return this.f3141d.format(new Date(System.currentTimeMillis()));
    }

    public float m(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRefreshRate();
    }

    public String o() throws Throwable {
        String strV = v("/sys/devices/system/cpu/core_ctl_isolated");
        return strV.equals("") ? "none" : strV;
    }

    public String p(String str, List<String> list) {
        StringBuilder sb = new StringBuilder();
        int iS = s(str);
        e(new String[]{"sh", "-c", "echo 0 >/proc/trace_package/package_runtime_disable"});
        int i2 = 1;
        int i3 = 2;
        e(new String[]{"sh", "-c", "echo " + iS + " > /proc/trace_package/show_traced_package"});
        e(new String[]{"sh", "-c", "echo 5 > /proc/trace_package/show_windowsize"});
        e(new String[]{"sh", "-c", "echo 0 > /proc/trace_package/develop_mode"});
        String[] strArrSplit = e("cat /proc/trace_package/show_traced_package".split(" ")).split("\n");
        if (strArrSplit.length > 3) {
            for (String str2 : list) {
                int i4 = i3;
                double d2 = 0.0d;
                double d3 = 0.0d;
                while (i4 < strArrSplit.length - i2) {
                    String str3 = strArrSplit[i4];
                    if (str3.contains(str2)) {
                        try {
                            d2 += Double.parseDouble(str3.substring(25, 41).trim());
                            d3 += Double.parseDouble(str3.substring(53, 69).trim());
                        } catch (NumberFormatException unused) {
                            sb.append("   ");
                            sb.append("parse number error when collect threads on big/little core info!\n");
                            v0.b.c("SmartPhoneTag_DebugLogCollectUtils", "parse number error when collect threads on big/little core info!\n");
                        }
                    }
                    i4++;
                    i2 = 1;
                }
                double d4 = d3 + d2;
                double d5 = d4 == 0.0d ? -1.0d : d2 / d4;
                sb.append("   ");
                sb.append(str2);
                sb.append(" : b/b+l = ");
                sb.append(d5);
                sb.append("\n");
                i2 = 1;
                i3 = 2;
            }
            sb.append("   ");
            sb.append(strArrSplit[strArrSplit.length - 1]);
            sb.append("\n");
        } else {
            sb.append("   ");
            sb.append("no thread on big/little core info\n");
        }
        return sb.toString();
    }

    public String q() throws Throwable {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        File[] fileArrListFiles = new File("/sys/class/thermal/").listFiles(new a());
        if (fileArrListFiles == null) {
            return "error";
        }
        int length = fileArrListFiles.length;
        long j2 = 0;
        if (this.f3140c.size() == 0) {
            int i2 = 0;
            while (i2 < length) {
                String strV = v("/sys/class/thermal/thermal_zone" + i2 + "/type");
                if (strV.equals("battery") || strV.equals("xo_therm") || strV.equals("xo_therm_buf")) {
                    this.f3140c.add(Integer.valueOf(i2));
                    long j3 = Long.parseLong(v("/sys/class/thermal/thermal_zone" + i2 + "/temp"));
                    if (j3 < j2) {
                        str2 = "Unknow";
                    } else if (j3 > 100) {
                        str2 = ((float) (j3 / 1000.0d)) + "°C";
                    } else {
                        str2 = j3 + "°C";
                    }
                    sb.append(strV);
                    sb.append(": ");
                    sb.append(str2);
                    sb.append("; ");
                }
                i2++;
                j2 = 0;
            }
        } else {
            for (Integer num : this.f3140c) {
                String strV2 = v("/sys/class/thermal/thermal_zone" + num + "/type");
                long j4 = Long.parseLong(v("/sys/class/thermal/thermal_zone" + num + "/temp"));
                if (j4 < 0) {
                    str = "Unknow";
                } else if (j4 > 100) {
                    str = ((float) (j4 / 1000.0d)) + "°C";
                } else {
                    str = j4 + "°C";
                }
                sb.append(strV2);
                sb.append(": ");
                sb.append(str);
                sb.append("; ");
            }
        }
        return sb.toString();
    }

    public String r(int i2, String str) throws Throwable {
        int iIndexOf;
        String strE = e(new String[]{"pidof", str});
        if ("error".equals(strE)) {
            return "none";
        }
        String strV = v("/proc/" + strE + "/task/" + i2 + "/cpuset");
        if ("error".equals(strV)) {
            return "none";
        }
        String strV2 = v("/dev/cpuset" + strV + "/cpus");
        if ("error".equals(strV2)) {
            return "none";
        }
        String strV3 = v("/proc/" + strE + "/task/" + i2 + "/stat");
        if ("error".equals(strV3) || (iIndexOf = strV3.indexOf(")")) == -1) {
            return "none";
        }
        return " package name: " + str + ";\n   tid: " + i2 + ";\n   pid: " + strE + ";\n   /proc/" + strE + "/task/" + i2 + "/cpuset: " + strV + ";\n   /dev/cpuset" + strV + "/cpus: " + strV2 + "\n   tidCore: " + strV3.substring(iIndexOf + 2).trim().split(" ")[36] + "\n";
    }

    public String t() {
        return j.k("sys/class/thermal/thermal_message/board_sensor_temp");
    }

    public boolean u(String str) {
        String strE = e(new String[]{"sh", "-c", String.format("dumpsys package %s | grep CpuAbi=", str)});
        v0.b.a("SmartPhoneTag_DebugLogCollectUtils", "AppAbiInfo: " + strE);
        String strTrim = "";
        String strTrim2 = "";
        for (String str2 : strE.split("\n")) {
            String[] strArrSplit = str2.trim().trim().split("=");
            if (strArrSplit.length >= 2) {
                if (strArrSplit[0].equals("primaryCpuAbi")) {
                    strTrim = strArrSplit[1].trim();
                } else if (strArrSplit[0].equals("secondaryCpuAbi")) {
                    strTrim2 = strArrSplit[1].trim();
                }
            }
        }
        v0.b.a("SmartPhoneTag_DebugLogCollectUtils", "primaryCpuAbi: " + strTrim + "; secondaryCpuAbi: " + strTrim2);
        if (strTrim == null || !strTrim.startsWith("arm64")) {
            return strTrim2 == null || !strTrim2.startsWith("arm64");
        }
        return false;
    }
}
