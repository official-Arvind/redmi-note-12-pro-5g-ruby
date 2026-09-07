package com.xiaomi.teg.config;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class CloudConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f2740a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f2741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Executor f2742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList<ConfigObserver> f2743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Handler f2744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static HashMap<String, com.xiaomi.teg.config.b.a> f2745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static BroadcastReceiver f2746g;

    public interface ConfigObserver {
        void onChanged();
    }

    private static void f() {
        f2742c.execute(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g() {
        f2745f = com.xiaomi.teg.config.b.d.a().b();
        f2744e.post(new d());
    }

    public static boolean getBoolean(String str, String str2, boolean z2) {
        i();
        if (f2745f.containsKey(str)) {
            try {
                return f2745f.get(str).f2754b.getBoolean(str2);
            } catch (JSONException e2) {
                com.xiaomi.teg.config.c.e.e(e2.getMessage());
            }
        }
        return z2;
    }

    public static List<String> getDataLists(String str) {
        ArrayList<String> arrayList;
        i();
        if (!f2745f.containsKey(str) || (arrayList = f2745f.get(str).f2753a) == null) {
            return null;
        }
        return (List) arrayList.clone();
    }

    public static double getDouble(String str, String str2, double d2) {
        i();
        if (f2745f.containsKey(str)) {
            try {
                return f2745f.get(str).f2754b.getDouble(str2);
            } catch (JSONException e2) {
                com.xiaomi.teg.config.c.e.e(e2.getMessage());
            }
        }
        return d2;
    }

    public static int getInt(String str, String str2, int i2) {
        i();
        if (f2745f.containsKey(str)) {
            try {
                return f2745f.get(str).f2754b.getInt(str2);
            } catch (JSONException e2) {
                com.xiaomi.teg.config.c.e.e(e2.getMessage());
            }
        }
        return i2;
    }

    public static long getLong(String str, String str2, long j2) {
        i();
        if (f2745f.containsKey(str)) {
            try {
                return f2745f.get(str).f2754b.getLong(str2);
            } catch (JSONException e2) {
                com.xiaomi.teg.config.c.e.e(e2.getMessage());
            }
        }
        return j2;
    }

    public static String getString(String str, String str2, String str3) {
        i();
        if (f2745f.containsKey(str)) {
            try {
                return f2745f.get(str).f2754b.getString(str2);
            } catch (JSONException e2) {
                com.xiaomi.teg.config.c.e.e(e2.getMessage());
            }
        }
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h() {
        f2744e.removeMessages(1);
        long jC = com.xiaomi.teg.config.c.f.c();
        long jB = ((long) (com.xiaomi.teg.config.c.f.b() * 60)) * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (com.xiaomi.teg.config.c.e.a()) {
            com.xiaomi.teg.config.c.e.c("check: lastUpdate " + jC + " current " + jCurrentTimeMillis + " interval " + jB);
        }
        if (jCurrentTimeMillis - jC <= jB) {
            f2744e.sendEmptyMessageDelayed(1, (jC + jB) - jCurrentTimeMillis);
            return;
        }
        if (com.xiaomi.teg.config.c.f.d()) {
            if (com.xiaomi.teg.config.c.a.i()) {
                f();
            } else if (f2746g == null) {
                Context contextA = g.a();
                IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                e eVar = new e();
                f2746g = eVar;
                contextA.registerReceiver(eVar, intentFilter);
            }
        }
        f2744e.sendEmptyMessageDelayed(1, jB);
    }

    private static void i() {
        if (!f2741b) {
            throw new IllegalArgumentException("Config sdk must init first!");
        }
    }

    public static void init(Context context) {
        init(context, null);
    }

    public static void registerObserver(ConfigObserver configObserver) {
        i();
        if (configObserver == null) {
            return;
        }
        synchronized (f2743d) {
            if (f2743d.contains(configObserver)) {
                return;
            }
            f2743d.add(configObserver);
        }
    }

    public static void setIsInternationalVersion(boolean z2) {
        i();
        if (com.xiaomi.teg.config.c.a.g()) {
            return;
        }
        com.xiaomi.teg.config.c.f.c(z2);
    }

    public static void setNetworkAccessEnabled(boolean z2) {
        i();
        com.xiaomi.teg.config.c.f.a(z2);
        if (z2) {
            f2744e.sendEmptyMessage(1);
        }
    }

    public static void setStagingModeEnabled(boolean z2) {
        i();
        com.xiaomi.teg.config.c.f.b(z2);
        com.xiaomi.teg.config.c.e.a(z2);
    }

    public static void setUpdateInterval(int i2) {
        i();
        com.xiaomi.teg.config.c.e.c("set update interval " + i2);
        if (i2 < 15 || i2 > 1440) {
            return;
        }
        com.xiaomi.teg.config.c.f.a(i2);
        f2744e.sendEmptyMessage(1);
    }

    public static void unregisterObserver(ConfigObserver configObserver) {
        i();
        if (configObserver == null) {
            return;
        }
        synchronized (f2743d) {
            f2743d.remove(configObserver);
        }
    }

    public static void updateData() {
        i();
        f();
    }

    public static void init(Context context, String str) {
        if (f2741b) {
            return;
        }
        f2741b = true;
        g.a(context, str);
        com.xiaomi.teg.config.c.f.a();
        f2742c = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        f2743d = new ArrayList<>();
        f2744e = new a(Looper.getMainLooper());
        f2745f = new HashMap<>(1);
        f2742c.execute(new b());
        f2744e.sendEmptyMessageAtTime(1, 3000L);
    }
}
