package com.xiaomi.joyose;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.joyose.smartop.SmartOpService;
import com.xiaomi.joyose.smartop.gamebooster.control.n;
import com.xiaomi.teg.config.CloudConfig;
import v.a;
import y0.e;
import y0.g;

/* JADX INFO: loaded from: classes.dex */
public class JoyoseApplication extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f1009a;

    public static Context a() {
        return f1009a;
    }

    private void b() {
        if (e.a("xiaomi.joyose") != null) {
            return;
        }
        CloudConfig.init(getApplicationContext());
        CloudConfig.setNetworkAccessEnabled(false);
        a.d(getApplicationContext());
        Intent intent = new Intent(this, (Class<?>) SmartOpService.class);
        intent.setAction("android.intent.action.MAIN");
        startService(intent);
    }

    @Override // android.app.Application
    public void onCreate() throws Throwable {
        super.onCreate();
        if (g.f4287b != g.e()) {
            return;
        }
        b();
        f1009a = getApplicationContext();
        n.c(this).g();
    }
}
