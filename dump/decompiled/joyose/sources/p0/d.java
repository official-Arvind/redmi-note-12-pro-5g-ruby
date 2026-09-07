package p0;

import android.content.Context;
import android.os.Build;
import c0.b0;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<String, a> f3595c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d f3596d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f3597e = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f3599b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3604e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f3605f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f3606g;

        private a() {
        }

        public String b() {
            return this.f3606g;
        }

        public String c() {
            return this.f3605f;
        }

        public String d() {
            return this.f3602c;
        }

        public String e() {
            return this.f3604e;
        }

        public String f() {
            return this.f3601b;
        }

        public void g(String str) {
            this.f3606g = str;
        }

        public void h(String str) {
            this.f3605f = str;
        }

        public void i(String str) {
            this.f3602c = str;
        }

        public void j(String str) {
            this.f3604e = str;
        }

        public void k(String str) {
            this.f3601b = str;
        }

        public void l(String str) {
            this.f3600a = str;
        }

        public void m(int i2) {
            this.f3603d = i2;
        }
    }

    private d(Context context) {
        this.f3598a = context;
        this.f3599b = b0.r2(context);
    }

    public static d a(Context context) {
        d dVar = f3596d;
        return dVar == null ? new d(context) : dVar;
    }

    private void b() {
        f3595c = new HashMap();
        Iterator<String> it = this.f3599b.z3().iterator();
        while (it.hasNext()) {
            String[] strArrSplit = it.next().split(";");
            if (strArrSplit.length != 4) {
                v0.b.a("SmartPhoneTag_gaisr", "AISR parse error");
                return;
            }
            try {
                a aVar = new a();
                if (Build.VERSION.SDK_INT >= 33) {
                    aVar.l(strArrSplit[0]);
                    aVar.j(strArrSplit[1]);
                    aVar.h(strArrSplit[2]);
                    aVar.g(strArrSplit[3]);
                } else {
                    aVar.l(strArrSplit[0]);
                    aVar.k(strArrSplit[1]);
                    aVar.i(strArrSplit[2]);
                    aVar.m(Integer.parseInt(strArrSplit[3]));
                }
                f3595c.put(strArrSplit[0], aVar);
            } catch (Exception e2) {
                v0.b.c("SmartPhoneTag_gaisr", "parse int error.\n" + e2.toString());
            }
        }
    }

    private static void d(String str) throws Throwable {
        if (com.xiaomi.joyose.utils.j.g("/data/system/mcd/gaisr.ini")) {
            if (Build.VERSION.SDK_INT >= 33) {
                com.xiaomi.joyose.utils.j.l("/data/system/mcd/gaisr.ini", new String[]{"[CUSTOMIZE_GAISR]\n" + str + "=\"0 0,game\""}, false);
            } else {
                com.xiaomi.joyose.utils.j.c(new File("/data/system/mcd/gaisr.ini"));
            }
            v0.b.a("SmartPhoneTag_gaisr", "Aisr file is reset");
        }
        y0.f.e("vendor.debug.gpu.aisr_debug", "");
        y0.f.e("vendor.debug.gpu.aisr_disable", "");
        y0.f.e("vendor.debug.gpu.aisr_freq", "");
        y0.f.e("vendor.debug.gpu.aisr_freq_keep", "");
    }

    public static void e() {
        f3597e = true;
    }

    private void f(String str) throws Throwable {
        a aVar;
        if (!this.f3599b.Z0()) {
            v0.b.a("SmartPhoneTag_gaisr", "Aisr disable, return");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[CUSTOMIZE_GAISR]");
        sb.append("\n");
        if (f3595c.containsKey(str) && (aVar = f3595c.get(str)) != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                String strE = aVar.e();
                String strC = aVar.c();
                String strB = aVar.b();
                sb.append(str);
                sb.append("=\"");
                sb.append(strE);
                sb.append(" ");
                sb.append(strC);
                sb.append(",");
                sb.append(strB);
                sb.append("\"");
            } else {
                String strF = aVar.f();
                String strD = aVar.d();
                sb.append(str);
                sb.append("=\"");
                sb.append(strF);
                sb.append(" ");
                sb.append(strD);
                sb.append("\"");
            }
        }
        com.xiaomi.joyose.utils.j.l("/data/system/mcd/gaisr.ini", new String[]{sb.toString()}, false);
        y0.f.e("vendor.debug.gpu.aisr_debug", "1");
        y0.f.e("vendor.debug.gpu.aisr_disable", "0");
        y0.f.e("vendor.debug.gpu.aisr_freq", "0");
        y0.f.e("vendor.debug.gpu.aisr_freq_keep", "1");
    }

    public static void g(Context context, String str, String str2, String str3) {
        boolean z2;
        v0.b.a("SmartPhoneTag_gaisr", "updateGPUAiarTunerConfig, packageName: " + str + ", GPUTunerMode: " + str2 + ", GPUTunerGDPVO: " + str3);
        if ("POWERSAVE".equals(str2) || "BALANCE".equals(str2)) {
            z2 = true;
            v0.b.a("SmartPhoneTag_gaisr", str + " GPUTunerConfig is open Gaisr:true");
        } else {
            z2 = false;
        }
        com.xiaomi.joyose.utils.x.m(context, "GPUTUNER_AISR_STATUS", str, z2);
    }

    public void c(String str) {
        boolean zA = false;
        if (f3597e) {
            b();
            v0.b.a("SmartPhoneTag_gaisr", "aisr init...");
            f3597e = false;
        }
        int i2 = -1;
        if (!f3595c.containsKey(str)) {
            v0.b.a("SmartPhoneTag_gaisr", "config is null, return");
            return;
        }
        a aVar = f3595c.get(str);
        if (aVar != null) {
            i2 = aVar.f3603d;
            zA = com.xiaomi.joyose.utils.x.a(this.f3598a, "GPUTUNER_AISR_STATUS", str, false);
        }
        if ((i2 <= com.xiaomi.joyose.utils.c.c(this.f3598a, str) && i2 != 0) || !zA) {
            d(str);
            v0.b.a("SmartPhoneTag_gaisr", "Aisr is closed");
            return;
        }
        try {
            File file = new File("/data/system/mcd/gaisr.ini");
            String strH = com.xiaomi.joyose.utils.j.h("/data/system/mcd/gaisr.ini");
            if (!file.exists() || strH == null || !strH.contains(str) || strH.contains("0 0")) {
                f(str);
                v0.b.a("SmartPhoneTag_gaisr", "Aisr is open, Version pass and the GPUTurbo is normal setting");
            } else {
                v0.b.a("SmartPhoneTag_gaisr", "GAISR is ready");
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_gaisr", "file path is error.\n" + e2.toString());
        }
    }
}
