package com.xiaomi.joyose.smartop;

import a0.d;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.IBinder;
import com.xiaomi.joyose.JoyoseManagerNative;
import com.xiaomi.joyose.miwlc.MiWLCManager;
import com.xiaomi.joyose.predownload.c;
import com.xiaomi.joyose.smartop.gamebooster.control.k;
import com.xiaomi.joyose.smartop.gamebooster.control.n;
import com.xiaomi.joyose.smartop.smartp.e;
import com.xiaomi.joyose.utils.a0;
import com.xiaomi.joyose.utils.r;
import com.xiaomi.joyose.utils.v;
import com.xiaomi.joyose.utils.z;
import e.f;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import miui.app.IFreeformCallback;
import miui.app.MiuiFreeFormManager;
import y0.g;
import y0.h;

/* JADX INFO: loaded from: classes.dex */
public class SmartOpService extends Service {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f1192i = "SmartPhoneTag_" + SmartOpService.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f1193a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f1195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JoyoseManagerNative f1196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IntentFilter f1197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f1198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IFreeformCallback f1199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f1200h;

    public class a extends Binder {
        public a() {
        }

        @Override // android.os.Binder
        protected void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            SmartOpService.this.dump(fileDescriptor, printWriter, strArr);
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("cur_level", 0);
            v0.b.a(SmartOpService.f1192i, "has received thermal changed broadcast and the level is " + intExtra);
            d.e().u(intExtra);
        }
    }

    private void b() {
        try {
            v0.b.a(f1192i, "addJoyoseIntoServiceManager");
            Class<?> clsE = y0.d.e("android.os.ServiceManager", null);
            if (((IBinder) y0.d.f(clsE, "getService", String.class).invoke(null, "xiaomi.joyose")) == null) {
                y0.d.f(clsE, "addService", String.class, IBinder.class).invoke(null, "xiaomi.joyose", this.f1196d);
            }
        } catch (IllegalAccessException e2) {
            v0.b.c(f1192i, "IllegalAccessException" + e2.getMessage());
        } catch (IllegalArgumentException e3) {
            v0.b.c(f1192i, "IllegalArgumentException " + e3.getMessage());
        } catch (InvocationTargetException e4) {
            v0.b.c(f1192i, "InvocationTargetException" + e4.getMessage());
        } catch (Exception e5) {
            v0.b.c(f1192i, "Exception" + e5.getMessage());
        }
    }

    private void c() {
        int callingUid = Binder.getCallingUid();
        if (g.f4288c) {
            callingUid %= 100000;
        }
        if (callingUid > 10000) {
            throw new SecurityException("permision denied");
        }
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (this.f1194b.checkCallingOrSelfPermission("android.permission.DUMP") == 0) {
            if (!y0.b.f4285a) {
                c();
            }
            printWriter.println("---------DUMP SysbaseClService------------");
            this.f1195c.a(fileDescriptor, printWriter, strArr);
            return;
        }
        printWriter.println("Permission Denial: can't dump SmartOpService from pid=" + Binder.getCallingPid() + ", uid=" + Binder.getCallingUid() + " without permission android.permission.DUMP");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this).I(configuration.densityDpi);
        a0.a(this).d(configuration.orientation);
        com.xiaomi.joyose.enhance.a.p(this.f1194b).F(configuration);
        if (MiuiFreeFormManager.getMiuiFreeformVersion() == 2) {
            String miuiFreeformStackPackageName = MiuiFreeFormManager.getMiuiFreeformStackPackageName(this.f1194b);
            int miuiFreeformStackShowState = MiuiFreeFormManager.getMiuiFreeformStackShowState(this.f1194b);
            v0.b.d(f1192i, "FDST MIUI 12 Freeform package: " + miuiFreeformStackPackageName + " freeform state: " + miuiFreeformStackShowState);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = f1192i;
        v0.b.d(str, "SmartOpService onCreate Splite Rom 2.1.1");
        this.f1194b = getApplicationContext();
        if (v.e()) {
            MiWLCManager.j(this.f1194b);
        } else {
            v0.b.a(str, "SmartOpService onCreate not VendorX Mi-WLC!");
        }
        h.a(true);
        r0.a.c(this.f1194b);
        z.p(this.f1194b);
        this.f1195c = e.f(this.f1194b);
        this.f1196d = new JoyoseManagerNative(this.f1194b);
        b();
        IntentFilter intentFilter = new IntentFilter();
        this.f1197e = intentFilter;
        intentFilter.addAction("action_thermal_control_change");
        b bVar = new b();
        this.f1198f = bVar;
        com.xiaomi.joyose.utils.f.a(this, bVar, this.f1197e);
        e.e.f(this.f1194b).d(new e.h(getApplicationContext()));
        this.f1200h = f.k(this.f1194b);
        c.l(this);
        n.c(this.f1194b).m(this.f1194b);
        r.l(getApplicationContext());
        l0.a.h(this.f1194b);
        com.xiaomi.joyose.smartop.gamebooster.scenerecognize.b.h(this.f1194b).l();
        if (MiuiFreeFormManager.getMiuiFreeformVersion() == 3) {
            v0.b.d(str, "FST: 3...");
            IFreeformCallback.Stub stub = new IFreeformCallback.Stub() { // from class: com.xiaomi.joyose.smartop.SmartOpService.1
                @Override // miui.app.IFreeformCallback
                public void dispatchFreeFormStackModeChanged(int i2, MiuiFreeFormManager.MiuiFreeFormStackInfo miuiFreeFormStackInfo) {
                    if (com.xiaomi.joyose.enhance.a.p(SmartOpService.this.f1194b).y()) {
                        com.xiaomi.joyose.enhance.a.p(SmartOpService.this.f1194b).E(i2, miuiFreeFormStackInfo);
                    }
                    e0.a.j(SmartOpService.this.f1194b).p(i2, miuiFreeFormStackInfo);
                    String str2 = miuiFreeFormStackInfo.packageName;
                    if (i2 == 0) {
                        com.xiaomi.joyose.smartop.gamebooster.control.f.v(SmartOpService.this.f1194b).i(str2);
                        k.v(SmartOpService.this.f1194b).K(str2);
                        return;
                    }
                    if (i2 == 1) {
                        com.xiaomi.joyose.smartop.gamebooster.control.f.v(SmartOpService.this.f1194b).Q(str2);
                        return;
                    }
                    if (i2 == 2) {
                        com.xiaomi.joyose.smartop.gamebooster.control.f.v(SmartOpService.this.f1194b).M(str2);
                        com.xiaomi.joyose.smartop.gamebooster.control.f.v(SmartOpService.this.f1194b).Q(str2);
                    } else {
                        if (i2 == 3) {
                            com.xiaomi.joyose.smartop.gamebooster.control.f.v(SmartOpService.this.f1194b).M(str2);
                            return;
                        }
                        if (i2 == 4) {
                            com.xiaomi.joyose.smartop.gamebooster.control.f.v(SmartOpService.this.f1194b).O(str2);
                            com.xiaomi.joyose.smartop.gamebooster.control.f.v(SmartOpService.this.f1194b).i(str2);
                        } else {
                            if (i2 != 5) {
                                return;
                            }
                            com.xiaomi.joyose.smartop.gamebooster.control.f.v(SmartOpService.this.f1194b).O(str2);
                        }
                    }
                }
            };
            this.f1199g = stub;
            MiuiFreeFormManager.registerFreeformCallback(stub);
        }
        System.gc();
    }

    @Override // android.app.Service
    public void onDestroy() {
        unregisterReceiver(this.f1198f);
        if (MiuiFreeFormManager.getMiuiFreeformVersion() == 3) {
            MiuiFreeFormManager.unregisterFreeformCallback(this.f1199g);
        }
        f fVar = this.f1200h;
        if (fVar != null) {
            fVar.j();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        return 1;
    }
}
