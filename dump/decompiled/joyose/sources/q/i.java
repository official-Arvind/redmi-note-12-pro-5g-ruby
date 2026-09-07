package q;

import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.gpuprofile.manager.ProfileManager;
import com.xiaomi.joyose.enhance.novatek.NovaTekEnhanceContext;
import com.xiaomi.joyose.smartop.gamebooster.control.r;
import com.xiaomi.joyose.smartop.gamebooster.control.u;
import com.xiaomi.joyose.utils.x;
import java.util.HashMap;
import java.util.List;
import miui.util.FeatureParser;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3891a = "SmartPhoneTag_" + i.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3892b = FeatureParser.getInteger("support_max_fps", 120);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f3893c = "120";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f3894d = {"InputFPS", "TargetFPS", "MEMC", "MEMCMode", "LDSR", "LDSRMode", "SDR2HDR", "SDR2HDRMode", "Sharpness", "SharpnessMode", "3DLUT", "3DLUTMode", "LDSRV2Mode", "GEX", "GEXMode", "EMV", "EMVMode"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3895e = FeatureParser.getInteger("enhance_version", 1);

    public static String c(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("\"Category:0,");
        int i2 = 0;
        for (String str2 : str.split(",")) {
            if (i2 != 0) {
                sb.append(",");
            }
            String[] strArr = f3894d;
            if (i2 < strArr.length) {
                sb.append(strArr[i2]);
                sb.append(":");
                i2++;
            }
            sb.append(str2);
        }
        sb.append("\"");
        return sb.toString();
    }

    public static String d(Context context, String str, String str2, int i2) {
        int iI2 = b0.r2(context).I2(str);
        if (iI2 == -1 || i2 <= iI2) {
            return u.b(context).h(str, -1) != -1 ? p(str2) : str2;
        }
        return p(str2);
    }

    public static int e(Context context, String str) {
        int iH = u.b(context).h(str, f(context, str));
        if (iH == -1) {
            return 0;
        }
        return iH;
    }

    public static int f(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 1).uid;
        } catch (PackageManager.NameNotFoundException e2) {
            v0.b.c(f3891a, e2.getMessage());
            return -1;
        }
    }

    public static b g(Context context, String str, b bVar) {
        if (f3895e <= 1) {
            return bVar;
        }
        int policy = NovaTekEnhanceContext.getInstance(context).getPolicy();
        if (policy != 1 && policy != 2) {
            return u(context, str) ? b0.r2(context).J2(str) : bVar;
        }
        b bVarK2 = b0.r2(context).K2(str);
        if (bVarK2 != null) {
            return bVarK2;
        }
        v0.b.c(f3891a, "something could be error, perfpolicy not exist");
        return bVar;
    }

    public static int h(Context context, String str) {
        String str2;
        if (x.j(context, "CALCULATE_TARGET_FPS_" + str)) {
            str2 = "CALCULATE_TARGET_FPS_" + str;
        } else {
            str2 = "TARGET_FPS_" + str;
        }
        return Integer.parseInt(x.h(context, str2, "-1"));
    }

    public static a i(Context context, String str, b bVar, int i2) {
        if (f3895e <= 1) {
            return bVar.a(i2);
        }
        int policy = NovaTekEnhanceContext.getInstance(context).getPolicy();
        b bVarG = g(context, str, bVar);
        if (bVarG != bVar && (policy == 1 || policy == 2)) {
            i2 = policy ^ 3;
        }
        return bVarG.a(i2);
    }

    public static int j(Context context, String str) {
        List<Integer> list;
        int iB = 60;
        if (Settings.Secure.getInt(context.getContentResolver(), "user_refresh_rate", 120) == 60) {
            return 60;
        }
        b0 b0VarR2 = b0.r2(context);
        List<Integer> listT2 = b0VarR2.t2();
        if (b0VarR2.n0("low_display_refresh_rate_scenes_by_single_game")) {
            try {
                Object objA1 = b0VarR2.a1("low_display_refresh_rate_scenes_by_single_game");
                if ((objA1 instanceof HashMap) && (list = (List) ((HashMap) objA1).get(str)) != null && !list.isEmpty()) {
                    listT2 = list;
                }
            } catch (Exception e2) {
                v0.b.c(f3891a, "refresh_rate_scenes_by_single_game error: " + e2.getMessage());
            }
        }
        List<String> listD3 = b0VarR2.D3();
        int iE = com.xiaomi.joyose.utils.i.e(str);
        if (iE != -1 && listT2.contains(Integer.valueOf(iE)) && listD3.contains(str)) {
            v0.b.a(f3891a, "low scene to limit " + iE);
            return 60;
        }
        int iH = h(context, str);
        int iQ2 = b0VarR2.q2(str);
        if (iH != -1) {
            iB = com.xiaomi.joyose.utils.i.b(iH, b0VarR2.C3());
        } else if (iQ2 > 0) {
            iB = iQ2;
        }
        v0.b.a(f3891a, "targetFps " + iH + " highFps " + iQ2);
        return iB;
    }

    public static void k(final Context context) {
        if (f3895e <= 1) {
            f.d().e("", "\"SceneID:0000\"", -1, true);
        } else if (b0.r2(context).H2()) {
            r.d().g(3, new Runnable() { // from class: q.g
                @Override // java.lang.Runnable
                public final void run() {
                    i.m(context);
                }
            });
        } else {
            com.xiaomi.joyose.enhance.c.e().i(0, Settings.Secure.getInt(context.getContentResolver(), "user_refresh_rate", 120), "\"SceneID:0000\"", "null");
        }
    }

    public static void l(Context context) {
        if (f3895e > 1 && com.xiaomi.joyose.enhance.c.e().f()) {
            k(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(Context context) {
        com.xiaomi.joyose.enhance.c.e().i(0, Settings.Secure.getInt(context.getContentResolver(), "user_refresh_rate", 120), "\"SceneID:0000\"", "null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(int i2, String str) {
        com.xiaomi.joyose.enhance.c.e().i(1, i2, str, "null");
    }

    public static boolean o(Context context, String str) {
        return y.d.f(context) && str.equals(com.xiaomi.joyose.smartop.gamebooster.control.f.v(context).q());
    }

    private static String p(String str) {
        return !str.contains("GEX") ? str : str.replaceAll(",?GEX:[01],GEXMode:\\w+", "");
    }

    public static void q(String str) throws Throwable {
        try {
            com.xiaomi.joyose.utils.j.l("/data/system/mcd/emv_status", new String[]{String.valueOf(str.contains("EMV") ? 1 : 0)}, false);
        } catch (Exception e2) {
            v0.b.c(f3891a, "emv error: " + e2.getMessage());
        }
    }

    public static void r(Context context, String str, final String str2, final int i2) {
        if (f3895e <= 1) {
            f.d().e(str, str2, i2, false);
        } else if (b0.r2(context).H2()) {
            r.d().g(3, new Runnable() { // from class: q.h
                @Override // java.lang.Runnable
                public final void run() {
                    i.n(i2, str2);
                }
            });
        } else {
            com.xiaomi.joyose.enhance.c.e().i(1, i2, str2, "null");
        }
    }

    public static void s(Context context, String str) {
        t(context, str, f3893c);
    }

    public static void t(Context context, String str, String str2) {
        List<HashMap<String, String>> listG = ProfileManager.g(context, str);
        if (listG == null) {
            return;
        }
        v0.b.a(f3891a, listG.toString());
        for (HashMap<String, String> map : listG) {
            if (map.containsKey("FPSCap")) {
                f3893c = map.get("FPSCap");
                map.put("FPSCap", str2);
            }
            if (map.containsKey("ro.vendor.qcom.adreno.qgl.FPSCap")) {
                f3893c = map.get("ro.vendor.qcom.adreno.qgl.FPSCap");
                map.put("ro.vendor.qcom.adreno.qgl.FPSCap", str2);
            }
        }
        ProfileManager.k(context, str, listG);
    }

    public static boolean u(Context context, String str) {
        return f3895e > 1 && b0.r2(context).J2(str) != null && !j0.b.a(context).b() && NovaTekEnhanceContext.getInstance(context).getPolicy() == 0;
    }

    public static void v(Context context, Runnable runnable) {
        if (f3895e <= 1 || !b0.r2(context).H2()) {
            runnable.run();
        } else {
            r.d().g(1004, runnable);
        }
    }
}
