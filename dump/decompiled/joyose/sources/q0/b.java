package q0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static BroadcastReceiver f3912a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f3913b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f3914c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f3915d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f3916e = -1;

    static class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equalsIgnoreCase(intent.getAction())) {
                int intExtra = intent.getIntExtra("status", -1);
                b.f3913b = (intExtra == 5 || intExtra == 2) ? 1 : 0;
            }
        }
    }

    public static void b() {
        f3913b = 0;
        f3914c = -1;
        f3915d = -1;
        f3916e = -1;
    }

    private static void c() throws Throwable {
        String strF = f("/sys/class/power_supply/battery/capacity");
        if (strF == null || !strF.matches("[0-9]+")) {
            f3914c = -1;
        } else {
            f3914c = Integer.parseInt(strF);
        }
    }

    public static int d() throws Throwable {
        String strF = f("/sys/class/power_supply/battery/current_now");
        if (strF == null || !strF.matches("-[0-9]+|[0-9]+")) {
            f3916e = -1;
        } else {
            int i2 = Integer.parseInt(strF) / 1000;
            f3916e = i2;
            if (i2 < 0) {
                f3916e = -i2;
            }
        }
        return f3916e;
    }

    public static int e() throws Throwable {
        String strF = f("/sys/class/power_supply/battery/charge_full");
        int i2 = (strF == null || !strF.matches("[0-9]+")) ? -1 : Integer.parseInt(strF) / 1000;
        v0.b.a("SmartPhoneTag_BatteryMonitorHelper", "get fullCap is: " + i2);
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    private static String f(String str) throws Throwable {
        BufferedReader bufferedReader;
        StringBuilder sb;
        File file = new File(str);
        ?? Exists = file.exists();
        String line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        ?? r3 = 0;
        try {
            if (Exists != 0) {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                    try {
                        line = bufferedReader.readLine();
                        try {
                            bufferedReader.close();
                            Exists = bufferedReader;
                        } catch (IOException e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("getGpuInfoByPath : ");
                            sb.append(e.getMessage());
                            v0.b.c("SmartPhoneTag_BatteryMonitorHelper", sb.toString());
                        }
                    } catch (FileNotFoundException e3) {
                        e = e3;
                        v0.b.c("SmartPhoneTag_BatteryMonitorHelper", "getGpuInfoByPath : " + e.getMessage());
                        Exists = bufferedReader;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            } catch (IOException e4) {
                                e = e4;
                                sb = new StringBuilder();
                                sb.append("getGpuInfoByPath : ");
                                sb.append(e.getMessage());
                                v0.b.c("SmartPhoneTag_BatteryMonitorHelper", sb.toString());
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                        v0.b.c("SmartPhoneTag_BatteryMonitorHelper", "getGpuInfoByPath : " + e.getMessage());
                        Exists = bufferedReader;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            } catch (IOException e6) {
                                e = e6;
                                sb = new StringBuilder();
                                sb.append("getGpuInfoByPath : ");
                                sb.append(e.getMessage());
                                v0.b.c("SmartPhoneTag_BatteryMonitorHelper", sb.toString());
                            }
                        }
                    }
                } catch (FileNotFoundException e7) {
                    e = e7;
                    bufferedReader = null;
                } catch (Exception e8) {
                    e = e8;
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (IOException e9) {
                            v0.b.c("SmartPhoneTag_BatteryMonitorHelper", "getGpuInfoByPath : " + e9.getMessage());
                        }
                    }
                    throw th;
                }
            }
            return line;
        } catch (Throwable th2) {
            th = th2;
            r3 = Exists;
        }
    }

    public static void g(JSONObject jSONObject) throws Throwable {
        c();
        h();
        d();
        try {
            jSONObject.put("pbChg", f3913b);
            jSONObject.put("pbCty", f3914c);
            jSONObject.put("pbVlg", f3915d);
            jSONObject.put("pbCrt", f3916e);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_BatteryMonitorHelper", "getBatteryInfoValue JSONException : " + e2.getMessage());
        }
        v0.b.a("SmartPhoneTag_BatteryMonitorHelper", "BatteryResult  mCharging : " + f3913b + ", mCapacity : " + f3914c + ", mVoltage : " + f3915d + ", mCurrent : " + f3916e);
    }

    public static int h() throws Throwable {
        String strF = f("/sys/class/power_supply/battery/voltage_now");
        if (strF == null || !strF.matches("[0-9]+")) {
            f3915d = -1;
        } else {
            f3915d = Integer.parseInt(strF) / 1000;
        }
        return f3915d;
    }

    public static void i(Context context) {
        if (f3912a == null) {
            f3912a = new a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            com.xiaomi.joyose.utils.f.a(context, f3912a, intentFilter);
        }
    }

    public static void j(Context context) {
        BroadcastReceiver broadcastReceiver = f3912a;
        if (broadcastReceiver != null) {
            context.unregisterReceiver(broadcastReceiver);
            f3912a = null;
        }
    }
}
