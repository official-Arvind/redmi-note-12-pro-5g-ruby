package p0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.cloud.cloudAnalysis.PowerSaveDynamicFps;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.y;
import com.xiaomi.joyose.utils.z;
import java.util.HashMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class o implements com.xiaomi.joyose.smartop.gamebooster.control.m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static o f3721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f3722q = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f3723a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f3727e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f3731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f3732j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3724b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3725c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3726d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3728f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f3729g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HandlerThread f3730h = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3733k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3734l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3735m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3736n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3737o = true;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            synchronized (o.f3722q) {
                o.this.f();
                o.this.f3729g.sendEmptyMessageDelayed(1, ((long) o.this.f3724b) * 1000);
            }
        }
    }

    private o(Context context) {
        this.f3732j = context;
        this.f3723a = b0.r2(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0298 A[Catch: Exception -> 0x02f6, TryCatch #0 {Exception -> 0x02f6, blocks: (B:93:0x026c, B:95:0x0278, B:97:0x0284, B:99:0x028a, B:100:0x0292, B:102:0x0298, B:104:0x02a8), top: B:173:0x026c }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02a8 A[Catch: Exception -> 0x02f6, TRY_LEAVE, TryCatch #0 {Exception -> 0x02f6, blocks: (B:93:0x026c, B:95:0x0278, B:97:0x0284, B:99:0x028a, B:100:0x0292, B:102:0x0298, B:104:0x02a8), top: B:173:0x026c }] */
    /* JADX WARN: Code duplicated, block: B:113:0x038f  */
    /* JADX WARN: Code duplicated, block: B:118:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b4 A[LOOP:1: B:116:0x039e->B:120:0x03b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:130:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:134:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:137:0x0437 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0439  */
    /* JADX WARN: Code duplicated, block: B:143:0x047b A[Catch: Exception -> 0x0523, TryCatch #1 {Exception -> 0x0523, blocks: (B:141:0x0473, B:143:0x047b, B:145:0x0489, B:147:0x048d, B:149:0x0495, B:151:0x049b, B:153:0x04a3, B:155:0x04d9, B:157:0x04e1, B:159:0x04e7, B:161:0x04ef), top: B:175:0x0473 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x048d A[Catch: Exception -> 0x0523, TryCatch #1 {Exception -> 0x0523, blocks: (B:141:0x0473, B:143:0x047b, B:145:0x0489, B:147:0x048d, B:149:0x0495, B:151:0x049b, B:153:0x04a3, B:155:0x04d9, B:157:0x04e1, B:159:0x04e7, B:161:0x04ef), top: B:175:0x0473 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0495 A[Catch: Exception -> 0x0523, TryCatch #1 {Exception -> 0x0523, blocks: (B:141:0x0473, B:143:0x047b, B:145:0x0489, B:147:0x048d, B:149:0x0495, B:151:0x049b, B:153:0x04a3, B:155:0x04d9, B:157:0x04e1, B:159:0x04e7, B:161:0x04ef), top: B:175:0x0473 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:155:0x04d9 A[Catch: Exception -> 0x0523, TryCatch #1 {Exception -> 0x0523, blocks: (B:141:0x0473, B:143:0x047b, B:145:0x0489, B:147:0x048d, B:149:0x0495, B:151:0x049b, B:153:0x04a3, B:155:0x04d9, B:157:0x04e1, B:159:0x04e7, B:161:0x04ef), top: B:175:0x0473 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x057c  */
    /* JADX WARN: Code duplicated, block: B:168:0x057e  */
    /* JADX WARN: Code duplicated, block: B:170:0x058c  */
    /* JADX WARN: Code duplicated, block: B:179:0x030f A[EDGE_INSN: B:179:0x030f->B:111:0x030f BREAK  A[LOOP:0: B:100:0x0292->B:106:0x02ed], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x03b9 A[EDGE_INSN: B:181:0x03b9->B:121:0x03b9 BREAK  A[LOOP:1: B:116:0x039e->B:120:0x03b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0142  */
    /* JADX WARN: Code duplicated, block: B:40:0x014d  */
    /* JADX WARN: Code duplicated, block: B:46:0x015e  */
    /* JADX WARN: Code duplicated, block: B:49:0x016d  */
    /* JADX WARN: Code duplicated, block: B:50:0x017e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0190  */
    /* JADX WARN: Code duplicated, block: B:57:0x0195  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x020d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0226  */
    /* JADX WARN: Code duplicated, block: B:79:0x0231  */
    /* JADX WARN: Code duplicated, block: B:81:0x0234  */
    /* JADX WARN: Code duplicated, block: B:85:0x023e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0249  */
    /* JADX WARN: Code duplicated, block: B:88:0x0258  */
    /* JADX WARN: Code duplicated, block: B:91:0x0268  */
    /* JADX WARN: Code duplicated, block: B:95:0x0278 A[Catch: Exception -> 0x02f6, TryCatch #0 {Exception -> 0x02f6, blocks: (B:93:0x026c, B:95:0x0278, B:97:0x0284, B:99:0x028a, B:100:0x0292, B:102:0x0298, B:104:0x02a8), top: B:173:0x026c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0195, please report this as an issue */
    public void f() throws Throwable {
        String str;
        TreeMap<Integer, TreeMap<Float, String>> treeMapZ2;
        TreeMap<Float, String> treeMap;
        String str2;
        TreeMap<Float, String> treeMap2;
        int iB;
        int i2;
        String strA;
        String strA2;
        boolean z2;
        int i3;
        float fFloatValue;
        Object objA1;
        TreeMap treeMap3;
        TreeMap<Float, String> treeMap4;
        TreeMap<Integer, TreeMap<Float, String>> treeMapZ3;
        String str3;
        String str4;
        String str5;
        TreeMap<Integer, TreeMap<Float, String>> treeMapR2;
        String str6;
        TreeMap<Integer, TreeMap<Float, String>> treeMapS2;
        TreeMap<Integer, TreeMap<Float, String>> treeMapB3;
        String str7;
        String str8;
        String strQ = z.p(this.f3732j).q();
        String strH = com.xiaomi.joyose.utils.j.h("/data/system/mcd/df");
        this.f3727e = com.xiaomi.joyose.utils.q.c(this.f3732j);
        this.f3726d = com.xiaomi.joyose.utils.q.b(this.f3732j, this.f3731i);
        boolean zT = com.xiaomi.joyose.enhance.a.p(this.f3732j).t(this.f3731i);
        boolean zQ = o.d.g(this.f3732j).q(this.f3731i);
        if (zT && zQ) {
            this.f3726d = o.d.g(this.f3732j).j();
        }
        j(this.f3727e);
        String strH2 = Utils.h();
        String strE = com.xiaomi.joyose.smartop.gamebooster.control.u.b(this.f3732j).e(this.f3731i);
        boolean z3 = y0.f.d("persist.sys.muiltdisplay_type", 0) == 2 || (y0.f.d("persist.sys.multi_display_type", 1) & 15) == 4;
        int iF = com.xiaomi.joyose.smartop.gamebooster.control.u.b(this.f3732j).f(this.f3731i);
        try {
            if ("MGAME".equals(strQ)) {
                if (iF != -1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("PID_RE");
                    sb.append(iF);
                    str5 = "PID_M";
                    sb.append("_M");
                    String string = sb.toString();
                    treeMapS2 = this.f3723a.U2(this.f3731i, iF);
                    str6 = string;
                } else {
                    str5 = "PID_M";
                    if ("HIGH_QUALITY".equals(strE) && strH2.equals("FHD")) {
                        treeMapS2 = this.f3723a.N2(this.f3731i);
                        str6 = "PID_HQ1_M";
                    } else if ("HIGH_QUALITY".equals(strE) && strH2.equals("WQHD")) {
                        treeMapS2 = this.f3723a.P2(this.f3731i);
                        str6 = "PID_HQ2_M";
                    } else {
                        if (t.e.c() != 1) {
                            if (!z3 || Settings.Global.getInt(this.f3732j.getContentResolver(), "device_posture", 0) == 3) {
                                treeMapR2 = this.f3723a.R2(this.f3731i);
                                str6 = str5;
                            } else {
                                treeMapS2 = this.f3723a.S2(this.f3731i);
                                str6 = "PID_M_Fold";
                            }
                            if (z.p(this.f3732j).m().equals("GameAndWechat")) {
                                treeMapB3 = this.f3723a.b3(this.f3731i);
                                str6 = "PID_Wechat";
                            } else {
                                treeMapB3 = treeMapR2;
                            }
                            if (treeMapB3 != null || treeMapB3.isEmpty()) {
                                treeMapZ2 = this.f3723a.R2(this.f3731i);
                                str7 = str5;
                            } else {
                                String str9 = str6;
                                treeMapZ2 = treeMapB3;
                                str7 = str9;
                            }
                            str8 = str7;
                            if (treeMapZ2 != null) {
                                str = str8;
                                treeMap = treeMapZ2.get(Integer.valueOf(this.f3726d));
                            } else {
                                str = str8;
                            }
                            if ("TGAME".equals(strQ)) {
                                str2 = "PID_T";
                                if (iF != -1) {
                                    str3 = "PID_RE" + iF + "_T";
                                    treeMapZ3 = this.f3723a.V2(this.f3731i, iF);
                                } else if (!"HIGH_QUALITY".equals(strE) && strH2.equals("FHD")) {
                                    treeMapZ3 = this.f3723a.O2(this.f3731i);
                                    str3 = "PID_HQ1_T";
                                } else if (!"HIGH_QUALITY".equals(strE) && strH2.equals("WQHD")) {
                                    treeMapZ3 = this.f3723a.Q2(this.f3731i);
                                    str3 = "PID_HQ2_T";
                                } else if (t.e.c() == 1) {
                                    treeMapZ3 = this.f3723a.X2(this.f3731i);
                                    str3 = "PID_SR_T";
                                } else if (z3 || Settings.Global.getInt(this.f3732j.getContentResolver(), "device_posture", 0) == 3) {
                                    treeMapZ3 = this.f3723a.Z2(this.f3731i);
                                    str3 = "PID_T";
                                } else {
                                    treeMapZ3 = this.f3723a.a3(this.f3731i);
                                    str3 = "PID_T_Fold";
                                }
                                if (z.p(this.f3732j).m().equals("GameAndWechat")) {
                                    treeMapZ3 = this.f3723a.b3(this.f3731i);
                                    str4 = "PID_Wechat";
                                } else {
                                    str4 = str3;
                                }
                                if (treeMapZ3 != null || treeMapZ3.isEmpty()) {
                                    treeMapZ2 = this.f3723a.Z2(this.f3731i);
                                } else {
                                    str2 = str4;
                                    treeMapZ2 = treeMapZ3;
                                }
                                if (treeMapZ2 != null) {
                                    treeMap = treeMapZ2.get(Integer.valueOf(this.f3726d));
                                }
                            } else {
                                str2 = str;
                            }
                            if (y.a(this.f3732j, "POWER_SAVE_MODE_OPEN", 0) == 1 && PowerSaveDynamicFps.f1014c) {
                                try {
                                    objA1 = this.f3723a.a1("power_save_dynamic_fps_config");
                                    if ((objA1 instanceof HashMap) && (treeMap3 = (TreeMap) ((HashMap) objA1).get(this.f3731i)) != null && !treeMap3.isEmpty()) {
                                        for (Float f2 : treeMap3.keySet()) {
                                            if (this.f3727e < f2.floatValue()) {
                                                break;
                                            }
                                            Integer num = (Integer) treeMap3.get(f2);
                                            treeMap4 = new TreeMap<>();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(f2);
                                            TreeMap treeMap5 = treeMap3;
                                            sb2.append(" ");
                                            sb2.append(num);
                                            sb2.append(" ");
                                            sb2.append(num);
                                            sb2.append(" 0 0 0");
                                            treeMap4.put(f2, sb2.toString());
                                            try {
                                                v0.b.a("SmartPhoneTag_GamePidMonitor", "getAttribute: power save mode pid success: \n" + treeMap4);
                                                treeMap = treeMap4;
                                                treeMap3 = treeMap5;
                                            } catch (Exception e2) {
                                                e = e2;
                                                treeMap = treeMap4;
                                            }
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            }
                            treeMap2 = treeMap;
                            v0.b.a("SmartPhoneTag_GamePidMonitor", "UpdateData, thermalConfig: " + strQ + ", displayResolutionMode: " + strH2 + ", gpuTunerMode: " + strE + ", reMode: " + iF + ", chosenPidKey: " + str2 + ", dynamicTemp: " + treeMapZ2 + ", powerSaveMode: " + PowerSaveDynamicFps.f1014c);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("UpdateData, thermalConfig: ");
                            sb3.append(strQ);
                            sb3.append(", displayResolutionMode: ");
                            sb3.append(strH2);
                            sb3.append(", gpuTunerMode: ");
                            sb3.append(strE);
                            sb3.append(", reMode: ");
                            sb3.append(iF);
                            sb3.append(", chosenPidKey: ");
                            sb3.append(str2);
                            sb3.append(", powerSaveMode: ");
                            sb3.append(PowerSaveDynamicFps.f1014c);
                            v0.b.d("SmartPhoneTag_GamePidMonitor", sb3.toString());
                            if (treeMap2 != null && !treeMap2.isEmpty()) {
                                fFloatValue = 0.0f;
                                for (Float f3 : treeMap2.keySet()) {
                                    if (this.f3727e < f3.floatValue()) {
                                        break;
                                    } else {
                                        fFloatValue = f3.floatValue();
                                    }
                                }
                                this.f3725c = h(treeMap2.get(Float.valueOf(fFloatValue)));
                            }
                            iB = e.c(this.f3732j).b(this.f3731i);
                            if (iB != -1 && (iB < (i3 = this.f3725c) || i3 == 0)) {
                                this.f3725c = iB;
                            }
                            if (this.f3723a.u4() && this.f3723a.b1().contains(this.f3731i)) {
                                z2 = this.f3737o;
                                if (!z2 && this.f3725c != 0) {
                                    z.j.h(this.f3732j).b(new String[]{"perfhint#00001401_-1_-1#2"}, null);
                                    v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoQfps  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + "QFPS Pause");
                                    this.f3737o = false;
                                } else if (!z2 && this.f3725c == 0) {
                                    z.j.h(this.f3732j).b(new String[]{"perfhint#00001401_-1_-1#3"}, null);
                                    v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoQfps  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + " QFPS Resume");
                                    this.f3737o = true;
                                }
                            }
                            if (this.f3723a.v4() && this.f3723a.c1().contains(this.f3731i)) {
                                i2 = this.f3725c;
                                if (i2 != 0) {
                                    strA2 = com.xiaomi.joyose.utils.h.a("/sys/module/migt/parameters/flt_target_fps");
                                    if (strA2 != null && !strA2.isEmpty() && strA2.equals("1")) {
                                        z.j.h(this.f3732j).b(new String[]{"/sys/module/migt/parameters/frame_boost_enable#0;/sys/module/migt/parameters/flt_cal_freq_enable#0,0,0,0;/sys/module/migt/parameters/flt_target_fps#0"}, null);
                                        v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoSOC  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + "AutoSOC Pause");
                                    }
                                } else if (i2 == 0 && (strA = com.xiaomi.joyose.utils.h.a("/sys/module/migt/parameters/flt_target_delta")) != null && !strA.isEmpty() && !strA.equals("1610")) {
                                    z.j.h(this.f3732j).b(new String[]{"/sys/module/migt/parameters/frame_boost_enable#1;/sys/module/migt/parameters/flt_cal_freq_enable#1,1,1,1;/sys/module/migt/parameters/flt_target_fps#1"}, null);
                                    v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoSOC  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + " AutoSOC Resume");
                                }
                            }
                            v0.b.a("SmartPhoneTag_GamePidMonitor", "thermalConfig: " + strQ + " curTemp: " + this.f3727e + " targetFps: " + this.f3726d + " pidFpsConfig: " + treeMap2 + " dfContent: " + strH);
                            if (this.f3725c != this.f3728f) {
                                if (zQ || !com.xiaomi.joyose.enhance.a.p(this.f3732j).t(this.f3731i)) {
                                    com.xiaomi.joyose.utils.q.g(this.f3732j, this.f3731i, this.f3725c, 8);
                                    com.xiaomi.joyose.utils.k.f(this.f3732j, this.f3731i, this.f3725c, this.f3726d);
                                }
                                this.f3728f = this.f3725c;
                            }
                        }
                        treeMapS2 = this.f3723a.W2(this.f3731i);
                        str6 = "PID_SR_M";
                    }
                }
                treeMapR2 = treeMapS2;
                if (z.p(this.f3732j).m().equals("GameAndWechat")) {
                    treeMapB3 = this.f3723a.b3(this.f3731i);
                    str6 = "PID_Wechat";
                } else {
                    treeMapB3 = treeMapR2;
                }
                if (treeMapB3 != null) {
                    treeMapZ2 = this.f3723a.R2(this.f3731i);
                    str7 = str5;
                } else {
                    treeMapZ2 = this.f3723a.R2(this.f3731i);
                    str7 = str5;
                }
                str8 = str7;
                if (treeMapZ2 != null) {
                    str = str8;
                    treeMap = treeMapZ2.get(Integer.valueOf(this.f3726d));
                } else {
                    str = str8;
                }
                if ("TGAME".equals(strQ)) {
                    str2 = "PID_T";
                    if (iF != -1) {
                        str3 = "PID_RE" + iF + "_T";
                        treeMapZ3 = this.f3723a.V2(this.f3731i, iF);
                    } else if (!"HIGH_QUALITY".equals(strE)) {
                        if (!"HIGH_QUALITY".equals(strE)) {
                            if (t.e.c() == 1) {
                                treeMapZ3 = this.f3723a.X2(this.f3731i);
                                str3 = "PID_SR_T";
                            } else if (z3) {
                                treeMapZ3 = this.f3723a.Z2(this.f3731i);
                                str3 = "PID_T";
                            } else {
                                treeMapZ3 = this.f3723a.Z2(this.f3731i);
                                str3 = "PID_T";
                            }
                        } else if (t.e.c() == 1) {
                            treeMapZ3 = this.f3723a.X2(this.f3731i);
                            str3 = "PID_SR_T";
                        } else if (z3) {
                            treeMapZ3 = this.f3723a.Z2(this.f3731i);
                            str3 = "PID_T";
                        } else {
                            treeMapZ3 = this.f3723a.Z2(this.f3731i);
                            str3 = "PID_T";
                        }
                    } else if (!"HIGH_QUALITY".equals(strE)) {
                        if (t.e.c() == 1) {
                            treeMapZ3 = this.f3723a.X2(this.f3731i);
                            str3 = "PID_SR_T";
                        } else if (z3) {
                            treeMapZ3 = this.f3723a.Z2(this.f3731i);
                            str3 = "PID_T";
                        } else {
                            treeMapZ3 = this.f3723a.Z2(this.f3731i);
                            str3 = "PID_T";
                        }
                    } else if (t.e.c() == 1) {
                        treeMapZ3 = this.f3723a.X2(this.f3731i);
                        str3 = "PID_SR_T";
                    } else if (z3) {
                        treeMapZ3 = this.f3723a.Z2(this.f3731i);
                        str3 = "PID_T";
                    } else {
                        treeMapZ3 = this.f3723a.Z2(this.f3731i);
                        str3 = "PID_T";
                    }
                    if (z.p(this.f3732j).m().equals("GameAndWechat")) {
                        treeMapZ3 = this.f3723a.b3(this.f3731i);
                        str4 = "PID_Wechat";
                    } else {
                        str4 = str3;
                    }
                    if (treeMapZ3 != null) {
                        treeMapZ2 = this.f3723a.Z2(this.f3731i);
                    } else {
                        treeMapZ2 = this.f3723a.Z2(this.f3731i);
                    }
                    if (treeMapZ2 != null) {
                        treeMap = treeMapZ2.get(Integer.valueOf(this.f3726d));
                    }
                } else {
                    str2 = str;
                }
                if (y.a(this.f3732j, "POWER_SAVE_MODE_OPEN", 0) == 1) {
                    objA1 = this.f3723a.a1("power_save_dynamic_fps_config");
                    if (objA1 instanceof HashMap) {
                        while (r9.hasNext()) {
                            if (this.f3727e < f2.floatValue()) {
                                break;
                                break;
                            }
                            Integer num2 = (Integer) treeMap3.get(f2);
                            treeMap4 = new TreeMap<>();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f2);
                            TreeMap treeMap6 = treeMap3;
                            sb4.append(" ");
                            sb4.append(num2);
                            sb4.append(" ");
                            sb4.append(num2);
                            sb4.append(" 0 0 0");
                            treeMap4.put(f2, sb4.toString());
                            v0.b.a("SmartPhoneTag_GamePidMonitor", "getAttribute: power save mode pid success: \n" + treeMap4);
                            treeMap = treeMap4;
                            treeMap3 = treeMap6;
                        }
                    }
                }
                treeMap2 = treeMap;
                v0.b.a("SmartPhoneTag_GamePidMonitor", "UpdateData, thermalConfig: " + strQ + ", displayResolutionMode: " + strH2 + ", gpuTunerMode: " + strE + ", reMode: " + iF + ", chosenPidKey: " + str2 + ", dynamicTemp: " + treeMapZ2 + ", powerSaveMode: " + PowerSaveDynamicFps.f1014c);
                StringBuilder sb5 = new StringBuilder();
                sb5.append("UpdateData, thermalConfig: ");
                sb5.append(strQ);
                sb5.append(", displayResolutionMode: ");
                sb5.append(strH2);
                sb5.append(", gpuTunerMode: ");
                sb5.append(strE);
                sb5.append(", reMode: ");
                sb5.append(iF);
                sb5.append(", chosenPidKey: ");
                sb5.append(str2);
                sb5.append(", powerSaveMode: ");
                sb5.append(PowerSaveDynamicFps.f1014c);
                v0.b.d("SmartPhoneTag_GamePidMonitor", sb5.toString());
                if (treeMap2 != null) {
                    fFloatValue = 0.0f;
                    while (r3.hasNext()) {
                        if (this.f3727e < f3.floatValue()) {
                            break;
                            break;
                        }
                        fFloatValue = f3.floatValue();
                    }
                    this.f3725c = h(treeMap2.get(Float.valueOf(fFloatValue)));
                }
                iB = e.c(this.f3732j).b(this.f3731i);
                if (iB != -1) {
                    this.f3725c = iB;
                }
                if (this.f3723a.u4()) {
                    z2 = this.f3737o;
                    if (!z2) {
                        if (!z2) {
                            z.j.h(this.f3732j).b(new String[]{"perfhint#00001401_-1_-1#3"}, null);
                            v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoQfps  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + " QFPS Resume");
                            this.f3737o = true;
                        }
                    } else if (!z2) {
                        z.j.h(this.f3732j).b(new String[]{"perfhint#00001401_-1_-1#3"}, null);
                        v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoQfps  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + " QFPS Resume");
                        this.f3737o = true;
                    }
                }
                if (this.f3723a.v4()) {
                    i2 = this.f3725c;
                    if (i2 != 0) {
                        strA2 = com.xiaomi.joyose.utils.h.a("/sys/module/migt/parameters/flt_target_fps");
                        if (strA2 != null) {
                            z.j.h(this.f3732j).b(new String[]{"/sys/module/migt/parameters/frame_boost_enable#0;/sys/module/migt/parameters/flt_cal_freq_enable#0,0,0,0;/sys/module/migt/parameters/flt_target_fps#0"}, null);
                            v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoSOC  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + "AutoSOC Pause");
                        }
                    } else if (i2 == 0) {
                        z.j.h(this.f3732j).b(new String[]{"/sys/module/migt/parameters/frame_boost_enable#1;/sys/module/migt/parameters/flt_cal_freq_enable#1,1,1,1;/sys/module/migt/parameters/flt_target_fps#1"}, null);
                        v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoSOC  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + " AutoSOC Resume");
                    }
                }
                v0.b.a("SmartPhoneTag_GamePidMonitor", "thermalConfig: " + strQ + " curTemp: " + this.f3727e + " targetFps: " + this.f3726d + " pidFpsConfig: " + treeMap2 + " dfContent: " + strH);
                if (this.f3725c != this.f3728f) {
                    if (zQ) {
                        com.xiaomi.joyose.utils.q.g(this.f3732j, this.f3731i, this.f3725c, 8);
                        com.xiaomi.joyose.utils.k.f(this.f3732j, this.f3731i, this.f3725c, this.f3726d);
                    } else {
                        com.xiaomi.joyose.utils.q.g(this.f3732j, this.f3731i, this.f3725c, 8);
                        com.xiaomi.joyose.utils.k.f(this.f3732j, this.f3731i, this.f3725c, this.f3726d);
                    }
                    this.f3728f = this.f3725c;
                }
            }
            str = "";
            treeMapZ2 = null;
            if (this.f3723a.v4()) {
                i2 = this.f3725c;
                if (i2 != 0) {
                    strA2 = com.xiaomi.joyose.utils.h.a("/sys/module/migt/parameters/flt_target_fps");
                    if (strA2 != null) {
                        z.j.h(this.f3732j).b(new String[]{"/sys/module/migt/parameters/frame_boost_enable#0;/sys/module/migt/parameters/flt_cal_freq_enable#0,0,0,0;/sys/module/migt/parameters/flt_target_fps#0"}, null);
                        v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoSOC  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + "AutoSOC Pause");
                    }
                } else if (i2 == 0) {
                    z.j.h(this.f3732j).b(new String[]{"/sys/module/migt/parameters/frame_boost_enable#1;/sys/module/migt/parameters/flt_cal_freq_enable#1,1,1,1;/sys/module/migt/parameters/flt_target_fps#1"}, null);
                    v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoSOC  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + " AutoSOC Resume");
                }
            }
        } catch (Exception e4) {
            v0.b.c("SmartPhoneTag_GamePidMonitor", "AutoSOC Exception: " + e4.getMessage());
        }
        treeMap = null;
        if ("TGAME".equals(strQ)) {
            str2 = "PID_T";
            if (iF != -1) {
                str3 = "PID_RE" + iF + "_T";
                treeMapZ3 = this.f3723a.V2(this.f3731i, iF);
            } else if (!"HIGH_QUALITY".equals(strE)) {
                if (!"HIGH_QUALITY".equals(strE)) {
                    if (t.e.c() == 1) {
                        treeMapZ3 = this.f3723a.X2(this.f3731i);
                        str3 = "PID_SR_T";
                    } else if (z3) {
                        treeMapZ3 = this.f3723a.Z2(this.f3731i);
                        str3 = "PID_T";
                    } else {
                        treeMapZ3 = this.f3723a.Z2(this.f3731i);
                        str3 = "PID_T";
                    }
                } else if (t.e.c() == 1) {
                    treeMapZ3 = this.f3723a.X2(this.f3731i);
                    str3 = "PID_SR_T";
                } else if (z3) {
                    treeMapZ3 = this.f3723a.Z2(this.f3731i);
                    str3 = "PID_T";
                } else {
                    treeMapZ3 = this.f3723a.Z2(this.f3731i);
                    str3 = "PID_T";
                }
            } else if (!"HIGH_QUALITY".equals(strE)) {
                if (t.e.c() == 1) {
                    treeMapZ3 = this.f3723a.X2(this.f3731i);
                    str3 = "PID_SR_T";
                } else if (z3) {
                    treeMapZ3 = this.f3723a.Z2(this.f3731i);
                    str3 = "PID_T";
                } else {
                    treeMapZ3 = this.f3723a.Z2(this.f3731i);
                    str3 = "PID_T";
                }
            } else if (t.e.c() == 1) {
                treeMapZ3 = this.f3723a.X2(this.f3731i);
                str3 = "PID_SR_T";
            } else if (z3) {
                treeMapZ3 = this.f3723a.Z2(this.f3731i);
                str3 = "PID_T";
            } else {
                treeMapZ3 = this.f3723a.Z2(this.f3731i);
                str3 = "PID_T";
            }
            if (z.p(this.f3732j).m().equals("GameAndWechat")) {
                treeMapZ3 = this.f3723a.b3(this.f3731i);
                str4 = "PID_Wechat";
            } else {
                str4 = str3;
            }
            if (treeMapZ3 != null) {
                treeMapZ2 = this.f3723a.Z2(this.f3731i);
            } else {
                treeMapZ2 = this.f3723a.Z2(this.f3731i);
            }
            if (treeMapZ2 != null) {
                treeMap = treeMapZ2.get(Integer.valueOf(this.f3726d));
            }
        } else {
            str2 = str;
        }
        if (y.a(this.f3732j, "POWER_SAVE_MODE_OPEN", 0) == 1) {
            objA1 = this.f3723a.a1("power_save_dynamic_fps_config");
            if (objA1 instanceof HashMap) {
                while (r9.hasNext()) {
                    if (this.f3727e < f2.floatValue()) {
                        break;
                        break;
                    }
                    Integer num3 = (Integer) treeMap3.get(f2);
                    treeMap4 = new TreeMap<>();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(f2);
                    TreeMap treeMap7 = treeMap3;
                    sb6.append(" ");
                    sb6.append(num3);
                    sb6.append(" ");
                    sb6.append(num3);
                    sb6.append(" 0 0 0");
                    treeMap4.put(f2, sb6.toString());
                    v0.b.a("SmartPhoneTag_GamePidMonitor", "getAttribute: power save mode pid success: \n" + treeMap4);
                    treeMap = treeMap4;
                    treeMap3 = treeMap7;
                    v0.b.c("SmartPhoneTag_GamePidMonitor", "power save mode pid error: " + e.getMessage());
                }
            }
        }
        treeMap2 = treeMap;
        v0.b.a("SmartPhoneTag_GamePidMonitor", "UpdateData, thermalConfig: " + strQ + ", displayResolutionMode: " + strH2 + ", gpuTunerMode: " + strE + ", reMode: " + iF + ", chosenPidKey: " + str2 + ", dynamicTemp: " + treeMapZ2 + ", powerSaveMode: " + PowerSaveDynamicFps.f1014c);
        StringBuilder sb7 = new StringBuilder();
        sb7.append("UpdateData, thermalConfig: ");
        sb7.append(strQ);
        sb7.append(", displayResolutionMode: ");
        sb7.append(strH2);
        sb7.append(", gpuTunerMode: ");
        sb7.append(strE);
        sb7.append(", reMode: ");
        sb7.append(iF);
        sb7.append(", chosenPidKey: ");
        sb7.append(str2);
        sb7.append(", powerSaveMode: ");
        sb7.append(PowerSaveDynamicFps.f1014c);
        v0.b.d("SmartPhoneTag_GamePidMonitor", sb7.toString());
        if (treeMap2 != null) {
            fFloatValue = 0.0f;
            while (r3.hasNext()) {
                if (this.f3727e < f3.floatValue()) {
                    break;
                    break;
                }
                fFloatValue = f3.floatValue();
            }
            this.f3725c = h(treeMap2.get(Float.valueOf(fFloatValue)));
        }
        iB = e.c(this.f3732j).b(this.f3731i);
        if (iB != -1) {
            this.f3725c = iB;
        }
        if (this.f3723a.u4()) {
            z2 = this.f3737o;
            if (!z2) {
                if (!z2) {
                    z.j.h(this.f3732j).b(new String[]{"perfhint#00001401_-1_-1#3"}, null);
                    v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoQfps  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + " QFPS Resume");
                    this.f3737o = true;
                }
            } else if (!z2) {
                z.j.h(this.f3732j).b(new String[]{"perfhint#00001401_-1_-1#3"}, null);
                v0.b.a("SmartPhoneTag_GamePidMonitor", "AutoQfps  mTargetLimitFps: " + this.f3725c + " mTargetFps: " + this.f3726d + " QFPS Resume");
                this.f3737o = true;
            }
        }
        v0.b.a("SmartPhoneTag_GamePidMonitor", "thermalConfig: " + strQ + " curTemp: " + this.f3727e + " targetFps: " + this.f3726d + " pidFpsConfig: " + treeMap2 + " dfContent: " + strH);
        if (this.f3725c != this.f3728f) {
            if (zQ) {
                com.xiaomi.joyose.utils.q.g(this.f3732j, this.f3731i, this.f3725c, 8);
                com.xiaomi.joyose.utils.k.f(this.f3732j, this.f3731i, this.f3725c, this.f3726d);
            } else {
                com.xiaomi.joyose.utils.q.g(this.f3732j, this.f3731i, this.f3725c, 8);
                com.xiaomi.joyose.utils.k.f(this.f3732j, this.f3731i, this.f3725c, this.f3726d);
            }
            this.f3728f = this.f3725c;
        }
    }

    private void g() {
        this.f3728f = -1;
        com.xiaomi.joyose.utils.q.g(this.f3732j, null, -1, 9);
    }

    public static o i(Context context) {
        if (f3721p == null) {
            f3721p = new o(context);
        }
        return f3721p;
    }

    private void j(float f2) {
        this.f3735m = this.f3734l;
        this.f3734l = this.f3733k;
        this.f3733k = f2;
    }

    @Override // com.xiaomi.joyose.smartop.gamebooster.control.m
    public void a(int i2) {
        int iB = com.xiaomi.joyose.utils.q.b(this.f3732j, this.f3731i);
        this.f3726d = iB;
        com.xiaomi.joyose.utils.k.f(this.f3732j, this.f3731i, this.f3725c, iB);
        v0.b.a("targetFPSChange", "mPackageName: " + this.f3731i + ", mTargetLimitFps: " + this.f3725c + ", mTargetFps: " + this.f3726d);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    public int h(String str) {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        int i2;
        int i3;
        int iFloatValue;
        int i4;
        int i5;
        String[] strArrSplit;
        Float f2;
        Float fValueOf4 = Float.valueOf(0.0f);
        int iIntValue = 0;
        if (str == null || (strArrSplit = str.split(" ")) == null || strArrSplit.length != 6) {
            fValueOf = fValueOf4;
            fValueOf2 = fValueOf;
            fValueOf3 = fValueOf2;
            i2 = 0;
        } else {
            try {
                Float fValueOf5 = Float.valueOf(strArrSplit[0]);
                try {
                    int iIntValue2 = Integer.valueOf(strArrSplit[1]).intValue();
                    try {
                        iIntValue = Integer.valueOf(strArrSplit[2]).intValue();
                        fValueOf2 = Float.valueOf(strArrSplit[3]);
                        try {
                            fValueOf3 = Float.valueOf(strArrSplit[4]);
                            try {
                                fValueOf = Float.valueOf(strArrSplit[5]);
                                fValueOf4 = fValueOf5;
                                i2 = iIntValue;
                                iIntValue = iIntValue2;
                            } catch (Exception e2) {
                                e = e2;
                                i2 = iIntValue;
                                iIntValue = iIntValue2;
                                f2 = fValueOf5;
                                v0.b.c("SmartPhoneTag_GamePidMonitor", "pid parse Exception, " + e.getMessage());
                                fValueOf = fValueOf4;
                                fValueOf4 = f2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fValueOf3 = fValueOf4;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fValueOf2 = fValueOf4;
                        fValueOf3 = fValueOf2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    fValueOf2 = fValueOf4;
                    fValueOf3 = fValueOf2;
                    f2 = fValueOf5;
                    i2 = 0;
                    v0.b.c("SmartPhoneTag_GamePidMonitor", "pid parse Exception, " + e.getMessage());
                    fValueOf = fValueOf4;
                    fValueOf4 = f2;
                    Float fValueOf6 = Float.valueOf(fValueOf4.floatValue() - this.f3733k);
                    Float fValueOf7 = Float.valueOf(fValueOf4.floatValue() - this.f3734l);
                    Float fValueOf8 = Float.valueOf(fValueOf4.floatValue() - this.f3735m);
                    i3 = this.f3725c;
                    if (i3 <= 0) {
                        i3 = this.f3726d;
                    }
                    iFloatValue = (int) ((fValueOf2.floatValue() * (fValueOf6.floatValue() - fValueOf7.floatValue())) + (fValueOf3.floatValue() * fValueOf6.floatValue()) + (fValueOf.floatValue() * ((fValueOf6.floatValue() - (fValueOf7.floatValue() * 2.0f)) + fValueOf8.floatValue())));
                    i4 = this.f3736n;
                    if (iFloatValue < i4 * (-1)) {
                        iFloatValue = i4 * (-1);
                    }
                    if (iFloatValue <= i4) {
                        i4 = iFloatValue;
                    }
                    i5 = i3 + i4;
                    if (i5 >= iIntValue) {
                        i5 = iIntValue;
                    }
                    if (i5 <= i2) {
                        i5 = i2;
                    }
                    v0.b.a("SmartPhoneTag_GamePidMonitor", "output_new: " + i5 + " output_now: " + i3 + " targetLimitFpsLast: " + this.f3728f + " delta: " + i4 + " max: " + iIntValue + " min: " + i2);
                    return i5;
                }
            } catch (Exception e6) {
                e = e6;
                f2 = fValueOf4;
                fValueOf2 = f2;
                fValueOf3 = fValueOf2;
            }
        }
        Float fValueOf9 = Float.valueOf(fValueOf4.floatValue() - this.f3733k);
        Float fValueOf10 = Float.valueOf(fValueOf4.floatValue() - this.f3734l);
        Float fValueOf11 = Float.valueOf(fValueOf4.floatValue() - this.f3735m);
        i3 = this.f3725c;
        if (i3 <= 0) {
            i3 = this.f3726d;
        }
        iFloatValue = (int) ((fValueOf2.floatValue() * (fValueOf9.floatValue() - fValueOf10.floatValue())) + (fValueOf3.floatValue() * fValueOf9.floatValue()) + (fValueOf.floatValue() * ((fValueOf9.floatValue() - (fValueOf10.floatValue() * 2.0f)) + fValueOf11.floatValue())));
        i4 = this.f3736n;
        if (iFloatValue < i4 * (-1)) {
            iFloatValue = i4 * (-1);
        }
        if (iFloatValue <= i4) {
            i4 = iFloatValue;
        }
        i5 = i3 + i4;
        if (i5 >= iIntValue) {
            i5 = iIntValue;
        }
        if (i5 <= i2) {
            i5 = i2;
        }
        v0.b.a("SmartPhoneTag_GamePidMonitor", "output_new: " + i5 + " output_now: " + i3 + " targetLimitFpsLast: " + this.f3728f + " delta: " + i4 + " max: " + iIntValue + " min: " + i2);
        return i5;
    }

    public void k() {
        synchronized (f3722q) {
            Handler handler = this.f3729g;
            if (handler == null) {
                return;
            }
            if (handler.hasMessages(1)) {
                this.f3729g.removeMessages(1);
            }
            this.f3729g.sendEmptyMessage(1);
        }
    }

    public void l(String str) {
        HandlerThread handlerThread = this.f3730h;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a("SmartPhoneTag_GamePidMonitor", "startWorkThread thread is alive, return");
            return;
        }
        com.xiaomi.joyose.utils.q.e();
        com.xiaomi.joyose.utils.k.c(this.f3732j, this.f3731i);
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3732j).K(this);
        HandlerThread handlerThread2 = new HandlerThread("gamePid_monitor_thread");
        this.f3730h = handlerThread2;
        handlerThread2.start();
        this.f3731i = str;
        this.f3729g = new a(this.f3730h.getLooper());
        this.f3724b = this.f3723a.T2(this.f3731i) > 0 ? this.f3723a.T2(this.f3731i) : 10;
        this.f3736n = this.f3723a.Y2(this.f3731i) > 0 ? this.f3723a.Y2(this.f3731i) : 3;
    }

    public void m(String str) {
        if (str.equals("com.lbe.security.miui")) {
            return;
        }
        if (this.f3730h != null) {
            if (this.f3729g.hasMessages(1)) {
                this.f3729g.removeMessages(1);
            }
            this.f3730h.quit();
            this.f3730h = null;
        }
        g();
        this.f3737o = true;
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3732j).U(this);
        com.xiaomi.joyose.utils.k.i(this.f3732j, this.f3731i);
    }
}
