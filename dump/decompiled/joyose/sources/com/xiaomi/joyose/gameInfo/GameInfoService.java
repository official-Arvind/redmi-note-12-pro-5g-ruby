package com.xiaomi.joyose.gameInfo;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GameInfoService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1104b = "SmartPhoneTag_" + GameInfoService.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Integer, IGameInfoCallback> f1105c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, a> f1106d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f1107e = new ArrayList(c.a(new Object[]{"40"}));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IGameInfoInterface f1108a = new IGameInfoInterface.Stub() { // from class: com.xiaomi.joyose.gameInfo.GameInfoService.1
        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public String getCurrentScenceInfo() {
            JSONObject jSONObject = new JSONObject();
            v0.b.a(GameInfoService.f1104b, "getCurrentScenceInfo");
            try {
                a aVar = (a) GameInfoService.f1106d.get(f.v(GameInfoService.this).q());
                if (aVar != null) {
                    jSONObject.put("gameName", f.v(GameInfoService.this).q());
                    jSONObject.put("sceneId", aVar.b().get("sceneId"));
                }
                return jSONObject.toString();
            } catch (JSONException e2) {
                throw new RuntimeException(e2);
            }
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public String getGameStatus(String str) {
            JSONObject jSONObject = new JSONObject();
            String strQ = f.v(GameInfoService.this).q();
            v0.b.a(GameInfoService.f1104b, "getGameStatus curForegroundPkg: " + strQ);
            a aVar = (a) GameInfoService.f1106d.get(strQ);
            v0.b.a(GameInfoService.f1104b, "mGameInfoBeanMap: " + GameInfoService.f1106d);
            try {
                jSONObject.put("gameName", strQ);
                if (aVar != null) {
                    jSONObject.put(str, aVar.b().get(str));
                }
                return jSONObject.toString();
            } catch (JSONException e2) {
                throw new RuntimeException(e2);
            }
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public int getVersion() {
            return 1;
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public void registerCallback(IGameInfoCallback iGameInfoCallback) {
            int callingUid = Binder.getCallingUid();
            GameInfoService.f1105c.put(Integer.valueOf(callingUid), iGameInfoCallback);
            v0.b.a(GameInfoService.f1104b, "Callback register successful. " + callingUid);
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public void unRegisterCallback(IGameInfoCallback iGameInfoCallback) {
            int callingUid = Binder.getCallingUid();
            synchronized (GameInfoService.f1105c) {
                if (GameInfoService.f1105c.containsKey(Integer.valueOf(callingUid))) {
                    GameInfoService.f1105c.remove(Integer.valueOf(callingUid));
                    v0.b.a(GameInfoService.f1104b, "Callback unregister successful.");
                } else {
                    v0.b.a(GameInfoService.f1104b, "The callback does not exist.");
                }
            }
        }
    };

    private static boolean d(String str) {
        boolean z2 = ("com.tencent.tmgp.sgame".equals(str) || y.b.f4261a.contains(str) || "com.tencent.jkchess".contains(str) || "com.tencent.tmgp.pubgmhd".contains(str)) ? false : true;
        if (!z2) {
            v0.b.a(f1104b, "White list rejection");
        }
        return z2;
    }

    private static void e(a aVar, String str, List<String> list) {
        Map<String, String> mapB;
        if ("com.tencent.tmgp.sgame".equals(aVar.c()) && String.valueOf(4).equals(str) && (mapB = aVar.b()) != null) {
            for (String str2 : list) {
                v0.b.a(f1104b, "clearCacheKey key:" + str2);
                mapB.remove(str2);
            }
        }
    }

    public static void f(String str, int i2) {
        String str2 = f1104b;
        v0.b.a(str2, "clearGameInfo packageName:" + str + ", pid:" + i2);
        if (d(str)) {
            return;
        }
        Map<String, a> map = f1106d;
        a aVar = map.get(str);
        if (!map.containsKey(str)) {
            v0.b.a(str2, "GameInfoBean init");
            a aVar2 = new a();
            aVar2.f(i2);
            aVar2.e(str);
            map.put(str, aVar2);
            return;
        }
        if (aVar == null || aVar.d() == i2) {
            return;
        }
        v0.b.a(str2, "clearGameInfo because pid change");
        aVar.a();
        aVar.f(i2);
        aVar.e(str);
    }

    public static void g(String str, boolean z2) {
        v0.b.a(f1104b, "notifyPackageChange");
        Map<Integer, IGameInfoCallback> map = f1105c;
        if (map.isEmpty()) {
            return;
        }
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            try {
                IGameInfoCallback iGameInfoCallback = f1105c.get(it.next());
                if (iGameInfoCallback != null) {
                    iGameInfoCallback.notifyPackageChange(str, z2);
                }
            } catch (RemoteException | NullPointerException e2) {
                v0.b.c(f1104b, "onGameScenceChange" + e2.getMessage());
            }
        }
    }

    public static void h(String str, String str2) {
        try {
            v0.b.a(f1104b, "onGameInfoUpdateOriginal packageName:" + str + ", data:" + str2);
            JSONObject jSONObject = new JSONObject(str2);
            jSONObject.put("gameName", str);
            a aVar = f1106d.get(str);
            if (aVar != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    aVar.b().put(next, jSONObject.get(next).toString());
                }
            }
            Map<Integer, IGameInfoCallback> map = f1105c;
            if (map.isEmpty()) {
                return;
            }
            Iterator<Integer> it = map.keySet().iterator();
            while (it.hasNext()) {
                try {
                    IGameInfoCallback iGameInfoCallback = f1105c.get(it.next());
                    if (iGameInfoCallback != null) {
                        iGameInfoCallback.onGameInfoUpdateOriginal(jSONObject.toString());
                    }
                } catch (RemoteException | NullPointerException e2) {
                    v0.b.c(f1104b, "onGameScenceChange" + e2.getMessage());
                }
            }
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void i(String str, String str2) {
        try {
            v0.b.a(f1104b, "onGameSceneChange packageName:" + str + ", data:" + str2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gameName", str);
            jSONObject.put("sceneId", str2);
            a aVar = f1106d.get(str);
            if (aVar != null) {
                aVar.b().put("sceneId", str2);
                if (str2 != null) {
                    e(aVar, str2, f1107e);
                }
            }
            Map<Integer, IGameInfoCallback> map = f1105c;
            if (map.isEmpty()) {
                return;
            }
            Iterator<Integer> it = map.keySet().iterator();
            while (it.hasNext()) {
                try {
                    IGameInfoCallback iGameInfoCallback = f1105c.get(it.next());
                    if (iGameInfoCallback != null) {
                        iGameInfoCallback.onGameScenceUpdate(jSONObject.toString());
                    }
                } catch (RemoteException | NullPointerException e2) {
                    v0.b.c(f1104b, "onGameScenceChange" + e2.getMessage());
                }
            }
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return (IBinder) this.f1108a;
    }
}
