package com.xiaomi.joyose.smartop.gamebooster.control.YSGameStateController;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import c0.b0;
import com.miHoYo.GameStateService.IGameStateService;
import com.miHoYo.GameStateService.IGameStateServiceReceiver;
import com.xiaomi.joyose.gameInfo.GameInfoService;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.c;
import com.xiaomi.joyose.utils.x;
import org.json.JSONException;
import org.json.JSONObject;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public class MiHoYoGameStateClient {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile MiHoYoGameStateClient f1227l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f1228m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static IGameStateService f1229n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f1230o = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f1234d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1231a = 1050;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1232b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1233c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1235e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1236f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1237g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1238h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1239i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ServiceConnection f1240j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final IGameStateServiceReceiver f1241k = new IGameStateServiceReceiver.Stub() { // from class: com.xiaomi.joyose.smartop.gamebooster.control.YSGameStateController.MiHoYoGameStateClient.2
        @Override // com.miHoYo.GameStateService.IGameStateServiceReceiver
        public void OnGameReady() {
            b.d("YSGameStateClient", "OnGameReady");
            MiHoYoGameStateClient.this.i();
            MiHoYoGameStateClient.this.k();
        }

        @Override // com.miHoYo.GameStateService.IGameStateServiceReceiver
        public void OnGameState(String str) throws Throwable {
            b.d("YSGameStateClient", "OnGameState: " + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                GameInfoService.h(f.v(MiHoYoGameStateClient.this.f1234d).q(), jSONObject.toString());
                if (jSONObject.has("V_GssInfoVersion")) {
                    b.d("YSGameStateClient", "gssInfoVersion: " + jSONObject.optString("V_GssInfoVersion", ""));
                }
                if (jSONObject.has("G_RenderResolution")) {
                    try {
                        String[] strArrSplit = jSONObject.optString("G_RenderResolution", "").split(",");
                        if (strArrSplit.length > 0) {
                            x.t(MiHoYoGameStateClient.this.f1234d, "G_RenderResolution", strArrSplit[0]);
                            String strQ = f.v(MiHoYoGameStateClient.this.f1234d).q();
                            if (b0.r2(MiHoYoGameStateClient.this.f1234d).l4(strQ)) {
                                int iK = g.J(MiHoYoGameStateClient.this.f1234d).K(strQ);
                                if (iK != -1) {
                                    g.J(MiHoYoGameStateClient.this.f1234d).y(iK, strQ);
                                }
                            } else {
                                g.J(MiHoYoGameStateClient.this.f1234d).y(1004, strQ);
                            }
                        }
                    } catch (Exception e2) {
                        b.c("YSGameStateClient", e2.getMessage());
                    }
                }
                String strN = MiHoYoGameStateClient.this.n(jSONObject);
                if (strN == null || strN.isEmpty()) {
                    return;
                }
                f.v(MiHoYoGameStateClient.this.f1234d).C(Binder.getCallingUid(), 1, strN);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
    };

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            b.a("YSGameStateClient", "onBindingDied, " + componentName);
            MiHoYoGameStateClient.this.q();
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            b.a("YSGameStateClient", "onNullBinding, " + componentName);
            MiHoYoGameStateClient.this.q();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            b.a("YSGameStateClient", "onServiceConnected, " + componentName);
            MiHoYoGameStateClient.f1229n = IGameStateService.Stub.asInterface(iBinder);
            try {
                MiHoYoGameStateClient.f1229n.RegisterReceiver(MiHoYoGameStateClient.this.f1241k);
                b.d("YSGameStateClient", "Api version: " + MiHoYoGameStateClient.f1229n.GetApiVersion());
                MiHoYoGameStateClient.f1230o = true;
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            b.a("YSGameStateClient", "onServiceDisconnected, " + componentName);
            MiHoYoGameStateClient.this.q();
            MiHoYoGameStateClient.f1230o = false;
        }
    }

    private MiHoYoGameStateClient(Context context) {
        this.f1234d = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        boolean z2 = y0.f.d("persist.sys.muiltdisplay_type", 0) == 2;
        if (f1230o && z2 && this.f1237g) {
            try {
                b.d("YSGameStateClient", "current device is fold, need request adapt, reqId: 4");
                f1229n.SendRequestToGame(4, "{ \"SetCurrentDeviceFoldScreen\": \"\" }");
            } catch (RemoteException e2) {
                b.c("YSGameStateClient", "adapt device fold fail.");
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        int iA = c.a(this.f1234d);
        if (!f1230o || !this.f1236f || iA + 1 < 12) {
            b.a("YSGameStateClient", "Not satisfied with the requirement of enable big memory mode.");
            return;
        }
        try {
            f1229n.SendRequestToGame(2, "{\"SetBigMemoryMode\": \"1\"}");
        } catch (RemoteException e2) {
            b.c("YSGameStateClient", "set big memory mode fail.");
            e2.printStackTrace();
        }
    }

    private int l(JSONObject jSONObject, String str, int i2) {
        String[] strArrSplit = jSONObject.optString(str, "").split(",");
        if (strArrSplit.length <= 0) {
            return i2;
        }
        try {
            return Integer.parseInt(strArrSplit[0]);
        } catch (NumberFormatException e2) {
            b.a("YSGameStateClient", "NumberFormatException " + e2.getMessage());
            return i2;
        }
    }

    public static MiHoYoGameStateClient m(Context context) {
        if (f1227l == null) {
            synchronized (f1228m) {
                if (f1227l == null) {
                    f1227l = new MiHoYoGameStateClient(context);
                }
            }
        }
        return f1227l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String n(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        int iL;
        int iL2;
        int iL3;
        int iL4;
        int iOptInt;
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject.has("E_PlayerHomeSceneLoading") && jSONObject.optInt("E_PlayerHomeSceneLoading") == 1) {
                jSONObject2.put("sceneId", 1051);
            }
            if (jSONObject.has("E_PlayerGameSceneLoading") && jSONObject.optInt("E_PlayerGameSceneLoading") == 1) {
                str = "G_AntiAliasing";
                long jCurrentTimeMillis = System.currentTimeMillis();
                str2 = "G_ParticleEffect";
                str3 = "G_PostProcessEffect";
                if (jCurrentTimeMillis - this.f1232b > 3000) {
                    jSONObject2.put("sceneId", 1052);
                    this.f1232b = jCurrentTimeMillis;
                }
            } else {
                str = "G_AntiAliasing";
                str2 = "G_ParticleEffect";
                str3 = "G_PostProcessEffect";
            }
            if (jSONObject.has("E_PlayerCriticalArea")) {
                int iOptInt2 = jSONObject.optInt("E_PlayerCriticalArea");
                if (iOptInt2 == 1 && !this.f1233c) {
                    jSONObject2.put("sceneId", 1054);
                    this.f1233c = true;
                    this.f1239i = 1054;
                } else if (iOptInt2 == 0 && this.f1233c) {
                    jSONObject2.put("sceneId", this.f1231a);
                    this.f1233c = false;
                    this.f1239i = this.f1231a;
                }
            }
            if (jSONObject.has("E_PlayerSceneInfo")) {
                String strOptString = jSONObject.optString("E_PlayerSceneInfo", "");
                if (strOptString.equals("UnDefine")) {
                    jSONObject2.put("sceneId", 1050);
                    this.f1231a = 1050;
                    this.f1239i = 1050;
                } else if (strOptString.equals("Abyass")) {
                    jSONObject2.put("sceneId", 1055);
                    this.f1231a = 1055;
                    this.f1239i = 1055;
                } else if (strOptString.equals("Tcg")) {
                    jSONObject2.put("sceneId", 1056);
                    this.f1231a = 1056;
                } else if (strOptString.startsWith("Teyvat")) {
                    String[] strArrSplit = strOptString.split(",");
                    if (strArrSplit.length >= 3) {
                        int i2 = (Integer.parseInt(strArrSplit[1]) * 100000) + (Integer.parseInt(strArrSplit[2]) * 10000);
                        if (strArrSplit.length == 4) {
                            i2 += Integer.parseInt(strArrSplit[3]);
                        }
                        jSONObject2.put("sceneId", i2);
                        this.f1239i = i2;
                        this.f1231a = i2;
                    }
                } else {
                    jSONObject2.put("sceneId", 1050);
                    this.f1231a = 1050;
                    this.f1239i = 1050;
                }
            }
            if (jSONObject.has("I_TargetFrame") && (iOptInt = jSONObject.optInt("I_TargetFrame", -1)) != -1) {
                jSONObject2.put("7", iOptInt);
            }
            if (jSONObject.has("G_RenderResolution") && (iL4 = l(jSONObject, "G_RenderResolution", -1)) != -1) {
                jSONObject2.put("G_RenderResolution", iL4);
            }
            String str4 = str3;
            if (jSONObject.has(str4) && (iL3 = l(jSONObject, str4, -1)) != -1) {
                jSONObject2.put(str4, iL3);
            }
            String str5 = str2;
            if (jSONObject.has(str5) && (iL2 = l(jSONObject, str5, -1)) != -1) {
                jSONObject2.put(str5, iL2);
            }
            if (jSONObject.has(str) && (iL = l(jSONObject, str, -1)) != -1) {
                jSONObject2.put(str, iL);
            }
            if (jSONObject.has("E_PlayerVideo")) {
                if (l(jSONObject, "E_PlayerVideo", -1) == 1) {
                    jSONObject2.put("sceneId", 1059);
                } else {
                    jSONObject2.put("sceneId", this.f1239i);
                    b.a("YSGameStateClient", "exit player video, sceneId: " + this.f1239i);
                }
            }
            if (jSONObject.has("E_PlayerTalk")) {
                if (l(jSONObject, "E_PlayerTalk", -1) == 1) {
                    jSONObject2.put("sceneId", 1060);
                } else {
                    jSONObject2.put("sceneId", this.f1239i);
                    b.a("YSGameStateClient", "exit player talk, sceneId: " + this.f1239i);
                }
            }
            if (jSONObject2.length() > 0) {
                return jSONObject2.toString();
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return "";
    }

    public void j(String str) {
        b.a("YSGameStateClient", "bindMiHoYoGameStateService, " + str);
        Intent intent = new Intent();
        intent.setPackage(str);
        intent.setAction("gamestateservice");
        if (this.f1234d.bindService(intent, this.f1240j, 1)) {
            this.f1235e = true;
        } else {
            b.c("YSGameStateClient", "Error: The requested service doesn't exist, or this client isn't allowed access to it.");
        }
        try {
            if (c.b(this.f1234d, str) != this.f1238h || this.f1239i == 0) {
                this.f1239i = 0;
                this.f1238h = c.b(this.f1234d, str);
                b.c("YSGameStateClient", "GSS Reload pid update " + this.f1238h);
                return;
            }
            b.a("YSGameStateClient", "GSS Reload uid: " + this.f1234d.getPackageManager().getApplicationInfo(str, 1).uid + " lastSceneID: " + this.f1239i);
            g.J(this.f1234d).y(this.f1239i, str);
        } catch (Exception e2) {
            b.c("YSGameStateClient", "GSS Reload error: " + e2.getMessage());
        }
    }

    public void o(boolean z2) {
        this.f1236f = z2;
    }

    public void p(boolean z2) {
        this.f1237g = z2;
    }

    public void q() {
        if (this.f1235e) {
            b.a("YSGameStateClient", "unbindMiHoYoGameStateService");
            this.f1234d.unbindService(this.f1240j);
            this.f1235e = false;
        }
    }
}
