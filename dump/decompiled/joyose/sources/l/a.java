package l;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.enhance.e;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.utils.j;
import com.xiaomi.joyose.utils.q;
import com.xiaomi.joyose.utils.t;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import y0.g;

/* JADX INFO: loaded from: classes.dex */
public class a implements u0.a, e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f3229t = "SmartPhoneTag_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static a f3230u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f3232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l.b f3233c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f3238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f3239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private HandlerThread f3240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f3241k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f3247q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f3249s;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3234d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3235e = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3243m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3244n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3245o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3246p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Set<String> f3248r = new HashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f3242l = "";

    /* JADX INFO: renamed from: l.a$a, reason: collision with other inner class name */
    class HandlerC0032a extends Handler {
        public HandlerC0032a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                String str = (String) message.obj;
                int i2 = message.what;
                if (i2 == 1003) {
                    v0.b.a(a.f3229t, "do doEnhance " + str + ", isInCall: " + a.this.f3244n + ", highTemp: " + a.this.f3235e + ", powerSave: " + a.this.f3237g + ", cgame: " + a.this.f3243m + ", lowBattery: " + a.this.f3245o + ", smallWindow: " + a.this.f3246p);
                    v0.b.f(a.f3229t, "do doEnhance " + str + ", isInCall: " + a.this.f3244n + ", highTemp: " + a.this.f3235e + ", powerSave: " + a.this.f3237g + ", cgame: " + a.this.f3243m + ", lowBattery: " + a.this.f3245o + ", smallWindow: " + a.this.f3246p);
                    if (a.this.f3233c != null && a.this.isEnhanceOn(str) && !a.this.f3244n && !a.this.f3235e && !a.this.f3237g && !a.this.f3243m && !a.this.f3245o && !a.this.f3246p) {
                        a.this.f3233c.p(m.a.k(a.this.f3231a));
                        a.this.f3233c.i().c(str);
                    }
                } else if (i2 == 1004 && a.this.f3233c != null && a.this.f3233c.i() != null) {
                    a.this.f3233c.i().b(str);
                    a.this.f3233c.p(null);
                }
            } catch (Exception e2) {
                v0.b.c(a.f3229t, "Executor error: " + e2.getMessage());
            }
        }
    }

    class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            float fK;
            float fJ;
            String str = (String) message.obj;
            switch (message.what) {
                case 1000:
                    v0.b.a(a.f3229t, "MSG_UPDATE_TEMP");
                    if (a.this.f3233c != null) {
                        String strQ = z.p(a.this.f3231a).q();
                        if ("MGAME".equals(strQ)) {
                            fK = a.this.f3233c.e();
                            fJ = a.this.f3233c.d();
                        } else if (!"TGAME".equals(strQ)) {
                            v0.b.a(a.f3229t, "unknown mode! enhance return!");
                        } else {
                            fK = a.this.f3233c.k();
                            fJ = a.this.f3233c.j();
                        }
                        v0.b.a(a.f3229t, " threshold:" + fK + ", recoveryThreshold:" + fJ);
                        if (q.c(a.this.f3231a) > fK) {
                            if (!a.this.f3235e) {
                                v0.b.a(a.f3229t, str + " temperature is too high, stop enhance way");
                                v0.b.f(a.f3229t, str + " temperature is too high, stop enhance way");
                                a.this.f3235e = true;
                                a.this.x(str);
                            }
                        } else if ((q.c(a.this.f3231a) <= fJ || a.this.f3236f < fK) && a.this.f3235e) {
                            v0.b.a(a.f3229t, str + "temperature is normal, do enhance way");
                            v0.b.f(a.f3229t, str + "temperature is normal, do enhance way");
                            a.this.f3235e = false;
                            a.this.t(str);
                        }
                        a.this.f3236f = fK;
                        if (a.this.f3239i != null) {
                            a.this.f3239i.sendMessageDelayed(a.this.f3239i.obtainMessage(1000, str), 10000L);
                        }
                        break;
                    }
                    break;
                case 1001:
                    v0.b.a(a.f3229t, "MSG_UPDATE_POWER_SAVE");
                    if (a.this.f3233c != null && str.equals(a.this.f3233c.f())) {
                        if (!a.this.f3237g) {
                            v0.b.a(a.f3229t, str + "power save mode is disable");
                            v0.b.f(a.f3229t, str + "power save mode is disable");
                            a.this.t(str);
                        } else {
                            v0.b.a(a.f3229t, str + "power save mode is enable");
                            v0.b.f(a.f3229t, str + "power save mode is enable");
                            a.this.x(str);
                        }
                        break;
                    }
                    break;
                case 1002:
                    v0.b.a(a.f3229t, "MSG_UPDATE_TARGET_FPS_CHANGE");
                    int i2 = message.arg1;
                    if (a.this.f3233c != null && str.equals(a.this.f3233c.f())) {
                        List<Integer> listQ1 = a.this.f3232b.Q1(str);
                        if (listQ1 != null && !listQ1.contains(Integer.valueOf(i2))) {
                            v0.b.a(a.f3229t, str + " use V2 targetfps logic, changed target fps but does meet");
                            v0.b.f(a.f3229t, str + " use V2 targetfps logic, changed target fps but does meet");
                            a.this.x(str);
                        } else if (l.d.a(a.this.f3231a, a.this.f3233c) > i2) {
                            v0.b.a(a.f3229t, str + " fps does not meet the requirements");
                            v0.b.f(a.f3229t, str + " fps does not meet the requirements");
                            a.this.x(str);
                        } else {
                            v0.b.a(a.f3229t, str + " fps meets the requirements");
                            v0.b.f(a.f3229t, str + " fps meets the requirements");
                            a.this.t(str);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            action.hashCode();
            if (!action.equals("android.intent.action.BATTERY_CHANGED")) {
                if (!action.equals("com.miui.fullscreen_state_change")) {
                    v0.b.c(a.f3229t, "unknown action");
                    return;
                } else {
                    if ("taskSnapshot".equals(intent.getStringExtra("state"))) {
                        v0.b.a(a.f3229t, "FreeForm to quickly stop ");
                        a aVar = a.this;
                        aVar.x(aVar.f3242l);
                        return;
                    }
                    return;
                }
            }
            boolean z2 = ((int) (((float) (intent.getIntExtra("level", -1) * 100)) / ((float) intent.getIntExtra("scale", -1)))) <= a.this.f3232b.V1();
            if (z2 == a.this.f3245o) {
                return;
            }
            a.this.f3245o = z2;
            if (z2) {
                v0.b.a(a.f3229t, "in low battery, stop Enhance...");
                v0.b.f(a.f3229t, "in low battery, stop Enhance...");
                a aVar2 = a.this;
                aVar2.x(aVar2.f3242l);
                return;
            }
            v0.b.a(a.f3229t, "not in low battery, do Enhance...");
            v0.b.f(a.f3229t, "not in low battery, do Enhance...");
            a aVar3 = a.this;
            aVar3.t(aVar3.f3242l);
        }
    }

    class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3253a;

        public d(Context context) {
            super(new Handler(Looper.getMainLooper()));
            this.f3253a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
            a.this.f3237g = Settings.System.getInt(this.f3253a.getContentResolver(), "POWER_SAVE_MODE_OPEN", 0) != 0;
            v0.b.a(a.f3229t, "PowerSaveMode: " + a.this.f3237g);
            if (a.this.f3239i != null) {
                a.this.f3239i.sendMessageDelayed(a.this.f3239i.obtainMessage(1001, f.v(this.f3253a).q()), 200L);
            }
        }
    }

    private a(Context context) {
        this.f3231a = context;
        this.f3232b = b0.r2(context);
        HandlerThread handlerThread = new HandlerThread(f3229t + "Executor");
        handlerThread.start();
        this.f3241k = new HandlerC0032a(handlerThread.getLooper());
        this.f3249s = com.xiaomi.joyose.enhance.a.p(this.f3231a).o() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str) {
        this.f3233c = this.f3232b.W1().get(str);
        this.f3234d = 1;
        this.f3241k.obtainMessage(1003, str).sendToTarget();
    }

    public static a u(Context context) {
        if (f3230u == null) {
            synchronized (a.class) {
                if (f3230u == null) {
                    f3230u = new a(context);
                }
            }
        }
        return f3230u;
    }

    private void v() {
        f.v(this.f3231a).J(this);
        if (this.f3238h == null) {
            this.f3238h = new d(this.f3231a);
        }
        this.f3237g = Settings.System.getInt(this.f3231a.getContentResolver(), "POWER_SAVE_MODE_OPEN", 0) != 0;
        this.f3231a.getContentResolver().registerContentObserver(Settings.System.getUriFor("POWER_SAVE_MODE_OPEN"), true, this.f3238h);
        if (this.f3247q == null) {
            this.f3247q = new c();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.miui.fullscreen_state_change");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        com.xiaomi.joyose.utils.f.a(this.f3231a, this.f3247q, intentFilter);
    }

    private void w(String str) {
        HandlerThread handlerThread = this.f3240j;
        if (handlerThread == null || !handlerThread.isAlive()) {
            if (this.f3240j == null) {
                HandlerThread handlerThread2 = new HandlerThread(f3229t);
                this.f3240j = handlerThread2;
                handlerThread2.start();
            }
            if (this.f3239i == null) {
                this.f3239i = new b(this.f3240j.getLooper());
            }
            Handler handler = this.f3239i;
            handler.sendMessage(Message.obtain(handler, 1000, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(String str) {
        v0.b.a(f3229t, "stop doEnhance " + str);
        this.f3234d = 0;
        this.f3241k.obtainMessage(1004, str).sendToTarget();
    }

    private void y() {
        Handler handler = this.f3239i;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1000)) {
            this.f3239i.removeMessages(1000);
        }
        if (this.f3239i.hasMessages(1001)) {
            this.f3239i.removeMessages(1001);
        }
        if (this.f3239i.hasMessages(1002)) {
            this.f3239i.removeMessages(1002);
        }
        this.f3239i = null;
        HandlerThread handlerThread = this.f3240j;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.f3240j.quit();
        this.f3240j = null;
    }

    private void z() {
        f.v(this.f3231a).V(this);
        if (this.f3238h != null) {
            this.f3231a.getContentResolver().unregisterContentObserver(this.f3238h);
            this.f3238h = null;
        }
        c cVar = this.f3247q;
        if (cVar != null) {
            this.f3231a.unregisterReceiver(cVar);
            this.f3247q = null;
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean checkIfSupportFrameInsert(String str) {
        return this.f3232b.W1().containsKey(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump EnhanceContext start======================");
        if (v0.b.e()) {
            Iterator<Map.Entry<String, l.b>> it = this.f3232b.W1().entrySet().iterator();
            while (it.hasNext()) {
                printWriter.write(it.next().getValue().toString());
            }
        }
        printWriter.println(this.f3235e + " " + this.f3237g + " " + this.f3243m + " " + this.f3244n + " " + this.f3245o + " " + this.f3246p + " " + this.f3234d);
        printWriter.println("===================dump EnhanceContext end======================");
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceActionKeyIndex(String str) {
        return isFrameInsertWorking(str) ? 1 : 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceDynamicFps(String str) {
        Map<String, l.b> mapW1 = this.f3232b.W1();
        if (mapW1.containsKey(str)) {
            return l.d.a(this.f3231a, mapW1.get(str));
        }
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceStatus(String str) {
        if (!this.f3249s) {
            return 1;
        }
        return x.c(this.f3231a, "frc_enhance_status_" + str, 0);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int[] getPictureEnhanceSupportType(String str) {
        return this.f3232b.W1().get(str) == null ? new int[2] : new int[]{1};
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isContainsFrameInsert(String str) {
        return isFrameInsertWorking(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isEnhanceOn(String str) {
        return x.b(this.f3231a, "frc_switch_" + str, false);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isFrameInsertWorking(String str) {
        l.b bVar = this.f3232b.W1().get(str);
        return (bVar == null || this.f3235e || this.f3237g || this.f3244n || this.f3243m || this.f3245o || this.f3246p || !isEnhanceOn(str) || bVar.h() != 1) ? false : true;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int isSupportEnhance(String str) {
        if (t.a() == g.f4287b) {
            return getEnhanceDynamicFps(str);
        }
        v0.b.d(f3229t, "current user is not owner, return");
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isSupportSuperResolutionWithFrameInsert(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyCGame(boolean z2) {
        v0.b.a(f3229t, "notifyCGame: " + z2);
        if (this.f3243m == z2) {
            return;
        }
        this.f3243m = z2;
        if (isEnhanceOn(this.f3242l)) {
            if (z2) {
                x(this.f3242l);
            } else {
                t(this.f3242l);
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyPackageChange(String str, String str2) throws Throwable {
        this.f3242l = str;
        if (this.f3232b.W1().containsKey(str)) {
            j.l("/data/system/mcd/fi", new String[]{str}, false);
        }
        if (isEnhanceOn(str2)) {
            y();
            z();
            x(str2);
        }
        if (isEnhanceOn(str)) {
            v();
            w(str);
            t(str);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onGameInSmallWindow(String str, int i2) {
        if (i2 != 1) {
            this.f3248r.remove(str);
            if (this.f3248r.isEmpty()) {
                v0.b.a(f3229t, "small window closed, restore enhance");
                this.f3246p = false;
                t(this.f3242l);
                return;
            }
            return;
        }
        this.f3248r.add(str);
        this.f3246p = true;
        v0.b.a(f3229t, Arrays.toString(this.f3248r.toArray()) + " in small window, stop enhance");
        x(this.f3242l);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onTGPAParamsUpdate(String str, Object obj) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOff(String str) {
        v0.b.a(f3229t, "screenOff");
        if (y0.f.d("persist.sys.muiltdisplay_type", 0) == 2) {
            return;
        }
        y();
        z();
        x(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOn(String str) {
        v0.b.a(f3229t, "screenOn");
        if (y0.f.d("persist.sys.muiltdisplay_type", 0) == 2) {
            return;
        }
        v();
        w(str);
        t(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceOn(String str, boolean z2) {
        if (this.f3232b.W1().containsKey(str)) {
            x.n(this.f3231a, "frc_switch_" + str, z2);
            if (z2) {
                v();
                w(str);
                t(str);
            } else {
                y();
                z();
                x(str);
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceStatus(String str, int i2) {
        v0.b.a(f3229t, "setEnhanceStatus");
        if (this.f3249s) {
            x.o(this.f3231a, "frc_enhance_status_" + str, i2);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setPerformancePolicy(String str, int i2) {
    }

    @Override // u0.a
    public void sharedPreferencesUpdate(SharedPreferences sharedPreferences, String str) {
        if (this.f3242l == null) {
            return;
        }
        if (!str.equals("CALCULATE_TARGET_FPS_" + this.f3242l)) {
            if (!str.equals("TARGET_FPS_" + this.f3242l)) {
                return;
            }
        }
        l.b bVar = this.f3232b.W1().get(this.f3242l);
        if (bVar == null) {
            return;
        }
        int iB = q.b(this.f3231a, bVar.f());
        if (this.f3239i != null) {
            Message message = new Message();
            message.what = 1002;
            message.obj = this.f3242l;
            message.arg1 = iB;
            this.f3239i.sendMessage(message);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void updateThermalConfig(String str) {
    }
}
