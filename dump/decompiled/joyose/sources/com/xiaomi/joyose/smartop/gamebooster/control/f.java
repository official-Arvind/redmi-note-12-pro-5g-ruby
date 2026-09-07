package com.xiaomi.joyose.smartop.gamebooster.control;

import android.app.ActivityManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import c0.b0;
import com.xiaomi.joyose.gameInfo.GameInfoService;
import com.xiaomi.joyose.predownload.PreDownloadManager;
import com.xiaomi.joyose.smartop.gamebooster.control.SRGameStateController.SRGameStateClient;
import com.xiaomi.joyose.smartop.gamebooster.control.YSGameStateController.MiHoYoGameStateClient;
import com.xiaomi.joyose.utils.NetworkBoostUtils;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.a0;
import com.xiaomi.joyose.utils.v;
import com.xiaomi.joyose.utils.w;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import com.xiaomi.venus.gameaistartlib.GameAiStartCore;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import miui.process.ForegroundInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.xiaomi.joyose.smartop.smartp.b, DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static f f1270h0;
    private boolean A;
    private int J;
    private ConcurrentLinkedDeque<u0.a> O;
    private SharedPreferences.OnSharedPreferenceChangeListener P;
    private ConcurrentLinkedDeque<m> Q;
    private final m0.a T;
    private Display V;
    private DisplayManager W;
    private s X;
    private q Y;
    private y.c Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1272a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private com.xiaomi.joyose.smartop.gamebooster.scenerecognize.a f1273a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f1274b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private p f1275b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1276c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private p0.h f1277c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1278d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private ForegroundInfo f1279d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f1280e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private s0.b f1281e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, List> f1282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b0 f1283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p0.n f1284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f1285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k0.a f1286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private h f1287k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private k f1288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h0.c f1289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private GameBoosterSmallWindowListener f1290n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p0.t f1291o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p0.p f1292p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p0.o f1293q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p0.s f1294r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p0.b f1295s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p0.d f1296t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p0.j f1297u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p0.q f1298v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.xiaomi.joyose.smartop.gamebooster.control.a f1299w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l f1300x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p0.a f1301y;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String f1268f0 = "SmartPhoneTag_" + f.class.getSimpleName();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static int f1269g0 = 4;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static int f1271i0 = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1302z = false;
    private int B = -1;
    private int C = -1;
    private int D = -1;
    private int E = -1;
    private int F = 0;
    private final String G = "dynamic_scale_pkg";
    private final String H = "dynamic_scale";
    private final String I = "screen_off";
    private boolean K = false;
    private final Set<String> L = new HashSet();
    private final Set<String> M = new HashSet();
    private Set<String> N = new HashSet();
    private boolean R = false;
    private int S = 0;
    private int U = 0;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            message.getData();
            int i2 = message.what;
            if (i2 == 1) {
                f.this.N((String) message.obj);
            } else if (i2 == 2) {
                f.this.f1289m.o();
            } else {
                if (i2 != 3) {
                    return;
                }
                String str = (String) message.obj;
                v0.b.a(f.f1268f0, "received collect thermal msg");
                f.this.j(str);
            }
        }
    }

    private f(Context context) {
        this.A = false;
        this.J = -1;
        this.f1272a = context;
        this.f1283g = b0.r2(context);
        this.f1284h = p0.n.u(this.f1272a);
        this.f1285i = g.J(this.f1272a);
        this.f1286j = k0.a.d(this.f1272a);
        this.f1287k = h.k(this.f1272a);
        this.f1288l = k.v(this.f1272a);
        this.f1289m = h0.c.j(this.f1272a);
        this.f1291o = p0.t.k(this.f1272a);
        this.f1292p = p0.p.n(this.f1272a);
        this.f1293q = p0.o.i(this.f1272a);
        this.f1294r = p0.s.w(this.f1272a);
        this.f1295s = p0.b.i(this.f1272a);
        this.f1297u = p0.j.e(this.f1272a);
        this.f1296t = p0.d.a(this.f1272a);
        this.f1298v = p0.q.a(this.f1272a);
        this.f1299w = com.xiaomi.joyose.smartop.gamebooster.control.a.i(this.f1272a);
        this.f1300x = l.a(this.f1272a);
        u.a.k(this.f1272a);
        this.f1277c0 = p0.h.f(context);
        this.f1281e0 = s0.b.n(this.f1272a);
        this.f1301y = p0.a.e(this.f1272a);
        ArrayList arrayList = new ArrayList();
        this.f1280e = arrayList;
        arrayList.add("android.intent.action.USER_PRESENT");
        this.f1282f = new HashMap();
        this.f1274b = new a(y0.a.a().getLooper());
        com.xiaomi.joyose.smartop.smartp.e.f(this.f1272a).g(this);
        y.d.i(this.f1272a, false);
        this.A = false;
        GameBoosterSmallWindowListener gameBoosterSmallWindowListenerG = GameBoosterSmallWindowListener.g(this.f1272a);
        this.f1290n = gameBoosterSmallWindowListenerG;
        gameBoosterSmallWindowListenerG.h();
        this.J = this.f1272a.getResources().getDisplayMetrics().densityDpi;
        this.T = new m0.a(context);
        this.X = new s(context);
        this.Y = new q(context);
        this.Z = new y.c();
        this.f1273a0 = new com.xiaomi.joyose.smartop.gamebooster.scenerecognize.a(context);
        this.f1275b0 = new p(context);
        this.O = new ConcurrentLinkedDeque<>();
        this.Q = new ConcurrentLinkedDeque<>();
        this.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.xiaomi.joyose.smartop.gamebooster.control.e
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                this.f1267a.F(sharedPreferences, str);
            }
        };
        this.V = ((WindowManager) this.f1272a.getSystemService("window")).getDefaultDisplay();
        this.W = (DisplayManager) this.f1272a.getSystemService("display");
        GameAiStartCore.init(this.f1272a, true);
    }

    public static int B() {
        return f1271i0;
    }

    private boolean E(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(SharedPreferences sharedPreferences, String str) {
        v0.b.a(f1268f0, "onSharedPreferenceChanged, Key: " + str);
        Iterator<u0.a> it = this.O.iterator();
        while (it.hasNext()) {
            it.next().sharedPreferencesUpdate(sharedPreferences, str);
        }
    }

    private void G(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        if (str2.equals("com.tencent.tmgp.sgame") && k(str2)) {
            com.xiaomi.joyose.ui.a.l(this.f1272a).n();
        } else if (str.equals("com.tencent.tmgp.sgame")) {
            com.xiaomi.joyose.ui.a.l(this.f1272a).k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(String str) {
        try {
            i iVar = this.f1288l.f1437q.get(str);
            if (iVar != null && iVar.f1363f) {
                if (iVar.F()) {
                    this.f1288l.M(str);
                }
                iVar.j0(q0.h.k(this.f1272a));
                iVar.k0(iVar.N(this.f1272a));
                this.f1288l.D(iVar, str);
                this.f1288l.E(str);
                this.f1288l.O();
                if (this.f1283g.o0(str) && this.f1283g.O3()) {
                    this.f1288l.G(str);
                } else if (this.f1283g.J0(str) && this.f1283g.U3()) {
                    this.f1288l.H(str);
                }
            }
        } catch (Exception unused) {
            v0.b.c(f1268f0, "reportGamePPTInfo error!");
        }
        this.f1288l.q(str);
    }

    private void R(int i2, String str, String str2) {
        if (i2 != 1) {
            return;
        }
        if (str2 == null || this.N.contains(str2)) {
            if (this.L.contains(str2) || this.M.contains(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("sceneId")) {
                        int i3 = jSONObject.getInt("sceneId");
                        float fK3 = this.f1283g.k3(str2, i3, this.J);
                        String str3 = f1268f0;
                        v0.b.a(str3, "FDST multi pkg: " + str2 + " drr: " + fK3 + " sceneId: " + i3 + " dpi: " + this.J);
                        if (fK3 == 1.0f) {
                            v0.b.d(str3, "FDST multi pkg: " + str2 + " is in freefrom...");
                            Y(str2, 1.0f);
                        }
                    }
                } catch (Exception e2) {
                    v0.b.c(f1268f0, "FDST smallWindowResetDRRTemp error: " + e2);
                }
            }
        }
    }

    private void X(int i2) {
        String str = f1268f0;
        v0.b.a(str, "updateMigtTargetFps: " + i2);
        String[] strArr = {"/sys/module/migt/parameters/target_fps#" + i2};
        if (v.e()) {
            v0.b.a(str, "x platform not need to update migt target fps, return.");
        } else {
            z.j.h(this.f1272a).b(strArr, null);
        }
    }

    private void Y(String str, float f2) {
        try {
            Settings.System.putString(this.f1272a.getContentResolver(), "dynamic_scale_pkg", str);
            Settings.System.putFloat(this.f1272a.getContentResolver(), "dynamic_scale", f2);
            Thread.sleep(1000L);
            Settings.System.putFloat(this.f1272a.getContentResolver(), "dynamic_scale", 0.0f);
        } catch (Exception e2) {
            v0.b.c(f1268f0, "FDST writeDRRSettings error: " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str) throws Throwable {
        i iVar = this.f1288l.f1437q.get(str);
        if (iVar == null) {
            v0.b.c(f1268f0, "analyzeTempInfo but get game record null");
            return;
        }
        this.F++;
        int iC = q0.i.c();
        Message message = new Message();
        message.what = 3;
        message.obj = this.f1276c;
        int i2 = this.F;
        if (i2 == 1) {
            int[] iArr = iVar.f1374k0;
            iArr[0] = iC;
            iArr[1] = this.f1288l.u();
            iVar.f1374k0[2] = this.f1288l.y();
            this.f1274b.sendMessageDelayed(message, 300000L);
            return;
        }
        if (i2 == 2) {
            int[] iArr2 = iVar.f1374k0;
            iArr2[3] = iC;
            iArr2[4] = this.f1288l.u();
            iVar.f1374k0[5] = this.f1288l.y();
            this.f1274b.sendMessageDelayed(message, 600000L);
            return;
        }
        if (i2 == 3) {
            int[] iArr3 = iVar.f1374k0;
            iArr3[6] = iC;
            iArr3[7] = this.f1288l.u();
            iVar.f1374k0[8] = this.f1288l.y();
            this.f1274b.sendMessageDelayed(message, 1200000L);
            return;
        }
        if (i2 == 4) {
            int[] iArr4 = iVar.f1374k0;
            iArr4[9] = iC;
            iArr4[10] = this.f1288l.u();
            iVar.f1374k0[11] = this.f1288l.y();
        }
    }

    private boolean k(String str) {
        try {
            Iterator<ActivityManager.RunningTaskInfo> it = ((ActivityManager) this.f1272a.getSystemService("activity")).getRunningTasks(10).iterator();
            while (it.hasNext()) {
                if (it.next().baseActivity.toString().contains(str)) {
                    v0.b.d(f1268f0, "CountDown is live");
                    return true;
                }
            }
            v0.b.c(f1268f0, "CountDown is dead, no CountDown");
            return false;
        } catch (Exception e2) {
            v0.b.c(f1268f0, "checkCountDownIsAlive error: " + e2);
            return true;
        }
    }

    public static f v(Context context) {
        if (f1270h0 == null) {
            f1270h0 = new f(context);
        }
        return f1270h0;
    }

    private static Integer w(Object obj, String str) {
        if (obj != null && str != null) {
            try {
                return (Integer) obj.getClass().getField(str).get(obj);
            } catch (Exception e2) {
                v0.b.a(f1268f0, "Failed to access field '" + str + "': " + e2.getMessage());
            }
        }
        return null;
    }

    public String A(int i2, String str) {
        Uri uri = Uri.parse("content://com.miui.idprovider");
        Bundle bundle = new Bundle();
        bundle.putString("key_sec_udevice_id_pkg", str);
        bundle.putInt("key_sec_udevice_id_uid", i2);
        Bundle bundleCall = this.f1272a.getContentResolver().call(uri, "callUDeviceId", (String) null, bundle);
        if (bundleCall == null) {
            return "";
        }
        String string = bundleCall.getString("key_sec_udevice_id");
        v0.b.a(f1268f0, "the device uuid = " + string);
        return string;
    }

    public boolean C(int i2, int i3, String str) throws Throwable {
        String str2;
        String[] strArrSplit;
        int i4;
        String strOptString;
        p0.s.c cVar;
        String str3 = "apply";
        String str4 = "fps";
        String str5 = f1268f0;
        v0.b.a(str5, "handleGameBoosterForOneway uid : " + i2 + ", cmd : " + i3 + ", data : " + str);
        com.xiaomi.joyose.utils.n.l(this.f1272a).m(i2, this.f1276c, str);
        boolean z2 = this.f1283g.c2() || this.f1284h.t();
        String strG = com.xiaomi.joyose.utils.u.g(this.f1272a, i2);
        if (!z2) {
            v0.b.a(str5, "the game booster function is closed!");
            return false;
        }
        if (this.B != i2) {
            if (this.f1276c == null) {
                String strE = com.xiaomi.joyose.smartop.smartp.e.f(this.f1272a).e();
                this.f1276c = strE;
                str2 = "7";
                if (this.f1283g.o0(strE)) {
                    this.f1302z = true;
                    com.xiaomi.joyose.smartop.smartp.e.f(this.f1272a).h(this.f1280e, this);
                }
            } else {
                str2 = "7";
            }
            if (strG == null || !strG.equals(this.f1276c)) {
                v0.b.h(str5, "the package is not the forground app name is " + strG + " ForgroundPackageName is " + this.f1276c);
                R(i3, str, strG);
                return false;
            }
            if (!this.f1283g.o0(strG)) {
                v0.b.d(str5, "dont support the package name to booster game " + strG);
                return false;
            }
            this.B = i2;
        } else {
            str2 = "7";
        }
        try {
            this.f1286j.b(i2, i3, str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (i3 == 1) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                i iVar = this.f1288l.f1437q.get(this.f1276c);
                GameInfoService.h(this.f1276c, str);
                if (jSONObject.has("sceneId")) {
                    int i5 = jSONObject.getInt("sceneId");
                    GameInfoService.i(this.f1276c, i5 + "");
                    p0.a.e(this.f1272a).h(this.f1276c, i5);
                    if (i5 == 7 || i5 == 8) {
                        this.S = 0;
                    }
                    if (i5 == 10005) {
                        com.xiaomi.joyose.smartop.gamebooster.scenerecognize.g.a(this.f1272a).c(this.f1276c, Binder.getCallingPid(), true);
                        p0.l.g(this.f1272a).e(this.f1276c);
                    }
                    if (i5 == 10006) {
                        p0.l.g(this.f1272a).e(this.f1276c + "_mivk");
                    }
                    if (i5 == 1) {
                        int iB = com.xiaomi.joyose.utils.c.b(this.f1272a, this.f1276c);
                        v0.b.a(f1268f0, "pid " + iB + "current pid " + f1271i0);
                        int i6 = f1271i0;
                        if (iB != i6) {
                            this.K = true;
                            ForegroundInfo foregroundInfo = this.f1279d0;
                            foregroundInfo.mLastForegroundPackageName = this.f1276c;
                            foregroundInfo.mLastForegroundPid = i6;
                            foregroundInfo.mForegroundPid = iB;
                            a(foregroundInfo);
                        }
                    }
                    if (y.b.f4261a.contains(com.xiaomi.joyose.utils.u.f(this.f1272a, i2))) {
                        if (i5 == com.xiaomi.joyose.smartop.gamebooster.scenerecognize.a.b()) {
                            v0.b.a("BossRecognize", "same sceneid " + i5 + " as previous, return");
                            return true;
                        }
                        if (i5 == 1006) {
                            v0.b.a("BossRecognize", "migl recognize yuanshen boss");
                            if (this.f1273a0.c(com.xiaomi.joyose.utils.u.f(this.f1272a, i2))) {
                                v0.b.a("BossRecognize", "migl recognize right, actually yuanshen boss");
                            } else {
                                i5 = 1005;
                                v0.b.h("BossRecognize", "migl recognize error, not yuanshen boss");
                            }
                        } else if (i5 == 1005) {
                            v0.b.a("BossRecognize", "migl recognize not yuanshen boss");
                        }
                        v0.b.d("BossRecognize", "YSSceneId : " + i5);
                        com.xiaomi.joyose.smartop.gamebooster.scenerecognize.a.d(i5);
                    }
                    if (i5 == 4) {
                        this.f1284h.C("16", 1);
                        com.xiaomi.joyose.ui.a.l(this.f1272a).j();
                    }
                    float fL3 = this.f1283g.l3(this.f1276c, i5);
                    if (fL3 > 0.0f) {
                        Settings.System.putFloat(this.f1272a.getContentResolver(), "dynamic_scale", fL3);
                        q0.h.p(this.f1276c, fL3);
                    }
                    float fK3 = this.f1283g.k3(this.f1276c, i5, this.J);
                    if (fK3 > 0.0f && fK3 <= 1.0f) {
                        v0.b.a(f1268f0, "FDST pkg: " + this.f1276c + " drr: " + fK3 + " sceneId: " + i5 + " dpi: " + this.J);
                        Y(this.f1276c, fK3);
                    } else if (this.N.contains(strG) && ((this.L.contains(strG) || this.M.contains(strG)) && this.f1283g.k3(strG, i5, this.J) == 1.0f)) {
                        v0.b.d(f1268f0, "FDST single pkg: " + strG + " is in freefrom...");
                        Y(strG, 1.0f);
                    }
                    v0.b.d("GST", "s: " + i5);
                    a0.d.e().o(strG, i5);
                    this.f1284h.w(i5);
                    this.f1284h.C("sceneId", Integer.valueOf(i5));
                    com.xiaomi.joyose.utils.n.l(this.f1272a).u(i2, i5);
                    com.xiaomi.joyose.enhance.a.p(this.f1272a).C("sceneId", Integer.valueOf(i5));
                    com.xiaomi.joyose.utils.i.n(this.f1272a, strG, i5);
                    if (iVar != null) {
                        this.f1288l.J(this.f1276c, i5);
                    }
                    H(this.f1276c, i5);
                    if (this.f1283g.z0(this.f1276c, i5)) {
                        v0.b.a(f1268f0, "the game scene id is disabled " + this.f1276c + " the cmd is " + i3);
                    } else {
                        this.f1285i.y(i5, this.f1276c);
                    }
                    if ((this.L.contains(strG) || this.M.contains(strG)) && (cVar = this.f1294r.x().get(strG)) != null) {
                        cVar.f3801a = i5;
                    }
                    this.f1294r.J(this.f1276c, i5, i2);
                    this.T.f(i2, this.f1276c, i5);
                    this.Z.l(i2, i5);
                    if (this.Z.f()) {
                        this.Z.k(true);
                    } else {
                        this.Z.k(false);
                    }
                    this.f1275b0.k(i5);
                    j0.b.a(this.f1272a).e(i5);
                    s0.c.c(this.f1272a).g(i5);
                    if (Utils.f1635i && "com.tencent.tmgp.sgame".equals(this.f1276c) && i5 == 8) {
                        Utils.F();
                        com.xiaomi.joyose.utils.j.l("/data/system/mcd/magt_status", new String[]{"0"}, false);
                    }
                    l0.a.h(this.f1272a).o(i5 + "");
                } else {
                    str3 = "apply";
                    str4 = "fps";
                }
                if (jSONObject.has("tid") && this.f1283g.q1()) {
                    int i7 = jSONObject.getInt("tid");
                    if (iVar != null) {
                        iVar.d(i7);
                    }
                    this.f1285i.X(this.f1276c, i7, false);
                }
                if (jSONObject.has("44")) {
                    String str6 = this.f1276c;
                    if (str6 == null || !"com.tencent.tmgp.sgame".equals(str6)) {
                        String str7 = this.f1276c;
                        if (str7 != null && "com.tencent.tmgp.cf".equals(str7) && (strOptString = jSONObject.optString("44", null)) != null) {
                            int iIntValue = Integer.valueOf(strOptString).intValue();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("effectId", iIntValue);
                            this.f1285i.z(1003, this.f1276c, jSONObject2.toString());
                        }
                    } else if (jSONObject.getInt("44") > 0) {
                        this.f1285i.y(1002, this.f1276c);
                    }
                }
                if (jSONObject.has("51") && this.f1283g.q1()) {
                    this.f1285i.X(this.f1276c, jSONObject.getInt("51"), false);
                }
                String str8 = str4;
                if (jSONObject.has(str8)) {
                    int i8 = jSONObject.getInt(str8);
                    this.f1284h.C(str8, Integer.valueOf(i8));
                    if (iVar != null) {
                        iVar.c(i8);
                    }
                    if (this.f1283g.A1()) {
                        k0.f.g().m(i8);
                    }
                }
                String str9 = str3;
                if (jSONObject.has(str9)) {
                    this.f1284h.C(str9, Integer.valueOf(jSONObject.getInt(str9)));
                }
                if (jSONObject.has("loadLevel")) {
                    this.f1284h.C("loadLevel", Integer.valueOf(jSONObject.getInt("loadLevel")));
                }
                if (jSONObject.has("44")) {
                    a0.d.e().l(strG, jSONObject.getString("44"));
                }
                if (jSONObject.has("45")) {
                    a0.d.e().r(this.f1276c, jSONObject.getString("45"));
                }
                if (E(this.f1276c)) {
                    if (jSONObject.has("1")) {
                        String string = jSONObject.getString("1");
                        this.f1284h.C("1", string);
                        if (iVar != null) {
                            iVar.s0(string, null);
                        }
                    }
                    if (jSONObject.has("2")) {
                        this.f1284h.C("2", jSONObject.getString("2"));
                    }
                    jSONObject.has("3");
                    if (jSONObject.has("6")) {
                        this.f1284h.C("6", Integer.valueOf(Integer.parseInt("6")));
                    }
                    String str10 = str2;
                    if (jSONObject.has(str10)) {
                        int i9 = (int) Float.parseFloat(jSONObject.getString(str10));
                        String strF = com.xiaomi.joyose.utils.u.f(this.f1272a, i2);
                        x.t(this.f1272a, "TARGET_FPS_" + strF, i9 + "");
                        v0.b.a(f1268f0, "save Tfps to sp, Tfps: " + i9 + ", packageName: " + strF);
                        Iterator<m> it = this.Q.iterator();
                        while (it.hasNext()) {
                            it.next().a(i9);
                        }
                        this.X.e(this.f1276c, i9);
                        p0.r.b(this.f1272a).d(this.f1276c, i9);
                        X(i9);
                        this.f1284h.C(str10, Integer.valueOf(i9));
                        this.f1288l.o(strF, "targetFpsSwitch", Integer.valueOf(i9));
                        if (iVar != null) {
                            iVar.i0(i9);
                        }
                        if (this.f1283g.l4(this.f1276c)) {
                            int iK = this.f1285i.K(this.f1276c);
                            if (iK != -1) {
                                this.f1285i.y(iK, this.f1276c);
                            }
                        } else {
                            this.f1285i.y(1004, this.f1276c);
                        }
                        W(strF, i9);
                        com.xiaomi.joyose.utils.i.o(this.f1272a, strF, i9);
                        this.Z.m(i2, i9);
                        com.xiaomi.joyose.enhance.a.p(this.f1272a).C(str10, Integer.valueOf(i9));
                        try {
                            g0.b.b(this.f1272a).e();
                        } catch (Exception unused) {
                            v0.b.c(f1268f0, "fstb list Exception");
                        }
                    }
                    if (jSONObject.has("8")) {
                        int i10 = Integer.parseInt(jSONObject.getString("8")) + 1;
                        x.o(this.f1272a, "RAW_PICTURE_QUALITY_" + this.f1276c, i10 - 1);
                        if (i10 < 4 && i10 > 0) {
                            int iIntValue2 = ((Integer) this.f1284h.s("8")).intValue();
                            this.f1284h.C("8", Integer.valueOf((iIntValue2 == -1 ? 0 : iIntValue2 & (-4)) | i10));
                        }
                        x.o(this.f1272a, "PICTURE_QUALITY_" + this.f1276c, i10);
                        com.xiaomi.joyose.enhance.a.p(this.f1272a).C("8", Integer.valueOf(i10));
                        int i11 = jSONObject.getInt("8");
                        if (iVar != null) {
                            iVar.d0(i11);
                        }
                        try {
                            g0.b.b(this.f1272a).e();
                        } catch (Exception unused2) {
                            v0.b.c(f1268f0, "fstb list Exception");
                        }
                        p0.s sVar = this.f1294r;
                        Objects.requireNonNull(sVar);
                        sVar.H(i2, 8, i10);
                        this.f1285i.y(1004, this.f1276c);
                    }
                    if (jSONObject.has("9")) {
                        int i12 = Integer.parseInt(jSONObject.getString("9")) + 1;
                        p0.s sVar2 = this.f1294r;
                        Objects.requireNonNull(sVar2);
                        sVar2.H(i2, 9, i12);
                        if (i12 < 4 && i12 > 0) {
                            int iIntValue3 = ((Integer) this.f1284h.s("9")).intValue();
                            this.f1284h.C("9", Integer.valueOf((iIntValue3 == -1 ? 0 : iIntValue3 & (-13)) | (i12 << 2)));
                        }
                        this.f1285i.y(1004, this.f1276c);
                        x.o(this.f1272a, "SPECIAL_EFFECTS_" + this.f1276c, i12);
                        int i13 = jSONObject.getInt("9");
                        if (iVar != null) {
                            iVar.h0(i13);
                        }
                        try {
                            g0.b.b(this.f1272a).e();
                        } catch (Exception unused3) {
                            v0.b.c(f1268f0, "fstb list Exception");
                        }
                    }
                    if (jSONObject.has("10")) {
                        int i14 = jSONObject.getInt("10");
                        if (iVar != null) {
                            iVar.f0(i14);
                        }
                        try {
                            g0.b.b(this.f1272a).e();
                        } catch (Exception unused4) {
                            v0.b.c(f1268f0, "fstb list Exception");
                        }
                        p0.s sVar3 = this.f1294r;
                        Objects.requireNonNull(sVar3);
                        sVar3.H(i2, 10, i14);
                        x.o(this.f1272a, "RESOLUTION_" + this.f1276c, i14);
                    }
                    if (jSONObject.has("52")) {
                        int i15 = jSONObject.getInt("52");
                        if (iVar != null) {
                            iVar.g0(i15);
                        }
                        j0.b.a(this.f1272a).d(i15);
                        try {
                            g0.b.b(this.f1272a).e();
                        } catch (Exception unused5) {
                            v0.b.c(f1268f0, "fstb list Exception");
                        }
                    }
                    if (jSONObject.has("53")) {
                        int i16 = jSONObject.getInt("53");
                        p0.s sVar4 = this.f1294r;
                        Objects.requireNonNull(sVar4);
                        sVar4.H(i2, 53, i16);
                        if (iVar != null) {
                            iVar.e0(i16);
                        }
                        try {
                            g0.b.b(this.f1272a).e();
                        } catch (Exception unused6) {
                            v0.b.c(f1268f0, "fstb list Exception");
                        }
                    }
                    if (jSONObject.has("54")) {
                        int i17 = jSONObject.getInt("54");
                        p0.s sVar5 = this.f1294r;
                        Objects.requireNonNull(sVar5);
                        sVar5.H(i2, 54, i17);
                        if (iVar != null) {
                            iVar.a0(i17);
                        }
                        try {
                            g0.b.b(this.f1272a).e();
                        } catch (Exception unused7) {
                            v0.b.c(f1268f0, "fstb list Exception");
                        }
                    }
                    if (jSONObject.has("11")) {
                        int i18 = Integer.parseInt(jSONObject.getString("11"));
                        this.f1284h.C("11", Integer.valueOf(i18));
                        int i19 = this.S;
                        if (i19 == 0 && i18 == 10) {
                            this.S = 2;
                            com.xiaomi.joyose.smartop.gamebooster.scenerecognize.e.b(this.f1272a).c(this.S);
                            v0.b.a(f1268f0, "player num = " + i18 + "; mFightMode =" + this.S);
                            this.f1285i.y(1010, this.f1276c);
                        } else if (i19 == -1 && i18 > 10) {
                            this.S = 2;
                            com.xiaomi.joyose.smartop.gamebooster.scenerecognize.e.b(this.f1272a).c(this.S);
                            v0.b.a(f1268f0, "player num = " + i18 + "; mFightMode =" + this.S);
                            this.f1285i.y(1010, this.f1276c);
                        } else if (i19 != 2) {
                            this.S = 1;
                            com.xiaomi.joyose.smartop.gamebooster.scenerecognize.e.b(this.f1272a).c(this.S);
                        }
                        if (this.S == 2 && i18 >= 7) {
                            v0.b.a(f1268f0, "start 10v10 group fight");
                            this.f1285i.y(1001, this.f1276c);
                        }
                        if (this.S == 1 && i18 >= this.f1283g.o2(this.f1276c)) {
                            v0.b.a(f1268f0, "start 5v5 group fight");
                            this.f1285i.y(1001, this.f1276c);
                        }
                        if (iVar != null) {
                            iVar.b(i18);
                        }
                    }
                    if (jSONObject.has("12")) {
                        int i20 = Integer.parseInt(jSONObject.getString("12"));
                        this.f1284h.C("12", Integer.valueOf(i20));
                        if (iVar != null) {
                            this.f1288l.I(this.f1276c, i20);
                        }
                        a0.d.e().t(i20);
                    }
                    if (jSONObject.has("13")) {
                        int i21 = Integer.parseInt(jSONObject.getString("13"));
                        this.f1284h.C("13", Integer.valueOf(i21));
                        g.J(this.f1272a).Y(false);
                        j0.b.a(this.f1272a).f(i21);
                        if (this.L.contains(strG) || this.M.contains(strG)) {
                            p0.s.c cVar2 = this.f1294r.x().get(strG);
                            if (cVar2 != null) {
                                cVar2.f3802b = true;
                            }
                        } else {
                            p0.s sVar6 = this.f1294r;
                            String str11 = this.f1276c;
                            Objects.requireNonNull(sVar6);
                            sVar6.J(str11, 1004, i2);
                        }
                    }
                    jSONObject.has("14");
                    if (jSONObject.has("15")) {
                        this.f1284h.C("15", jSONObject.getString("15"));
                    }
                    if (jSONObject.has("39") && (i4 = Integer.parseInt(jSONObject.getString("39"))) > 0) {
                        com.xiaomi.joyose.ui.a.l(this.f1272a).o(i4, this.f1276c);
                    }
                    if (jSONObject.has("16")) {
                        int i22 = Integer.parseInt(jSONObject.getString("16"));
                        this.f1284h.C("16", Integer.valueOf(i22));
                        try {
                            if (this.f1283g.w4()) {
                                com.xiaomi.joyose.utils.i.o(this.f1272a, this.f1276c, i22 == 0 ? 60 : Integer.parseInt(x.h(this.f1272a, "TARGET_FPS_" + this.f1276c, "60")));
                            }
                        } catch (Exception unused8) {
                            v0.b.c(f1268f0, "[OPT-TF-GAME] heroDieLimit error");
                        }
                    }
                    if (jSONObject.has("41")) {
                        int i23 = Integer.parseInt(jSONObject.getString("41"));
                        if (i23 == 1) {
                            this.f1285i.y(2001, this.f1276c);
                        } else if (i23 == 0) {
                            this.f1285i.y(2002, this.f1276c);
                        }
                    }
                    if (jSONObject.has("72")) {
                        String strOptString2 = jSONObject.optString("72", null);
                        v0.b.a(f1268f0, "5g speedup sceneIds is : " + strOptString2);
                        ArrayList arrayList = new ArrayList();
                        if (strOptString2 != null && (strArrSplit = strOptString2.split(",")) != null) {
                            for (String str12 : strArrSplit) {
                                arrayList.add(Integer.valueOf(str12));
                            }
                        }
                        this.f1282f.put(this.f1276c, arrayList);
                    }
                    if (jSONObject.has("75")) {
                        int i24 = Integer.parseInt(jSONObject.getString("75"));
                        this.T.a(i2, this.f1276c, i24);
                        if (i24 == 0) {
                            String str13 = "game_update_broadcast_time_" + this.f1276c;
                            if (!x.j(this.f1272a, str13)) {
                                PreDownloadManager.x(this.f1272a).E(this.f1272a, i2, this.f1276c);
                            } else if (System.currentTimeMillis() - x.d(this.f1272a, str13, System.currentTimeMillis()) > 60000) {
                                PreDownloadManager.x(this.f1272a).E(this.f1272a, i2, this.f1276c);
                            }
                        }
                    }
                }
                if (this.f1283g.Z1(strG) > 0) {
                    i iVar2 = this.f1288l.f1437q.get(strG);
                    if (jSONObject.has("G_RenderResolution")) {
                        int iOptInt = jSONObject.optInt("G_RenderResolution", -1);
                        com.xiaomi.joyose.enhance.a.p(this.f1272a).C("G_RenderResolution", Integer.valueOf(iOptInt));
                        if (iVar2 != null) {
                            iVar2.d0(iOptInt);
                            l0.a.h(this.f1272a).n(iOptInt);
                        }
                    }
                    if (jSONObject.has("G_PostProcessEffect")) {
                        int iOptInt2 = jSONObject.optInt("G_PostProcessEffect", -1);
                        if (iVar2 != null) {
                            iVar2.f0(iOptInt2);
                        }
                    }
                    if (jSONObject.has("G_ParticleEffect")) {
                        int iOptInt3 = jSONObject.optInt("G_ParticleEffect", -1);
                        if (iVar2 != null) {
                            iVar2.h0(iOptInt3);
                        }
                    }
                    if (jSONObject.has("G_AntiAliasing")) {
                        int iOptInt4 = jSONObject.optInt("G_AntiAliasing", -1);
                        if (iVar2 != null) {
                            iVar2.a0(iOptInt4);
                        }
                    }
                }
            } catch (Exception e3) {
                v0.b.c(f1268f0, "the decode the game data error: " + e3);
                return false;
            }
        }
        if (i3 != 2) {
            return true;
        }
        try {
            if (!this.f1283g.D2()) {
                return false;
            }
            NetworkBoostUtils.g(this.f1272a).h(i2, str);
            return false;
        } catch (Exception e4) {
            v0.b.c(f1268f0, "the decode network boost data error: " + e4);
            e4.printStackTrace();
            return false;
        }
    }

    public String D(int i2, int i3, int i4, String str) {
        boolean z2;
        String str2 = f1268f0;
        v0.b.a(str2, "handleGameBoosterForSync pid: " + i2 + ", uid : " + i3 + ", cmd : " + i4 + ", data : " + str);
        if (this.f1283g.c2() || this.f1284h.t()) {
            z2 = true;
        } else {
            v0.b.a(str2, "the game booster function is closed!");
            z2 = false;
        }
        if (i4 < 1000 || i4 > 2000) {
            v0.b.c(str2, "the oneway cmd is error " + i4);
            z2 = false;
        }
        String strG = com.xiaomi.joyose.utils.u.g(this.f1272a, i3);
        if (strG == null) {
            v0.b.c(str2, "dont get the package name by uid");
            return null;
        }
        if (!this.f1283g.o0(strG)) {
            v0.b.d(str2, "dont support the package name to booster game" + strG);
            if (this.f1283g.o3()) {
                HashMap map = new HashMap();
                map.put("DT", "2");
                map.put("packageName", strG);
                com.xiaomi.joyose.smartop.smartp.e.f(this.f1272a).j("joyose_gamemonitor1", map, true);
            }
            return null;
        }
        if (this.f1283g.r0(strG) || this.f1283g.s0(strG)) {
            Settings.System.putString(this.f1272a.getContentResolver(), "dynamic_scale_pkg", strG);
        }
        if (i4 == 107 || i4 == 108) {
            return com.xiaomi.joyose.enhance.a.p(this.f1272a).D(strG, i4, str);
        }
        JSONObject jSONObject = new JSONObject();
        if (i4 == 1001) {
            try {
                jSONObject.put("result", z2);
                return jSONObject.toString();
            } catch (Exception unused) {
                v0.b.c(f1268f0, "return the json object data fail");
                return null;
            }
        }
        if (i4 == 1002) {
            try {
                String strA = A(i3, strG);
                jSONObject.put("uuid", strA);
                v0.b.a(str2, "the id is " + strA);
                return jSONObject.toString();
            } catch (Exception unused2) {
                v0.b.c(f1268f0, "game get the uuid fail");
                return null;
            }
        }
        if (i4 != 1003) {
            if (i4 != 1004) {
                if (i4 == 1006) {
                    return com.xiaomi.joyose.predownload.c.g(this.f1272a).j(strG, i4, str);
                }
                return null;
            }
            try {
                String strD = i0.a.c(this.f1272a).d(i0.a.c(this.f1272a).b());
                v0.b.a(str2, "NwCap is : " + strD);
                return strD;
            } catch (Exception e2) {
                v0.b.c(f1268f0, "get slot data network status failed : " + e2.toString());
                return null;
            }
        }
        try {
            if (!this.f1283g.c2()) {
                jSONObject.put("5", "0");
                return jSONObject.toString();
            }
            boolean zBooleanValue = y0.f.c("sys.thermal.pl.enable", false).booleanValue();
            boolean zV0 = this.f1283g.v0(strG);
            boolean zW0 = this.f1283g.w0(strG);
            String strK3 = this.f1283g.K3(strG);
            int[] iArr = new int[6];
            if (zBooleanValue) {
                iArr[0] = 1;
            }
            iArr[1] = 2;
            if (zV0) {
                iArr[2] = 3;
            }
            if (zW0) {
                iArr[4] = 4;
            }
            String str3 = "";
            for (int i5 = 0; i5 < 6; i5++) {
                if (iArr[i5] != 0) {
                    if (str3.length() > 0) {
                        str3 = str3 + ",";
                    }
                    str3 = str3 + iArr[i5];
                }
            }
            jSONObject.put("5", str3);
            jSONObject.put("6", strK3);
            return jSONObject.toString();
        } catch (Exception unused3) {
            v0.b.c(f1268f0, "get the capacity error!");
            return null;
        }
    }

    public void H(String str, int i2) {
        if (!i0.a.c(this.f1272a).e()) {
            v0.b.a(f1268f0, "the phone not support 5g and return");
        } else if (this.f1282f.containsKey(str)) {
            if (this.f1282f.get(str).contains(Integer.valueOf(i2))) {
                i0.a.c(this.f1272a).f("NSA");
            } else {
                i0.a.c(this.f1272a).f("4G");
            }
        }
    }

    public void I(int i2) {
        if (this.J != i2) {
            v0.b.d(f1268f0, "FDST dpi change from " + this.J + " -> " + i2);
            this.J = i2;
            r0.a.c(this.f1272a).m(b0.r2(this.f1272a).J3(), b0.r2(this.f1272a).S1(), v(this.f1272a).t(), b0.r2(this.f1272a).Y0());
        }
    }

    public void J(u0.a aVar) {
        if (this.O.size() == 0) {
            PreferenceManager.getDefaultSharedPreferences(this.f1272a).registerOnSharedPreferenceChangeListener(this.P);
        }
        if (this.O.contains(aVar)) {
            return;
        }
        v0.b.a(f1268f0, "registerSpChangedListener: " + aVar.getClass().getSimpleName());
        this.O.add(aVar);
    }

    public void K(m mVar) {
        if (this.Q.isEmpty() || !this.Q.contains(mVar)) {
            this.Q.add(mVar);
            v0.b.a(f1268f0, "registerTFPSCObserver: " + mVar.getClass().getSimpleName());
        }
    }

    public void L(String str, int i2) {
        com.xiaomi.joyose.utils.q.e();
        com.xiaomi.joyose.utils.q.g(this.f1272a, str, i2, i2 == 0 ? 1 : 18);
    }

    public void M(String str) {
        this.M.remove(str);
        v0.b.d(f1268f0, "FDST freeform pkg remove: " + str + " now: " + this.M);
    }

    public void O(String str) {
        this.L.remove(str);
        v0.b.d(f1268f0, "FDST miniform pkg remove: " + str + " now: " + this.L);
    }

    public void P(Set<String> set) {
        v0.b.a(f1268f0, "FDST get DRR Pkg list: " + set);
        this.N = set;
    }

    public void Q(String str) {
        this.L.add(str);
        v0.b.d(f1268f0, "FDST miniform pkg add: " + str + " now: " + this.L);
    }

    protected void S() {
        Message message = new Message();
        message.what = 3;
        message.obj = this.f1276c;
        v0.b.a(f1268f0, "send msg to collect thermal info");
        this.f1274b.sendMessageDelayed(message, 300000L);
        this.F = 0;
    }

    protected void T() {
        if (this.f1274b.hasMessages(3)) {
            this.f1274b.removeMessages(3);
            v0.b.a(f1268f0, "remove collect thermal msg");
        }
        this.F = 0;
    }

    public void U(m mVar) {
        if (this.Q.isEmpty() || !this.Q.contains(mVar)) {
            return;
        }
        this.Q.remove(mVar);
        v0.b.a(f1268f0, "unRegisterTargetFPSChangeObserver: " + mVar.getClass().getSimpleName());
    }

    public void V(u0.a aVar) {
        v0.b.a(f1268f0, "try unregisterSpChangedListener: " + aVar.getClass().getSimpleName());
        this.O.remove(aVar);
        if (this.O.size() == 0) {
            PreferenceManager.getDefaultSharedPreferences(this.f1272a).unregisterOnSharedPreferenceChangeListener(this.P);
        }
    }

    public void W(String str, int i2) {
        v0.b.a(f1268f0, "save target fps to CP. fpsLevel: " + i2 + " packageName: " + str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("package_name", str);
        contentValues.put("target_fps", Integer.valueOf(i2));
        Cursor cursorE = w0.a.e(this.f1272a, 0, str);
        if (cursorE != null) {
            if (!cursorE.moveToNext()) {
                w0.a.c(this.f1272a, 0, contentValues);
            } else if (cursorE.getInt(cursorE.getColumnIndex("target_fps")) != i2) {
                w0.a.f(this.f1272a, 0, contentValues);
            }
            cursorE.close();
        }
    }

    @Override // com.xiaomi.joyose.smartop.smartp.b
    public void a(ForegroundInfo foregroundInfo) throws Throwable {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int iK;
        Integer numW = w(foregroundInfo, "mForegroundDisplayId");
        if (numW != null && numW.intValue() == 1) {
            v0.b.a(f1268f0, "ignore back screen status");
            return;
        }
        this.f1279d0 = foregroundInfo;
        String str = foregroundInfo.mForegroundPackageName;
        com.xiaomi.joyose.smartop.gamebooster.scenerecognize.b.h(this.f1272a).k(foregroundInfo);
        if ("com.xiaomi.misubscreenui".equals(str)) {
            v0.b.a(f1268f0, "subscreen go to foreground, do nothing!");
            return;
        }
        if ("com.xiaomi.gamecenter.sdk.service".equals(str)) {
            v0.b.h(f1268f0, "ignore gamecenter.sdk.service pkg status!");
            return;
        }
        if ("com.perfdog.app".equals(str)) {
            v0.b.h(f1268f0, "ignore com.perfdog.app pkg status!");
            return;
        }
        this.f1286j.e(str);
        a0.a(this.f1272a).c(foregroundInfo);
        n.c(this.f1272a).f(foregroundInfo);
        Intent intent = new Intent("com.xiaomi.joyose.GAME_START");
        G(str, this.f1276c);
        if (!str.equalsIgnoreCase(this.f1276c) || this.K) {
            this.K = false;
            String str2 = f1268f0;
            v0.b.a(str2, "notifyPkgStatus mForegroundPackageName : " + str);
            this.f1278d = this.f1276c;
            this.f1276c = str;
            this.D = this.C;
            this.C = foregroundInfo.mForegroundUid;
            this.E = f1271i0;
            f1271i0 = foregroundInfo.mForegroundPid;
            this.f1289m.f2999h = str;
            v0.b.d("GST", "forePkg: " + this.f1276c + ", preForePkg: " + this.f1278d);
            this.f1295s.l(this.f1278d);
            GameInfoService.f(this.f1276c, f1271i0);
            GameAiStartCore.gameRunning(this.f1276c, foregroundInfo.isColdStart());
            if (this.f1283g.o0(this.f1278d)) {
                this.W.unregisterDisplayListener(this);
                v0.b.a(str2, this.f1278d + " goto background");
                NetworkBoostUtils.g(this.f1272a).n();
                z.k.j(this.f1272a).h(0, this.E);
                GameInfoService.g(this.f1278d, false);
                if (this.f1283g.T1().containsKey(this.f1278d)) {
                    V(r0.a.c(this.f1272a));
                }
                w.c(this.f1272a).e();
                g.J(this.f1272a).T();
                p0.s sVar = this.f1294r;
                String str3 = this.f1278d;
                Objects.requireNonNull(sVar);
                sVar.J(str3, 1002, this.D);
                this.f1298v.b(this.f1278d, com.xiaomi.joyose.utils.q.d(), 0);
                this.f1291o.u(this.f1276c);
                this.f1292p.v(this.f1276c);
                this.f1293q.m(this.f1276c);
                t0.e.i(this.f1272a).h(this.f1276c);
                this.f1275b0.f();
                this.f1299w.n();
                if (this.f1283g.A1()) {
                    k0.f.g().k();
                }
                t.c(this.f1272a).k();
                p0.x.d(this.f1272a).i(this.X);
                this.X.c();
                l0.a.h(this.f1272a).l();
                b0.a.b(this.f1272a).c(this.D);
                if (this.f1283g.e4()) {
                    y.d.h(this.f1272a, 2, new String[0]);
                }
                try {
                    g0.b.b(this.f1272a).c();
                    k0.d.n(this.f1272a).l(this.f1278d, this.f1276c);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                intent.putExtra("pkg", this.f1278d);
                intent.putExtra("start", false);
                intent.setPackage("com.xiaomi.bluetooth");
                this.f1272a.sendStickyBroadcast(intent);
                intent.setPackage("com.android.bluetooth");
                this.f1272a.sendStickyBroadcast(intent);
                intent.setPackage("android");
                this.f1272a.sendStickyBroadcast(intent);
                a0.d.e().m();
                this.f1297u.d();
                if (this.f1283g.y0(this.f1278d, 1003)) {
                    this.f1289m.n(0);
                }
                this.T.b(this.f1278d);
                this.Z.i(null);
                c.b().d();
                this.f1277c0.d(this.f1278d);
                k0.g.q(this.f1272a).o(this.f1272a);
                this.f1281e0.f(this.f1278d);
                if (v.e() && this.f1283g.t4()) {
                    com.xiaomi.joyose.smartop.gamebooster.scenerecognize.h.c(this.f1272a).a(this.f1278d);
                }
                if (this.f1283g.y4()) {
                    v0.b.d("SmartPhoneTag_MiEventController", "stop watching");
                    o.g(this.f1272a).f1459e.stopWatching();
                }
                if (SRGameStateClient.f1217f.contains(this.f1276c) && this.f1283g.Z1(this.f1276c) >= 1) {
                    SRGameStateClient.h(this.f1272a).j();
                }
                n.c(this.f1272a).i(foregroundInfo);
                p0.r.b(this.f1272a).e();
                e0.a.j(this.f1272a).n(this.f1278d);
            }
            o.d.g(this.f1272a).w(foregroundInfo);
            j0.b.a(this.f1272a).c(foregroundInfo);
            com.xiaomi.joyose.enhance.a.p(this.f1272a).B(this.f1276c, this.f1278d);
            if (this.f1283g.g2() && (this.f1283g.J0(this.f1278d) || this.f1283g.o0(this.f1278d))) {
                q0.h.o();
                i iVar = this.f1288l.f1437q.get(this.f1278d);
                if (iVar != null && !iVar.f1363f && iVar.F()) {
                    if (this.f1283g.b4().containsKey(this.f1278d)) {
                        v0.b.d(f1268f0, "mqsImprove end");
                        this.f1288l.n(this.f1278d);
                    } else {
                        iVar.q0(com.xiaomi.joyose.utils.i.d(this.f1272a));
                        q0.a.g(this.f1272a).i(this.f1272a);
                        this.f1288l.N();
                        iVar.f1363f = true;
                        Message message = new Message();
                        message.what = 1;
                        message.obj = new String(this.f1278d);
                        v0.b.a(f1268f0, "send message to report data");
                        this.f1274b.sendMessageDelayed(message, 60000L);
                    }
                }
            }
            if (this.f1283g.g2() && (this.f1283g.J0(str) || this.f1283g.o0(str))) {
                q0.h.c();
                i iVar2 = this.f1288l.f1437q.get(str);
                if (iVar2 != null && iVar2.f1363f) {
                    iVar2.f1363f = false;
                    v0.b.a(f1268f0, "remove message for report data");
                    iVar2.Z(this.f1283g.a2(str, iVar2.O()), this.f1283g.b2(str, iVar2.O()), com.xiaomi.joyose.utils.i.d(this.f1272a));
                    q0.a.g(this.f1272a).h(this.f1272a);
                    this.f1288l.L();
                    this.f1274b.removeMessages(1);
                }
            }
            if (this.f1283g.H0(str)) {
                this.f1283g.m0(str);
            } else {
                this.f1283g.U0(this.f1278d);
            }
            if (this.f1283g.H0(str) || this.Y.b(this.f1276c)) {
                this.f1287k.m(str);
            } else {
                this.f1287k.n();
            }
            if (this.f1283g.x0(str) || this.f1283g.I0(str)) {
                Message message2 = new Message();
                message2.what = 2;
                v0.b.a(f1268f0, "send message to get game 4d config");
                this.f1274b.sendMessageDelayed(message2, 5000L);
            }
            this.f1295s.k(this.f1276c);
            this.f1301y.j(this.f1276c);
            if (this.f1283g.o0(this.f1276c)) {
                GameInfoService.g(this.f1276c, true);
                if (j0.b.a(this.f1272a).b()) {
                    g.J(this.f1272a).y(7, this.f1276c);
                }
                this.W.registerDisplayListener(this, this.f1274b);
                NetworkBoostUtils.g(this.f1272a).l(foregroundInfo);
                z.k.j(this.f1272a).h(1, f1271i0);
                if (this.f1283g.T1().containsKey(this.f1276c)) {
                    J(r0.a.c(this.f1272a));
                }
                w.c(this.f1272a).b();
                z.p(this.f1272a).s();
                this.f1294r.v(this.f1276c);
                u.a.k(this.f1272a).m(this.f1276c);
                g.J(this.f1272a).U();
                if (this.f1283g.Z0()) {
                    this.f1296t.c(this.f1276c);
                }
                this.f1288l.P(str);
                if (this.f1283g.b4().containsKey(this.f1276c)) {
                    k kVar = this.f1288l;
                    String str4 = this.f1276c;
                    String[] strArr = this.f1283g.b4().get(this.f1276c);
                    Objects.requireNonNull(strArr);
                    String str5 = strArr[0];
                    String[] strArr2 = this.f1283g.b4().get(this.f1276c);
                    Objects.requireNonNull(strArr2);
                    z6 = true;
                    kVar.m(str4, str5, strArr2[1]);
                } else {
                    z6 = true;
                }
                this.f1285i.P(str);
                if (this.f1302z) {
                    this.f1285i.b0(this.f1278d);
                } else {
                    this.f1285i.Z();
                    this.f1302z = z6;
                }
                if (this.f1283g.j2()) {
                    this.A = z6;
                    y.d.i(this.f1272a, z6);
                }
                if (foregroundInfo.isColdStart()) {
                    v0.b.d("GST", "app " + str + " cold start");
                    this.f1285i.y(10004, str);
                    this.T.c(this.f1276c);
                    if ("com.tencent.tmgp.sgame".equals(this.f1276c)) {
                        this.f1285i.Y(false);
                    }
                    this.f1281e0.g(this.f1276c);
                    if (Utils.f1635i && "com.tencent.tmgp.sgame".equals(this.f1276c)) {
                        Utils.F();
                        com.xiaomi.joyose.utils.j.l("/data/system/mcd/magt_status", new String[]{"0"}, false);
                    }
                }
                if (y.b.f4261a.contains(str) || !this.f1283g.l4(str) || (iK = this.f1285i.K(str)) == -1) {
                    this.f1285i.y(10001, str);
                } else {
                    this.f1285i.y(iK, str);
                }
                if (y.b.f4262b.contains(str) && com.xiaomi.joyose.smartop.gamebooster.scenerecognize.g.a(this.f1272a).b(str)) {
                    this.f1285i.y(10005, str);
                }
                try {
                    g0.b.b(this.f1272a).d(str);
                } catch (Exception unused) {
                    v0.b.c(f1268f0, "fstb list Exception");
                }
                this.R = false;
                p0.g.h(this.f1272a).t(this.f1276c);
                o();
                p();
                t0.e.i(this.f1272a).g(this.f1276c);
                this.f1275b0.g(this.f1276c);
                if (this.f1283g.l1(this.f1276c) != -1 && this.f1283g.m1(this.f1276c) != -1 && this.f1283g.p1(this.f1276c) != null && this.f1283g.o1(this.f1276c) != null && this.f1283g.n1(this.f1276c) != null) {
                    this.f1299w.m(this.f1276c);
                }
                if (this.f1283g.A1()) {
                    k0.f.g().j(this.f1276c);
                    k0.f.g().i();
                }
                p0.s sVar2 = this.f1294r;
                String str6 = this.f1276c;
                Objects.requireNonNull(sVar2);
                sVar2.J(str6, 1001, this.C);
                t tVarC = t.c(this.f1272a);
                if (this.f1283g.s4() && tVarC.e(this.f1276c)) {
                    v0.b.d(f1268f0, "TLC enabled on " + this.f1276c);
                    tVarC.h(this.f1276c);
                } else {
                    v0.b.d(f1268f0, "TLC disabled on " + this.f1276c);
                    t.c(this.f1272a).k();
                }
                l0.a.h(this.f1272a).m(this.f1276c, this.C, foregroundInfo.isColdStart());
                if (this.f1283g.c4(this.f1276c)) {
                    this.X.d(this.f1276c);
                    p0.x.d(this.f1272a).f(this.X);
                } else {
                    this.X.c();
                    p0.x.d(this.f1272a).i(this.X);
                }
                this.Z.i(foregroundInfo);
                this.Z.j(System.currentTimeMillis());
                if (this.f1283g.e4()) {
                    z7 = true;
                    y.d.h(this.f1272a, 1, this.f1283g.d1());
                } else {
                    z7 = true;
                }
                intent.putExtra("pkg", this.f1276c);
                intent.putExtra("start", z7);
                intent.setPackage("com.xiaomi.bluetooth");
                this.f1272a.sendStickyBroadcast(intent);
                intent.setPackage("com.android.bluetooth");
                this.f1272a.sendStickyBroadcast(intent);
                intent.setPackage("android");
                this.f1272a.sendStickyBroadcast(intent);
                a0.d.e().n(this.f1276c, this.C);
                this.f1297u.g(this.f1276c);
                this.T.d(this.f1276c);
                this.f1277c0.e(this.f1276c);
                this.f1281e0.h(this.f1276c);
                if (v.e() && this.f1283g.t4()) {
                    com.xiaomi.joyose.smartop.gamebooster.scenerecognize.h.c(this.f1272a).b(this.f1276c);
                }
                if (this.f1276c.equals("com.tencent.tmgp.sgame")) {
                    this.S = -1;
                }
                if (y.b.f4261a.contains(this.f1276c)) {
                    int iZ1 = this.f1283g.Z1(this.f1276c);
                    if (iZ1 >= 1) {
                        MiHoYoGameStateClient.m(this.f1272a).j(this.f1276c);
                    }
                    if (iZ1 >= 2) {
                        if (this.f1283g.W3(this.f1276c)) {
                            MiHoYoGameStateClient.m(this.f1272a).o(this.f1283g.W3(this.f1276c));
                        }
                        if (!this.f1283g.X3(this.f1276c)) {
                            v0.b.a("YSGameStateClient", "current device is fold, do nothing");
                            MiHoYoGameStateClient.m(this.f1272a).p(this.f1283g.X3(this.f1276c));
                        }
                    }
                }
                Pair<String, Integer> pairR1 = this.f1283g.R1(this.f1276c);
                if (pairR1 != null) {
                    c.b().c((String) pairR1.first, (Integer) pairR1.second);
                }
                o.g(this.f1272a).d();
                p0.f.e(this.f1272a).j(this.f1276c);
                if (this.f1283g.q3() && this.f1285i.L()) {
                    this.f1285i.y(8, this.f1276c);
                }
                if (this.Z.f()) {
                    this.Z.k(true);
                } else {
                    this.Z.k(false);
                }
                k0.g.q(this.f1272a).p(this.f1272a);
                com.xiaomi.joyose.utils.i.h(this.f1272a, this.f1276c);
                if (this.f1283g.y4()) {
                    v0.b.d("SmartPhoneTag_MiEventController", "start watching");
                    o.g(this.f1272a).f1459e.startWatching();
                }
                if (SRGameStateClient.f1217f.contains(this.f1276c)) {
                    z2 = true;
                    if (this.f1283g.Z1(this.f1276c) >= 1) {
                        SRGameStateClient.h(this.f1272a).g(this.f1276c);
                    }
                } else {
                    z2 = true;
                }
                n.c(this.f1272a).j(foregroundInfo);
                p0.r.b(this.f1272a).a(this.f1276c);
                e0.a.j(this.f1272a).o(str);
                z3 = z2;
            } else {
                z2 = true;
                if (this.f1302z) {
                    if (this.A) {
                        z4 = false;
                        y.d.i(this.f1272a, false);
                        this.A = false;
                    } else {
                        z4 = false;
                    }
                    this.f1285i.b0(this.f1278d);
                    this.f1302z = z4;
                }
                z3 = false;
            }
            if (str.equals("com.tencent.tmgp.sgame")) {
                int iIntValue = ((Integer) this.f1284h.s("16")).intValue();
                try {
                    if (this.f1283g.w4()) {
                        com.xiaomi.joyose.utils.i.o(this.f1272a, this.f1276c, iIntValue == 0 ? 60 : Integer.parseInt(x.h(this.f1272a, "TARGET_FPS_" + this.f1276c, "60")));
                    }
                } catch (Exception unused2) {
                    v0.b.c(f1268f0, "[OPT-TF-GAME] heroDieLimit error");
                }
            }
            if (this.f1283g.E0(str)) {
                this.f1284h.x(this.f1276c);
                z5 = z2;
            } else {
                this.f1284h.z(3, false);
                z5 = z3;
            }
            if (this.f1283g.G0(str)) {
                this.f1285i.y(10101, str);
            }
            if (z5) {
                com.xiaomi.joyose.smartop.smartp.e.f(this.f1272a).h(this.f1280e, this);
            } else {
                com.xiaomi.joyose.smartop.smartp.e.f(this.f1272a).i(this);
            }
        }
    }

    @Override // com.xiaomi.joyose.smartop.smartp.b
    public void b(Intent intent) {
        i iVar;
        int iK;
        if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            String str = f1268f0;
            v0.b.a(str, "ACTION_USER_PRESENT");
            this.f1298v.c(true);
            this.f1284h.x(this.f1276c);
            this.f1285i.P(this.f1276c);
            z.k.j(this.f1272a).h(1, f1271i0);
            GameAiStartCore.gameRunning(this.f1276c, false);
            if (this.f1302z) {
                if (this.f1283g.j2()) {
                    this.A = true;
                    y.d.i(this.f1272a, true);
                }
                this.f1285i.Z();
                if (!this.f1283g.l4(this.f1276c) || (iK = this.f1285i.K(this.f1276c)) == -1) {
                    this.f1285i.y(10001, this.f1276c);
                } else {
                    this.f1285i.y(iK, this.f1276c);
                }
                if (y.b.f4262b.contains(this.f1276c) && com.xiaomi.joyose.smartop.gamebooster.scenerecognize.g.a(this.f1272a).b(this.f1276c)) {
                    this.f1285i.y(10005, this.f1276c);
                }
                if (this.f1283g.q3() && this.f1285i.L()) {
                    this.f1285i.y(8, this.f1276c);
                }
            }
            if (this.f1283g.H0(this.f1276c)) {
                this.f1283g.m0(this.f1276c);
            }
            if (this.f1283g.H0(this.f1276c) || this.Y.b(this.f1276c)) {
                this.f1287k.m(this.f1276c);
            }
            if (this.f1283g.G0(this.f1276c)) {
                this.f1285i.y(10101, this.f1276c);
            }
            if (this.f1283g.g2() && ((this.f1283g.J0(this.f1276c) || this.f1283g.o0(this.f1276c)) && (iVar = this.f1288l.f1437q.get(this.f1276c)) != null && iVar.f1363f)) {
                v0.b.a("GameBoosterRecord", "remove message for report data");
                iVar.f1363f = false;
                v0.b.a(str, "remove message for report data");
                iVar.Z(this.f1283g.a2(this.f1276c, iVar.O()), this.f1283g.b2(this.f1276c, iVar.O()), com.xiaomi.joyose.utils.i.d(this.f1272a));
                q0.a.g(this.f1272a).h(this.f1272a);
                this.f1288l.L();
                this.f1274b.removeMessages(1);
            }
            if (com.xiaomi.joyose.enhance.a.p(this.f1272a).s(this.f1276c)) {
                com.xiaomi.joyose.enhance.a.p(this.f1272a).J(this.f1276c);
            }
        }
    }

    public void g(int i2, int i3, String str) throws Throwable {
        this.f1283g.P(com.xiaomi.joyose.utils.u.g(this.f1272a, i2));
        String strB = this.f1300x.b(i3, str);
        if ((strB != null) & (!strB.isEmpty())) {
            i3 = 1;
        }
        C(i2, i3, strB);
    }

    public String h(int i2, int i3, int i4, String str) {
        String strG = com.xiaomi.joyose.utils.u.g(this.f1272a, i3);
        boolean zO0 = this.f1283g.o0(strG);
        JSONObject jSONObject = new JSONObject();
        this.f1283g.P(strG);
        if (i4 != 1001) {
            return i4 != 1005 ? D(i2, i3, i4, str) : "2.4.45";
        }
        try {
            jSONObject.put("result", zO0);
            return jSONObject.toString();
        } catch (Exception unused) {
            v0.b.c(f1268f0, "return the json object data fail");
            return null;
        }
    }

    public void i(String str) {
        this.M.add(str);
        v0.b.d(f1268f0, "FDST freeform pkg add: " + str + " now: " + this.M);
    }

    public boolean l(String str) {
        return this.f1283g.o0(str);
    }

    public boolean m(String str) {
        return com.xiaomi.joyose.enhance.a.p(this.f1272a).e(str);
    }

    public void n(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump GameBoosterController info======================");
        printWriter.println("mNetworkImproveEnable = " + this.f1283g.j2());
        printWriter.println("mNetworkImprove = " + this.A);
        printWriter.println("mDRRList: " + this.N);
        printWriter.println("mMiniFormPkg: " + this.L);
        printWriter.println("mFreeFormPkg: " + this.M);
        this.f1283g.W0(fileDescriptor, printWriter, strArr);
        this.f1284h.q(fileDescriptor, printWriter, strArr);
        this.f1288l.r(fileDescriptor, printWriter, strArr);
        this.f1292p.l(fileDescriptor, printWriter, strArr);
        z.p(this.f1272a).l(fileDescriptor, printWriter, strArr);
        p0.x.d(this.f1272a).c(fileDescriptor, printWriter, strArr);
        t.c(this.f1272a).b(fileDescriptor, printWriter, strArr);
        p0.j.e(this.f1272a).c(fileDescriptor, printWriter, strArr);
        com.xiaomi.joyose.enhance.a.p(this.f1272a).g(fileDescriptor, printWriter, strArr);
        e0.a.j(this.f1272a).e(fileDescriptor, printWriter, strArr);
        printWriter.println("joyose local log start:");
        v0.b.b(fileDescriptor, printWriter, strArr);
        printWriter.println("joyose local log end");
        printWriter.println("===================dump GameBoosterController info end======================");
    }

    public void o() {
        TreeMap<Integer, TreeMap<Float, String>> treeMapZ2 = this.f1283g.Z2(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapR2 = this.f1283g.R2(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapX2 = this.f1283g.X2(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapW2 = this.f1283g.W2(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapA3 = this.f1283g.a3(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapS2 = this.f1283g.S2(this.f1276c);
        boolean z2 = false;
        for (int i2 = 0; i2 <= 5; i2++) {
            TreeMap<Integer, TreeMap<Float, String>> treeMapV2 = this.f1283g.V2(this.f1276c, i2);
            TreeMap<Integer, TreeMap<Float, String>> treeMapU2 = this.f1283g.U2(this.f1276c, i2);
            if ((treeMapV2 != null && !treeMapV2.isEmpty()) || (treeMapU2 != null && !treeMapU2.isEmpty())) {
                z2 = true;
                break;
            }
        }
        TreeMap<Integer, TreeMap<Float, String>> treeMapO2 = this.f1283g.O2(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapN2 = this.f1283g.N2(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapQ2 = this.f1283g.Q2(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapP2 = this.f1283g.P2(this.f1276c);
        TreeMap<Integer, TreeMap<Float, String>> treeMapB3 = this.f1283g.b3(this.f1276c);
        boolean zQ = o.d.g(this.f1272a).q(this.f1276c);
        if (this.f1293q == null || ((com.xiaomi.joyose.enhance.a.p(this.f1272a).t(this.f1276c) && !zQ) || this.f1283g.v1().contains(this.f1276c))) {
            if (!this.f1283g.v1().contains(this.f1276c) || com.xiaomi.joyose.enhance.a.p(this.f1272a).t(this.f1276c)) {
                return;
            }
            com.xiaomi.joyose.utils.k.i(this.f1272a, this.f1276c);
            return;
        }
        if ((treeMapZ2 == null || treeMapZ2.isEmpty()) && ((treeMapR2 == null || treeMapR2.isEmpty()) && ((treeMapA3 == null || treeMapA3.isEmpty()) && ((treeMapS2 == null || treeMapS2.isEmpty()) && ((treeMapX2 == null || treeMapX2.isEmpty()) && ((treeMapW2 == null || treeMapW2.isEmpty()) && !z2 && ((treeMapO2 == null || treeMapO2.isEmpty()) && ((treeMapN2 == null || treeMapN2.isEmpty()) && ((treeMapQ2 == null || treeMapQ2.isEmpty()) && ((treeMapP2 == null || treeMapP2.isEmpty()) && (treeMapB3 == null || treeMapB3.isEmpty()))))))))))) {
            return;
        }
        this.f1293q.l(this.f1276c);
        this.f1293q.k();
        this.R = true;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i2) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i2) throws Throwable {
        int iK;
        if (l(this.f1276c)) {
            String str = f1268f0;
            v0.b.a(str, "OldDisplayStatus:" + this.U + ",defaultDisplayState:" + this.V.getState());
            int state = this.V.getState();
            if (this.U == state) {
                return;
            }
            this.U = state;
            if (state == 1) {
                v0.b.a(str, "screen off");
                GameAiStartCore.gameRunning("screen_off", false);
                this.f1298v.c(false);
                this.f1298v.b(this.f1276c, com.xiaomi.joyose.utils.q.d(), 0);
                this.f1284h.z(2, false);
                i iVar = this.f1288l.f1437q.get(this.f1276c);
                if (iVar != null && !iVar.f1363f && iVar.F()) {
                    iVar.q0(com.xiaomi.joyose.utils.i.d(this.f1272a));
                    q0.a.g(this.f1272a).i(this.f1272a);
                    this.f1288l.N();
                    iVar.f1363f = true;
                    Message message = new Message();
                    message.what = 1;
                    message.obj = new String(this.f1276c);
                    v0.b.a(str, "send message to report data");
                    this.f1274b.sendMessageDelayed(message, 60000L);
                }
                if (iVar != null && this.f1283g.y0(this.f1276c, 1003)) {
                    this.f1289m.n(0);
                }
                if (this.f1302z) {
                    if (this.A) {
                        y.d.i(this.f1272a, false);
                        this.A = false;
                    }
                    this.f1285i.b0(this.f1276c);
                }
                if (this.f1283g.H0(this.f1276c)) {
                    this.f1283g.U0(this.f1276c);
                }
                if (this.f1283g.H0(this.f1276c) || this.Y.b(this.f1276c)) {
                    this.f1287k.n();
                }
                if (com.xiaomi.joyose.enhance.a.p(this.f1272a).s(this.f1276c)) {
                    com.xiaomi.joyose.enhance.a.p(this.f1272a).I(this.f1276c);
                }
                com.xiaomi.joyose.utils.n.l(this.f1272a).z();
                z.k.j(this.f1272a).h(0, f1271i0);
                n.c(this.f1272a).k();
                this.f1281e0.o();
                if (v.e() && this.f1283g.t4()) {
                    com.xiaomi.joyose.smartop.gamebooster.scenerecognize.h.c(this.f1272a).d(this.f1276c);
                }
            }
            if (state == 2) {
                v0.b.a(str, "screen on");
                if (y0.f.d("persist.sys.muiltdisplay_type", 0) == 2 || (y0.f.d("persist.sys.multi_display_type", 1) & 15) == 4) {
                    this.f1285i.P(this.f1276c);
                    if (this.f1302z) {
                        if (this.f1283g.j2()) {
                            this.A = true;
                            y.d.i(this.f1272a, true);
                        }
                        this.f1285i.Z();
                        if (!this.f1283g.l4(this.f1276c) || (iK = this.f1285i.K(this.f1276c)) == -1) {
                            this.f1285i.y(10001, this.f1276c);
                        } else {
                            this.f1285i.y(iK, this.f1276c);
                        }
                        if (y.b.f4262b.contains(this.f1276c) && com.xiaomi.joyose.smartop.gamebooster.scenerecognize.g.a(this.f1272a).b(this.f1276c)) {
                            this.f1285i.y(10005, this.f1276c);
                        }
                    }
                    if (this.f1283g.G0(this.f1276c)) {
                        this.f1285i.y(10101, this.f1276c);
                    }
                }
                n.c(this.f1272a).l();
                if (v.e() && this.f1283g.t4()) {
                    com.xiaomi.joyose.smartop.gamebooster.scenerecognize.h.c(this.f1272a).e(this.f1276c);
                }
            }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i2) {
    }

    public void p() {
        TreeMap<Float, String> treeMap;
        TreeMap<Float, Integer> treeMapB1 = this.f1283g.B1(this.f1276c);
        TreeMap<Float, Integer> treeMapG1 = this.f1283g.G1(this.f1276c);
        TreeMap<Float, Integer> treeMapF1 = this.f1283g.F1();
        TreeMap<Float, Integer> treeMapE1 = this.f1283g.E1();
        TreeMap<Integer, String> treeMapH1 = this.f1283g.H1(this.f1276c);
        TreeMap<Integer, String> treeMapM1 = this.f1283g.M1(this.f1276c);
        TreeMap<Integer, String> treeMapN1 = this.f1283g.N1(this.f1276c);
        TreeMap<Integer, String> treeMapO1 = this.f1283g.O1(this.f1276c);
        TreeMap<Integer, String> treeMapI1 = this.f1283g.I1(this.f1276c);
        TreeMap<Integer, String> treeMapJ1 = this.f1283g.J1(this.f1276c);
        TreeMap<Integer, String> treeMapK1 = this.f1283g.K1(this.f1276c);
        TreeMap<Integer, String> treeMapL1 = this.f1283g.L1(this.f1276c);
        TreeMap<Float, String> treeMapA2 = this.f1283g.A2(this.f1276c);
        boolean zQ = o.d.g(this.f1272a).q(this.f1276c);
        if (this.f1291o != null && !this.R) {
            treeMap = treeMapA2;
            if ((!com.xiaomi.joyose.enhance.a.p(this.f1272a).t(this.f1276c) || zQ) && !this.f1283g.v1().contains(this.f1276c)) {
                if ((treeMapB1 != null && !treeMapB1.isEmpty()) || ((treeMapG1 != null && !treeMapG1.isEmpty()) || ((treeMapF1 != null && !treeMapF1.isEmpty()) || ((treeMapE1 != null && !treeMapE1.isEmpty()) || ((treeMapH1 != null && !treeMapH1.isEmpty()) || ((treeMapM1 != null && !treeMapM1.isEmpty()) || ((treeMapI1 != null && !treeMapI1.isEmpty()) || ((treeMapJ1 != null && !treeMapJ1.isEmpty()) || ((treeMapK1 != null && !treeMapK1.isEmpty()) || ((treeMapL1 != null && !treeMapL1.isEmpty()) || ((treeMapN1 != null && !treeMapN1.isEmpty()) || (treeMapO1 != null && !treeMapO1.isEmpty())))))))))))) {
                    this.f1291o.t(this.f1276c);
                    this.f1291o.s();
                }
            }
            if (this.f1292p != null || treeMap == null || treeMap.isEmpty()) {
                return;
            }
            this.f1292p.u(this.f1276c);
            this.f1292p.t();
            this.f1292p.s();
            return;
        }
        treeMap = treeMapA2;
        if (this.f1283g.v1().contains(this.f1276c) && !com.xiaomi.joyose.enhance.a.p(this.f1272a).t(this.f1276c)) {
            com.xiaomi.joyose.utils.k.i(this.f1272a, this.f1276c);
        }
        if (this.f1292p != null) {
        }
    }

    public String q() {
        return this.f1276c;
    }

    public int r() {
        if (this.f1276c == null) {
            return 0;
        }
        try {
            return this.f1272a.getPackageManager().getPackageUid(this.f1276c, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            v0.b.c(f1268f0, "package: " + this.f1276c + " doesn't found");
            return 0;
        }
    }

    public y.c s() {
        return this.Z;
    }

    public int t() {
        return this.J;
    }

    public List<String> u() {
        v0.b.a(f1268f0, "getGameMotorAppList");
        return this.f1283g.i2();
    }

    public p x() {
        return this.f1275b0;
    }

    public q y() {
        return this.Y;
    }

    public s z() {
        return this.X;
    }
}
