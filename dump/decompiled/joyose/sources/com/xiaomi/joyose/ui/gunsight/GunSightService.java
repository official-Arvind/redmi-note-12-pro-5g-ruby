package com.xiaomi.joyose.ui.gunsight;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.view.WindowManager;
import com.xiaomi.joyose.IJoyoseInterface;
import com.xiaomi.joyose.IMiGameBoosterCallback;
import com.xiaomi.joyose.securitycenter.IGunSightInterface;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import y0.d;
import y0.e;

/* JADX INFO: loaded from: classes.dex */
public class GunSightService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WindowManager f1581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.xiaomi.joyose.ui.gunsight.b f1582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WindowManager.LayoutParams f1583c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1592l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Context f1593m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IJoyoseInterface f1594n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private JoyoseCallback f1595o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private IBinder f1596p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f1584d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Integer> f1585e = Arrays.asList(201, 301, Integer.valueOf(com.ot.pubsub.i.a.f692b), 501, 701, 801);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<Integer> f1586f = Arrays.asList(103, 104, 105, 106, 107, 108, 7);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1587g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1588h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1589i = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IBinder.DeathRecipient f1597q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Handler f1598r = new b(Looper.getMainLooper());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final IGunSightInterface.Stub f1599s = new IGunSightInterface.Stub() { // from class: com.xiaomi.joyose.ui.gunsight.GunSightService.4
        @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
        public void setBinder(IBinder iBinder) {
            try {
                GunSightService.this.f1596p = iBinder;
                GunSightService.this.f1596p.linkToDeath(GunSightService.this.f1597q, 0);
            } catch (RemoteException unused) {
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
        public void startGunSight() {
            v0.b.d("GunSight", "remote call showGunSight");
            if (!GunSightService.this.f1589i) {
                v0.b.c("GunSight", "LayoutParams has not inited!");
            } else if (GunSightService.this.f1587g) {
                v0.b.c("GunSight", "gunsight switch is already on, return.");
            } else {
                GunSightService.this.f1587g = true;
                GunSightService.this.D();
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
        public void stopGunSight() {
            v0.b.d("GunSight", "remote call dismissGunSight");
            if (!GunSightService.this.f1587g) {
                v0.b.c("GunSight", "gunsight switch is already off, return.");
            } else {
                GunSightService.this.f1587g = false;
                GunSightService.this.y();
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
        public void updateGunSightConfig(int i2, int i3, int i4) {
            v0.b.a("GunSight", "remote call updateGunSightView: type: " + i2 + ", color: " + Integer.toHexString(i3) + ", size: " + i4);
            if (GunSightService.this.f1587g) {
                GunSightService.this.E(i2, i3, i4);
            }
        }
    };

    private class JoyoseCallback extends IMiGameBoosterCallback.Stub {
        private JoyoseCallback() {
        }

        @Override // com.xiaomi.joyose.IMiGameBoosterCallback
        public void onEvent(int i2, Bundle bundle) {
            if ((i2 & 8) == 8) {
                String string = bundle.getString("game_name_info", "unknown");
                int i3 = bundle.getInt("game_scene", -1);
                v0.b.a("GunSight", "notify sceneid, game:" + string + " scene:" + i3);
                GunSightService.this.z(string, i3);
            }
        }

        @Override // com.xiaomi.joyose.IMiGameBoosterCallback
        public Bundle onEventSync(int i2, Bundle bundle) {
            return null;
        }
    }

    class a implements IBinder.DeathRecipient {
        a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            GunSightService.this.C();
        }
    }

    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 0) {
                if (GunSightService.this.f1588h) {
                    return;
                }
                GunSightService.this.f1582b = new com.xiaomi.joyose.ui.gunsight.b(GunSightService.this.f1593m);
                if (Build.VERSION.SDK_INT >= 29) {
                    GunSightService.this.f1582b.setForceDarkAllowed(false);
                }
                GunSightService.this.f1582b.a(GunSightService.this.f1590j, GunSightService.this.f1591k, GunSightService.this.f1592l);
                GunSightService.this.f1583c.width = 198;
                GunSightService.this.f1583c.height = 198;
                GunSightService.this.f1581a.addView(GunSightService.this.f1582b, GunSightService.this.f1583c);
                v0.b.d("GunSight", "show gunsight truly");
                GunSightService.this.f1588h = true;
                return;
            }
            if (i2 == 1) {
                if (GunSightService.this.f1588h) {
                    GunSightService.this.f1581a.removeViewImmediate(GunSightService.this.f1582b);
                    v0.b.d("GunSight", "dissmiss gunsight truly");
                    GunSightService.this.f1588h = false;
                    GunSightService.this.f1582b = null;
                    return;
                }
                return;
            }
            if (i2 == 2 && GunSightService.this.f1582b != null) {
                Bundle data = message.getData();
                GunSightService.this.f1590j = data.getInt("type");
                GunSightService.this.f1591k = data.getInt("color");
                GunSightService.this.f1592l = data.getInt("size");
                GunSightService.this.f1582b.a(GunSightService.this.f1590j, GunSightService.this.f1591k, GunSightService.this.f1592l);
                GunSightService.this.f1582b.invalidate();
                v0.b.d("GunSight", "update gunsight truly");
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v0.b.d("GunSight", "kill gunsight service");
            try {
                Process.killProcess(Process.myPid());
            } catch (Exception unused) {
            }
        }
    }

    private boolean A() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1583c = layoutParams;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = layoutParams.flags | 16 | 8 | 1024 | 256;
        try {
            d.a(layoutParams, "setTrustedOverlay", null, new Object[0]);
            v0.b.a("GunSight", "setTrustedOverlay");
            if (i2 >= 28) {
                this.f1583c.layoutInDisplayCutoutMode = 1;
            }
            WindowManager.LayoutParams layoutParams2 = this.f1583c;
            layoutParams2.gravity = 17;
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            return true;
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            e2.printStackTrace();
            v0.b.c("GunSight", "setTrustedOverlay error!");
            return false;
        }
    }

    private void B() {
        this.f1598r.post(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        IBinder iBinder = this.f1596p;
        if (iBinder != null) {
            iBinder.unlinkToDeath(this.f1597q, 0);
            this.f1596p = null;
        }
        B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.f1598r.sendMessage(this.f1598r.obtainMessage(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(int i2, int i3, int i4) {
        Message messageObtainMessage = this.f1598r.obtainMessage(2);
        Bundle bundle = new Bundle();
        bundle.putInt("type", i2);
        bundle.putInt("color", i3);
        bundle.putInt("size", i4);
        messageObtainMessage.setData(bundle);
        this.f1598r.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        this.f1598r.sendMessage(this.f1598r.obtainMessage(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(String str, int i2) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IJoyoseInterface iJoyoseInterface = this.f1594n;
        if (iJoyoseInterface != null) {
            try {
                iJoyoseInterface.registerCallbackInner(8, "joyose.gunsight", this.f1595o);
                v0.b.d("GunSight", "register callback succeed");
            } catch (RemoteException e2) {
                v0.b.c("GunSight", e2.toString());
            }
        }
        this.f1589i = A();
        this.f1581a = (WindowManager) getSystemService("window");
        return this.f1599s;
    }

    @Override // android.app.Service
    public void onCreate() {
        v0.b.a("GunSight", "onCreate");
        super.onCreate();
        this.f1593m = this;
        this.f1595o = new JoyoseCallback();
        this.f1594n = IJoyoseInterface.Stub.asInterface(e.b("xiaomi.joyose"));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        v0.b.a("GunSight", "onStartCommand");
        return super.onStartCommand(intent, i2, i3);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        boolean zOnUnbind = super.onUnbind(intent);
        C();
        return zOnUnbind;
    }
}
