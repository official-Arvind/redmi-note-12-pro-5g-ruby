package q0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.xiaomi.onetrack.api.at;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f3951a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static PhoneStateListener f3952b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static BroadcastReceiver f3953c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f3954d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f3955e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f3956f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f3957g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f3958h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f3959i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f3960j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f3961k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f3962l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f3963m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static long f3964n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static long f3965o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static long f3966p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static long f3967q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static long f3968r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f3969s = "0";

    public static void a() {
        f3955e = 0;
        f3956f = 0;
        f3954d = 0;
        f3957g = -1;
        f3958h = -1;
        f3959i = -1;
        f3960j = -1;
        f3961k = -1;
        f3962l = -1;
        f3963m = -1;
        f3964n = -1L;
        f3965o = -1L;
        f3966p = -1L;
        f3967q = -1L;
    }

    public static void b(JSONArray jSONArray) {
        f3955e = 0;
        jSONArray.put(0).put(f3954d);
    }

    public static void c(JSONObject jSONObject, Context context, int i2) {
        if (f3956f == 1) {
            d();
        } else {
            f(context);
        }
        e(i2);
        try {
            jSONObject.put("pnTp", f3956f);
            jSONObject.put("pnSgh", f3957g);
            jSONObject.put("pnDbm", f3959i);
            jSONObject.put("pnMtp", f3958h);
            jSONObject.put("pnTrx", f3960j);
            jSONObject.put("pnTtx", f3961k);
            jSONObject.put("pnUrx", f3962l);
            jSONObject.put("pnUtx", f3963m);
            jSONObject.put("pnMac", f3969s);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_NetMonitorHelper", "getNetworkInfoValue JSONException : " + e2.getMessage());
        }
        v0.b.a("SmartPhoneTag_NetMonitorHelper", "NetBasicResult  mNetType : " + f3956f + ", mMobileNetType : " + f3958h + ", mNetStrengh : " + f3957g + ", mNetDbm : " + f3959i + ", mWifiMacAddr : " + f3969s);
        StringBuilder sb = new StringBuilder();
        sb.append("NetTrafficResult mCurTotalRxKB : ");
        sb.append(f3960j);
        sb.append(", mCurTotalTxKB : ");
        sb.append(f3961k);
        sb.append(", mCurUidRxKB : ");
        sb.append(f3962l);
        sb.append(", mCurUidTxKB : ");
        sb.append(f3963m);
        v0.b.a("SmartPhoneTag_NetMonitorHelper", sb.toString());
    }

    private static void d() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) f3951a.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return;
        }
        f3958h = activeNetworkInfo.getSubtype();
    }

    private static void e(int i2) {
        long totalRxBytes = TrafficStats.getTotalRxBytes();
        long totalTxBytes = TrafficStats.getTotalTxBytes();
        long uidRxBytes = TrafficStats.getUidRxBytes(i2);
        long uidTxBytes = TrafficStats.getUidTxBytes(i2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - f3968r;
        long j3 = f3964n;
        if (j3 != 0) {
            long j4 = (j2 * 1024) / 1000;
            f3960j = (int) ((totalRxBytes - j3) / j4);
            f3961k = (int) ((totalTxBytes - f3965o) / j4);
            f3962l = (int) ((uidRxBytes - f3966p) / j4);
            f3963m = (int) ((uidTxBytes - f3967q) / j4);
        }
        f3968r = jCurrentTimeMillis;
        f3964n = totalRxBytes;
        f3965o = totalTxBytes;
        f3966p = uidRxBytes;
        f3967q = uidTxBytes;
    }

    private static void f(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
        if (connectionInfo.getBSSID() != null) {
            int rssi = connectionInfo.getRssi();
            f3959i = rssi;
            f3957g = WifiManager.calculateSignalLevel(rssi, 5);
        }
    }

    public static void g(Context context) {
        BroadcastReceiver broadcastReceiver = f3953c;
        if (broadcastReceiver != null) {
            context.unregisterReceiver(broadcastReceiver);
            f3953c = null;
        }
        if (f3952b != null) {
            ((TelephonyManager) context.getSystemService(at.f1987d)).listen(f3952b, 0);
            f3952b = null;
        }
    }
}
