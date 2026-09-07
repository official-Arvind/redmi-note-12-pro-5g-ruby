package com.xiaomi.joyose.utils;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.gson.Gson;
import com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback;
import com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback;
import com.xiaomi.NetworkBoost.MiuiNetworkCallback;
import com.xiaomi.NetworkBoost.NetLinkLayerQoE;
import com.xiaomi.NetworkBoost.NetworkBoostManager;
import com.xiaomi.NetworkBoost.ServiceCallback;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import miui.process.ForegroundInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NetworkBoostUtils {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Context f1608l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static NetworkBoostUtils f1609m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static HandlerThread f1610n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Handler f1611o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f1612p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f1613q = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NetworkBoostManager f1614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f1615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1616c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1617d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    IAIDLMiuiNetSelectCallback f1618e = new IAIDLMiuiNetSelectCallback.Stub() { // from class: com.xiaomi.joyose.utils.NetworkBoostUtils.2
        @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback
        public void avaliableBssidCb(List<String> list) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new JSONArray((Collection) list));
                NetworkBoostUtils.this.f1615b.a("3", jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback
        public void connectionStatusCb(int i2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", i2);
                NetworkBoostUtils.this.f1615b.a("2", jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    IAIDLMiuiNetQoECallback f1619f = new IAIDLMiuiNetQoECallback.Stub() { // from class: com.xiaomi.joyose.utils.NetworkBoostUtils.3
        @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback
        public void masterQoECallBack(NetLinkLayerQoE netLinkLayerQoE) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new Gson().toJson(netLinkLayerQoE));
                NetworkBoostUtils.this.f1615b.a("6", jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback
        public void slaveQoECallBack(NetLinkLayerQoE netLinkLayerQoE) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new Gson().toJson(netLinkLayerQoE));
                NetworkBoostUtils.this.f1615b.a("7", jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    MiuiNetworkCallback f1620g = new MiuiNetworkCallback() { // from class: com.xiaomi.joyose.utils.NetworkBoostUtils.4
        @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
        public void ifaceAdded(List<String> list) {
            super.ifaceAdded(list);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new JSONArray((Collection) list));
                NetworkBoostUtils.this.f1615b.a("8", jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
        public void ifaceRemoved(List<String> list) {
            super.ifaceRemoved(list);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new JSONArray((Collection) list));
                NetworkBoostUtils.this.f1615b.a("9", jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    MiuiNetworkCallback f1621h = new MiuiNetworkCallback() { // from class: com.xiaomi.joyose.utils.NetworkBoostUtils.5
        @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
        public void onSlaveWifiConnected(boolean z2) {
            if (z2) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("data", 3);
                    NetworkBoostUtils.this.f1615b.a("4", jSONObject.toString());
                    NetworkBoostUtils.this.f1614a.unregisterCallback(NetworkBoostUtils.this.f1621h);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
        public void onSlaveWifiDisconnected(boolean z2) {
            super.onSlaveWifiDisconnected(z2);
            if (z2) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("data", 4);
                    NetworkBoostUtils.this.f1615b.a("4", jSONObject.toString());
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
        public void onSlaveWifiEnable(boolean z2) {
            super.onSlaveWifiEnable(z2);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", z2 ? 1 : 2);
                NetworkBoostUtils.this.f1615b.a("4", jSONObject.toString());
                if (z2) {
                    return;
                }
                NetworkBoostUtils.this.f1614a.unregisterCallback(NetworkBoostUtils.this.f1621h);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    MiuiNetworkCallback f1622i = new MiuiNetworkCallback() { // from class: com.xiaomi.joyose.utils.NetworkBoostUtils.6
        @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
        public void mediaPlayerPolicyNotify(int i2, int i3, int i4) {
            super.mediaPlayerPolicyNotify(i2, i3, i4);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", i2);
                jSONObject.put("duration", i3);
                jSONObject.put("length", i4);
                NetworkBoostUtils.this.f1615b.a("10", new JSONObject().put("data", jSONObject).toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    MiuiNetworkCallback f1623j = new MiuiNetworkCallback() { // from class: com.xiaomi.joyose.utils.NetworkBoostUtils.7
        @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
        public void dsdaStateChanged(boolean z2) {
            super.dsdaStateChanged(z2);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", z2 ? 1 : 2);
                NetworkBoostUtils.this.f1615b.a("223", jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    MiuiNetworkCallback f1624k = new MiuiNetworkCallback() { // from class: com.xiaomi.joyose.utils.NetworkBoostUtils.8
        @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
        public void onSlaveWifiEnableV1(int i2) {
            super.onSlaveWifiEnableV1(i2);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", i2);
                NetworkBoostUtils.this.f1615b.a("12", jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    };

    class a implements ServiceCallback {
        a() {
        }

        @Override // com.xiaomi.NetworkBoost.ServiceCallback
        public void onServiceConnected() {
            NetworkBoostManager unused = NetworkBoostUtils.this.f1614a;
            int sDKVersion = NetworkBoostManager.getSDKVersion();
            NetworkBoostManager unused2 = NetworkBoostUtils.this.f1614a;
            v0.b.d("NetworkBoostUtils", "onServiceConnected, sdk version: " + sDKVersion + ", service version: " + NetworkBoostManager.getServiceVersion());
            NetworkBoostUtils.f1612p = true;
        }

        @Override // com.xiaomi.NetworkBoost.ServiceCallback
        public void onServiceDisconnected() {
            v0.b.d("NetworkBoostUtils", "onServiceDisconnected");
            NetworkBoostUtils.f1612p = false;
        }
    }

    private class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            NetworkBoostUtils.this.p();
            NetworkBoostUtils.this.f();
        }
    }

    private NetworkBoostUtils(Context context) {
        f1608l = context.getApplicationContext();
    }

    private boolean e(int i2) {
        if (i2 < 0) {
            return false;
        }
        c0.b0 b0VarR2 = c0.b0.r2(f1608l);
        if (!b0VarR2.D2()) {
            v0.b.d("NetworkBoostUtils", "handleNetworkBoostTransaction, UnAuthorization!");
            return false;
        }
        String strG = u.g(f1608l, i2);
        List<String> listG3 = b0VarR2.G3();
        if (listG3.isEmpty() || listG3.contains(strG)) {
            return true;
        }
        v0.b.d("NetworkBoostUtils", "handleNetworkBoostTransaction. UnAuthorization!");
        this.f1615b.a("11", "2");
        return false;
    }

    public static NetworkBoostUtils g(Context context) {
        if (f1609m == null) {
            synchronized (f1613q) {
                if (f1609m == null) {
                    f1609m = new NetworkBoostUtils(context);
                }
            }
        }
        return f1609m;
    }

    private boolean j(String str) {
        return Pattern.compile("^[-\\+]?[\\d]*$").matcher(str).matches();
    }

    private boolean k(String str) {
        try {
            Iterator<String> itKeys = new JSONObject(str).keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (j(next)) {
                    Integer numValueOf = Integer.valueOf(next);
                    if (numValueOf.intValue() >= 200 && numValueOf.intValue() < 230) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private void m() {
        p();
    }

    private void o() {
        v0.b.a("NetworkBoostUtils", "start NetworkBoostMonitorThread");
        HandlerThread handlerThread = f1610n;
        if (handlerThread == null || !handlerThread.isAlive()) {
            if (f1610n == null) {
                HandlerThread handlerThread2 = new HandlerThread("NetworkBoostMonitorThread");
                f1610n = handlerThread2;
                handlerThread2.start();
            }
            if (f1611o == null) {
                f1611o = new b(f1610n.getLooper());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        v0.b.a("NetworkBoostUtils", "stop NetworkBoostMonitorThread");
        Handler handler = f1611o;
        if (handler != null) {
            if (handler.hasMessages(1)) {
                f1611o.removeMessages(1);
            }
            f1611o = null;
            HandlerThread handlerThread = f1610n;
            if (handlerThread == null || !handlerThread.isAlive()) {
                return;
            }
            f1610n.quit();
            f1610n = null;
        }
    }

    public void f() {
        v0.b.a("NetworkBoostUtils", "destroyInstance");
        NetworkBoostManager networkBoostManager = this.f1614a;
        if (networkBoostManager != null) {
            networkBoostManager.unregisterCallback(this.f1620g);
            this.f1614a.unregisterCallback(this.f1621h);
            this.f1614a.unregisterCallback(this.f1623j);
            this.f1614a.unregisterCallback(this.f1622i);
            this.f1614a.unregisterNetLinkCallbackByUid(this.f1619f, this.f1616c);
            this.f1614a.disableWifiSelectionOptByUid(this.f1618e, this.f1616c);
            this.f1614a.unbindService();
            this.f1614a = null;
            f1612p = false;
        }
        if (f1609m != null) {
            f1609m = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0246 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x025b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0264 A[Catch: Exception -> 0x03ad, TRY_LEAVE, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x029c  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a9 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02be A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02cb A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02e2 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02f4 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0304 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0312 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:131:0x031a A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0325  */
    /* JADX WARN: Code duplicated, block: B:135:0x032f A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:138:0x033f A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0347 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0357  */
    /* JADX WARN: Code duplicated, block: B:145:0x0360 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0372 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:150:0x037e A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0382 A[Catch: Exception -> 0x03ab, TryCatch #1 {Exception -> 0x03ab, blocks: (B:109:0x028c, B:111:0x02a1, B:113:0x02a9, B:114:0x02b6, B:116:0x02be, B:117:0x02c3, B:119:0x02cb, B:120:0x02da, B:122:0x02e2, B:123:0x02ec, B:125:0x02f4, B:126:0x02fc, B:128:0x0304, B:130:0x0312, B:133:0x0327, B:135:0x032f, B:136:0x0337, B:138:0x033f, B:140:0x0347, B:141:0x0351, B:143:0x0358, B:145:0x0360, B:146:0x036a, B:148:0x0372, B:150:0x037e, B:152:0x0382, B:153:0x0385, B:131:0x031a), top: B:165:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c8 A[Catch: Exception -> 0x03b1, TRY_LEAVE, TryCatch #2 {Exception -> 0x03b1, blocks: (B:13:0x0075, B:15:0x0080, B:17:0x0089, B:21:0x0095, B:23:0x00a5, B:27:0x00c2, B:29:0x00c8, B:24:0x00ae), top: B:167:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd A[Catch: Exception -> 0x03ad, LOOP:0: B:163:0x00d7->B:33:0x00dd, LOOP_END, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f8 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0114 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0129  */
    /* JADX WARN: Code duplicated, block: B:54:0x0132 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0142 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:61:0x015d A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x016f A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x017b A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0184  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0192 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x019d A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a9 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bb A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01dc A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f6 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x020a A[Catch: Exception -> 0x03ad, TRY_ENTER, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0227 A[Catch: Exception -> 0x03ad, TryCatch #0 {Exception -> 0x03ad, blocks: (B:31:0x00d7, B:33:0x00dd, B:34:0x00e6, B:36:0x00f2, B:38:0x00f8, B:40:0x0100, B:42:0x0106, B:44:0x010e, B:46:0x0114, B:48:0x011c, B:50:0x0122, B:52:0x012a, B:54:0x0132, B:55:0x013a, B:57:0x0142, B:59:0x0157, B:61:0x015d, B:63:0x0164, B:66:0x016f, B:69:0x017b, B:71:0x0185, B:73:0x018b, B:75:0x0192, B:78:0x019d, B:81:0x01a9, B:83:0x01b3, B:85:0x01bb, B:86:0x01d6, B:88:0x01dc, B:90:0x01ee, B:92:0x01f6, B:93:0x0200, B:96:0x020a, B:97:0x021f, B:99:0x0227, B:101:0x023e, B:103:0x0246, B:105:0x025c, B:107:0x0264), top: B:163:0x00d7 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x033f, please report this as an issue */
    public void h(int i2, String str) {
        String str2;
        String str3;
        boolean zIsCelluarDSDAState;
        String str4;
        boolean z2;
        String str5;
        boolean z3;
        int i3;
        String str6;
        String str7;
        String str8;
        JSONObject jSONObject;
        String str9;
        String str10;
        boolean z4;
        String str11;
        boolean z5;
        int i4;
        int i5;
        JSONArray jSONArray;
        int[] iArr;
        int i6;
        String str12 = "206";
        String str13 = "205";
        String str14 = "204";
        String str15 = "203";
        String str16 = "200";
        String str17 = "212";
        String str18 = "210";
        String str19 = "209";
        String str20 = "202";
        if (!e(i2) || !k(str)) {
            return;
        }
        if (f1612p) {
            str2 = "216";
        } else {
            str2 = "216";
            if (this.f1614a == null) {
                f1609m.i();
            }
        }
        v0.b.d("NetworkBoostUtils", "handleNetworkBoostTransaction, uid=" + i2 + ", data: " + str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject(str);
            if (jSONObject3.has("200")) {
                zIsCelluarDSDAState = this.f1614a.isSupportDualWifi();
            } else {
                str16 = null;
                zIsCelluarDSDAState = false;
            }
            String str21 = str16;
            if (jSONObject3.has("201")) {
                boolean z6 = zIsCelluarDSDAState;
                boolean z7 = jSONObject3.getBoolean("201");
                if (this.f1614a.registerCallback(this.f1621h)) {
                    zIsCelluarDSDAState = this.f1614a.setSlaveWifiEnable(z7);
                    str4 = "201";
                } else {
                    v0.b.d("NetworkBoostUtils", "setSlaveWifiEnable, registration failed! ");
                    str4 = "4";
                    jSONObject2.put("data", 0);
                    zIsCelluarDSDAState = z6;
                    z2 = false;
                }
                if (jSONObject3.has("202")) {
                    jSONArray = jSONObject3.getJSONArray("202");
                    iArr = new int[jSONArray.length()];
                    str5 = "NetworkBoostUtils";
                    for (i6 = 0; i6 < jSONArray.length(); i6++) {
                        try {
                            iArr[i6] = jSONArray.getInt(i6);
                        } catch (Exception e2) {
                            e = e2;
                            str3 = str5;
                            v0.b.c(str3, "handleNetworkBoostTransaction. Request parameter parsing error!" + str);
                            e.printStackTrace();
                            this.f1615b.a("11", "1");
                            return;
                        }
                    }
                    zIsCelluarDSDAState = this.f1614a.activeScan(iArr);
                } else {
                    str5 = "NetworkBoostUtils";
                    str20 = str4;
                }
                if (jSONObject3.has("203")) {
                    zIsCelluarDSDAState = this.f1614a.abortScan();
                } else {
                    str15 = str20;
                }
                if (jSONObject3.has("204")) {
                    zIsCelluarDSDAState = this.f1614a.suspendBackgroundScan();
                } else {
                    str14 = str15;
                }
                if (jSONObject3.has("205")) {
                    zIsCelluarDSDAState = this.f1614a.resumeBackgroundScan();
                } else {
                    str13 = str14;
                }
                if (jSONObject3.has("206")) {
                    zIsCelluarDSDAState = this.f1614a.suspendWifiPowerSave();
                } else {
                    str12 = str13;
                }
                if (jSONObject3.has("207")) {
                    str12 = "207";
                    zIsCelluarDSDAState = this.f1614a.resumeWifiPowerSave();
                }
                if (jSONObject3.has("208")) {
                    jSONObject2.put("data", new JSONObject(this.f1614a.getAvailableIfaces()));
                    str12 = "208";
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (jSONObject3.has("209")) {
                    i5 = jSONObject3.getInt("209");
                    if (i5 == 1) {
                        zIsCelluarDSDAState = this.f1614a.registerCallback(this.f1620g);
                    }
                    if (i5 == 2) {
                        zIsCelluarDSDAState = this.f1614a.registerCallback(this.f1622i);
                    }
                    if (i5 == 3) {
                        zIsCelluarDSDAState = this.f1614a.registerCallback(this.f1624k);
                    }
                } else {
                    str19 = str12;
                }
                if (jSONObject3.has("210")) {
                    i4 = jSONObject3.getInt("210");
                    if (i4 == 1) {
                        zIsCelluarDSDAState = this.f1614a.unregisterCallback(this.f1620g);
                    }
                    if (i4 == 2) {
                        zIsCelluarDSDAState = this.f1614a.unregisterCallback(this.f1622i);
                    }
                    if (i4 == 3) {
                        zIsCelluarDSDAState = this.f1614a.unregisterCallback(this.f1624k);
                    }
                } else {
                    str18 = str19;
                }
                if (jSONObject3.has("211")) {
                    str18 = "5";
                    jSONObject2.put("data", new Gson().toJson(this.f1614a.getQoEByAvailableIfaceNameV1(jSONObject3.getString("211"))));
                    z3 = false;
                }
                if (jSONObject3.has("212")) {
                    i3 = i2;
                    zIsCelluarDSDAState = this.f1614a.registerNetLinkCallbackByUid(this.f1619f, jSONObject3.getInt("212"), i3);
                } else {
                    i3 = i2;
                    str17 = str18;
                }
                if (jSONObject3.has("213")) {
                    str17 = "213";
                    zIsCelluarDSDAState = this.f1614a.unregisterNetLinkCallbackByUid(this.f1619f, i3);
                }
                if (jSONObject3.has("214")) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("214");
                    zIsCelluarDSDAState = this.f1614a.setTrafficTransInterface(jSONObject4.getInt("fd"), jSONObject4.getString("bind_interface"));
                    str17 = "214";
                }
                if (jSONObject3.has("215")) {
                    JSONObject jSONObject5 = jSONObject3.getJSONObject("215");
                    zIsCelluarDSDAState = this.f1614a.setSockPrio(jSONObject5.getInt("fd"), jSONObject5.getInt("priority"));
                    str6 = "215";
                } else {
                    str6 = str17;
                }
                str7 = str2;
                if (jSONObject3.has(str7)) {
                    JSONObject jSONObject6 = jSONObject3.getJSONObject(str7);
                    zIsCelluarDSDAState = this.f1614a.setTCPCongestion(jSONObject6.getInt("fd"), jSONObject6.getString("cc"));
                } else {
                    str7 = str6;
                }
                if (jSONObject3.has("217")) {
                    JSONObject jSONObject7 = jSONObject3.getJSONObject("217");
                    jSONObject = jSONObject2;
                    str3 = str5;
                    try {
                        jSONObject.put("data", new JSONObject(this.f1614a.requestAppTrafficStatisticsByUid(jSONObject7.getInt("type"), Long.valueOf(jSONObject7.getLong("start_time")).longValue(), jSONObject7.getLong("end_time"), i2)));
                        str8 = "data";
                        str9 = "217";
                        z3 = false;
                    } catch (Exception e3) {
                        e = e3;
                        v0.b.c(str3, "handleNetworkBoostTransaction. Request parameter parsing error!" + str);
                        e.printStackTrace();
                        this.f1615b.a("11", "1");
                        return;
                    }
                } else {
                    str8 = "data";
                    jSONObject = jSONObject2;
                    str3 = str5;
                    str9 = str7;
                }
                if (jSONObject3.has("218")) {
                    zIsCelluarDSDAState = this.f1614a.enableWifiSelectionOptByUid(this.f1618e, jSONObject3.getInt("218"), i3);
                    str9 = "218";
                }
                if (jSONObject3.has("219")) {
                    this.f1614a.triggerWifiSelection();
                }
                if (jSONObject3.has("220")) {
                    this.f1614a.reportBssidScore(p.a(jSONObject3.getString("220")));
                }
                if (jSONObject3.has("221")) {
                    str9 = "221";
                    zIsCelluarDSDAState = this.f1614a.disableWifiSelectionOptByUid(this.f1618e, i3);
                }
                if (jSONObject3.has("222")) {
                    str9 = "222";
                    zIsCelluarDSDAState = this.f1614a.isSupportDualCelluarData();
                }
                str10 = "223";
                if (jSONObject3.has(str10)) {
                    z5 = jSONObject3.getBoolean(str10);
                    if (this.f1614a.registerCallback(this.f1623j)) {
                        zIsCelluarDSDAState = this.f1614a.setDualCelluarDataEnable(z5);
                        z4 = false;
                    } else {
                        v0.b.d(str3, "setDualCellularDataEnable, registration failed!");
                        z4 = false;
                        jSONObject.put(str8, 0);
                        z3 = false;
                    }
                } else {
                    z4 = false;
                    str10 = str9;
                }
                if (jSONObject3.has("224")) {
                    str10 = "224";
                    zIsCelluarDSDAState = this.f1614a.isCelluarDSDAState();
                }
                if (jSONObject3.has("225")) {
                    jSONObject.put(str8, NetworkBoostManager.getServiceVersion() > 5 ? this.f1614a.isSlaveWifiEnabledAndOthersOptByUid(jSONObject3.getInt("225"), i3) : -1);
                    z3 = z4;
                    str11 = "225";
                } else {
                    str11 = str10;
                }
                if (jSONObject3.has("226")) {
                    str11 = "226";
                    jSONObject.put(str8, NetworkBoostManager.getSDKVersion());
                    z3 = z4;
                }
                if (jSONObject3.has("227")) {
                    str11 = "227";
                    jSONObject.put(str8, NetworkBoostManager.getServiceVersion());
                    z3 = z4;
                }
                if (str11 != null) {
                    this.f1616c = i3;
                    if (z3) {
                        jSONObject.put(str8, zIsCelluarDSDAState);
                    }
                    v0.b.d(str3, "callback, key: " + str11 + ", result: " + jSONObject);
                    this.f1615b.a(str11, jSONObject.toString());
                }
            }
            str4 = str21;
            z2 = true;
            if (jSONObject3.has("202")) {
                jSONArray = jSONObject3.getJSONArray("202");
                iArr = new int[jSONArray.length()];
                str5 = "NetworkBoostUtils";
                while (i6 < jSONArray.length()) {
                    iArr[i6] = jSONArray.getInt(i6);
                }
                zIsCelluarDSDAState = this.f1614a.activeScan(iArr);
            } else {
                str5 = "NetworkBoostUtils";
                str20 = str4;
            }
            if (jSONObject3.has("203")) {
                zIsCelluarDSDAState = this.f1614a.abortScan();
            } else {
                str15 = str20;
            }
            if (jSONObject3.has("204")) {
                zIsCelluarDSDAState = this.f1614a.suspendBackgroundScan();
            } else {
                str14 = str15;
            }
            if (jSONObject3.has("205")) {
                zIsCelluarDSDAState = this.f1614a.resumeBackgroundScan();
            } else {
                str13 = str14;
            }
            if (jSONObject3.has("206")) {
                zIsCelluarDSDAState = this.f1614a.suspendWifiPowerSave();
            } else {
                str12 = str13;
            }
            if (jSONObject3.has("207")) {
                str12 = "207";
                zIsCelluarDSDAState = this.f1614a.resumeWifiPowerSave();
            }
            if (jSONObject3.has("208")) {
                jSONObject2.put("data", new JSONObject(this.f1614a.getAvailableIfaces()));
                str12 = "208";
                z3 = false;
            } else {
                z3 = z2;
            }
            if (jSONObject3.has("209")) {
                i5 = jSONObject3.getInt("209");
                if (i5 == 1) {
                    zIsCelluarDSDAState = this.f1614a.registerCallback(this.f1620g);
                }
                if (i5 == 2) {
                    zIsCelluarDSDAState = this.f1614a.registerCallback(this.f1622i);
                }
                if (i5 == 3) {
                    zIsCelluarDSDAState = this.f1614a.registerCallback(this.f1624k);
                }
            } else {
                str19 = str12;
            }
            if (jSONObject3.has("210")) {
                i4 = jSONObject3.getInt("210");
                if (i4 == 1) {
                    zIsCelluarDSDAState = this.f1614a.unregisterCallback(this.f1620g);
                }
                if (i4 == 2) {
                    zIsCelluarDSDAState = this.f1614a.unregisterCallback(this.f1622i);
                }
                if (i4 == 3) {
                    zIsCelluarDSDAState = this.f1614a.unregisterCallback(this.f1624k);
                }
            } else {
                str18 = str19;
            }
            if (jSONObject3.has("211")) {
                str18 = "5";
                jSONObject2.put("data", new Gson().toJson(this.f1614a.getQoEByAvailableIfaceNameV1(jSONObject3.getString("211"))));
                z3 = false;
            }
            if (jSONObject3.has("212")) {
                i3 = i2;
                zIsCelluarDSDAState = this.f1614a.registerNetLinkCallbackByUid(this.f1619f, jSONObject3.getInt("212"), i3);
            } else {
                i3 = i2;
                str17 = str18;
            }
            if (jSONObject3.has("213")) {
                str17 = "213";
                zIsCelluarDSDAState = this.f1614a.unregisterNetLinkCallbackByUid(this.f1619f, i3);
            }
            if (jSONObject3.has("214")) {
                JSONObject jSONObject8 = jSONObject3.getJSONObject("214");
                zIsCelluarDSDAState = this.f1614a.setTrafficTransInterface(jSONObject8.getInt("fd"), jSONObject8.getString("bind_interface"));
                str17 = "214";
            }
            if (jSONObject3.has("215")) {
                JSONObject jSONObject9 = jSONObject3.getJSONObject("215");
                zIsCelluarDSDAState = this.f1614a.setSockPrio(jSONObject9.getInt("fd"), jSONObject9.getInt("priority"));
                str6 = "215";
            } else {
                str6 = str17;
            }
            str7 = str2;
            if (jSONObject3.has(str7)) {
                JSONObject jSONObject10 = jSONObject3.getJSONObject(str7);
                zIsCelluarDSDAState = this.f1614a.setTCPCongestion(jSONObject10.getInt("fd"), jSONObject10.getString("cc"));
            } else {
                str7 = str6;
            }
            if (jSONObject3.has("217")) {
                JSONObject jSONObject11 = jSONObject3.getJSONObject("217");
                jSONObject = jSONObject2;
                str3 = str5;
                jSONObject.put("data", new JSONObject(this.f1614a.requestAppTrafficStatisticsByUid(jSONObject11.getInt("type"), Long.valueOf(jSONObject11.getLong("start_time")).longValue(), jSONObject11.getLong("end_time"), i2)));
                str8 = "data";
                str9 = "217";
                z3 = false;
            } else {
                str8 = "data";
                jSONObject = jSONObject2;
                str3 = str5;
                str9 = str7;
            }
            if (jSONObject3.has("218")) {
                zIsCelluarDSDAState = this.f1614a.enableWifiSelectionOptByUid(this.f1618e, jSONObject3.getInt("218"), i3);
                str9 = "218";
            }
            if (jSONObject3.has("219")) {
                this.f1614a.triggerWifiSelection();
            }
            if (jSONObject3.has("220")) {
                this.f1614a.reportBssidScore(p.a(jSONObject3.getString("220")));
            }
            if (jSONObject3.has("221")) {
                str9 = "221";
                zIsCelluarDSDAState = this.f1614a.disableWifiSelectionOptByUid(this.f1618e, i3);
            }
            if (jSONObject3.has("222")) {
                str9 = "222";
                zIsCelluarDSDAState = this.f1614a.isSupportDualCelluarData();
            }
            str10 = "223";
            if (jSONObject3.has(str10)) {
                z5 = jSONObject3.getBoolean(str10);
                if (this.f1614a.registerCallback(this.f1623j)) {
                    zIsCelluarDSDAState = this.f1614a.setDualCelluarDataEnable(z5);
                    z4 = false;
                } else {
                    v0.b.d(str3, "setDualCellularDataEnable, registration failed!");
                    z4 = false;
                    jSONObject.put(str8, 0);
                    z3 = false;
                }
            } else {
                z4 = false;
                str10 = str9;
            }
            if (jSONObject3.has("224")) {
                str10 = "224";
                zIsCelluarDSDAState = this.f1614a.isCelluarDSDAState();
            }
            if (jSONObject3.has("225")) {
                if (NetworkBoostManager.getServiceVersion() > 5) {
                }
                jSONObject.put(str8, NetworkBoostManager.getServiceVersion() > 5 ? this.f1614a.isSlaveWifiEnabledAndOthersOptByUid(jSONObject3.getInt("225"), i3) : -1);
                z3 = z4;
                str11 = "225";
            } else {
                str11 = str10;
            }
            if (jSONObject3.has("226")) {
                str11 = "226";
                jSONObject.put(str8, NetworkBoostManager.getSDKVersion());
                z3 = z4;
            }
            if (jSONObject3.has("227")) {
                str11 = "227";
                jSONObject.put(str8, NetworkBoostManager.getServiceVersion());
                z3 = z4;
            }
            if (str11 != null) {
                this.f1616c = i3;
                if (z3) {
                    jSONObject.put(str8, zIsCelluarDSDAState);
                }
                v0.b.d(str3, "callback, key: " + str11 + ", result: " + jSONObject);
                this.f1615b.a(str11, jSONObject.toString());
            }
        } catch (Exception e4) {
            e = e4;
            str3 = "NetworkBoostUtils";
        }
    }

    public void i() {
        if (this.f1614a == null || !f1612p) {
            NetworkBoostManager networkBoostManager = new NetworkBoostManager(f1608l, new a());
            this.f1614a = networkBoostManager;
            networkBoostManager.bindService();
        }
        if (this.f1615b == null) {
            this.f1615b = b0.b(f1608l);
        }
    }

    public void l(ForegroundInfo foregroundInfo) {
        int i2 = this.f1617d;
        int i3 = foregroundInfo.mForegroundUid;
        if (i2 != i3) {
            this.f1617d = i3;
        }
        int i4 = this.f1616c;
        if (i4 == -1 || this.f1617d != i4) {
            return;
        }
        m();
    }

    public void n() {
        o();
        f1611o.sendEmptyMessageDelayed(1, 300000L);
    }
}
