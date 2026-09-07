package p0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.system.Os;
import android.text.TextUtils;
import c0.b0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import miui.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class s {
    private static List<Integer> T = new ArrayList(Arrays.asList(4, 5, 6, 7, 8, 100, 101, 102, 110, 111));
    private static s U = null;
    private l S;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Context f3793z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3768a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3769b = 1001;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3770c = 1002;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3771d = 1003;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3772e = 1004;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3773f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3774g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3775h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3776i = 1005;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3777j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3778k = 7;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3779l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3780m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3781n = 9;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3782o = 10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3783p = 53;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3784q = 54;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f3785r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f3786s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f3787t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f3788u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f3789v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HashMap<String, c> f3790w = new HashMap<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private HashMap<String, a> f3791x = new HashMap<>(0);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<String> f3792y = new ArrayList(Arrays.asList("com.tencent.tmgp.sgame", "com.tencent.tmgp.sgamece", "com.tencent.lolm", "com.tencent.tmgp.pubgmhd"));
    private final int B = 4;
    private final int C = 0;
    private final int D = 1;
    private final int E = 2;
    private final int F = 3;
    private final int G = 1;
    private final int H = 2;
    private final int I = 3;
    private final int J = 4;
    private final int K = 5;
    private final int L = 6;
    private final int M = 7;
    private final int N = 8;
    private final int O = 9;
    private final int P = 10;
    private final int Q = 11;
    private boolean R = false;
    private Handler A = new b(y0.a.a().getLooper());

    public class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f3795b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3794a = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3796c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3797d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f3798e = false;

        public a(String str) {
            this.f3795b = str;
        }
    }

    class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x016b  */
        /* JADX WARN: Instruction removed from duplicated block: B:21:0x016b, please report this as an issue */
        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            switch (message.what) {
                case 0:
                    String str = (String) message.obj;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "write busy, rewrite gameInfo: " + str);
                    s.this.e0(str);
                    break;
                case 1:
                    String str2 = (String) message.obj;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "write busy, rewrite: " + str2);
                    s.this.g0(str2);
                    break;
                case 2:
                    String str3 = (String) message.obj;
                    int i2 = message.arg1;
                    int i3 = message.arg2;
                    if (i2 == 1001) {
                        if (s.this.f3792y.contains(str3)) {
                            a aVar = (a) s.this.f3791x.get(str3);
                            if (aVar == null) {
                                aVar = s.this.new a(str3);
                                s.this.f3791x.put(str3, aVar);
                            }
                            aVar.f3794a = i3;
                            aVar.f3796c = true;
                        }
                    } else if (i2 == 1002) {
                        a aVar2 = (a) s.this.f3791x.get(str3);
                        if (aVar2 != null) {
                            aVar2.f3796c = false;
                        }
                    } else {
                        for (Map.Entry entry : s.this.f3791x.entrySet()) {
                            a aVar3 = (a) entry.getValue();
                            if (aVar3.f3794a == i3) {
                                str3 = (String) entry.getKey();
                                s.this.Q(str3, i2);
                                if (i2 >= 7 && i2 < 100 && !aVar3.f3797d) {
                                    if (i2 == 8) {
                                        aVar3.f3798e = true;
                                    }
                                    aVar3.f3797d = true;
                                    s.this.V(str3, true);
                                } else if (i2 <= 4) {
                                    aVar3.f3797d = false;
                                    s.this.V(str3, false);
                                } else if (i2 == 1004 && aVar3.f3798e) {
                                    aVar3.f3798e = false;
                                    aVar3.f3797d = false;
                                    s.this.V(str3, false);
                                }
                            }
                        }
                    }
                    s.this.I(str3, i2);
                    s.this.a0(str3, i2);
                    s.this.Z(str3, i2);
                    s.this.U(str3, i2);
                    break;
                case 3:
                    int iIntValue = ((Integer) message.obj).intValue();
                    int i4 = message.arg1;
                    int i5 = message.arg2;
                    String str4 = null;
                    for (Map.Entry entry2 : s.this.f3791x.entrySet()) {
                        if (((a) entry2.getValue()).f3794a == iIntValue) {
                            str4 = (String) entry2.getKey();
                            if (str4 == null) {
                                v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_PICTUREINFO game: " + str4 + " key: " + i4 + " value: " + i5);
                                s.this.G(str4, i4, i5);
                                s.this.D(str4, i4, i5);
                                s.this.P(str4, i4, i5);
                                break;
                            }
                        }
                    }
                    if (str4 == null) {
                        v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_PICTUREINFO game: " + str4 + " key: " + i4 + " value: " + i5);
                        s.this.G(str4, i4, i5);
                        s.this.D(str4, i4, i5);
                        s.this.P(str4, i4, i5);
                        break;
                    }
                    break;
                case 4:
                    String str5 = (String) message.obj;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_VRSLEVEL game: " + str5);
                    s.this.R(str5);
                    break;
                case 5:
                    String str6 = (String) message.obj;
                    int i6 = message.arg1;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_COMMONVRS app: " + str6 + " vsrSwitch: " + i6);
                    s.this.O(str6, i6);
                    break;
                case 6:
                    String str7 = (String) message.obj;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_VISUALEFFECT: " + str7);
                    s.this.T(str7);
                    break;
                case 7:
                    String str8 = (String) message.obj;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_VKVRSSWITCH switch: " + str8);
                    s.this.W(str8);
                    break;
                case 8:
                    String str9 = (String) message.obj;
                    int i7 = message.arg1;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_MIFI, pkg: " + str9 + " enable: " + i7);
                    s.this.S(str9, i7);
                    break;
                case 9:
                    String str10 = (String) message.obj;
                    int i8 = message.arg1;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_APT, pkg: " + str10 + " enable: " + i8);
                    s.this.N(str10, i8);
                    break;
                case 11:
                    String str11 = (String) message.obj;
                    int i9 = message.arg1;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_ALR_LEVEL, pkg: " + str11 + " level: " + i9);
                    s.this.M(str11, i9);
                    break;
                case 12:
                    String str12 = (String) message.obj;
                    int i10 = message.arg1;
                    v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_MIFISR, pkg: " + str12 + " enable: " + i10);
                    s.this.L(str12, i10);
                    break;
            }
        }
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3801a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3802b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3803c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3804d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f3805e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3806f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f3807g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f3808h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        String f3809i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f3810j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        String f3811k;

        public c(String str, int i2, String str2, String str3, String str4) {
            this.f3808h = str;
            this.f3807g = i2;
            this.f3809i = str2;
            this.f3810j = str3;
            this.f3811k = str4;
        }

        public String toString() {
            return "SupportPowerGpuAppInfo: appName: " + this.f3808h + " gameId: " + this.f3807g + " supportAppVersion: " + this.f3809i + " param1: " + this.f3810j + " param2: " + this.f3811k;
        }
    }

    public enum d {
        sgame("com.tencent.tmgp.sgame", 1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3816b;

        d(String str, int i2) {
            this.f3815a = str;
            this.f3816b = i2;
        }

        public static int b(String str) {
            for (d dVar : values()) {
                if (TextUtils.equals(dVar.a(), str)) {
                    return dVar.f3816b;
                }
            }
            return 0;
        }

        public static boolean c(String str) {
            for (d dVar : values()) {
                if (TextUtils.equals(dVar.f3815a, str)) {
                    return true;
                }
            }
            return false;
        }

        public String a() {
            return this.f3815a;
        }
    }

    private s(Context context) {
        this.f3793z = context;
        this.S = l.g(this.f3793z);
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(String str, int i2, int i3) {
        if (!this.f3787t) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "power gpu cloud control is disabled and return");
            return;
        }
        if (i2 != 9) {
            return;
        }
        c cVar = this.f3790w.get(str);
        StringBuilder sb = new StringBuilder();
        if (cVar != null) {
            if (i3 == 1) {
                cVar.f3805e = true;
                cVar.f3803c = cVar.f3804d;
                sb.append("name:" + d.b(str) + "#HDR:1");
            } else {
                sb.append("name:" + d.b(str) + "#HDR:0");
            }
            cVar.f3805e = i3 == 1;
            g0(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(String str, int i2, int i3) {
        if (!this.f3787t) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "power gpu cloud control is disabled and return");
            return;
        }
        c cVar = this.f3790w.get(str);
        if (cVar == null || !cVar.f3803c) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (str.equals("com.tencent.tmgp.sgame")) {
            if (i2 == 8) {
                sb.append("name:" + d.b(str) + "#picture:" + i3);
                g0(sb.toString());
                return;
            }
            if (i2 != 10) {
                return;
            }
            sb.append("name:" + d.b(str) + "#resolution:" + i3);
            g0(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(String str, int i2) {
        boolean z2 = this.f3787t;
        if (!z2) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "power gpu cloud control is disabled and return");
            return;
        }
        StringBuilder sb = new StringBuilder();
        c cVar = this.f3790w.get(str);
        if (cVar != null && d.c(str) && cVar.f3803c) {
            if (i2 == 1) {
                sb.append("name:" + cVar.f3807g + "#status:1");
                g0(sb.toString());
            } else if (i2 == 4) {
                cVar.f3801a = 4;
                sb.append("name:" + cVar.f3807g + "#status:4");
                g0(sb.toString());
            } else if (i2 == 7) {
                cVar.f3801a = 7;
                sb.append("name:" + cVar.f3807g + "#enable:" + (z2 ? 1 : 0) + "#status:7#FB0Factor:" + cVar.f3811k + "#gameInternalFBOFactor:" + cVar.f3810j);
                g0(sb.toString());
            } else if (i2 != 8) {
                switch (i2) {
                    case 1001:
                        if (!z(str)) {
                            int i3 = cVar.f3801a;
                            if (i3 == 7) {
                                sb.append("name:" + cVar.f3807g + "#enable:" + (z2 ? 1 : 0) + "#status:7#FB0Factor:" + cVar.f3811k + "#gameInternalFBOFactor:" + cVar.f3810j);
                                g0(sb.toString());
                            } else if (i3 == 8 && !cVar.f3802b) {
                                sb.append("name:" + cVar.f3807g + "#enable:" + (z2 ? 1 : 0) + "#status:8#FB0Factor:" + cVar.f3811k + "#gameInternalFBOFactor:" + cVar.f3810j);
                                g0(sb.toString());
                            } else if (i3 == 8 && cVar.f3802b) {
                                cVar.f3802b = false;
                                sb.append("name:" + cVar.f3807g + "#status:4");
                                g0(sb.toString());
                            } else {
                                cVar.f3801a = 4;
                                sb.append("name:" + cVar.f3807g + "#status:4");
                                g0(sb.toString());
                            }
                        } else {
                            cVar.f3801a = 4;
                            sb.append("name:" + cVar.f3807g + "#status:4");
                            g0(sb.toString());
                        }
                        break;
                    case 1002:
                        sb.append("name:" + cVar.f3807g + "#status:1002");
                        g0(sb.toString());
                        break;
                    case 1003:
                        sb.append("name:" + cVar.f3807g + "#status:1003");
                        g0(sb.toString());
                        break;
                    case 1004:
                        if (cVar.f3801a == 8) {
                            cVar.f3801a = 4;
                            sb.append("name:" + cVar.f3807g + "#status:4");
                            g0(sb.toString());
                        }
                        break;
                }
            } else {
                cVar.f3801a = 8;
                sb.append("name:" + cVar.f3807g + "#enable:" + (z2 ? 1 : 0) + "#status:8#FB0Factor:" + cVar.f3811k + "#gameInternalFBOFactor:" + cVar.f3810j);
                g0(sb.toString());
            }
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "game: " + str + " and sceneId: " + i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(String str, int i2) {
        f0(str, "11 " + str + " " + i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(String str, int i2) throws Throwable {
        String str2 = "10 " + str + " " + i2;
        e0(str2);
        f0(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(String str, int i2) throws Throwable {
        String str2 = "8 " + str + " " + i2;
        e0(str2);
        f0(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(String str, int i2) throws Throwable {
        String str2 = "4 " + str + " " + i2;
        e0(str2);
        f0(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(String str, int i2, int i3) throws Throwable {
        String str2 = "2 " + str + " " + i2 + " " + i3;
        e0(str2);
        f0(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(String str, int i2) throws Throwable {
        if (T.contains(Integer.valueOf(i2))) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "MSG_SCENEID game: " + str + " sceneId: " + i2);
            String str2 = "1 " + str + " " + i2;
            e0(str2);
            f0(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(String str) throws Throwable {
        String str2 = str.split(" ")[0];
        String str3 = "3 " + str;
        e0(str3);
        f0(str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(String str, int i2) throws Throwable {
        String str2 = "7 " + str + " " + i2;
        e0(str2);
        f0(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(String str) throws Throwable {
        String str2 = str.split(" ")[0];
        String str3 = "5 " + str;
        e0(str3);
        f0(str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(String str, int i2) {
        if ("com.miHoYo.hkrpg".equals(str)) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "notifySRGameSceneId: " + str + " sceneId: " + i2);
            if ((i2 <= 1000 || i2 >= 1999) && (i2 <= 1000000 || i2 >= 10000000)) {
                return;
            }
            f0(str, "1 " + str + " " + i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(String str, boolean z2) {
        String str2 = str + ";" + z2 + ";" + u.a.k(this.f3793z).i(str);
        v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "notifySecurityCenterIfGameInFight: " + str2);
        Settings.Global.putString(this.f3793z.getContentResolver(), "JOYOSE_GAME_SCENE", str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(String str) throws Throwable {
        String str2 = str.split(" ")[0];
        String str3 = "6 " + str;
        e0(str3);
        f0(str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(String str, int i2) {
        v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "notifyYSGameSceneId: " + str + " sceneId: " + i2);
        if (i2 == 1054) {
            f0(str, "1 " + str + " 1054");
            this.R = true;
        }
        switch (i2) {
            case 128301318:
                f0(str, "1 " + str + " 128301318");
                break;
            case 128301319:
                f0(str, "1 " + str + " 128301319");
                break;
            default:
                if (this.R) {
                    f0(str, "1 " + str + " 1050");
                    this.R = false;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(String str, int i2) throws Throwable {
        b0 b0VarR2 = b0.r2(this.f3793z);
        if (b0VarR2.v2()) {
            String str2 = Build.MODEL;
            if ("22011211C".equals(str2) || "22041211AC".equals(str2) || "2207122MC".equals(str2)) {
                try {
                    if ("com.miHoYo.Yuanshen#com.miHoYo.GenshinImpact#com.miHoYo.ys.mi#com.miHoYo.ys.bilibili".contains(str) && i2 == 1001) {
                        boolean zA = com.xiaomi.joyose.utils.x.a(this.f3793z, "GPUTUNER_MIGL_STATUS", str, true);
                        StringBuilder sb = new StringBuilder();
                        sb.append("GPUTurner quality high: ");
                        sb.append(!zA);
                        v0.b.a("SmartPhoneTag_GameSceneIdMonitor", sb.toString());
                        if (!zA) {
                            com.xiaomi.joyose.utils.j.l("/data/system/mcd/migl", new String[]{""}, false);
                            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "write migl_config: nothing");
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        Map<String, n0.q> mapU2 = b0VarR2.u2();
                        for (String str3 : mapU2.keySet()) {
                            n0.q qVar = mapU2.get(str3);
                            sb2.append(str3);
                            sb2.append(" ");
                            sb2.append(qVar.P());
                            sb2.append(" ");
                            sb2.append(qVar.K());
                            sb2.append(" ");
                            sb2.append(qVar.r());
                            sb2.append("\n");
                        }
                        com.xiaomi.joyose.utils.j.l("/data/system/mcd/migl", new String[]{sb2.toString()}, false);
                        v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "write migl_config: " + sb2.toString());
                    }
                } catch (Exception e2) {
                    v0.b.c("SmartPhoneTag_GameSceneIdMonitor", e2.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0085: MOVE (r0 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:134), block:B:27:0x0085 */
    public void e0(String str) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        Exception e2;
        OutputStreamWriter outputStreamWriter2;
        if (!this.f3789v || str == null) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "illegal write and return");
            return;
        }
        OutputStreamWriter outputStreamWriter3 = null;
        try {
            try {
                try {
                    outputStreamWriter = new OutputStreamWriter(new FileOutputStream("/data/system/mcd/gameInfo", false), "UTF8");
                    try {
                        outputStreamWriter.write(str);
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                        v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "writeToFile: " + str);
                        outputStreamWriter.close();
                    } catch (Exception e3) {
                        e2 = e3;
                        e2.printStackTrace();
                        v0.b.c("SmartPhoneTag_GameSceneIdMonitor", "write failed: " + e2.getMessage());
                        if (e2.getMessage().contains("EBUSY")) {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 0;
                            messageObtain.obj = str;
                            this.A.sendMessageDelayed(messageObtain, 100L);
                        }
                        if (outputStreamWriter == null) {
                        } else {
                            outputStreamWriter.close();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter3 = outputStreamWriter2;
                    if (outputStreamWriter3 != null) {
                        try {
                            outputStreamWriter3.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e5) {
                outputStreamWriter = null;
                e2 = e5;
            } catch (Throwable th2) {
                th = th2;
                if (outputStreamWriter3 != null) {
                    outputStreamWriter3.close();
                }
                throw th;
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
    }

    private void f0(String str, String str2) {
        if (str2 == null) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "illegal write and return");
        } else {
            this.S.o(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(String str) {
    }

    public static s w(Context context) {
        if (U == null) {
            U = new s(context);
        }
        return U;
    }

    private boolean z(String str) {
        int i2;
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) this.f3793z.getSystemService("activity")).getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.processName.equals(str)) {
                i2 = next.pid;
                break;
            }
        }
        c cVar = this.f3790w.get(str);
        if (cVar.f3806f == i2) {
            return false;
        }
        cVar.f3806f = i2;
        return true;
    }

    public void A(String str, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 5;
        messageObtain.obj = str;
        messageObtain.arg1 = i2;
        this.A.sendMessage(messageObtain);
    }

    public void B(String str, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 9;
        messageObtain.obj = str;
        messageObtain.arg1 = i2;
        this.A.sendMessage(messageObtain);
    }

    public void C(String str, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.obj = str;
        messageObtain.arg1 = i2;
        this.A.sendMessage(messageObtain);
    }

    public void E(String str, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 8;
        messageObtain.obj = str;
        messageObtain.arg1 = i2;
        this.A.sendMessage(messageObtain);
    }

    public void F(String str, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 12;
        messageObtain.obj = str;
        messageObtain.arg1 = i2;
        this.A.sendMessage(messageObtain);
    }

    public void H(int i2, int i3, int i4) {
        int i5;
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = Integer.valueOf(i2);
        messageObtain.arg1 = i3;
        messageObtain.arg2 = i4;
        if (i3 == 8) {
            i5 = 5;
        } else {
            i5 = i3 == 54 ? 10 : 0;
        }
        this.A.sendMessageDelayed(messageObtain, i5);
    }

    public void J(String str, int i2, int i3) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = str;
        messageObtain.arg1 = i2;
        messageObtain.arg2 = i3;
        this.A.sendMessage(messageObtain);
    }

    public void K(String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        String str2 = str + " " + i2 + " " + i3 + " " + i4 + " " + i5 + " " + i6 + " " + i7 + " " + i8;
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = str2;
        this.A.sendMessage(messageObtain);
    }

    public void X(String str, int i2) {
        String str2 = str + " " + i2;
        Message messageObtain = Message.obtain();
        messageObtain.what = 7;
        messageObtain.obj = str2;
        this.A.sendMessage(messageObtain);
    }

    public void Y(String str, int i2, int i3, int i4, int i5) {
        String str2 = str + " " + i2 + " " + i3 + " " + i4;
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        messageObtain.obj = str2;
        this.A.sendMessageDelayed(messageObtain, i5);
    }

    public void b0(boolean z2) {
        this.f3787t = z2;
    }

    public void c0(String str) {
        String[] strArrSplit = str.split(";");
        if (strArrSplit.length != 4) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "parse SupportPowerGpuApp info error");
            return;
        }
        String str2 = strArrSplit[0];
        c cVar = new c(str2, d.b(str2), strArrSplit[1], strArrSplit[2], strArrSplit[3]);
        v0.b.a("SmartPhoneTag_GameSceneIdMonitor", cVar.toString());
        this.f3790w.put(str2, cVar);
    }

    public void d0() throws Throwable {
        File file = new File("/data/system/mcd/gameInfo");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            this.f3789v = true;
            Os.chmod("/data/system/mcd/gameInfo", 438);
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "verifyGameInfoFile success");
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_GameSceneIdMonitor", "verifyGameInfoFile failed: " + e2.getMessage());
            e2.printStackTrace();
        }
        com.xiaomi.joyose.utils.j.l("/data/system/mcd/gameInfo", new String[]{""}, false);
    }

    public void v(String str) {
        if (!this.f3787t) {
            v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "power gpu cloud control is disabled and return");
            return;
        }
        c cVar = this.f3790w.get(str);
        if (cVar != null) {
            if ("null".equals(cVar.f3809i)) {
                v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "version protect close");
                cVar.f3804d = false;
                cVar.f3803c = false;
                return;
            }
            if (str.equals("com.tencent.tmgp.sgame")) {
                String strD = com.xiaomi.joyose.utils.c.d(this.f3793z, str);
                v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "SGAME veison is " + strD);
                if (strD != null && strD.compareTo(cVar.f3809i) <= 0) {
                    cVar.f3804d = true;
                    cVar.f3803c = cVar.f3805e;
                    return;
                }
                v0.b.a("SmartPhoneTag_GameSceneIdMonitor", "current version: " + com.xiaomi.joyose.utils.c.d(this.f3793z, str) + ",support version: " + cVar.f3809i + ",game version update and disable powerGpu");
                cVar.f3804d = false;
                cVar.f3803c = false;
            }
        }
    }

    public HashMap<String, c> x() {
        return this.f3790w;
    }

    public void y() {
        this.f3790w.clear();
    }
}
