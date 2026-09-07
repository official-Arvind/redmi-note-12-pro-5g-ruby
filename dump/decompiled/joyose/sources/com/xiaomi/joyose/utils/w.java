package com.xiaomi.joyose.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.miui.powerkeeper.IPowerKeeper;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile w f1710d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IPowerKeeper f1711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ServiceConnection f1713c = new a();

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                w.this.f1711a = IPowerKeeper.Stub.asInterface(iBinder);
            } catch (Exception e2) {
                v0.b.c("PowerKeeperUtil", "onServiceConnected fail : " + e2.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            w.this.f1711a = null;
            v0.b.a("PowerKeeperUtil", "onServiceDisconnected");
        }
    }

    private w(Context context) {
        this.f1712b = context;
    }

    public static w c(Context context) {
        if (f1710d == null) {
            synchronized (w.class) {
                if (f1710d == null) {
                    f1710d = new w(context);
                }
            }
        }
        return f1710d;
    }

    public void b() {
        v0.b.a("PowerKeeperUtil", "bindPowerKeeperBackgroundService");
        Intent intent = new Intent();
        intent.setClassName("com.miui.powerkeeper", "com.miui.powerkeeper.PowerKeeperBackgroundService");
        this.f1712b.bindService(intent, this.f1713c, 1);
    }

    public boolean d(String str) {
        boolean zIsSupportVideoEnhancePkg = false;
        try {
            zIsSupportVideoEnhancePkg = this.f1711a.isSupportVideoEnhancePkg(str);
            v0.b.a("PowerKeeperUtil", "bind successful, package:" + str + " res: " + zIsSupportVideoEnhancePkg);
            return zIsSupportVideoEnhancePkg;
        } catch (Exception e2) {
            v0.b.c("PowerKeeperUtil", e2.getMessage());
            return zIsSupportVideoEnhancePkg;
        }
    }

    public void e() {
        this.f1712b.unbindService(this.f1713c);
    }
}
