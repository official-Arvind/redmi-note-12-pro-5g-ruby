package com.xiaomi.joyose.predownload;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import c0.b0;
import com.ihoc.tgpa.bgdownload.IBgPreDownloadServer;
import com.ihoc.tgpa.bgdownload.IPreDownloadCallback;
import com.xiaomi.joyose.smartop.gamebooster.control.k;
import com.xiaomi.joyose.utils.l;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.y;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import y.d;

/* JADX INFO: loaded from: classes.dex */
public class PreDownloadManager {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Context f1129j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static PreDownloadManager f1130k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f1131l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static IBgPreDownloadServer f1132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static LinkedList<Intent> f1133n = new LinkedList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static x.b f1134o = new x.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f1135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f1136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f1138d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f1139e = 40.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1140f = 40;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f1141g = 180000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ServiceConnection f1142h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IPreDownloadCallback.Stub f1143i = new IPreDownloadCallback.Stub() { // from class: com.xiaomi.joyose.predownload.PreDownloadManager.2
        @Override // com.ihoc.tgpa.bgdownload.IPreDownloadCallback
        public void onEvent(String str, String str2) {
            v0.b.d("SmartPhoneTag_PreDownload", "preDownloadCallback, eventName: " + str + ", data: " + str2);
            str.hashCode();
            switch (str) {
                case "onComplete":
                    PreDownloadManager.this.F(str2);
                    break;
                case "onPause":
                    PreDownloadManager.this.I(str2);
                    break;
                case "onStart":
                    PreDownloadManager.this.J(str2);
                    break;
                case "filesInfo":
                case "onFileInfo":
                    PreDownloadManager.this.H(str2);
                    break;
                case "onFail":
                    PreDownloadManager.this.G(str2);
                    break;
                case "onUnBind":
                    PreDownloadManager.this.R(PreDownloadManager.f1129j);
                    break;
                default:
                    v0.b.d("SmartPhoneTag_PreDownload", "callback eventName error, packageName: " + PreDownloadManager.this.f1137c);
                    PreDownloadManager.this.R(PreDownloadManager.f1129j);
                    PreDownloadJobScheduler.h();
                    break;
            }
        }
    };

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            super.onBindingDied(componentName);
            v0.b.d("SmartPhoneTag_PreDownload", "preDownload service died, packageName: " + componentName.getPackageName());
            l.e(PreDownloadManager.f1129j, componentName.getPackageName());
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            v0.b.d("SmartPhoneTag_PreDownload", "service connected, packageName: " + componentName.getPackageName());
            PreDownloadManager.this.f1137c = componentName.getPackageName();
            PreDownloadManager.f1132m = IBgPreDownloadServer.Stub.asInterface(iBinder);
            PreDownloadManager.f1134o.k(System.currentTimeMillis());
            PreDownloadManager.f1134o.l(PreDownloadManager.this.f1137c);
            if (PreDownloadManager.f1132m != null) {
                try {
                    PreDownloadManager.f1132m.registerPreDownloadEventCallback(PreDownloadManager.this.f1143i);
                    PreDownloadManager.f1131l = true;
                    v0.b.d("SmartPhoneTag_PreDownload", "current service version: " + PreDownloadManager.f1132m.getVersion());
                    PreDownloadManager.this.z();
                } catch (RemoteException e2) {
                    v0.b.c("SmartPhoneTag_PreDownload", "onServiceConnected exception, " + e2.getMessage());
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            v0.b.d("SmartPhoneTag_PreDownload", "preDownload service disconnected, packageName: " + componentName.getPackageName());
            PreDownloadManager.f1131l = false;
            PreDownloadManager.f1132m = null;
            PreDownloadManager.f1134o.n("游戏服务中断");
            PreDownloadManager.f1134o.j("下载失败");
            x.a.f4248c = "游戏服务中断";
            if (PreDownloadManager.f1133n != null && PreDownloadManager.f1133n.size() > 0) {
                PreDownloadManager.f1133n.removeFirst();
                PreDownloadManager.this.R(PreDownloadManager.f1129j);
                PreDownloadManager.this.v();
            } else {
                PreDownloadManager.this.Q();
                PreDownloadManager.this.R(PreDownloadManager.f1129j);
                x.a.f4247b = System.currentTimeMillis();
                PreDownloadManager.P();
                PreDownloadJobScheduler.h();
            }
        }
    }

