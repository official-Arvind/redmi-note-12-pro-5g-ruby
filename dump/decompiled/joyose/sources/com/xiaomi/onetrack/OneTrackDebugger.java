package com.xiaomi.onetrack;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.xiaomi.onetrack.util.p;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class OneTrackDebugger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile OneTrackDebugger f1802a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1803b = "com.xiaomi.onetrack.otdebugger.FloatWindowService";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<Long, Configuration> f1804c = new ConcurrentHashMap<>();

    private OneTrackDebugger() {
    }

    public static OneTrackDebugger getInstance() {
        if (f1802a == null) {
            synchronized (OneTrackDebugger.class) {
                if (f1802a == null) {
                    f1802a = new OneTrackDebugger();
                }
            }
        }
        return f1802a;
    }

    public String getInstanceId() {
        return p.a().b();
    }

    public String getOaid(Context context) {
        return com.xiaomi.onetrack.util.oaid.a.a().a(context.getApplicationContext());
    }

    public ConcurrentHashMap<Long, Configuration> getSdkConfig() {
        return this.f1804c;
    }

    public void setSdkConfig(Configuration configuration) {
        this.f1804c.put(Long.valueOf(System.currentTimeMillis()), configuration);
    }

    public void startDebugger() {
        try {
            com.xiaomi.onetrack.f.a.b().startService(new Intent(com.xiaomi.onetrack.f.a.b(), Class.forName(f1803b)));
        } catch (Throwable th) {
            Log.d("startDebugger", th.getMessage());
        }
    }
}
