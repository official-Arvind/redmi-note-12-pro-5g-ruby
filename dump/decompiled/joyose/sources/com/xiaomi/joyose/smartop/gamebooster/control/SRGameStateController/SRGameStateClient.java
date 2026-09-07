package com.xiaomi.joyose.smartop.gamebooster.control.SRGameStateController;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import c0.b0;
import com.miHoYo.SRGameStateService.ISRGameStateService;
import com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver;
import com.xiaomi.joyose.gameInfo.GameInfoService;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.x;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import org.json.JSONObject;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public class SRGameStateClient {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List<String> f1217f = Arrays.asList("com.miHoYo.hkrpg", "com.HoYoverse.hkrpgoversea", "com.miHoYo.hkrpg.bilibili", "com.miHoYo.hkrpgcb", "com.HoYoverse.hkrpgoverseacbtest", "com.HoYoverse.hkrpgsamsung", "com.HoYoverse.hkrpgvn", "com.HoYoverse.enterprise.hkrpg", "com.miHoYo.enterprise.hkrpg");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SRGameStateClient f1218g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f1219h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Stack<Integer> f1220i = new Stack<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ISRGameStateService f1222b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1223c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServiceConnection f1224d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ISRGameStateServiceReceiver f1225e = new ISRGameStateServiceReceiver.Stub() { // from class: com.xiaomi.joyose.smartop.gamebooster.control.SRGameStateController.SRGameStateClient.2
        @Override // com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver
        public void OnGameReady() {
            b.c("SRGameStateClient", "OnGameReady");
        }

        @Override // com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver
        public void OnGameState(String str) throws Throwable {
            b.d("SRGameStateClient", "OnGameState: " + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strQ = f.v(SRGameStateClient.this.f1221a).q();
                GameInfoService.h(strQ, jSONObject.toString());
                if (jSONObject.has("G_RenderResolution")) {
                    try {
                        int iOptInt = jSONObject.optInt("G_RenderResolution", 0);
                        if (iOptInt > 0) {
                            x.t(SRGameStateClient.this.f1221a, "G_RenderResolution", String.valueOf(iOptInt));
                            if (b0.r2(SRGameStateClient.this.f1221a).l4(strQ)) {
                                int iK = g.J(SRGameStateClient.this.f1221a).K(strQ);
                                if (iK != -1) {
                                    g.J(SRGameStateClient.this.f1221a).y(iK, strQ);
                                }
                            } else {
                                g.J(SRGameStateClient.this.f1221a).y(1004, f.v(SRGameStateClient.this.f1221a).q());
                            }
                        }
                    } catch (Exception e2) {
                        b.c("SRGameStateClient", "SR service GAME_RESOLUTIONS error " + e2.getMessage());
                    }
                }
                if (jSONObject.has("G_GraphicsAPI")) {
                    int iOptInt2 = jSONObject.optInt("G_GraphicsAPI", 1);
                    x.t(SRGameStateClient.this.f1221a, "G_GraphicsAPI", String.valueOf(iOptInt2));
                    if (iOptInt2 == 2) {
                        g.J(SRGameStateClient.this.f1221a).y(10005, f.v(SRGameStateClient.this.f1221a).q());
                    }
                }
                String strI = SRGameStateClient.this.i(jSONObject);
                b.c("SRGameStateClient", "gameData: " + strI + " ");
                if (strI == null || strI.isEmpty()) {
                    return;
                }
                f.v(SRGameStateClient.this.f1221a).C(Binder.getCallingUid(), 1, strI);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    };

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            b.a("SRGameStateClient", "onBindingDied, " + componentName);
            SRGameStateClient.this.j();
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            b.a("SRGameStateClient", "onNullBinding, " + componentName);
            SRGameStateClient.this.j();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            SRGameStateClient.this.f1222b = ISRGameStateService.Stub.asInterface(iBinder);
            try {
                SRGameStateClient.this.f1222b.RegisterReceiver(SRGameStateClient.this.f1225e);
                String strGetApiVersion = SRGameStateClient.this.f1222b.GetApiVersion();
                SRGameStateClient.this.f1223c = true;
                b.d("SRGameStateClient", "Api version: " + strGetApiVersion);
            } catch (RemoteException e2) {
                throw new RuntimeException(e2);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            b.a("SRGameStateClient", "onServiceDisconnected, " + componentName);
            SRGameStateClient.this.j();
        }
    }

    public SRGameStateClient(Context context) {
        this.f1221a = context.getApplicationContext();
    }

    public static SRGameStateClient h(Context context) {
        if (f1218g == null) {
            synchronized (f1219h) {
                if (f1218g == null) {
                    f1218g = new SRGameStateClient(context);
                }
            }
        }
        return f1218g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i(JSONObject jSONObject) {
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (jSONObject.has("E_PlayerEnterLoading") && jSONObject.optInt("E_PlayerEnterLoading") == 1) {
                jSONObject2.put("sceneId", 1051);
            }
            if (jSONObject.has("G_TargetFrame") && (iOptInt3 = jSONObject.optInt("G_TargetFrame", -1)) != -1) {
                jSONObject2.put("7", iOptInt3);
            }
            if (jSONObject.has("E_PlayerSceneInfo")) {
                String[] strArrSplit = jSONObject.optString("E_PlayerSceneInfo").split(",");
                if (strArrSplit.length == 2) {
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    if (i2 > 100000000) {
                        i2 /= 100;
                    }
                    f1220i.clear();
                    f1220i.push(Integer.valueOf(i2));
                    jSONObject2.put("sceneId", i2);
                }
            }
            if (jSONObject.has("E_PlayerVideo")) {
                if (jSONObject.optInt("E_PlayerVideo", -1) == 1) {
                    f1220i.push(1059);
                    jSONObject2.put("sceneId", 1059);
                } else if (!f1220i.isEmpty() && 1059 == f1220i.peek().intValue()) {
                    f1220i.pop();
                    if (!f1220i.isEmpty()) {
                        jSONObject2.put("sceneId", f1220i.peek());
                    }
                }
            }
            if (jSONObject.has("E_PlayerTalk")) {
                if (jSONObject.optInt("E_PlayerTalk", -1) == 1) {
                    f1220i.push(1060);
                    jSONObject2.put("sceneId", 1060);
                } else if (!f1220i.isEmpty() && 1060 == f1220i.peek().intValue()) {
                    f1220i.pop();
                    if (!f1220i.isEmpty()) {
                        jSONObject2.put("sceneId", f1220i.peek());
                    }
                }
            }
            if (jSONObject.has("G_AntiAliasing") && (iOptInt2 = jSONObject.optInt("G_AntiAliasing", -1)) != -1) {
                jSONObject2.put("54", iOptInt2);
            }
            if (jSONObject.has("E_PlayerEnterBattle")) {
                if (jSONObject.optInt("E_PlayerEnterBattle", -1) == 1) {
                    f1220i.push(1058);
                    jSONObject2.put("sceneId", 1058);
                } else if (!f1220i.isEmpty() && 1058 == f1220i.peek().intValue()) {
                    f1220i.pop();
                    if (!f1220i.isEmpty()) {
                        jSONObject2.put("sceneId", f1220i.peek());
                    }
                }
            }
            if (jSONObject.has("E_SceneCameraDisable")) {
                if (jSONObject.optInt("E_SceneCameraDisable", -1) == 1) {
                    f1220i.push(1061);
                    jSONObject2.put("sceneId", 1061);
                } else if (!f1220i.isEmpty() && 1061 == f1220i.peek().intValue()) {
                    f1220i.pop();
                    if (!f1220i.isEmpty()) {
                        jSONObject2.put("sceneId", f1220i.peek());
                    }
                }
            }
            if (jSONObject.has("G_RenderResolution") && (iOptInt = jSONObject.optInt("G_RenderResolution", -1)) != -1) {
                jSONObject2.put("G_RenderResolution", iOptInt);
            }
            if (jSONObject.has("G_GraphicsAPI")) {
                int iOptInt4 = jSONObject.optInt("G_GraphicsAPI", -1);
                if (iOptInt4 == 2) {
                    jSONObject2.put("sceneId", 10005);
                }
                if (iOptInt4 == 1) {
                    jSONObject2.put("sceneId", 10006);
                }
            }
        } catch (Exception e2) {
            b.c("SRGameStateClient", "processGameData: " + e2.getMessage());
        }
        return jSONObject2.toString();
    }

    public void g(String str) {
        b.a("SRGameStateClient", "bindSRGameService, " + str);
        Intent intent = new Intent();
        intent.setPackage(str);
        intent.setAction("srgamestateservice");
        if (!this.f1221a.bindService(intent, this.f1224d, 1)) {
            b.c("SRGameStateClient", "Error: The requested service doesn't exist, or this client isn't allowed access to it.");
        } else {
            this.f1223c = true;
            b.c("SRGameStateClient", "bind SRGameService success");
        }
    }

    public void j() {
        if (this.f1223c) {
            b.a("SRGameStateClient", "unbindMiHoYoGameStateService");
            this.f1221a.unbindService(this.f1224d);
            this.f1223c = false;
        }
    }
}
