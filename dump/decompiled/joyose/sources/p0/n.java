package p0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import miui.os.Build;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static n f3704o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f3705p = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w f3706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f3707b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f3711f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f3714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f3715j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f3716k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3717l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3718m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3719n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, List<u>> f3708c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f3709d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HandlerThread f3710e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3712g = 1;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            int i2 = message.what;
            if (i2 == 1) {
                v0.b.a("SmartPhoneTag_GameMonitorController", "MSG_COLLECT_FRAME_INFO");
                synchronized (n.f3705p) {
                    if (n.this.f3719n) {
                        n.this.f3709d.sendMessageDelayed(n.this.f3709d.obtainMessage(1), ((long) n.this.f3712g) * 1000);
                        JSONObject jSONObjectH = n.this.f3706a.h();
                        n.this.f3707b.a(jSONObjectH, n.this.f3712g);
                        if (n.this.f3717l) {
                            for (String str : n.this.f3708c.keySet()) {
                                try {
                                    if (jSONObjectH.has(str)) {
                                        Object obj = jSONObjectH.get(str);
                                        Iterator it = ((List) n.this.f3708c.get(str)).iterator();
                                        while (it.hasNext()) {
                                            ((u) it.next()).a(str, obj);
                                        }
                                    }
                                } catch (JSONException e2) {
                                    v0.b.c("SmartPhoneTag_GameMonitorController", "JSONException e : " + e2.getMessage());
                                }
                            }
                        }
                    }
                }
                return;
            }
            if (i2 == 2) {
                n.this.D();
                return;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
                n.this.f3706a.j();
                return;
            }
            if (n.this.v()) {
                ActivityManager activityManager = (ActivityManager) n.this.f3711f.getSystemService("activity");
                ArrayList arrayList = new ArrayList();
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                synchronized (n.f3705p) {
                    if (n.this.f3715j == null) {
                        return;
                    }
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                        if (runningAppProcessInfo.processName.startsWith(n.this.f3715j)) {
                            arrayList.add(Integer.valueOf(runningAppProcessInfo.pid));
                            n.this.f3713h = runningAppProcessInfo.uid;
                        }
                    }
                    n.this.f3714i = new int[arrayList.size()];
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        n.this.f3714i[i3] = ((Integer) arrayList.get(i3)).intValue();
                    }
                }
            }
            n.this.f3706a.k(n.this.f3715j, n.this.f3713h, n.this.f3714i);
            n.this.f3709d.sendMessageDelayed(n.this.f3709d.obtainMessage(1), ((long) n.this.f3712g) * 1000);
        }
    }

    private n(Context context) {
        v0.b.a("SmartPhoneTag_GameMonitorController", "GameBoosterMonitor");
        this.f3711f = context;
        this.f3706a = new w(context);
        this.f3707b = new m(this.f3711f);
    }

    private void A() throws Throwable {
        if (this.f3710e != null) {
            if (this.f3709d.hasMessages(2)) {
                this.f3709d.removeMessages(2);
                D();
            }
            this.f3710e.quit();
            this.f3710e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.text.DateFormat, java.text.SimpleDateFormat] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.Date] */
    public void D() throws Throwable {
        JSONArray jSONArray;
        String str;
        ?? r15;
        Throwable th;
        ?? date;
        FileWriter fileWriter;
        IOException iOException;
        StringBuilder sb;
        String str2 = "uploadAnalyticsData IOException : ";
        String str3 = "SmartPhoneTag_GameMonitorController";
        if (!this.f3718m) {
            v0.b.a("SmartPhoneTag_GameMonitorController", "uploadAnalyticsData mAnalyticsEnable false, return");
            return;
        }
        v0.b.a("SmartPhoneTag_GameMonitorController", "uploadAnalyticsData");
        JSONObject jSONObjectI = this.f3706a.i();
        JSONArray jSONArrayC = this.f3707b.c();
        if (jSONObjectI == null || jSONArrayC == null) {
            return;
        }
        String strR = r();
        v0.b.a("SmartPhoneTag_GameMonitorController", "dt : 3");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("model : ");
        String str4 = Build.PRODUCT;
        sb2.append(str4);
        v0.b.a("SmartPhoneTag_GameMonitorController", sb2.toString());
        v0.b.a("SmartPhoneTag_GameMonitorController", "rom : " + android.os.Build.VERSION.INCREMENTAL);
        v0.b.a("SmartPhoneTag_GameMonitorController", "sdk : " + strR);
        v0.b.a("SmartPhoneTag_GameMonitorController", "pkg : " + this.f3715j);
        v0.b.a("SmartPhoneTag_GameMonitorController", "head : " + jSONObjectI);
        v0.b.a("SmartPhoneTag_GameMonitorController", "body : " + jSONArrayC);
        if (v0.b.e()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("dt", "3");
                jSONObject.put("model", str4);
                jSONObject.put("rom", android.os.Build.VERSION.INCREMENTAL);
                jSONObject.put("sdk", r());
                jSONObject.put("pkg", this.f3715j);
                jSONObject.put("head", jSONObjectI);
                jSONObject.put("body", jSONArrayC);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            v0.b.a("SmartPhoneTag_GameMonitorController", "Data Bytes Length : " + jSONObject.toString().getBytes().length);
            v0.b.a("SmartPhoneTag_GameMonitorController", "" + jSONObject.toString());
            ?? simpleDateFormat = new SimpleDateFormat("yyMMdd-HH:mm");
            str = "body";
            StringBuilder sb3 = new StringBuilder();
            JSONArray jSONArray2 = jSONArrayC;
            sb3.append("/sdcard/Download/GameMonitorData_");
            date = new Date();
            sb3.append(simpleDateFormat.format(date));
            sb3.append(".txt");
            try {
                try {
                    fileWriter = new FileWriter(new File(sb3.toString()), false);
                    try {
                        fileWriter.write(jSONObject.toString());
                        try {
                            fileWriter.close();
                            date = fileWriter;
                            jSONArray = jSONArray2;
                        } catch (IOException e3) {
                            iOException = e3;
                            sb = new StringBuilder();
                            sb.append("uploadAnalyticsData IOException : ");
                            sb.append(iOException.getMessage());
                            v0.b.a("SmartPhoneTag_GameMonitorController", sb.toString());
                            date = iOException;
                            jSONArray = jSONArray2;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        e.printStackTrace();
                        date = fileWriter;
                        jSONArray = jSONArray2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                                date = fileWriter;
                                jSONArray = jSONArray2;
                            } catch (IOException e5) {
                                iOException = e5;
                                sb = new StringBuilder();
                                sb.append("uploadAnalyticsData IOException : ");
                                sb.append(iOException.getMessage());
                                v0.b.a("SmartPhoneTag_GameMonitorController", sb.toString());
                                date = iOException;
                                jSONArray = jSONArray2;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r15 = date;
                    if (r15 != 0) {
                        throw th;
                    }
                    try {
                        r15.close();
                        throw th;
                    } catch (IOException e6) {
                        v0.b.a(str3, str2 + e6.getMessage());
                        throw th;
                    }
                }
            } catch (IOException e7) {
                e = e7;
                fileWriter = null;
            } catch (Throwable th3) {
                th = th3;
                r15 = 0;
                if (r15 != 0) {
                    throw th;
                }
                r15.close();
                throw th;
            }
        } else {
            jSONArray = jSONArrayC;
            str = "body";
            date = jSONArrayC;
        }
        HashMap map = new HashMap();
        map.put("dt", "3");
        map.put("model", Build.PRODUCT);
        map.put("rom", android.os.Build.VERSION.INCREMENTAL);
        map.put("sdk", r());
        map.put("pkg", this.f3715j);
        map.put("head", jSONObjectI.toString());
        str3 = str;
        map.put(str3, jSONArray.toString());
        this.f3706a.f();
        this.f3707b.b();
        str2 = null;
        this.f3715j = null;
        this.f3714i = null;
    }

    private String r() {
        try {
            PackageInfo packageInfo = this.f3711f.getPackageManager().getPackageInfo(this.f3711f.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "";
        } catch (PackageManager.NameNotFoundException e2) {
            v0.b.c("SmartPhoneTag_GameMonitorController", "getAppCurrentVersionName e : " + e2.getMessage());
            return "";
        }
    }

    public static n u(Context context) {
        if (f3704o == null) {
            f3704o = new n(context);
        }
        return f3704o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v() {
        int[] iArr = this.f3714i;
        if (iArr == null || iArr.length == 0) {
            return true;
        }
        for (int i2 : iArr) {
            if (!new File("/proc/" + i2).exists()) {
                return true;
            }
        }
        return false;
    }

    private void y() {
        HandlerThread handlerThread = this.f3710e;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a("SmartPhoneTag_GameMonitorController", "startWorkingThread thread is alive, return");
            return;
        }
        HandlerThread handlerThread2 = new HandlerThread("gameboost_monitor_thread");
        this.f3710e = handlerThread2;
        handlerThread2.start();
        this.f3709d = new a(this.f3710e.getLooper());
    }

    public void B(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strJ1 = b0.r2(this.f3711f).j1();
            if (strJ1 != null && !strJ1.equalsIgnoreCase(this.f3716k)) {
                z(5, true);
            }
            this.f3716k = strJ1;
            v0.b.a("SmartPhoneTag_GameMonitorController", "mCloudVersion : " + this.f3716k);
            this.f3717l = jSONObject.optBoolean("monitor_enable", false);
            boolean zOptBoolean = jSONObject.optBoolean("analytics_enable", false);
            this.f3718m = zOptBoolean;
            this.f3707b.e(zOptBoolean);
            if (this.f3717l || this.f3718m) {
                y();
            } else {
                z(5, false);
                A();
            }
            v0.b.a("SmartPhoneTag_GameMonitorController", "mMonitorEnable : " + this.f3717l + ", mAnalyticsEnable : " + this.f3718m);
            if (jSONObject.has("monitor_data")) {
                JSONArray jSONArray = jSONObject.getJSONArray("monitor_data");
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(jSONArray.getString(i2));
                }
                this.f3706a.l(arrayList);
            } else {
                this.f3706a.l(null);
            }
            if (jSONObject.has("default_interval")) {
                this.f3712g = jSONObject.getInt("default_interval");
            }
            v0.b.a("SmartPhoneTag_GameMonitorController", "mDefaultInterval : " + this.f3712g);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_GameMonitorController", "update JSONException e : " + e2.getMessage());
        }
    }

    public void C(String str, Object obj) {
        this.f3706a.m(str, obj);
    }

    public void q(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump GameBoosterController info======================");
        printWriter.println("mMonitorEnable is " + this.f3717l);
        printWriter.println("mAnalyticsEnable is " + this.f3718m);
        printWriter.println("mDefaultInterval is " + this.f3712g);
    }

    public Object s(String str) {
        return this.f3706a.g(str);
    }

    public boolean t() {
        return this.f3717l || this.f3718m;
    }

    public void w(int i2) {
        v0.b.a("SmartPhoneTag_GameMonitorController", "onGameSceneIdChanged sceneid : " + i2);
        if (this.f3719n) {
            synchronized (f3705p) {
                if (this.f3719n) {
                    this.f3707b.d((String) this.f3706a.g("15"), i2, this.f3712g);
                }
            }
        }
    }

    public void x(String str) {
        if (str == null || this.f3710e == null) {
            return;
        }
        v0.b.a("SmartPhoneTag_GameMonitorController", "startCollectGameInfo pkgName : " + str);
        String str2 = this.f3715j;
        if (str2 != null && !str2.equalsIgnoreCase(str)) {
            z(4, true);
        }
        this.f3715j = str;
        if (this.f3719n) {
            return;
        }
        synchronized (f3705p) {
            this.f3719n = true;
        }
        if (this.f3709d.hasMessages(2)) {
            this.f3709d.removeMessages(2);
        }
        Message messageObtainMessage = this.f3709d.obtainMessage(3);
        if (v()) {
            this.f3709d.sendMessageDelayed(messageObtainMessage, 2000L);
        } else {
            this.f3709d.sendMessage(messageObtainMessage);
        }
    }

    public void z(int i2, boolean z2) {
        v0.b.a("SmartPhoneTag_GameMonitorController", "stopCollectGameInfo");
        if (this.f3710e != null && this.f3719n) {
            synchronized (f3705p) {
                if (this.f3709d.hasMessages(1)) {
                    this.f3709d.removeMessages(1);
                }
                this.f3719n = false;
                this.f3707b.f((String) this.f3706a.g("15"), i2);
                this.f3709d.sendMessage(this.f3709d.obtainMessage(4));
                if (z2) {
                    D();
                } else {
                    this.f3709d.sendMessageDelayed(this.f3709d.obtainMessage(2), 600000L);
                }
            }
        }
    }
}
