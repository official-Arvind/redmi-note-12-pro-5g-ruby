package c;

import android.content.Context;
import android.system.Os;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f62c = "k";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static k f63d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f64e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, a> f65a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, Integer> f66b = new HashMap<>();

    private k() {
        l();
    }

    private void d() {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("/data/system/mcd/arc.ini")));
            sb.append("[CUSTOMIZE]");
            for (Map.Entry<String, Integer> entry : this.f66b.entrySet()) {
                String strG = g(entry.getKey(), entry.getValue().intValue());
                if (strG != null) {
                    sb.append("\n");
                    sb.append(strG);
                }
            }
            v0.b.a(f62c, "applyDefaultConfig: get content: " + sb.toString());
            bufferedWriter.write(sb.toString());
            bufferedWriter.close();
            Os.chmod("/data/system/mcd/arc.ini", 391);
        } catch (Exception e2) {
            v0.b.c(f62c, "write profile error: " + e2);
        }
    }

    private boolean f() {
        return r("[CUSTOMIZE_FILTER]") && r("/data/system/mcd/arc.ini") && r("/data/system/mcd/ui_fps.ini") && r("GLT") && r("VRS");
    }

    private String g(String str, int i2) {
        return String.format("%s=\"%d %d\"", str, Integer.valueOf(i2), Integer.valueOf(i2));
    }

    private String h(String str, a aVar, String str2, String str3) {
        if (str2.equals("[CUSTOMIZE_FILTER]")) {
            return str + "=" + aVar.b();
        }
        if (str3.equals("/data/system/mcd/ui_fps.ini")) {
            return str + "=" + aVar.a();
        }
        if (str3.equals("/data/system/mcd/arc.ini")) {
            return str + "=" + aVar.d(str);
        }
        if (str2.equals("GLT")) {
            return aVar.c(str);
        }
        if (str2.equals("VRS")) {
            return aVar.e(str);
        }
        return null;
    }

    public static k i() {
        k kVar;
        synchronized (f64e) {
            if (f63d == null) {
                f63d = new k();
            }
            kVar = f63d;
        }
        return kVar;
    }

    private void l() {
        p("/data/system/mcd/qt.cfg", "(^\\w+(\\.\\w+)*)=\"(\\d+)\\s(\\d+)\\s(-?\\d+\\.\\d)\\s(-?\\d+\\.\\d)\"$");
        p("/vendor/etc/default_fps.ini", "(^\\w+(\\.\\w+)*)=\"(\\d+)\\s(\\d+)\"$");
        p("/data/system/mcd/ui_fps.ini", "(^\\w+(\\.\\w+)*)=\"(\\d+)\\s(\\d+)\"$");
        p("/data/system/mcd/glt.cfg", "\\[(\\w+(\\.\\w+)*)\\]");
        p("/data/system/mcd/vrs.cfg", "\\[(\\w+(\\.\\w+)*)\\]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String m(int i2) {
        if (i2 != 1) {
            return i2 != 2 ? "Default" : "Fastest";
        }
        return "Balanced";
    }

    private a n(String str, List<HashMap<String, String>> list) {
        String str2;
        String str3;
        String str4;
        a aVar = this.f65a.get(str);
        if (aVar == null) {
            aVar = new a();
        }
        for (HashMap<String, String> map : list) {
            if (map.containsKey("api") && Objects.equals(map.get("api"), "GLES")) {
                if (map.containsKey("FPSCap") && (str4 = map.get("FPSCap")) != null && !str4.isEmpty()) {
                    try {
                        int i2 = Integer.parseInt(str4);
                        if (i2 > 0) {
                            aVar.f67a = i2;
                        }
                    } catch (NumberFormatException e2) {
                        e2.printStackTrace();
                    }
                }
                if (map.containsKey("TextureMaxAniso") && (str3 = map.get("TextureMaxAniso")) != null && !str3.isEmpty()) {
                    try {
                        double d2 = Double.parseDouble(str3);
                        if (d2 >= 0.0d) {
                            aVar.f68b = (int) d2;
                        }
                    } catch (NumberFormatException e3) {
                        e3.printStackTrace();
                    }
                }
                if (map.containsKey("TextureFilteringQuality")) {
                    String str5 = map.get("TextureFilteringQuality");
                    Objects.requireNonNull(str5);
                    aVar.f69c = o(str5);
                }
                if (map.containsKey("MipmapLOD") && (str2 = map.get("MipmapLOD")) != null && !str2.isEmpty()) {
                    try {
                        double d3 = Double.parseDouble(str2);
                        if (d3 == 4.0d || d3 == 3.0d || d3 == 1001.0d) {
                            aVar.f71e = d3;
                            aVar.f70d = d3;
                        } else if (d3 == -1001.0d) {
                            aVar.f70d = -1001.0d;
                            aVar.f71e = 2.0d;
                        } else if (d3 >= -2.0d && d3 <= 2.0d) {
                            aVar.f70d = d3;
                            aVar.f71e = d3 + 4.0d;
                        }
                    } catch (NumberFormatException e4) {
                        e4.printStackTrace();
                    }
                }
                if (map.containsKey("GLT")) {
                    aVar.f72f = String.valueOf(map.get("GLT")).equals("TRUE");
                }
                if (map.containsKey("DisablePrivateProfileData")) {
                    aVar.f73g = String.valueOf(map.get("DisablePrivateProfileData")).equals("TRUE");
                }
                return aVar;
            }
        }
        return null;
    }

    private int o(String str) {
        str.hashCode();
        if (str.equals("Balanced")) {
            return 1;
        }
        return !str.equals("Fastest") ? 0 : 2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void p(String str, String str2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            Pattern patternCompile = Pattern.compile(str2);
            boolean z2 = false;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    if (z2) {
                        d();
                        return;
                    }
                    return;
                }
                String strReplace = line.replace("\n", "").replace("\r", "");
                byte b2 = -1;
                int i2 = 3;
                int i3 = 4;
                int i4 = 1;
                switch (str.hashCode()) {
                    case -1663080092:
                        if (str.equals("/data/system/mcd/qt.cfg")) {
                            b2 = 0;
                        }
                        break;
                    case -466945990:
                        if (str.equals("/data/system/mcd/glt.cfg")) {
                            b2 = 3;
                        }
                        break;
                    case -413831041:
                        if (str.equals("/data/system/mcd/ui_fps.ini")) {
                            b2 = 2;
                        }
                        break;
                    case -321496306:
                        if (str.equals("/vendor/etc/default_fps.ini")) {
                            b2 = 1;
                        }
                        break;
                    case 131558722:
                        if (str.equals("/data/system/mcd/vrs.cfg")) {
                            b2 = 4;
                        }
                        break;
                }
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            if (b2 == 3) {
                                Matcher matcher = patternCompile.matcher(strReplace);
                                while (matcher.find()) {
                                    if (matcher.groupCount() == 2) {
                                        a aVar = this.f65a.get(matcher.group(1));
                                        if (aVar == null) {
                                            v0.b.c(f62c, "parsing glt config failed: cannot find glt on list");
                                            break;
                                        }
                                        String line2 = bufferedReader.readLine();
                                        if (line2 != null) {
                                            Matcher matcher2 = Pattern.compile("glt=(enable|disable)").matcher(line2);
                                            while (matcher2.find()) {
                                                if (matcher2.groupCount() == 1) {
                                                    boolean zEquals = String.valueOf(matcher2.group(1)).equals("enable");
                                                    v0.b.a(f62c, "Jay GET GLT SWITCH: " + zEquals);
                                                    aVar.f72f = zEquals;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (b2 == 4) {
                                Matcher matcher3 = patternCompile.matcher(strReplace);
                                while (matcher3.find()) {
                                    if (matcher3.groupCount() == 2) {
                                        a aVar2 = this.f65a.get(matcher3.group(1));
                                        if (aVar2 == null) {
                                            v0.b.c(f62c, "parsing vrs config failed: cannot find vrs on list");
                                            break;
                                        }
                                        String line3 = bufferedReader.readLine();
                                        if (line3 != null) {
                                            Matcher matcher4 = Pattern.compile("vrs=(enable|disable)").matcher(line3);
                                            while (matcher4.find()) {
                                                if (matcher4.groupCount() == 1) {
                                                    boolean zEquals2 = String.valueOf(matcher4.group(1)).equals("enable");
                                                    v0.b.a(f62c, "VRS SWITCH: " + zEquals2);
                                                    aVar2.f73g = zEquals2;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!strReplace.equals("[CUSTOMIZE]")) {
                            Matcher matcher5 = patternCompile.matcher(strReplace);
                            while (matcher5.find()) {
                                if (matcher5.groupCount() == 4) {
                                    String strGroup = matcher5.group(1);
                                    Integer.parseInt(matcher5.group(3));
                                    int i5 = Integer.parseInt(matcher5.group(4));
                                    a aVar3 = this.f65a.get(strGroup);
                                    if (aVar3 != null) {
                                        aVar3.f67a = i5;
                                    } else {
                                        v0.b.c(f62c, "error cannot find profile: " + this.f65a);
                                    }
                                } else {
                                    v0.b.c(f62c, str + " RE DOESN't MATCH");
                                }
                            }
                        }
                    } else if (!strReplace.equals("[CUSTOMIZE]")) {
                        Matcher matcher6 = patternCompile.matcher(strReplace);
                        while (matcher6.find()) {
                            if (matcher6.groupCount() == 4) {
                                String strGroup2 = matcher6.group(1);
                                Integer.parseInt(matcher6.group(3));
                                int i6 = Integer.parseInt(matcher6.group(4));
                                if (this.f66b == null) {
                                    this.f66b = new HashMap<>();
                                }
                                this.f66b.put(strGroup2, Integer.valueOf(i6));
                                File file = new File("/data/system/mcd/arc.ini");
                                if (z2 || file.exists()) {
                                    v0.b.a(f62c, "default: " + z2 + " real exist: " + file.exists());
                                } else {
                                    z2 = true;
                                }
                            } else {
                                v0.b.c(f62c, str + " RE DOESN't MATCH");
                            }
                        }
                    }
                } else if (!strReplace.equals("[CUSTOMIZE_FILTER]")) {
                    Matcher matcher7 = patternCompile.matcher(strReplace);
                    while (matcher7.find()) {
                        if (matcher7.groupCount() == 6) {
                            String strGroup3 = matcher7.group(i4);
                            a aVar4 = new a(Integer.parseInt(matcher7.group(i2)), Integer.parseInt(matcher7.group(i3)), Double.parseDouble(matcher7.group(5)), Double.parseDouble(matcher7.group(6)));
                            v0.b.a(f62c, "make profile for: " + strGroup3 + " " + aVar4.b());
                            this.f65a.put(strGroup3, aVar4);
                        } else {
                            v0.b.c(f62c, str + " RE doesn't match: " + matcher7.groupCount());
                        }
                        i3 = i3;
                        i4 = i4;
                        i2 = 3;
                    }
                }
            }
        } catch (Exception e2) {
            v0.b.c(f62c, "readProfile error: " + e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:19:0x003e, B:21:0x0053, B:23:0x0059, B:24:0x005c, B:25:0x0066, B:27:0x006c, B:29:0x0084, B:30:0x008d), top: B:36:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0066 A[SYNTHETIC] */
    private boolean r(String str) {
        String str2;
        String str3;
        String strH;
        StringBuilder sb = new StringBuilder();
        try {
            if (!str.equals("[CUSTOMIZE_FILTER]")) {
                if (str.equals("/data/system/mcd/ui_fps.ini") || str.equals("/data/system/mcd/arc.ini")) {
                    str2 = "[CUSTOMIZE]";
                } else if (str.equals("GLT")) {
                    str3 = "/data/system/mcd/glt.cfg";
                } else {
                    if (!str.equals("VRS")) {
                        return false;
                    }
                    str3 = "/data/system/mcd/vrs.cfg";
                }
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str)));
                if (!str2.equals("GLT") && !str2.equals("VRS")) {
                    sb.append(str2);
                }
                for (Map.Entry<String, a> entry : this.f65a.entrySet()) {
                    strH = h(entry.getKey(), entry.getValue(), str2, str);
                    if (strH != null) {
                        sb.append("\n");
                        sb.append(strH);
                    }
                }
                v0.b.a(f62c, "writeProfile: get content: " + sb.toString());
                bufferedWriter.write(sb.toString());
                bufferedWriter.close();
                Os.chmod(str, 391);
                return true;
            }
            str3 = "/data/system/mcd/qt.cfg";
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str)));
            if (!str2.equals("GLT")) {
                sb.append(str2);
            }
            while (r3.hasNext()) {
                strH = h(entry.getKey(), entry.getValue(), str2, str);
                if (strH != null) {
                    sb.append("\n");
                    sb.append(strH);
                }
            }
            v0.b.a(f62c, "writeProfile: get content: " + sb.toString());
            bufferedWriter2.write(sb.toString());
            bufferedWriter2.close();
            Os.chmod(str, 391);
            return true;
        } catch (Exception e2) {
            v0.b.c(f62c, "write profile error: " + e2);
            return false;
        }
        String str4 = str3;
        str2 = str;
        str = str4;
    }

    public boolean e(String str) {
        if (!this.f65a.containsKey(str)) {
            return false;
        }
        this.f65a.remove(str);
        f();
        if (!this.f66b.containsKey(str)) {
            return true;
        }
        d();
        return true;
    }

    public List<HashMap<String, String>> j(String str) {
        a aVar = this.f65a.get(str);
        if (aVar != null) {
            return aVar.f();
        }
        return null;
    }

    public List<String> k() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, a>> it = this.f65a.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (key != null) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    public boolean q(Context context, String str, List<HashMap<String, String>> list) {
        a aVarN = n(str, list);
        if (str == null || aVarN == null) {
            return false;
        }
        this.f65a.put(str, aVarN);
        return f();
    }

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f68b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f69c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f70d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f71e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f72f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f73g;

        public a() {
            this.f67a = 0;
            this.f68b = 0;
            this.f69c = 0;
            this.f70d = 0.0d;
            this.f71e = 0.0d;
            this.f72f = false;
            this.f73g = false;
        }

        public String a() {
            return String.format("\"%d %d\"", Integer.valueOf(this.f67a), Integer.valueOf(this.f67a));
        }

        public String b() {
            return String.format("\"%d %d %.1f %.1f\"", Integer.valueOf(this.f68b), Integer.valueOf(this.f69c), Double.valueOf(this.f70d), Double.valueOf(this.f71e));
        }

        public String c(String str) {
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[1] = this.f72f ? "enable" : "disable";
            return String.format("[%s]\nglt=%s", objArr);
        }

        public String d(String str) {
            int iIntValue = ((Integer) k.this.f66b.getOrDefault(str, -1)).intValue();
            v0.b.c(k.f62c, "simowce get real fps config: " + iIntValue + " targetfps: " + this.f67a);
            if (iIntValue == -1) {
                return String.format("\"%d %d\"", Integer.valueOf(this.f67a), Integer.valueOf(this.f67a));
            }
            int iMin = Math.min(this.f67a, iIntValue);
            return String.format("\"%d %d\"", Integer.valueOf(iMin), Integer.valueOf(iMin));
        }

        public String e(String str) {
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[1] = this.f73g ? "enable" : "disable";
            return String.format("[%s]\nvrs=%s", objArr);
        }

        public List<HashMap<String, String>> f() {
            ArrayList arrayList = new ArrayList();
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            HashMap map = new HashMap();
            map.put("api", "GLES");
            map.put("TextureMaxAniso", decimalFormat.format(this.f68b));
            map.put("TextureFilteringQuality", k.this.m(this.f69c));
            map.put("FPSCap", String.valueOf(this.f67a));
            map.put("MipmapLOD", decimalFormat.format(this.f70d));
            map.put("GLT", this.f72f ? "TRUE" : "FALSE");
            map.put("DisablePrivateProfileData", this.f73g ? "TRUE" : "FALSE");
            HashMap map2 = new HashMap();
            map2.put("Vulkan", "Vulkan");
            map2.put("ro.vendor.qcom.adreno.qgl.MaxTextureAnisotropy", decimalFormat.format(this.f68b));
            map2.put("ro.vendor.qcom.adreno.qgl.TextureFilteringQuality", k.this.m(this.f69c));
            map2.put("ro.vendor.qcom.adreno.qgl.FPSCap", String.valueOf(this.f67a));
            map2.put("MipmapLOD", decimalFormat.format(this.f70d));
            map2.put("GLT", this.f72f ? "TRUE" : "FALSE");
            map2.put("ro.vendor.qcom.adreno.qgl.DisablePrivateProfileData", this.f73g ? "TRUE" : "FALSE");
            v0.b.a(k.f62c, "toList() OpenGL: " + map.toString());
            v0.b.a(k.f62c, "toList() Vulkan: " + map2.toString());
            arrayList.add(map);
            arrayList.add(map2);
            return arrayList;
        }

        public a(int i2, int i3, double d2, double d3) {
            this.f68b = i2;
            this.f69c = i3;
            this.f70d = d2;
            this.f71e = d3;
            this.f73g = false;
        }
    }
}
