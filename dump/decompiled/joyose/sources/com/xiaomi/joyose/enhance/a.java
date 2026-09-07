package com.xiaomi.joyose.enhance;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import c0.b0;
import com.xiaomi.joyose.enhance.iris.IrisEnhanceContext;
import com.xiaomi.joyose.enhance.novatek.NovaTekEnhanceContext;
import com.xiaomi.joyose.smartop.gamebooster.control.i;
import com.xiaomi.joyose.smartop.gamebooster.control.k;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.u;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import miui.app.MiuiFreeFormManager;
import miui.util.FeatureParser;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f1022j = "SmartPhoneTag_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static a f1023k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f1025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1026c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1027d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f1029f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<String, Boolean> f1030g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile int f1031h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f1032i = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f1028e = new ArrayList(Arrays.asList("ro.vendor.display.iris_x7.support", "ro.vendor.gpp.frc.support", "ro.vendor.xiaomi.sr.support"));

    private a(Context context) {
        this.f1024a = context;
    }

    private void H(String str, int i2, int i3) {
        i iVar;
        int iM;
        if (this.f1027d && Utils.A(this.f1024a) && (iVar = k.v(this.f1024a).f1437q.get(str)) != null) {
            if (i3 != 0) {
                iVar.l0(i3);
            } else {
                if (i2 != 2 || (iM = m(str)) == 0) {
                    return;
                }
                iVar.l0(iM);
            }
        }
    }

    private void a() {
        if (this.f1026c) {
            return;
        }
        this.f1026c = true;
        if (this.f1025b != null || b() || c()) {
            return;
        }
        for (String str : this.f1028e) {
            boolean zBooleanValue = y0.f.c(str, false).booleanValue();
            String str2 = f1022j;
            v0.b.d(str2, str + " " + zBooleanValue);
            if (zBooleanValue) {
                str.hashCode();
                switch (str) {
                    case "ro.vendor.display.iris_x7.support":
                        this.f1025b = IrisEnhanceContext.o(this.f1024a);
                        break;
                    case "ro.vendor.xiaomi.sr.support":
                        if (y0.f.c("ro.vendor.xiaomi.sr.compat", false).booleanValue()) {
                            this.f1025b = t.c.a(this.f1024a);
                            break;
                        } else {
                            this.f1025b = t.d.a(this.f1024a);
                            break;
                        }
                        break;
                    case "ro.vendor.gpp.frc.support":
                        this.f1025b = l.a.u(this.f1024a);
                        break;
                    default:
                        v0.b.c(str2, "unknown enhance property");
                        return;
                }
                this.f1027d = true;
                return;
            }
        }
    }

    private boolean b() {
        String string = FeatureParser.getString("support_dual_dpu");
        if (TextUtils.isEmpty(string)) {
            v0.b.a(f1022j, "checkExtraFeature fail");
            return false;
        }
        string.hashCode();
        if (string.equals("NT")) {
            this.f1025b = NovaTekEnhanceContext.getInstance(this.f1024a);
        } else {
            if (!string.equals("CUSTOMIZE")) {
                return false;
            }
            this.f1025b = j.b.p(this.f1024a);
        }
        this.f1027d = true;
        v0.b.a(f1022j, "checkExtraFeature: " + string);
        return true;
    }

    private boolean c() {
        String string = FeatureParser.getString("game_enhance_feature_name");
        if (TextUtils.isEmpty(string)) {
            v0.b.a(f1022j, "checkGameFeature fail, type: " + string);
            return false;
        }
        String str = f1022j;
        v0.b.a(str, "checkGameFeature: " + string);
        string.hashCode();
        switch (string) {
            case "game_enhance_frc_sr":
                this.f1025b = b.a(this.f1024a);
                this.f1027d = true;
                return true;
            case "game_enhance_fisr":
                if (o() < 1) {
                    v0.b.c(str, "type: game_enhance_fisrinit fail");
                    return false;
                }
                this.f1025b = o.i.v(this.f1024a);
                this.f1027d = true;
                return true;
            case "MIFI_SR":
                if (y0.f.d("ro.vendor.display.hyperos.miDualDPU_gamebox_version", 0) != 3) {
                    return false;
                }
                this.f1025b = t.b.b(this.f1024a);
                this.f1027d = true;
                return true;
            default:
                v0.b.c(str, "unknown enhance type");
                return false;
        }
    }

    private boolean d(String str, int i2) {
        if (w(str) || i2 != 2) {
            return false;
        }
        for (o.b bVar : b0.r2(this.f1024a).d2()) {
            if (bVar.e().contains(str)) {
                return bVar.g();
            }
        }
        return false;
    }

    public static a p(Context context) {
        if (f1023k == null) {
            f1023k = new a(context);
        }
        return f1023k;
    }

    private boolean x(String str, int i2) {
        for (o.b bVar : b0.r2(this.f1024a).d2()) {
            if (bVar.e().contains(str)) {
                return bVar.k(i2);
            }
        }
        return false;
    }

    public void A(int i2, String str, boolean z2) {
        if (Boolean.TRUE.equals(this.f1030g.getOrDefault(str, Boolean.FALSE)) == z2) {
            v0.b.a(f1022j + i2, "ignore the same state " + z2);
            return;
        }
        if (Binder.getCallingUid() != 1000) {
            v0.b.a(f1022j + i2, "ignore uid not 1000 process");
            return;
        }
        try {
            this.f1030g.put(str, Boolean.valueOf(z2));
            String strValueOf = String.valueOf(107);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(strValueOf, new JSONObject().put("switchState", z2));
            com.xiaomi.joyose.utils.b0.b(this.f1024a).a(strValueOf, jSONObject.toString());
            v0.b.d(f1022j + i2, "notifyFrameInsertToTencentByTGPA " + jSONObject.toString());
        } catch (Exception e2) {
            v0.b.c(f1022j + i2, e2.getMessage());
        }
    }

    public void B(String str, String str2) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.notifyPackageChange(str, str2);
        }
    }

    public void C(String str, Object obj) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.onTGPAParamsUpdate(str, obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Multi-variable type inference failed */
    public String D(String str, int i2, String str2) {
        Object[] objArr;
        int iN;
        int i3;
        int i4;
        a();
        if (this.f1025b != null && x(str, i2)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString(com.xiaomi.onetrack.api.a.f1896a);
                int i5 = this.f1031h;
                int iHashCode = strOptString.hashCode();
                if (iHashCode != -293718021) {
                    if (iHashCode != 1478018183) {
                        if (iHashCode == 1860421445 && strOptString.equals("isSupport")) {
                            objArr = 0;
                        } else {
                            objArr = -1;
                        }
                    } else if (strOptString.equals("getSwitchState")) {
                        objArr = 1;
                    } else {
                        objArr = -1;
                    }
                } else if (strOptString.equals("setSwitchState")) {
                    objArr = 2;
                } else {
                    objArr = -1;
                }
                if (objArr == 0) {
                    jSONObject2.put("isSupport", e(str));
                } else if (objArr != 1) {
                    if (objArr == 2) {
                        if (i5 == -1) {
                            v0.b.c(f1022j, "error policy to set state " + i5);
                        } else {
                            JSONObject jSONObject3 = new JSONObject();
                            boolean zOptBoolean = jSONObject.optBoolean("switchState", false);
                            if (i5 != 0) {
                                v0.b.d(f1022j, "set state " + zOptBoolean + ", now policy is " + i5);
                                this.f1032i = true;
                                jSONObject3.put("PerformancePolicy", 0);
                            }
                            int iM = s(str) ? m(str) : 0;
                            if (!zOptBoolean) {
                                if (iM == 0) {
                                    v0.b.a(f1022j, "nothing to do, adjust performance policy");
                                } else if (iM != 1) {
                                    if (iM != 2) {
                                        if (iM != 4) {
                                            v0.b.c(f1022j, "unknown status for close " + iM);
                                        } else {
                                            i3 = 1;
                                        }
                                    } else if (!d(str, iM)) {
                                        i3 = 1;
                                    }
                                }
                                i3 = 0;
                            } else if (iM == 0) {
                                i3 = 0;
                            } else {
                                if (iM != 1) {
                                    if (iM == 2) {
                                        if ((w(str) ? (char) 4 : (char) 1) == 4) {
                                            i3 = 1;
                                        }
                                    } else if (iM != 4) {
                                        v0.b.c(f1022j, "unknown status for open " + iM);
                                    } else {
                                        i4 = 1;
                                    }
                                    i3 = 0;
                                } else {
                                    i4 = 0;
                                }
                                v0.b.h(f1022j, "customize already enhance " + iM);
                                i3 = i4;
                            }
                            jSONObject2.put("switchState", zOptBoolean);
                            this.f1030g.put(str, Boolean.valueOf(zOptBoolean));
                            jSONObject3.put("isSupportSuperResolutionWithFrameInsert", w(str));
                            jSONObject3.put("FrameInsert", zOptBoolean ? 1 : 0);
                            jSONObject3.put("SuperResolution", i3);
                            com.xiaomi.joyose.securitycenter.e.a(this.f1024a, 1, jSONObject3.toString());
                            v0.b.a(f1022j, "callback to gputuner :" + jSONObject3.toString());
                        }
                    }
                } else if (i5 == -1) {
                    v0.b.c(f1022j, "error policy to get state " + i5);
                    jSONObject2.put("switchState", this.f1030g.getOrDefault(str, Boolean.FALSE));
                } else {
                    if (i5 == 0) {
                        iN = s(str) ? m(str) : 0;
                    } else {
                        iN = n(str);
                    }
                    boolean zD = iN == 1 || iN == 4;
                    if (!zD && i5 == 0) {
                        zD = d(str, iN);
                    }
                    jSONObject2.put("switchState", zD);
                }
                v0.b.d(f1022j, "call action:" + strOptString + " , result = " + jSONObject2.toString());
                return jSONObject2.toString();
            } catch (Exception e2) {
                v0.b.c(f1022j, "parse json error " + e2);
            }
        }
        return null;
    }

    public void E(int i2, MiuiFreeFormManager.MiuiFreeFormStackInfo miuiFreeFormStackInfo) {
        a();
        e eVar = this.f1025b;
        if (eVar == null) {
            return;
        }
        String str = miuiFreeFormStackInfo.packageName;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5 && i2 != 16 && i2 != 17) {
                        switch (i2) {
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                                break;
                            default:
                                v0.b.c(f1022j, "unknown action: " + i2);
                                break;
                        }
                        return;
                    }
                }
            }
            eVar.onGameInSmallWindow(str, 0);
            return;
        }
        eVar.onGameInSmallWindow(str, 1);
    }

    public void F(Configuration configuration) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.onConfigurationChanged(configuration);
        }
    }

    public void G(String str) {
        H(str, 2, n(str));
    }

    public void I(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.screenOff(str);
        }
    }

    public void J(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.screenOn(str);
        }
    }

    public void K(String str, boolean z2) {
        if (this.f1029f.contains(str)) {
            return;
        }
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.setEnhanceOn(str, z2);
            if (!x(str, 107)) {
                v0.b.a(f1022j, "set on ignore not support cmd");
                return;
            }
            if (this.f1031h == 0) {
                int iM = z2 ? m(str) : 0;
                if (z2 && iM == 0) {
                    return;
                }
                A(1, str, f(str, iM));
            }
        }
    }

    public void L(String str, int i2) {
        if (this.f1029f.contains(str)) {
            return;
        }
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.setEnhanceStatus(str, i2);
            H(str, 1, i2);
            if (!x(str, 107)) {
                v0.b.a(f1022j, "set status ignore not support cmd");
            } else if (this.f1031h == 0) {
                A(1, str, f(str, i2));
            }
        }
    }

    public void M(String str, int i2) {
        boolean z2 = i2 == -1 || this.f1031h == -1;
        this.f1031h = i2;
        if (this.f1029f.contains(str)) {
            return;
        }
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.setPerformancePolicy(str, i2);
            if (v(str)) {
                int iN = n(str);
                H(str, 2, iN);
                if (z2) {
                    v0.b.a(f1022j, "ignore policy exit or first come " + i2);
                    return;
                }
                if (!x(str, 107)) {
                    v0.b.a(f1022j, "set policy ignore not support cmd");
                    return;
                }
                boolean zF = f(str, iN);
                if (!zF && i2 == 0) {
                    if (this.f1032i) {
                        this.f1032i = false;
                        v0.b.a(f1022j, "ignore policy change from tgpa to avoid ui bounce");
                        return;
                    }
                    zF = f(str, s(str) ? m(str) : 0);
                }
                A(2, str, zF);
            }
        }
    }

    public void N(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.updateThermalConfig(str);
        }
    }

    public boolean e(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.checkIfSupportFrameInsert(str);
        }
        return false;
    }

    public boolean f(String str, int i2) {
        if (i2 == 1 || i2 == 4) {
            return true;
        }
        if (i2 == 0) {
            return false;
        }
        return i2 != 2 ? Boolean.TRUE.equals(this.f1030g.getOrDefault(str, Boolean.FALSE)) : d(str, i2);
    }

    public void g(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.dump(fileDescriptor, printWriter, strArr);
        }
    }

    public void h() {
        this.f1026c = false;
        a();
    }

    public void i() {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.setEnhanceOn(com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f1024a).q(), false);
        }
        this.f1027d = false;
        this.f1025b = null;
    }

    public void j(List<String> list) {
        a();
        if (this.f1025b == null || list == null) {
            return;
        }
        this.f1029f = list;
        String strQ = com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f1024a).q();
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.equals(strQ)) {
                this.f1025b.setPerformancePolicy(str, -1);
                this.f1025b.setEnhanceOn(str, false);
            }
        }
    }

    public int k(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.getEnhanceActionKeyIndex(str);
        }
        return 0;
    }

    public int l(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.getEnhanceDynamicFps(str);
        }
        return -1;
    }

    public int m(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.getEnhanceStatus(str);
        }
        return 0;
    }

    public int n(String str) {
        e eVar;
        a();
        if (!v(str) || (eVar = this.f1025b) == null) {
            return 0;
        }
        return eVar.getEnhanceStatusByPolicy(str);
    }

    public int o() {
        Bundle bundleE = u.e("com.miui.securitycenter");
        if (bundleE == null) {
            return -1;
        }
        int i2 = bundleE.getInt("game_turbo_api_version");
        v0.b.d(f1022j, "game turbo api version: " + i2);
        return i2;
    }

    public int[] q(String str) {
        a();
        e eVar = this.f1025b;
        return eVar != null ? eVar.getPictureEnhanceSupportType(str) : new int[2];
    }

    public boolean r(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.isContainsFrameInsert(str);
        }
        return false;
    }

    public boolean s(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.isEnhanceOn(str);
        }
        return false;
    }

    public boolean t(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.isFrameInsertWorking(str);
        }
        return false;
    }

    public int u(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.isSupportEnhance(str);
        }
        return 0;
    }

    public boolean v(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.isSupportPerformancePolicy(str);
        }
        return false;
    }

    public boolean w(String str) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            return eVar.isSupportSuperResolutionWithFrameInsert(str);
        }
        return false;
    }

    public boolean y() {
        return this.f1027d;
    }

    public void z(boolean z2) {
        a();
        e eVar = this.f1025b;
        if (eVar != null) {
            eVar.notifyCGame(z2);
        }
    }
}
