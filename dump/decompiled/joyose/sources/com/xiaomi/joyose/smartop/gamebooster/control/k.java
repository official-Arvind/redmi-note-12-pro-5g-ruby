package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.predownload.PreDownloadManager;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import java.io.File;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import miui.os.Build;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f1419r = "SmartPhoneTag_" + k.class.getSimpleName();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static k f1420s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1421a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1423c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b0 f1425e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f1428h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ContentObserver f1433m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1422b = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1424d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1426f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1427g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1429i = -1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1430j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1431k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1432l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1434n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1435o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Set<String> f1436p = new HashSet();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public HashMap<String, i> f1437q = new HashMap<>();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            boolean z2 = true;
            if (!action.equalsIgnoreCase("android.intent.action.BATTERY_CHANGED")) {
                if ("android.intent.action.SCREEN_ON".equals(action)) {
                    v0.b.a(k.f1419r, "screenOn");
                    if (PreDownloadManager.f1131l) {
                        PreDownloadManager.x(k.this.f1421a).K(1);
                        return;
                    }
                    return;
                }
                return;
            }
            int intExtra = intent.getIntExtra("status", -1);
            k kVar = k.this;
            if (intExtra != 5 && intExtra != 2) {
                z2 = false;
            }
            kVar.f1430j = z2;
            if (k.this.f1430j && k.this.f1424d != null) {
                k kVar2 = k.this;
                i iVar = kVar2.f1437q.get(kVar2.f1424d);
                if (iVar != null) {
                    iVar.c0(k.this.f1430j);
                }
            }
            k.this.f1431k = (int) ((intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1));
            if (k.this.f1432l != k.this.f1431k) {
                k kVar3 = k.this;
                kVar3.f1432l = kVar3.f1431k;
                k kVar4 = k.this;
                i iVar2 = kVar4.f1437q.get(kVar4.f1424d);
                v0.b.a(k.f1419r, "listen battery percent changed: " + k.this.f1431k);
                if (iVar2 == null || !iVar2.F()) {
                    return;
                }
                iVar2.Y(System.currentTimeMillis(), k.this.f1431k);
            }
        }
    }

    private class b extends FileObserver {
        public b(String str) throws Throwable {
            super(str);
            k.this.C(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i2, String str) throws Throwable {
            if (i2 != 2) {
                return;
            }
            k.this.C(str);
        }
    }

    private class c extends ContentObserver {
        public c() {
            super(new Handler(Looper.getMainLooper()));
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            k.this.x();
        }
    }

    class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action;
            if (intent == null || (action = intent.getAction()) == null || !action.equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            k kVar = k.this;
            kVar.f1423c = y.d.b(kVar.f1421a);
            v0.b.a(k.f1419r, "NetWorkType: " + k.this.f1423c);
            if (k.this.f1423c == 1 || !PreDownloadManager.f1131l) {
                return;
            }
            PreDownloadManager.x(k.this.f1421a).K(2);
        }
    }

    public k(Context context) {
        this.f1423c = 0;
        this.f1421a = context;
        this.f1425e = b0.r2(context);
        a aVar = new a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        com.xiaomi.joyose.utils.f.a(context, aVar, intentFilter);
        d dVar = new d();
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        com.xiaomi.joyose.utils.f.a(context, dVar, intentFilter2);
        this.f1423c = y.d.b(this.f1421a);
        y.a.c(this.f1421a);
        this.f1428h = new b("sys/class/thermal/thermal_message/board_sensor_temp");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(String str) throws Throwable {
        int iC = q0.i.c();
        String strK = com.xiaomi.joyose.utils.j.k("sys/class/thermal/thermal_message/board_sensor_temp");
        if (strK == null || strK.isEmpty()) {
            v0.b.c(f1419r, "Temperature file content is null");
        } else {
            try {
                float f2 = Float.parseFloat(strK);
                this.f1429i = Math.max(f2, this.f1429i);
                v0.b.a(f1419r, "the highest temp is: " + f2);
            } catch (NumberFormatException e2) {
                v0.b.c(f1419r, "Failed to parse temperature: " + e2.getMessage());
            }
        }
        if (iC > this.f1426f) {
            this.f1426f = iC;
            v0.b.a(f1419r, "the highest temp is: " + this.f1426f);
        }
        if (iC >= 48) {
            this.f1427g++;
        }
    }

    private String p(int i2, String str) {
        JSONObject jSONObject = new JSONObject();
        String[] strArrSplit = str.split(",");
        String str2 = f1419r;
        v0.b.a(str2, "analyseBadfpsDis tFps: " + i2 + " and dis: " + str + " and arr length is: " + strArrSplit.length);
        try {
            try {
                if (i2 == 60) {
                    if (strArrSplit.length >= 3) {
                        jSONObject.put("0-20", strArrSplit[0]);
                        jSONObject.put("20-40", strArrSplit[1]);
                        jSONObject.put("40-54", strArrSplit[2]);
                    }
                } else {
                    if (i2 != 90) {
                        if (i2 == 120) {
                            if (strArrSplit.length == 5) {
                                jSONObject.put("0-20", strArrSplit[0]);
                                jSONObject.put("20-40", strArrSplit[1]);
                                jSONObject.put("40-60", strArrSplit[2]);
                                jSONObject.put("60-80", strArrSplit[3]);
                                jSONObject.put("80-100", strArrSplit[4]);
                                jSONObject.put("100-108", "0");
                            } else if (strArrSplit.length == 6) {
                                jSONObject.put("0-20", strArrSplit[0]);
                                jSONObject.put("20-40", strArrSplit[1]);
                                jSONObject.put("40-60", strArrSplit[2]);
                                jSONObject.put("60-80", strArrSplit[3]);
                                jSONObject.put("80-100", strArrSplit[4]);
                                jSONObject.put("100-108", strArrSplit[5]);
                            }
                        }
                        v0.b.a(str2, "upload badfps dis: " + jSONObject.toString());
                        return jSONObject.toString();
                    }
                    if (strArrSplit.length == 4) {
                        jSONObject.put("0-20", strArrSplit[0]);
                        jSONObject.put("20-40", strArrSplit[1]);
                        jSONObject.put("40-60", strArrSplit[2]);
                        jSONObject.put("60-81", strArrSplit[3]);
                    } else if (strArrSplit.length == 5) {
                        jSONObject.put("0-20", strArrSplit[0]);
                        jSONObject.put("20-40", strArrSplit[1]);
                        jSONObject.put("40-60", strArrSplit[2]);
                        jSONObject.put("60-81", Integer.valueOf(strArrSplit[3]).intValue() + Integer.valueOf(strArrSplit[4]).intValue());
                    }
                }
                v0.b.a(str2, "upload badfps dis: " + jSONObject.toString());
            } catch (Exception e2) {
                String str3 = f1419r;
                v0.b.a(str3, "analyseBadfpsDis error : " + e2.toString());
                v0.b.a(str3, "upload badfps dis: " + jSONObject.toString());
            }
        } catch (Throwable unused) {
            v0.b.a(f1419r, "upload badfps dis: " + jSONObject.toString());
        }
        return jSONObject.toString();
    }

    private String t(long j2) {
        try {
            String strJ = com.xiaomi.joyose.utils.j.j("sys/module/migt/parameters/game_load");
            String[] strArrSplit = strJ.split(" ");
            if (strArrSplit.length < 15) {
                return "null";
            }
            double[] dArr = new double[5];
            int i2 = 0;
            int i3 = 0;
            while (i2 < 15) {
                dArr[i3] = ((Long.parseLong(strArrSplit[i2]) + Long.parseLong(strArrSplit[i2 + 1])) + Long.parseLong(strArrSplit[i2 + 2])) / j2;
                i2 += 3;
                i3++;
            }
            return strJ + Arrays.toString(dArr);
        } catch (Exception e2) {
            v0.b.c(f1419r, "read game load error " + e2.getMessage());
            return "null";
        }
    }

    public static k v(Context context) {
        if (f1420s == null) {
            f1420s = new k(context);
        }
        return f1420s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        y0.a.a().post(new Runnable() { // from class: com.xiaomi.joyose.smartop.gamebooster.control.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f1418a.z();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        boolean z2 = Settings.System.getInt(this.f1421a.getContentResolver(), "POWER_SAVE_MODE_OPEN", 0) != 0;
        this.f1434n = z2;
        if (z2) {
            v0.b.d(f1419r, "power mode: true");
            O();
        } else if (this.f1433m == null) {
            v0.b.d(f1419r, "power mode: false");
            this.f1433m = new c();
            this.f1421a.getContentResolver().registerContentObserver(Settings.System.getUriFor("POWER_SAVE_MODE_OPEN"), true, this.f1433m);
        }
    }

    public void A(Map<String, String> map, i iVar) {
        if (!this.f1425e.B2()) {
            v0.b.a(f1419r, "mqs2.0 index is closed and return");
            return;
        }
        long jV = iVar.v() - iVar.C();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        if (!iVar.X()) {
            map2.putAll(iVar.r());
            map2.put("gameLoad", t(jV));
        }
        map2.put("gdSpr", map2.get("gdDis"));
        map2.put("agdSpr", map2.get("agdDis"));
        map2.remove("gdDis");
        map2.remove("agdDis");
        map2.put("tip", "72.0.0.0.1163");
        map2.put("fpsStaRate", Double.valueOf(iVar.Z));
        map2.put("stDev", Double.valueOf(iVar.f1354a0));
        map2.put("midFps", Double.valueOf(iVar.X));
        map2.put("pauseCounts", Double.valueOf(iVar.Y));
        boolean z2 = iVar.f1356b0 == 1;
        map2.put("badFps", Boolean.valueOf(z2));
        if (z2) {
            String strP = p(iVar.O(), iVar.f1358c0);
            if (strP == null) {
                v0.b.a(f1419r, "isBadfps true but badFpsdis null and return");
                return;
            }
            map2.put("badFpsDis", strP);
        }
        map2.put("wgdAvg", "54.98");
        map2.put("wgdSpr", "20,30,40,10");
        if (!iVar.E()) {
            float fA = iVar.A();
            float fT = iVar.t();
            if (fA > fT && iVar.o() > iVar.p()) {
                float fO = ((fA - fT) / ((iVar.o() - iVar.p()) / 60000)) * 60.0f;
                float fN = (fO / 100.0f) * iVar.n();
                map2.put("perAvg", Float.valueOf(fO));
                map2.put("capAvg", Float.valueOf(fN));
                map2.put("badPower", Boolean.valueOf(iVar.f1372j0));
            }
        }
        map2.put("m5MinTp", Integer.valueOf(iVar.f1374k0[0]));
        map2.put("m5MinHt", Integer.valueOf(iVar.f1374k0[1]));
        map2.put("m5MinTc", Integer.valueOf(iVar.f1374k0[2]));
        map2.put("m10MinTp", Integer.valueOf(iVar.f1374k0[3]));
        map2.put("m10MinHt", Integer.valueOf(iVar.f1374k0[4]));
        map2.put("m10MinTc", Integer.valueOf(iVar.f1374k0[5]));
        if (jV > 1200000) {
            map2.put("m20MinTp", Integer.valueOf(iVar.f1374k0[6]));
            map2.put("m20MinHt", Integer.valueOf(iVar.f1374k0[7]));
            map2.put("m20MinTc", Integer.valueOf(iVar.f1374k0[8]));
            if (iVar.f1374k0[7] > 48) {
                iVar.f1376l0 = true;
            }
        }
        if (jV > 2400000) {
            map2.put("m40MinTp", Integer.valueOf(iVar.f1374k0[9]));
            map2.put("m40MinHt", Integer.valueOf(iVar.f1374k0[10]));
            map2.put("m40MinTc", Integer.valueOf(iVar.f1374k0[11]));
            if (iVar.f1374k0[10] > 48) {
                iVar.f1376l0 = true;
            }
        }
        int[] iArr = iVar.f1374k0;
        if (iArr[1] > 48 || iArr[4] > 48 || iVar.u() > 48) {
            iVar.f1376l0 = true;
        }
        map2.put("badTemp", Boolean.valueOf(iVar.f1376l0));
        v0.b.a(f1419r, "mqs2.0 report: " + map2.toString());
        y.a.e("collect_gameInfo", map2);
    }

    public void B(Map<String, String> map, i iVar) {
        if (!this.f1425e.B2()) {
            v0.b.a(f1419r, "PubSub index is closed and return");
            return;
        }
        String str = f1419r;
        v0.b.a(str, "PubSub : the region is " + Build.getRegion() + "; is EU region ? " + Utils.x() + "; UserAllowed is " + Utils.B(this.f1421a));
        if (!Utils.B(this.f1421a)) {
            v0.b.a(str, "PubSub : UserAllowed is false,return ");
            return;
        }
        long jV = iVar.v() - iVar.C();
        HashMap map2 = new HashMap(map);
        map2.put("gdSpr", 0);
        map2.put("agdSpr", 0);
        map2.remove("gdDis");
        map2.remove("agdDis");
        map2.put("tip", y.e.f4281a);
        map2.put("fpsStaRate", Double.valueOf(iVar.Z));
        map2.put("stDev", Double.valueOf(iVar.f1354a0));
        map2.put("midFps", Double.valueOf(iVar.X));
        map2.put("pauseCounts", Double.valueOf(iVar.Y));
        boolean z2 = iVar.f1356b0 == 1;
        map2.put("badFps", Boolean.valueOf(z2));
        if (z2) {
            String strP = p(iVar.O(), iVar.f1358c0);
            if (strP == null) {
                v0.b.a(str, "isBadfps true but badFpsdis null and return");
                return;
            }
            map2.put("badFpsDis", strP);
        }
        map2.put("wgdAvg", "54.98");
        map2.put("wgdSpr", "20,30,40,10");
        if (!iVar.E()) {
            float fA = iVar.A();
            float fT = iVar.t();
            if (fA > fT && iVar.o() > iVar.p()) {
                float fO = ((fA - fT) / ((iVar.o() - iVar.p()) / 60000)) * 60.0f;
                float fN = (fO / 100.0f) * iVar.n();
                map2.put("perAvg", Float.valueOf(fO));
                map2.put("capAvg", Float.valueOf(fN));
                map2.put("badPower", Boolean.valueOf(iVar.f1372j0));
            }
        }
        map2.put("m5MinTp", Integer.valueOf(iVar.f1374k0[0]));
        map2.put("m5MinHt", Integer.valueOf(iVar.f1374k0[1]));
        map2.put("m5MinTc", Integer.valueOf(iVar.f1374k0[2]));
        map2.put("m10MinTp", Integer.valueOf(iVar.f1374k0[3]));
        map2.put("m10MinHt", Integer.valueOf(iVar.f1374k0[4]));
        map2.put("m10MinTc", Integer.valueOf(iVar.f1374k0[5]));
        if (jV > 1200000) {
            map2.put("m20MinTp", Integer.valueOf(iVar.f1374k0[6]));
            map2.put("m20MinHt", Integer.valueOf(iVar.f1374k0[7]));
            map2.put("m20MinTc", Integer.valueOf(iVar.f1374k0[8]));
            if (iVar.f1374k0[7] > 48) {
                iVar.f1376l0 = true;
            }
        }
        if (jV > 2400000) {
            map2.put("m40MinTp", Integer.valueOf(iVar.f1374k0[9]));
            map2.put("m40MinHt", Integer.valueOf(iVar.f1374k0[10]));
            map2.put("m40MinTc", Integer.valueOf(iVar.f1374k0[11]));
            if (iVar.f1374k0[10] > 48) {
                iVar.f1376l0 = true;
            }
        }
        int[] iArr = iVar.f1374k0;
        if (iArr[1] > 48 || iArr[4] > 48 || iVar.u() > 48) {
            iVar.f1376l0 = true;
        }
        map2.put("badTemp", Boolean.valueOf(iVar.f1376l0));
        v0.b.a(str, "PubSub report: " + map2.toString());
        y.a.b("mqs_game", "collect_gameInfo", map2, this.f1421a);
    }

    public void D(i iVar, String str) {
        if (com.xiaomi.joyose.enhance.a.p(this.f1421a).y() && !Utils.A(this.f1421a)) {
            iVar.l0(com.xiaomi.joyose.enhance.a.p(this.f1421a).s(str) ? com.xiaomi.joyose.enhance.a.p(this.f1421a).m(str) : 0);
        }
    }

    public void E(String str) {
        i iVar = this.f1437q.get(str);
        if (!y0.f.c("persist.sys.sc_allow_conn", false).booleanValue()) {
            v0.b.d(f1419r, "security center not allow connect network and return");
            if (iVar != null) {
                iVar.j();
                return;
            }
            return;
        }
        String str2 = f1419r;
        StringBuilder sb = new StringBuilder();
        sb.append("is International ? ");
        sb.append(Build.IS_INTERNATIONAL_BUILD && !Build.getRegion().equals(com.ot.pubsub.g.l.f617b));
        sb.append("; PubSub the region is ");
        sb.append(Build.getRegion());
        sb.append("; is EU region ? ");
        sb.append(Utils.x());
        sb.append("; UserAllowed is ");
        sb.append(Utils.B(this.f1421a));
        v0.b.d(str2, sb.toString());
        if (iVar != null) {
            long jV = iVar.v() - iVar.C();
            if (jV > 0 && jV < 600000) {
                v0.b.c(str2, "report the game info, but the game time is too short");
                return;
            }
            if (iVar.C() <= 0 || iVar.v() <= 0) {
                v0.b.c(str2, "the game start time or end time error");
                return;
            }
            if (iVar.B() <= 0 || iVar.u() <= 0) {
                v0.b.c(str2, "the game start or end temp error");
                return;
            }
            if (iVar.S <= 0.0d) {
                v0.b.c(str2, "the game mAvageFpsRate <= 0, so drop the data");
                return;
            }
            int iO = iVar.O();
            if (iO <= 0) {
                v0.b.c(str2, "the game target fps is missed");
                return;
            }
            if (q0.a.g(this.f1421a).e() < 1.0f) {
                v0.b.c(str2, "game Power is error");
                return;
            }
            if (iVar.V < iO) {
                v0.b.c(str2, "the game refresh rate error, targetFps: " + iO + " and display startRefreshRate: " + iVar.V);
                return;
            }
            HashMap map = new HashMap();
            map.put("gn", str);
            map.put("gv", iVar.D());
            map.put("st", String.valueOf(iVar.C()));
            map.put("et", String.valueOf(iVar.v()));
            map.put("nt", String.valueOf(iVar.z()));
            map.put("etp", String.valueOf(iVar.u()));
            map.put("stp", String.valueOf(iVar.B()));
            map.put("tFps", String.valueOf(iO));
            map.put("fps", Double.toString(iVar.S));
            map.put("lfps", Double.toString(iVar.T));
            map.put("sfps", Double.toString(iVar.U));
            map.put("tc", String.valueOf(0));
            map.put("charge", String.valueOf(iVar.E()));
            map.put("highestTemp", String.valueOf(this.f1429i));
            map.put("avgPower", String.valueOf(q0.a.g(this.f1421a).e()));
            if (!iVar.E()) {
                map.put("sc", String.valueOf(iVar.A()));
                map.put("ec", String.valueOf(iVar.t()));
            }
            if (iVar.i()) {
                map.put("gdAvg", Float.toString(iVar.s(this.f1425e)));
                map.put("gdDis", iVar.x(this.f1425e));
            }
            map.put("agdAvg", String.valueOf(iVar.f1392v));
            map.put("agdDis", iVar.w());
            map.put("m300", String.valueOf(iVar.y(300)));
            map.put("m460", String.valueOf(iVar.y(460)));
            map.put("ntImprove", String.valueOf(this.f1425e.j2()));
            map.put("pictureQuality", String.valueOf(iVar.G()));
            map.put("resolution", String.valueOf(iVar.I()));
            map.put("specialEffects", String.valueOf(iVar.L()));
            map.put("roleStroke", String.valueOf(iVar.J()));
            map.put("antiAliasing", String.valueOf(iVar.m()));
            map.put("pictureStyle", String.valueOf(iVar.H()));
            map.put("stBrightness", String.valueOf(iVar.T()));
            map.put("eBrightness", String.valueOf(iVar.P()));
            map.put("stVolumeLevel", String.valueOf(iVar.U()));
            map.put("eVolumeLevel", String.valueOf(iVar.Q()));
            map.put("BConfig", this.f1425e.j1());
            map.put("CConfig", String.valueOf(this.f1425e.Y3()));
            boolean z2 = this.f1435o;
            if (z2) {
                map.put("isSmallWindow", String.valueOf(z2));
                map.put("SmallWindow_app", this.f1436p.toString());
            }
            if (y0.f.d("persist.sys.muiltdisplay_type", 0) == 2) {
                map.put("devicePosture", String.valueOf(Settings.Global.getInt(this.f1421a.getContentResolver(), "device_posture", 0)));
            }
            map.put("GPUMode", x.h(this.f1421a, "GPU_TUNER_MODE_" + str, "STANDARD"));
            map.put("GPUModeDetail", x.h(this.f1421a, "CUSTOMIZE_" + str, ""));
            map.put("isTgame", String.valueOf("TGAME".equals(z.p(this.f1421a).q())));
            map.put("isPowerSave", String.valueOf(this.f1434n));
            map.put("magtStatus", String.valueOf(iVar.S()));
            map.put("enhanceStatus", String.valueOf(iVar.R()));
            if (!Build.IS_INTERNATIONAL_BUILD || Build.getRegion().equals(com.ot.pubsub.g.l.f617b)) {
                A(map, iVar);
            } else {
                B(map, iVar);
            }
        }
    }

    public void F(String str) {
        i iVar = this.f1437q.get(str);
        if (!y0.f.c("persist.sys.sc_allow_conn", false).booleanValue()) {
            String str2 = f1419r;
            v0.b.d(str2, "security center not allow connect network and return");
            if (iVar != null) {
                v0.b.c(str2, "GameBoosterRecordController Clear collect game info");
                iVar.j();
                return;
            }
            return;
        }
        String str3 = f1419r;
        StringBuilder sb = new StringBuilder();
        sb.append("is International ? ");
        sb.append(Build.IS_INTERNATIONAL_BUILD && !Build.getRegion().equals(com.ot.pubsub.g.l.f617b));
        sb.append("; PubSub the region is ");
        sb.append(Build.getRegion());
        sb.append("; is EU region ? ");
        sb.append(Utils.x());
        sb.append("; UserAllowed is ");
        sb.append(Utils.B(this.f1421a));
        v0.b.d(str3, sb.toString());
        if (iVar != null) {
            long jV = iVar.v() - iVar.C();
            if (jV > 0 && jV < 600000) {
                v0.b.c(str3, "report the game info, but the game time is too short");
                return;
            }
            if (iVar.C() <= 0 || iVar.v() <= 0) {
                v0.b.c(str3, "the game start time or end time error");
                return;
            }
            if (iVar.B() <= 0 || iVar.u() <= 0) {
                v0.b.c(str3, "the game start or end temp error");
                return;
            }
            if (q0.a.g(this.f1421a).e() < 1.0f) {
                v0.b.c(str3, "game Power is error");
                return;
            }
            if (iVar.S <= 0.0d) {
                v0.b.d(str3, "the SurfaceMonitor mAvageFpsRate <= 0, so calculater the fps");
                double dQ = (iVar.q() - iVar.M()) / ((iVar.v() - iVar.C()) / 1000);
                if (dQ <= 0.0d) {
                    v0.b.c(str3, "the game mAvageFpsRate <= 0, so drop the data");
                    return;
                }
                iVar.S = dQ;
            }
            int iO = iVar.O();
            if (iO <= 0) {
                v0.b.c(str3, "the game target fps is missed");
                return;
            }
            if (iVar.V < iO) {
                v0.b.c(str3, "the game refresh rate error, targetFps: " + iO + " and display startRefreshRate: " + iVar.V);
                return;
            }
            HashMap map = new HashMap();
            map.put("gn", str);
            map.put("gv", iVar.D());
            map.put("st", String.valueOf(iVar.C()));
            map.put("et", String.valueOf(iVar.v()));
            map.put("nt", String.valueOf(iVar.z()));
            map.put("etp", String.valueOf(iVar.u()));
            map.put("stp", String.valueOf(iVar.B()));
            map.put("tFps", String.valueOf(iO));
            map.put("fps", Double.toString(iVar.S));
            map.put("lfps", Double.toString(iVar.T));
            map.put("sfps", Double.toString(iVar.U));
            map.put("tc", String.valueOf(0));
            map.put("charge", String.valueOf(iVar.E()));
            map.put("highestTemp", String.valueOf(this.f1429i));
            map.put("avgPower", String.valueOf(q0.a.g(this.f1421a).e()));
            if (!iVar.E()) {
                map.put("sc", String.valueOf(iVar.A()));
                map.put("ec", String.valueOf(iVar.t()));
            }
            if (iVar.i()) {
                map.put("gdAvg", Float.toString(iVar.s(this.f1425e)));
                map.put("gdDis", iVar.x(this.f1425e));
            }
            map.put("agdAvg", String.valueOf(iVar.f1392v));
            map.put("agdDis", iVar.w());
            map.put("m300", String.valueOf(iVar.y(300)));
            map.put("m460", String.valueOf(iVar.y(460)));
            map.put("ntImprove", String.valueOf(this.f1425e.j2()));
            map.put("stBrightness", String.valueOf(iVar.T()));
            map.put("eBrightness", String.valueOf(iVar.P()));
            map.put("stVolumeLevel", String.valueOf(iVar.U()));
            map.put("eVolumeLevel", String.valueOf(iVar.Q()));
            map.put("BConfig", this.f1425e.j1());
            map.put("CConfig", String.valueOf(this.f1425e.Y3()));
            if (y0.f.d("persist.sys.muiltdisplay_type", 0) == 2) {
                map.put("devicePosture", String.valueOf(Settings.Global.getInt(this.f1421a.getContentResolver(), "device_posture", 0)));
            }
            map.put("GPUMode", x.h(this.f1421a, "GPU_TUNER_MODE_" + str, "STANDARD"));
            map.put("isTgame", String.valueOf("TGAME".equals(z.p(this.f1421a).q())));
            map.put("isPowerSave", String.valueOf(this.f1434n));
            map.put("enhanceStatus", String.valueOf(iVar.R()));
            if (!Build.IS_INTERNATIONAL_BUILD || Build.getRegion().equals(com.ot.pubsub.g.l.f617b)) {
                A(map, iVar);
            } else {
                B(map, iVar);
            }
        }
    }

    public void G(String str) {
        try {
            i iVar = this.f1437q.get(str);
            if (iVar != null) {
                HashMap map = new HashMap();
                map.put("gn", str);
                map.put("gv", iVar.D());
                JSONArray jSONArray = new JSONArray();
                for (i.e eVar : iVar.f1378m0) {
                    if (eVar.f1413d) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", eVar.f1412c);
                        jSONObject.put("st", String.valueOf(eVar.f1410a));
                        jSONObject.put("et", String.valueOf(eVar.f1411b));
                        jSONObject.put("fps", String.valueOf(iVar.K(eVar.f1412c)));
                        jSONArray.put(jSONObject);
                    }
                }
                if (jSONArray.length() > 0) {
                    map.put("sceneinfo", jSONArray.toString());
                    v0.b.d("GameBoosterController", "report: " + map.toString());
                    com.xiaomi.joyose.smartop.smartp.e.f(this.f1421a).j("joyose_tencentgame1", map, true);
                }
            }
        } catch (Exception e2) {
            v0.b.c(f1419r, "reportCollectTecentSceneInfo error " + e2.toString());
        }
    }

    public void H(String str) {
        try {
            i iVar = this.f1437q.get(str);
            if (iVar != null) {
                HashMap map = new HashMap();
                map.put("gn", str);
                map.put("gv", iVar.D());
                JSONArray jSONArray = new JSONArray();
                for (i.e eVar : iVar.f1378m0) {
                    if (eVar.f1413d) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", eVar.f1412c);
                        jSONObject.put("st", String.valueOf(eVar.f1410a));
                        jSONObject.put("et", String.valueOf(eVar.f1411b));
                        jSONObject.put("fps", String.valueOf(iVar.K(eVar.f1412c)));
                        jSONArray.put(jSONObject);
                    }
                }
                if (jSONArray.length() > 0) {
                    map.put("sceneinfo", jSONArray.toString());
                    v0.b.d("GameBoosterController", "report: " + map.toString());
                    com.xiaomi.joyose.smartop.smartp.e.f(this.f1421a).j("joyose_xiamigame1", map, true);
                }
            }
        } catch (Exception e2) {
            v0.b.c(f1419r, "reportCollectThirdSceneInfo error " + e2.toString());
        }
    }

    public void I(String str, int i2) {
        if (str == null) {
            v0.b.c(f1419r, "setGameDelayInfo error packageName = " + str);
            return;
        }
        if (this.f1425e.g2()) {
            i iVar = this.f1437q.get(str);
            if (iVar == null) {
                v0.b.c(f1419r, "setGameDelayInfo error to get game record null");
            } else {
                iVar.e(i2, this.f1423c);
            }
        }
    }

    public void J(String str, int i2) {
        if (str == null) {
            v0.b.c(f1419r, "setGameSceneIdInfo error packageName = " + str);
            return;
        }
        if (!this.f1425e.g2()) {
            v0.b.a(f1419r, "the index enable closed");
            return;
        }
        i iVar = this.f1437q.get(str);
        if (iVar == null) {
            v0.b.c(f1419r, "setGameSceneIdInfo error to get game record null");
            return;
        }
        this.f1424d = str;
        iVar.g(i2);
        if (this.f1425e.q0(str, i2)) {
            if (this.f1425e.C0(str) && iVar.F()) {
                return;
            }
            String strJ = q0.h.j(this.f1421a);
            int iA2 = this.f1425e.a2(str, iVar.O());
            int iB2 = this.f1425e.b2(str, iVar.O());
            int iA = com.xiaomi.joyose.utils.i.a();
            iVar.n0(q0.h.k(this.f1421a));
            iVar.o0(iVar.N(this.f1421a));
            iVar.p0(strJ, iA2, iB2, iA);
            q0.a.g(this.f1421a).h(this.f1421a);
            L();
            this.f1435o = true;
            int iB = y.d.b(this.f1421a);
            v0.b.a(f1419r, "the networkType = " + iB);
            iVar.b0(iB);
            iVar.c0(y.d.e(this.f1421a));
            a0.d.e().p();
            x();
            com.xiaomi.joyose.enhance.a.p(this.f1421a).G(str);
            return;
        }
        if (this.f1425e.p0(str, i2)) {
            String strH = com.xiaomi.joyose.utils.j.h("/proc/ai/enable");
            if (strH != null && strH.equals("1")) {
                Date date = new Date(System.currentTimeMillis());
                String str2 = "/sdcard/ai/record_" + new SimpleDateFormat("yyyyMMdd-HHmmss-SSS", Locale.CHINA).format(date);
                com.xiaomi.joyose.utils.j.l("/proc/ai/enable", new String[]{"0"}, false);
                com.xiaomi.joyose.utils.j.a(new File("/proc/ai/record"), new File(str2));
            }
            if (iVar.F()) {
                q0.a.g(this.f1421a).i(this.f1421a);
                iVar.q0(com.xiaomi.joyose.utils.i.d(this.f1421a));
                iVar.j0(q0.h.k(this.f1421a));
                iVar.k0(iVar.N(this.f1421a));
                N();
                if (Utils.f1635i) {
                    Utils.F();
                    iVar.m0("1".equals(com.xiaomi.joyose.utils.j.h("/data/system/mcd/magt_status")) ? 1 : 0);
                    com.xiaomi.joyose.utils.j.l("/data/system/mcd/magt_status", new String[]{"0"}, false);
                }
                D(iVar, str);
                E(str);
                if (this.f1425e.o0(str) && this.f1425e.O3()) {
                    G(str);
                } else if (this.f1425e.J0(str) && this.f1425e.U3()) {
                    H(str);
                }
                q(str);
                this.f1435o = false;
                this.f1436p.clear();
                O();
            }
            a0.d.e().q();
        }
    }

    public void K(String str) {
        if (str == null || str.isEmpty() || !this.f1435o) {
            return;
        }
        v0.b.a(f1419r, "mSmallWindowPkgSet add " + str);
        this.f1436p.add(str);
    }

    public void L() {
        this.f1426f = 0;
        this.f1427g = 0;
        this.f1429i = -1.0f;
        this.f1428h.startWatching();
        f.f1270h0.S();
        o(f.f1270h0.q(), "thermalSwitch", z.p(this.f1421a).q());
    }

    public void M(String str) {
        i iVar = this.f1437q.get(str);
        if (iVar != null) {
            iVar.q0(com.xiaomi.joyose.utils.i.d(this.f1421a));
        }
        this.f1424d = str;
    }

    public void N() {
        this.f1428h.stopWatching();
        this.f1426f = 0;
        this.f1427g = 0;
        f.f1270h0.T();
    }

    public void O() {
        if (this.f1433m != null) {
            this.f1421a.getContentResolver().unregisterContentObserver(this.f1433m);
            this.f1433m = null;
        }
    }

    public void P(String str) {
        i iVar = this.f1437q.get(str);
        if (iVar == null) {
            iVar = new i(str);
            this.f1437q.put(str, iVar);
            if (this.f1425e.Z1(str) > 0) {
                iVar.W();
            }
        }
        iVar.l(this.f1425e.i4());
    }

    public void m(String str, String str2, String str3) {
        int i2;
        int i3;
        i iVar = this.f1437q.get(str);
        if (iVar == null) {
            v0.b.c(f1419r, "setGameSceneIdInfo error to get game record null");
            return;
        }
        iVar.i0(Integer.parseInt(str2));
        v0.b.c(f1419r, "SET targetFPS num" + str2);
        if (str3.equals("default")) {
            str3 = q0.h.j(this.f1421a);
        }
        int i4 = Integer.parseInt(str2);
        if (i4 == 90) {
            i2 = 81;
            i3 = 5;
        } else if (i4 != 120) {
            i2 = 54;
            i3 = 3;
        } else {
            i2 = 108;
            i3 = 10;
        }
        q0.a.g(this.f1421a).h(this.f1421a);
        int iD = com.xiaomi.joyose.utils.i.d(this.f1421a);
        iVar.n0(q0.h.k(this.f1421a));
        iVar.o0(iVar.N(this.f1421a));
        iVar.p0(str3, i2, i3, iD);
        L();
        this.f1435o = true;
        iVar.b0(y.d.b(this.f1421a));
        iVar.c0(y.d.e(this.f1421a));
        a0.d.e().p();
        x();
    }

    public void n(String str) {
        i iVar = this.f1437q.get(str);
        iVar.q0(com.xiaomi.joyose.utils.i.d(this.f1421a));
        iVar.j0(q0.h.i());
        iVar.k0(iVar.N(this.f1421a));
        N();
        q0.a.g(this.f1421a).i(this.f1421a);
        D(iVar, str);
        F(str);
        q(str);
        this.f1435o = false;
        this.f1436p.clear();
        O();
    }

    public void o(String str, String str2, Object obj) {
        i iVar = this.f1437q.get(str);
        if (iVar == null || iVar.X() || !iVar.F()) {
            return;
        }
        str2.hashCode();
        if (str2.equals("thermalSwitch")) {
            iVar.f("thermalSwitch", obj + "," + com.xiaomi.joyose.utils.q.c(this.f1421a));
            return;
        }
        if (str2.equals("targetFpsSwitch") && iVar.O() != ((Integer) obj).intValue()) {
            iVar.f("targetFpsSwitch", obj + "," + System.currentTimeMillis());
        }
    }

    public void q(String str) {
        i iVar = this.f1437q.get(str);
        if (iVar != null) {
            iVar.j();
        }
    }

    public void r(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump game booster record controller===============");
        for (Map.Entry<String, i> entry : this.f1437q.entrySet()) {
            entry.getKey();
            entry.getValue().k(fileDescriptor, printWriter, strArr);
        }
    }

    public int s() {
        return this.f1431k;
    }

    public int u() {
        return this.f1426f;
    }

    public boolean w() {
        return this.f1430j;
    }

    public int y() {
        return this.f1427g;
    }
}