    class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 1) {
                PreDownloadManager.this.f1135a.sendEmptyMessageDelayed(1, 180000L);
                float fB = PreDownloadManager.this.B();
                v0.b.a("SmartPhoneTag_PreDownload", "current temp: " + fB);
                if (fB >= 40.0f) {
                    PreDownloadManager.this.K(3);
                    return;
                }
                return;
            }
            if (i2 == 2) {
                PreDownloadManager.this.K(4);
                PreDownloadManager.this.R(PreDownloadManager.f1129j);
                PreDownloadJobScheduler.h();
                l.d(PreDownloadManager.f1129j);
                return;
            }
            if (i2 != 3) {
                v0.b.c("SmartPhoneTag_PreDownload", "workThread error");
            } else {
                PreDownloadManager.this.C(message.arg1);
            }
        }
    }

    private PreDownloadManager() {
    }

    private static void A(Context context) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("android.intent.action.tgpa.PREDOWNLOAD"), 131072);
        if (listQueryIntentServices == null || listQueryIntentServices.size() == 0) {
            v0.b.a("SmartPhoneTag_PreDownload", "query service size: " + listQueryIntentServices.size());
            return;
        }
        List<String> listI = c.i();
        List<String> listH3 = b0.r2(f1129j).H3();
        v0.b.a("SmartPhoneTag_PreDownload", "couldSupportApp: " + listH3.toString());
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            Intent intent = new Intent("android.intent.action.tgpa.PREDOWNLOAD");
            String str = resolveInfo.serviceInfo.packageName;
            if (listH3.contains(str) && listI.contains(str) && t(f1129j, str)) {
                intent.setComponent(new ComponentName(str, resolveInfo.serviceInfo.name));
                f1133n.add(intent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public float B() {
        String strT = k0.c.n(f1129j).t();
        String str = "SmartPhoneTag_PreDownload";
        float f2 = 25.0f;
        try {
            if (strT != null) {
                str = 1148846080;
                f2 = Float.parseFloat(strT.trim()) / 1000.0f;
            } else {
                v0.b.c("SmartPhoneTag_PreDownload", "get virtual-sensor temp error!");
                str = str;
            }
        } catch (NumberFormatException unused) {
            v0.b.c(str, "parseFloat error!");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(int i2) {
        String str;
        Handler handler;
        v0.b.d("SmartPhoneTag_PreDownload", "pausePreDownload, reason: " + i2);
        if (!f1131l) {
            v0.b.a("SmartPhoneTag_PreDownload", "service disconnected");
            return;
        }
        if (i2 != 4 && (handler = this.f1135a) != null && handler.hasMessages(2)) {
            this.f1135a.removeMessages(2);
        }
        if (i2 == 1) {
            str = "亮屏";
        } else if (i2 == 2) {
            str = "网络中断";
        } else if (i2 != 3) {
            str = i2 != 4 ? "异常" : "下载总时长超过2小时";
        } else {
            str = "壳温超过40℃";
        }
        f1134o.n(str);
        f1134o.j("下载失败");
        x.a.f4247b = System.currentTimeMillis();
        try {
            IBgPreDownloadServer iBgPreDownloadServer = f1132m;
            if (iBgPreDownloadServer != null) {
                iBgPreDownloadServer.pausePreDownload();
            }
        } catch (RemoteException e2) {
            v0.b.c("SmartPhoneTag_PreDownload", "pausePreDownload, remoteException: " + e2);
        }
    }

    private void D() {
        if (b0.r2(f1129j).D0(this.f1137c)) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.joyose.predownload.COMPLETE");
            intent.setPackage("com.miui.securitycenter");
            intent.putExtra("totalSize", this.f1138d);
            intent.putExtra("packageName", this.f1137c);
            f1129j.sendBroadcast(intent, "com.xiaomi.joyose.permission.predownload");
            v0.b.a("SmartPhoneTag_PreDownload", "sendBroadcast notification preDownload complete");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("state")) {
                    Integer numValueOf = Integer.valueOf(jSONObject.optString("state"));
                    if (numValueOf.intValue() == 1) {
                        f1134o.j("下载成功");
                        v0.b.d("SmartPhoneTag_PreDownload", "preDownload complete, packageName: " + this.f1137c);
                        D();
                    }
                    if (numValueOf.intValue() == 2) {
                        f1134o.j("无资源");
                        v0.b.d("SmartPhoneTag_PreDownload", "no preDownload task");
                    }
                    R(f1129j);
                    v();
                }
            } catch (NumberFormatException | JSONException e2) {
                v0.b.c("SmartPhoneTag_PreDownload", "onComplete Exception, " + e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(String str) {
        if (str == null || str.equals("{}")) {
            v0.b.c("SmartPhoneTag_PreDownload", "onFail," + this.f1137c + " callback data: " + str);
            f1134o.j("异常");
            R(f1129j);
            PreDownloadJobScheduler.h();
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("errorCode")) {
                    Integer numValueOf = Integer.valueOf(jSONObject.optString("errorCode"));
                    f1134o.n("游戏自身异常-" + numValueOf);
                    if (numValueOf.intValue() == 1) {
                        f1134o.n("参数初始化错误");
                        v0.b.c("SmartPhoneTag_PreDownload", "initialization parameter error, current config: {\"canDownloadMobile\":\"false\",\"limitedSpeed\":0,\"token\":\"xxx\"}");
                    }
                    if (numValueOf.intValue() == 2) {
                        f1134o.n("存储空间不足");
                        v0.b.c("SmartPhoneTag_PreDownload", "not enough storage space");
                    }
                    if (numValueOf.intValue() == 3) {
                        f1134o.n("游戏服务CND流量高");
                        v0.b.c("SmartPhoneTag_PreDownload", "The current CDN traffic is too high");
                    }
                    if (numValueOf.intValue() == 5) {
                        f1134o.n("游戏解析异常");
                        v0.b.c("SmartPhoneTag_PreDownload", "game parsing exception");
                    }
                    if (numValueOf.intValue() == 6) {
                        f1134o.n("游戏下载异常");
                        v0.b.c("SmartPhoneTag_PreDownload", "game download fail");
                    }
                    f1134o.j("下载失败");
                    R(f1129j);
                    v();
                }
            } catch (NumberFormatException | JSONException e2) {
                f1134o.n("异常");
                v0.b.c("SmartPhoneTag_PreDownload", "onFail, Exception, " + e2.getMessage());
            }
        }
        f1134o.n("下载失败");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(String str) {
        if (str == null) {
            f1134o.j("异常");
            v0.b.c("SmartPhoneTag_PreDownload", "onFileInfo: date is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("needBgPreDownload") && jSONObject.has("totalSize")) {
                if (jSONObject.optInt("needBgPreDownload") == 1) {
                    this.f1138d = jSONObject.optInt("totalSize");
                    v0.b.d("SmartPhoneTag_PreDownload", "preDownload file total size: " + this.f1138d);
                    f1134o.m(this.f1138d);
                    if (this.f1138d <= 2147483648L) {
                        M();
                    } else {
                        v0.b.d("SmartPhoneTag_PreDownload", "package too big");
                        f1134o.n("资源包超过2G");
                        f1134o.j("下载失败");
                        R(f1129j);
                        v();
                    }
                } else {
                    f1134o.m(0L);
                    f1134o.j("无资源");
                    f1134o.n("无可下载资源");
                    R(f1129j);
                    v();
                }
            }
        } catch (JSONException e2) {
            f1134o.j("异常");
            v0.b.c("SmartPhoneTag_PreDownload", "onFileInfo: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("state")) {
                    Integer numValueOf = Integer.valueOf(jSONObject.optString("state"));
                    if (numValueOf.intValue() == 1) {
                        v0.b.a("SmartPhoneTag_PreDownload", "client pause");
                    }
                    if (numValueOf.intValue() == 2) {
                        v0.b.a("SmartPhoneTag_PreDownload", "service pause");
                        f1134o.n("游戏服务暂停");
                    }
                    f1134o.j("下载失败");
                    x.a.f4247b = System.currentTimeMillis();
                    R(f1129j);
                    Q();
                    PreDownloadJobScheduler.h();
                }
            } catch (NumberFormatException | JSONException e2) {
                v0.b.c("SmartPhoneTag_PreDownload", "onPause Exception, " + e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(String str) {
        f1134o.k(System.currentTimeMillis());
        Handler handler = this.f1135a;
        if (handler != null) {
            handler.sendEmptyMessage(1);
            this.f1135a.sendEmptyMessageDelayed(2, 7200000L);
        }
    }

    private void L() {
        v0.b.a("SmartPhoneTag_PreDownload", "Track, event: gamebooster_game_pre_download, data: " + f1134o.toString());
        HashMap map = new HashMap();
        map.put("pkg_name", f1134o.e());
        map.put("package_size", Long.valueOf(f1134o.f()));
        map.put("update_result", f1134o.b());
        if (f1134o.g() != null) {
            map.put("download_fail_reason", f1134o.g());
        }
        map.put("download_start_time", Long.valueOf(f1134o.c()));
        map.put("download_end_time", Long.valueOf(f1134o.a()));
        map.put("download_time", Long.valueOf(f1134o.d()));
        y.a.f(f1129j, "gamebooster_game_pre_download", map);
        f1134o.h();
    }

    private void O() {
        v0.b.a("SmartPhoneTag_PreDownload", "startPreDownloadThread");
        HandlerThread handlerThread = this.f1136b;
        if (handlerThread == null || !handlerThread.isAlive()) {
            if (this.f1136b == null) {
                HandlerThread handlerThread2 = new HandlerThread("PreDownloadMonitorThread");
                this.f1136b = handlerThread2;
                handlerThread2.start();
            }
            if (this.f1135a == null) {
                this.f1135a = new b(this.f1136b.getLooper());
            }
        }
    }

    public static void P() {
        v0.b.a("SmartPhoneTag_PreDownload", "Track pd service, startTime: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(x.a.f4246a)));
        HashMap map = new HashMap();
        map.put("pkg_name", "predownloadService");
        map.put("download_start_time", Long.valueOf(x.a.f4246a));
        map.put("download_end_time", Long.valueOf(x.a.f4247b));
        String str = x.a.f4248c;
        if (str != null) {
            map.put("download_fail_reason", str);
        }
        map.put("download_time", Long.valueOf((x.a.f4247b - x.a.f4246a) / 1000));
        y.a.f(f1129j, "gamebooster_game_pre_download", map);
        x.a.f4246a = 0L;
        x.a.f4247b = 0L;
        x.a.f4248c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        v0.b.a("SmartPhoneTag_PreDownload", "stopPreDownloadThread");
        Handler handler = this.f1135a;
        if (handler != null) {
            if (handler.hasMessages(1)) {
                this.f1135a.removeMessages(1);
            }
            if (this.f1135a.hasMessages(2)) {
                this.f1135a.removeMessages(2);
            }
            HandlerThread handlerThread = this.f1136b;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.f1136b.quit();
                this.f1136b = null;
            }
            this.f1135a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(Context context) {
        v0.b.a("SmartPhoneTag_PreDownload", "unBindPreDownloadService");
        f1134o.i(System.currentTimeMillis());
        L();
        try {
            if (f1131l) {
                f1132m.unregisterPreDownloadEventCallback();
                context.unbindService(this.f1142h);
                f1131l = false;
                f1132m = null;
            }
            l.e(f1129j, this.f1137c);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    private static boolean t(Context context, String str) {
        long jW = w(context, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        v0.b.a("SmartPhoneTag_PreDownload", "getAppLastUsedTime, " + str + ": " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(jW)));
        if (jCurrentTimeMillis - jW <= 2592000000L) {
            return true;
        }
        x.a.f4248c = "app未使用超过30天";
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (f1133n.size() > 0) {
            f1133n.removeFirst();
        }
        N();
    }

    public static long w(Context context, String str) {
        UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 31);
        calendar.set(2, 12);
        calendar.set(1, 1970);
        long timeInMillis = calendar.getTimeInMillis();
        List<UsageStats> listQueryUsageStats = usageStatsManager.queryUsageStats(4, timeInMillis, System.currentTimeMillis());
        if (!listQueryUsageStats.isEmpty()) {
            for (UsageStats usageStats : listQueryUsageStats) {
                if (usageStats.getPackageName().equals(str)) {
                    return usageStats.getLastTimeStamp();
                }
            }
        }
        return timeInMillis;
    }

    public static PreDownloadManager x(Context context) {
        f1129j = context;
        LinkedList<Intent> linkedList = f1133n;
        if (linkedList != null && linkedList.size() == 0) {
            A(f1129j);
        }
        if (f1130k == null) {
            synchronized (PreDownloadManager.class) {
                if (f1130k == null) {
                    f1130k = new PreDownloadManager();
                }
            }
        }
        return f1130k;
    }

    private String y(Context context, int i2) {
        if (i2 < 0) {
            return null;
        }
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
        if (packagesForUid.length == 1) {
            return packagesForUid[0];
        }
        List<String> listH3 = b0.r2(context).H3();
        ArrayList arrayList = new ArrayList(Arrays.asList(packagesForUid));
        arrayList.retainAll(listH3);
        if (arrayList.size() == 1) {
            return (String) arrayList.get(0);
        }
        return null;
    }

    public void E(Context context, int i2, String str) {
        String strY = y(context, i2);
        v0.b.a("SmartPhoneTag_PreDownload", "notifyGameTurboStartUpdate, packageName: " + strY + ", foregroundPkgName: " + str);
        if (strY == null || c.e(strY) || !b0.r2(context).D0(strY)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.joyose.predownload.UPDATE");
        intent.setPackage("com.miui.securitycenter");
        intent.putExtra("packageName", strY);
        context.sendBroadcast(intent, "com.xiaomi.joyose.permission.predownload");
        x.p(context, "game_update_broadcast_time_" + strY, System.currentTimeMillis());
    }

    public void K(int i2) {
        if (this.f1135a != null) {
            Message message = new Message();
            message.what = 3;
            message.arg1 = i2;
            this.f1135a.sendMessage(message);
        }
    }

    public void M() {
        v0.b.d("SmartPhoneTag_PreDownload", "startPreDownload, time : " + (System.currentTimeMillis() - f1134o.c()));
        if (!f1131l) {
            v0.b.a("SmartPhoneTag_PreDownload", "service disconnected");
            return;
        }
        try {
            f1132m.startPreDownload("{\"canDownloadMobile\":\"false\",\"limitedSpeed\":0,\"token\":\"xxx\"}");
        } catch (RemoteException e2) {
            v0.b.c("SmartPhoneTag_PreDownload", "startPreDownload, remoteException: " + e2);
        }
    }

    public void N() {
        LinkedList<Intent> linkedList = f1133n;
        if (linkedList == null || linkedList.size() <= 0) {
            if (f1133n.size() == 0) {
                v0.b.a("SmartPhoneTag_PreDownload", "no preDownload task, exit");
                x.a.f4247b = System.currentTimeMillis();
                Q();
                P();
                PreDownloadJobScheduler.h();
                l.d(f1129j);
                return;
            }
            return;
        }
        if (!f1131l && f1132m != null) {
            R(f1129j);
        }
        O();
        Intent first = f1133n.getFirst();
        String packageName = first.getComponent().getPackageName();
        this.f1137c = packageName;
        l.a(f1129j, packageName);
        f1129j.bindService(first, this.f1142h, 1);
    }

    public Boolean u() {
        x.a.f4246a = System.currentTimeMillis();
        if (x.a.f4248c != null) {
            x.a.f4248c = null;
        }
        boolean z2 = true;
        boolean z3 = false;
        int iA = y.a(f1129j, "POWER_SAVE_MODE_OPEN", 0);
        int iA2 = y.a(f1129j, "power_supersave_mode_open", 0);
        if (iA != 0 || iA2 != 0) {
            x.a.f4248c = "省电模式";
            v0.b.d("SmartPhoneTag_PreDownload", "perDownload not allowed， power save mode open");
            z2 = false;
        }
        int iS = k.v(f1129j).s();
        if (iS < 40) {
            x.a.f4248c = "电量低于40%";
            v0.b.d("SmartPhoneTag_PreDownload", "preDownload not allowed, low power: " + iS);
            z2 = false;
        }
        if (d.f(f1129j)) {
            x.a.f4248c = "亮屏";
            v0.b.d("SmartPhoneTag_PreDownload", "preDownload not allowed, screen on");
            z2 = false;
        }
        if (B() > 40.0f) {
            x.a.f4248c = "壳温超过40℃";
            v0.b.d("SmartPhoneTag_PreDownload", "preDownload not allowed, the current temperature is high: " + B());
            z2 = false;
        }
        if (d.g(f1129j)) {
            z3 = z2;
        } else {
            v0.b.d("SmartPhoneTag_PreDownload", "preDownload not allowed, wifi not connected");
            x.a.f4248c = "网络中断";
        }
        if (z3) {
            return Boolean.TRUE;
        }
        x.a.f4247b = System.currentTimeMillis();
        P();
        return Boolean.FALSE;
    }

    public void z() {
        v0.b.a("SmartPhoneTag_PreDownload", "getPreDownloadFilesInfo");
        if (!f1131l) {
            v0.b.a("SmartPhoneTag_PreDownload", "service disconnected");
            return;
        }
        try {
            f1132m.getPreDownloadFilesInfo();
        } catch (RemoteException e2) {
            v0.b.c("SmartPhoneTag_PreDownload", "getPreDownloadFilesInfo " + e2.getMessage());
        }
    }
}
