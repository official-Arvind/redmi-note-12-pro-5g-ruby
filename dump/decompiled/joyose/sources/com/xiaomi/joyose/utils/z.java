package com.xiaomi.joyose.utils;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.miui.powerkeeper.feedbackcontrol.IFeedbackControl;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static z f1716j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IFeedbackControl f1719b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f1723f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f1715i = "SmartPhoneTag_" + z.class.getSimpleName();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f1717k = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1720c = "TGAME";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1721d = "leave";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1722e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1724g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ServiceConnection f1725h = new a();

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            v0.b.a(z.f1715i, "onServiceConnected");
            z.this.f1719b = IFeedbackControl.Stub.asInterface(iBinder);
            z.this.s();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            v0.b.a(z.f1715i, "onServiceDisconnected");
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean booleanExtra;
            v0.b.a(z.f1715i, "onReceive: " + intent);
            String action = intent.getAction();
            byte b2 = -1;
            if ("action_game_optimize_state".equals(action)) {
                int intExtra = intent.getIntExtra("game_id", -1);
                if (intExtra == 0) {
                    z.this.f1720c = "MGAME";
                } else if (intExtra != 1) {
                    v0.b.c(z.f1715i, "error game mode id: " + intExtra);
                } else {
                    z.this.f1720c = "TGAME";
                }
                com.xiaomi.joyose.enhance.a.p(z.this.f1718a).N(z.this.f1720c);
                p0.j.e(z.this.f1718a).b(z.this.f1720c);
                v0.b.d(z.f1715i, "game mode update: " + z.this.f1720c);
                String strQ = com.xiaomi.joyose.smartop.gamebooster.control.f.v(z.this.f1718a).q();
                if (c0.b0.r2(z.this.f1718a).l4(strQ)) {
                    int iK = com.xiaomi.joyose.smartop.gamebooster.control.g.J(z.this.f1718a).K(strQ);
                    if (iK != -1) {
                        com.xiaomi.joyose.smartop.gamebooster.control.g.J(z.this.f1718a).y(iK, strQ);
                    }
                } else {
                    com.xiaomi.joyose.smartop.gamebooster.control.g.J(z.this.f1718a).y(1004, strQ);
                }
                com.xiaomi.joyose.smartop.gamebooster.control.k.v(z.this.f1718a).o(strQ, "thermalSwitch", z.this.f1720c);
                j0.b.a(z.this.f1718a).h(z.this.f1720c);
                s0.c.c(z.this.f1718a).h(z.this.f1720c);
                return;
            }
            if (!"com.miui.powerkeeper.Thermal_C_GAME".equals(action)) {
                if (!"com.miui.powerkeeper.ACTION_FloatState".equals(action) || (booleanExtra = intent.getBooleanExtra("com.miui.powerkeeper.ACTION_FloatState", false)) == z.this.f1724g) {
                    return;
                }
                v0.b.d(z.f1715i, "float state update: " + booleanExtra);
                z.this.f1724g = booleanExtra;
                e0.a.j(z.this.f1718a).u(z.this.f1724g ? "GameAndWechat" : "leave");
                return;
            }
            if (!c0.b0.r2(z.this.f1718a).h1()) {
                v0.b.a(z.f1715i, "cgame disable");
                if (z.this.f1722e) {
                    return;
                }
                v0.b.f(z.f1715i, "cgame disable");
                z.this.f1722e = true;
                return;
            }
            try {
                String stringExtra = intent.getStringExtra("scenario_name");
                e0.a.j(z.this.f1718a).u(stringExtra);
                v0.b.a(z.f1715i, "CGame action: " + stringExtra);
                switch (stringExtra.hashCode()) {
                    case -508332283:
                        if (stringExtra.equals("GameAndWechatVoiceCall")) {
                            b2 = 2;
                        }
                        break;
                    case 671523939:
                        if (stringExtra.equals("GameAndCall")) {
                            b2 = 3;
                        }
                        break;
                    case 1665419243:
                        if (stringExtra.equals("GameAndWechat")) {
                            b2 = 0;
                        }
                        break;
                    case 1843649998:
                        if (stringExtra.equals("GameAndWechatVideoCall")) {
                            b2 = 1;
                        }
                        break;
                }
                if (b2 == 0) {
                    z.this.f1721d = "GameAndWechat";
                    d0.a.l(z.this.f1718a).i();
                    return;
                }
                if (b2 == 1) {
                    z.this.f1721d = "GameAndWechatVideoCall";
                    d0.a.l(z.this.f1718a).i();
                    if (com.xiaomi.joyose.smartop.gamebooster.control.f.v(z.this.f1718a).q().equals("com.tencent.tmgp.sgame")) {
                        p0.s.w(z.this.f1718a).B("com.tencent.tmgp.sgame", 1);
                        return;
                    }
                    return;
                }
                if (b2 == 2) {
                    z.this.f1721d = "GameAndWechatVoiceCall";
                    d0.a.l(z.this.f1718a).i();
                    if (com.xiaomi.joyose.smartop.gamebooster.control.f.v(z.this.f1718a).q().equals("com.tencent.tmgp.sgame")) {
                        p0.s.w(z.this.f1718a).B("com.tencent.tmgp.sgame", 1);
                        return;
                    }
                    return;
                }
                if (b2 == 3) {
                    z.this.f1721d = "GameAndCall";
                    d0.a.l(z.this.f1718a).i();
                    return;
                }
                z.this.f1721d = "leave";
                d0.a.l(z.this.f1718a).j();
                if (com.xiaomi.joyose.smartop.gamebooster.control.f.v(z.this.f1718a).q().equals("com.tencent.tmgp.sgame")) {
                    p0.s.w(z.this.f1718a).B("com.tencent.tmgp.sgame", 0);
                }
            } catch (Throwable th) {
                z.this.f1721d = "leave";
                v0.b.c(z.f1715i, "CGAME error: " + th);
            }
        }
    }

    private z(Context context) {
        this.f1718a = context.getApplicationContext();
        k();
        b bVar = new b();
        this.f1723f = bVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_game_optimize_state");
        intentFilter.addAction("com.miui.powerkeeper.Thermal_C_GAME");
        intentFilter.addAction("com.miui.powerkeeper.ACTION_FloatState");
        f.a(this.f1718a, bVar, intentFilter);
    }

    private void k() {
        v0.b.a(f1715i, "bindThermalConfigService");
        Intent intent = new Intent();
        intent.setClassName("com.miui.powerkeeper", "com.miui.powerkeeper.feedbackcontrol.FeedbackControlService");
        this.f1718a.bindService(intent, this.f1725h, 1);
    }

    private String o() {
        String string = "";
        try {
            Bundle bundleCall = this.f1718a.getContentResolver().call(Uri.parse("content://com.miui.powerkeeper.configure/GlobalFeatureTable"), "GlobalFeatureTablequery", (String) null, (Bundle) null);
            if (bundleCall != null && bundleCall.containsKey("userConfigureStatus")) {
                string = bundleCall.getString("userConfigureStatus");
            }
        } catch (Exception e2) {
            v0.b.c(f1715i, "getGlobalPowerMode: " + e2);
        }
        v0.b.a(f1715i, "getGlobalPowerMode: " + string);
        return string;
    }

    public static z p(Context context) {
        if (f1716j == null) {
            synchronized (f1717k) {
                if (f1716j == null) {
                    f1716j = new z(context);
                }
            }
        }
        return f1716j;
    }

    public void l(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump power/performance mode info start======================");
        printWriter.println("global power/performance mode: " + o());
        printWriter.println("game power/performance mode: " + this.f1720c);
        printWriter.println("===================dump power/performance mode info end======================");
    }

    public String m() {
        return this.f1721d;
    }

    public boolean n() {
        return this.f1724g;
    }

    public String q() {
        return this.f1720c;
    }

    public boolean r(String str) {
        try {
            IFeedbackControl iFeedbackControl = this.f1719b;
            if (iFeedbackControl != null) {
                return iFeedbackControl.isOptimizeGame(str);
            }
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public void s() {
        try {
            IFeedbackControl iFeedbackControl = this.f1719b;
            boolean zIsEnableOptimizeGame = iFeedbackControl != null ? iFeedbackControl.isEnableOptimizeGame() : true;
            this.f1720c = zIsEnableOptimizeGame ? "TGAME" : "MGAME";
            v0.b.d(f1715i, "isEnableOptimizeGame: " + zIsEnableOptimizeGame);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }
}
