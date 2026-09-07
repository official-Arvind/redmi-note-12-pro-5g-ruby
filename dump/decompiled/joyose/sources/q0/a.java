package q0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static c f3900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static BatteryManager f3901j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f3906b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f3907c = new RunnableC0040a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<Float> f3908d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Float> f3909e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<Float> f3910f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f3898g = "SmartPhoneTag_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f3899h = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f3902k = 1000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f3903l = 4.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static b f3904m = null;

    /* JADX INFO: renamed from: q0.a$a, reason: collision with other inner class name */
    class RunnableC0040a implements Runnable {
        RunnableC0040a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.j();
            a.f3900i.postDelayed(this, 1000L);
        }
    }

    static class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                a.f3903l = intent.getIntExtra("voltage", -1) / 1000.0f;
            }
        }
    }

    static class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }
    }

    private a(Context context) {
        this.f3905a = context;
        f3900i = new c(y0.a.a().getLooper());
    }

    private void d() {
        if (this.f3908d.isEmpty() || this.f3909e.isEmpty()) {
            return;
        }
        Iterator<Float> it = this.f3909e.iterator();
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        while (it.hasNext()) {
            fFloatValue2 += it.next().floatValue();
        }
        float size = fFloatValue2 / this.f3909e.size();
        Iterator<Float> it2 = this.f3908d.iterator();
        while (it2.hasNext()) {
            fFloatValue += it2.next().floatValue();
        }
        float size2 = fFloatValue / this.f3908d.size();
        this.f3906b = size2;
        v0.b.d(f3898g, "ap " + size2 + " am " + size);
        this.f3908d.clear();
        this.f3909e.clear();
    }

    private static IntentFilter f() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        return intentFilter;
    }

    public static a g(Context context) {
        if (f3899h == null) {
            f3899h = new a(context);
        }
        return f3899h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        float longProperty;
        if (f3901j == null) {
            v0.b.c(f3898g, "BatteryManager is null, skipping updatePower");
            return;
        }
        if (this.f3908d.size() >= 1800) {
            return;
        }
        float fFloatValue = 0.0f;
        try {
            longProperty = f3901j.getLongProperty(2);
        } catch (Exception e2) {
            v0.b.c(f3898g, "Failed to get battery current" + e2.getMessage());
            longProperty = 0.0f;
        }
        float fAbs = Math.abs(longProperty / f3902k);
        float f2 = f3903l * fAbs;
        this.f3908d.add(Float.valueOf(f2));
        this.f3909e.add(Float.valueOf(fAbs));
        if (this.f3910f.size() < 10) {
            this.f3910f.add(Float.valueOf(f2));
            return;
        }
        Iterator<Float> it = this.f3910f.iterator();
        while (it.hasNext()) {
            fFloatValue += it.next().floatValue();
        }
        float f3 = fFloatValue / 10.0f;
        if (f3 / f3903l > 2000.0f && b0.r2(this.f3905a).y4()) {
            o.g(this.f3905a).i(f3);
        }
        v0.b.d(f3898g, "EP " + f3);
        this.f3910f.clear();
    }

    public float e() {
        return this.f3906b;
    }

    public void h(Context context) {
        v0.b.d(f3898g, "start Ba");
        if (f3904m == null || f3901j == null) {
            f3901j = (BatteryManager) context.getSystemService("batterymanager");
            f3904m = new b();
            if (Build.VERSION.SDK_INT >= 26) {
                com.xiaomi.joyose.utils.f.a(context, f3904m, f());
            }
        }
        f3900i.post(this.f3907c);
    }

    public void i(Context context) {
        v0.b.d(f3898g, "Stop Ba");
        b bVar = f3904m;
        if (bVar != null) {
            context.unregisterReceiver(bVar);
            f3901j = null;
            f3904m = null;
        }
        d();
        f3900i.removeCallbacks(this.f3907c);
    }
}
