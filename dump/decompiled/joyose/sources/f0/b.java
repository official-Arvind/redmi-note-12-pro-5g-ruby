package f0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2951e = "SmartPhoneTag_" + b.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static b f2952f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2954b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2955c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2956d = false;

    private class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.wifi.p2p.CONNECTION_STATE_CHANGE".equals(intent.getAction())) {
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                boolean z2 = networkInfo != null && networkInfo.isConnected();
                if (z2 != b.this.f2955c) {
                    b.this.f2955c = z2;
                    v0.b.a(b.f2951e, "update p2p connect status: " + z2);
                    b.this.h();
                }
            }
        }
    }

    private b(Context context) {
        this.f2953a = context;
    }

    public static b d(Context context) {
        if (f2952f == null) {
            synchronized (b.class) {
                if (f2952f == null) {
                    f2952f = new b(context);
                }
            }
        }
        return f2952f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        b0 b0VarR2 = b0.r2(this.f2953a);
        String strQ = f.v(this.f2953a).q();
        String str = f2951e;
        v0.b.a(str, "updateBoosterAction, foregroundPkg: " + strQ);
        if (b0VarR2.o0(strQ)) {
            int iK = 1004;
            if (b0VarR2.l4(strQ)) {
                iK = g.J(this.f2953a).K(strQ);
                v0.b.a(str, "doAction, sceneId : " + iK + ", curPackage: " + strQ);
                if (iK == -1) {
                    iK = 10001;
                    v0.b.h(str, "sceneId error, change to default");
                }
            }
            g.J(this.f2953a).y(iK, strQ);
        }
    }

    public boolean e() {
        return this.f2955c;
    }

    public void f() {
        if (this.f2956d) {
            return;
        }
        this.f2956d = true;
        if (this.f2954b == null) {
            v0.b.a(f2951e, "registerP2PReceiver");
            this.f2954b = new a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
            com.xiaomi.joyose.utils.f.a(this.f2953a, this.f2954b, intentFilter);
        }
    }

    public void g() {
        this.f2956d = false;
        if (this.f2954b != null) {
            v0.b.a(f2951e, "unregisterP2PReceiver");
            this.f2953a.unregisterReceiver(this.f2954b);
            this.f2954b = null;
        }
    }
}
