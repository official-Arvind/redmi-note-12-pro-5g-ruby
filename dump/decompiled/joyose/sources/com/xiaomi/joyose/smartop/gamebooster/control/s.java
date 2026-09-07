package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import c0.b0;
import c0.f0;
import com.xiaomi.joyose.utils.z;
import java.util.HashMap;
import java.util.Map;
import p0.v;

/* JADX INFO: loaded from: classes.dex */
public class s implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1486b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Integer> f1487c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1488d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1489e = "";

    public s(Context context) {
        this.f1485a = context;
    }

    private void b() {
        if (this.f1488d != -1) {
            z.k.j(this.f1485a).g(this.f1488d);
            this.f1488d = -1;
        }
    }

    @Override // p0.v
    public void a(float f2) {
        String strQ = z.p(this.f1485a).q();
        Integer num = this.f1487c.get(this.f1486b);
        int iIntValue = num != null ? num.intValue() : 0;
        f0 f0VarP3 = b0.r2(this.f1485a).P3(this.f1486b, strQ);
        if (f0VarP3 == null || f0VarP3.b()) {
            v0.b.a("TLF", "onThermalInfoUpdate, tempCmdConfig is null or empty");
            return;
        }
        String strA = f0VarP3.a(iIntValue, f2);
        if (strA == null) {
            v0.b.a("TLF", "onThermalInfoUpdate, cmdStr is null");
            return;
        }
        v0.b.a("TLF", "onThermalInfoUpdate, tempCmdConfig: " + f0VarP3 + ", packageName: " + this.f1486b + ", gameMode: " + strQ + ", targetFps: " + iIntValue + ", currentTemp: " + f2 + ", cmdStr: " + strA);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1486b);
        sb.append("-");
        sb.append(strQ);
        sb.append("-");
        sb.append(iIntValue);
        sb.append("-");
        sb.append(f2);
        sb.append("-");
        sb.append(strA);
        v0.b.d("TLF", sb.toString());
        if (!strA.equals(this.f1489e)) {
            this.f1489e = strA;
            b();
            this.f1488d = z.j.h(this.f1485a).b(new String[]{strA}, null);
        }
        if (strA.contains("MA#")) {
            p pVarX = f.v(this.f1485a).x();
            String strI = pVarX.i();
            float fH = pVarX.h(strQ);
            if (!pVarX.j() || strI == null || strI.isEmpty() || fH <= 0.0f || f2 >= fH) {
                return;
            }
            String str = "glk#MA#" + strI;
            z.j.h(this.f1485a).b(new String[]{str}, null);
            v0.b.d("TLF", "override glk by sgameThreadAbnormalMonitor, cmd: " + str);
        }
    }

    public void c() {
        this.f1486b = "";
        b();
        this.f1489e = "";
    }

    public void d(String str) {
        this.f1486b = str;
    }

    public void e(String str, int i2) {
        this.f1487c.put(str, Integer.valueOf(i2));
    }
}
