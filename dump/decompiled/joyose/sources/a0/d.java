package a0;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.xiaomi.joyose.IMiGameBoosterCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f8g = "d";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f9h = d.class.getSimpleName() + "Thread";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static d f10i = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HandlerThread f11a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f12b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Integer, e> f13c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, g> f14d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f15e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16f = -1;

    private d() {
        HandlerThread handlerThread = new HandlerThread(f9h);
        this.f11a = handlerThread;
        handlerThread.start();
        this.f12b = new Handler(this.f11a.getLooper());
        this.f13c = new HashMap();
        this.f14d = new HashMap();
    }

    public static d e() {
        return f10i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str) {
        synchronized (this.f14d) {
            g gVar = this.f14d.get("com.xiaomi.touchservice");
            if (gVar == null) {
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putBoolean("game_start", false);
                bundle.putString("game_name_info", str);
                gVar.d(4, bundle);
            } catch (Exception unused) {
                v0.b.c(f8g, "notifyEventToTouch failed!");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(int i2, Bundle bundle) {
        synchronized (this.f13c) {
            Iterator<Map.Entry<Integer, e>> it = this.f13c.entrySet().iterator();
            while (it.hasNext()) {
                e value = it.next().getValue();
                if (value != null && value.b(i2)) {
                    try {
                        value.c(i2, bundle);
                    } catch (Exception unused) {
                        v0.b.c(f8g, "notifyEventToGame failed!");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(int i2, Bundle bundle) {
        synchronized (this.f14d) {
            Iterator<Map.Entry<String, g>> it = this.f14d.entrySet().iterator();
            while (it.hasNext()) {
                g value = it.next().getValue();
                if (value != null && value.b(i2)) {
                    try {
                        value.d(i2, bundle);
                    } catch (Exception unused) {
                        v0.b.c(f8g, "notifyEventToSystem failed!");
                    }
                }
            }
        }
    }

    private void j(final int i2, final Bundle bundle) {
        this.f12b.post(new Runnable() { // from class: a0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f5a.g(i2, bundle);
            }
        });
    }

    private void k(final int i2, final Bundle bundle) {
        this.f12b.post(new Runnable() { // from class: a0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f0a.h(i2, bundle);
            }
        });
    }

    private void v(int i2, IMiGameBoosterCallback iMiGameBoosterCallback) {
        if (!g.c(i2, 1) || this.f16f == -1) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("game_name_info", this.f15e);
        bundle.putInt("game_uid_info", this.f16f);
        try {
            iMiGameBoosterCallback.onEvent(1, bundle);
        } catch (RemoteException unused) {
            v0.b.c(f8g, "postRegisterCallback failed!");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007a, code lost:
    
        if (a0.g.c(r7, 1) != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(java.lang.String r6, int r7, int r8) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.d.d(java.lang.String, int, int):boolean");
    }

    public void i(final String str) {
        this.f12b.post(new Runnable() { // from class: a0.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f3a.f(str);
            }
        });
    }

    public void l(String str, String str2) {
        v0.b.d(f8g, "notifyGame4DScene: " + str2);
        Bundle bundle = new Bundle();
        bundle.putString("game_name_info", str);
        bundle.putString("sceneId", str2);
        k(64, bundle);
    }

    public void m() {
        n(null, -1);
    }

    public void n(String str, int i2) {
        if (this.f16f == -1 && i2 == -1) {
            return;
        }
        this.f15e = str;
        this.f16f = i2;
        Bundle bundle = new Bundle();
        bundle.putString("game_name_info", this.f15e);
        bundle.putInt("game_uid_info", this.f16f);
        k(1, bundle);
    }

    public void o(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putString("game_name_info", str);
        bundle.putInt("game_scene", i2);
        k(8, bundle);
    }

    public void p() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("game_start", true);
        k(4, bundle);
    }

    public void q() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("game_start", false);
        k(4, bundle);
    }

    public void r(String str, String str2) {
        v0.b.d(f8g, "gameUIArea: " + str2);
        Bundle bundle = new Bundle();
        bundle.putString("game_name_info", str);
        bundle.putString("game_ui_area", str2);
        k(32, bundle);
    }

    public void s(String str, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putString("game_name_info", str);
        bundle.putBoolean("game_update", z2);
        k(16, bundle);
    }

    public void t(int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("net_delay_info", i2);
        k(2, bundle);
        v0.b.a(f8g, "game net delay: " + i2);
    }

    public void u(int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("thermal_level", i2);
        j(1, bundle);
    }

    public void w(int i2, int i3, int i4, IMiGameBoosterCallback iMiGameBoosterCallback) {
        e eVar = new e(i3, i4, i2, iMiGameBoosterCallback);
        synchronized (this.f13c) {
            if (this.f13c.containsKey(Integer.valueOf(i3))) {
                v0.b.a(f8g, "uid:" + i3 + " has register callback, replace the old.");
            }
            this.f13c.put(Integer.valueOf(i3), eVar);
        }
    }

    public void x(int i2, String str, IMiGameBoosterCallback iMiGameBoosterCallback) {
        g gVar = new g(i2, str, iMiGameBoosterCallback);
        synchronized (this.f14d) {
            if (this.f14d.containsKey(str)) {
                v0.b.a(f8g, str + " has register callback, replace the old");
            }
            this.f14d.put(str, gVar);
        }
        v(i2, iMiGameBoosterCallback);
    }

    public void y(int i2) {
        synchronized (this.f13c) {
            if (this.f13c.containsKey(Integer.valueOf(i2))) {
                this.f13c.remove(Integer.valueOf(i2));
            }
        }
    }

    public void z(String str) {
        synchronized (this.f14d) {
            if (this.f14d.containsKey(str)) {
                this.f14d.remove(str);
            }
        }
    }
}
