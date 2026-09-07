package a0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.xiaomi.joyose.IMiGameBoosterCallback;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f29d = "g";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f30a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected IMiGameBoosterCallback f31b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f32c;

    private class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IMiGameBoosterCallback f33a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f34b;

        a(IMiGameBoosterCallback iMiGameBoosterCallback, String str) {
            this.f33a = iMiGameBoosterCallback;
            this.f34b = str;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            v0.b.a(g.f29d, "system client has died and module is " + this.f34b);
            if (this.f33a != null) {
                d.e().z(this.f34b);
                this.f33a.asBinder().unlinkToDeath(this, 0);
                this.f33a = null;
            }
        }
    }

    g(int i2, String str, IMiGameBoosterCallback iMiGameBoosterCallback) {
        this.f30a = str;
        this.f32c = i2;
        this.f31b = iMiGameBoosterCallback;
        try {
            iMiGameBoosterCallback.asBinder().linkToDeath(new a(iMiGameBoosterCallback, str), 0);
        } catch (Exception unused) {
            v0.b.c(f29d, "registerMiPlatformBoosterListener linkToDeath failed!");
        }
    }

    static boolean c(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    boolean b(int i2) {
        return (this.f32c & i2) == i2;
    }

    void d(int i2, Bundle bundle) {
        try {
            this.f31b.onEvent(i2, bundle);
        } catch (RemoteException unused) {
            v0.b.c(f29d, "notify event(" + i2 + ") to " + this.f30a + " failed!");
        }
    }
}
