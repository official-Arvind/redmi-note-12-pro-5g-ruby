package com.xiaomi.joyose.enhance;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.Consumer;
import q.i;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1038b = "SmartPhoneTag_" + c.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f1039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static IBinder f1040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ConcurrentLinkedDeque<a> f1041e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1042a = 0;

    public interface a {
        void binderDied();
    }

    static class b implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IBinder f1043a;

        b(IBinder iBinder) {
            this.f1043a = iBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            c.f1040d = null;
            IBinder iBinder = this.f1043a;
            if (iBinder != null) {
                iBinder.unlinkToDeath(this, 0);
            }
            c.f1041e.forEach(new Consumer() { // from class: com.xiaomi.joyose.enhance.d
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((c.a) obj).binderDied();
                }
            });
            v0.b.a(c.f1038b, "binderDied");
        }
    }

    private c() {
        d();
    }

    private void d() {
        if (f1040d == null) {
            IBinder iBinderB = y0.e.b("vendor.xiaomi.hardware.framemaster.IFrameMaster/default");
            f1040d = iBinderB;
            try {
                if (iBinderB != null) {
                    f1040d.linkToDeath(new b(iBinderB), 0);
                    v0.b.a(f1038b, "bind service success");
                } else {
                    v0.b.c(f1038b, "bind service fail, object is null");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                f1040d = null;
                v0.b.c(f1038b, "checkService error");
            }
        }
    }

    public static c e() {
        if (f1039c == null) {
            synchronized (c.class) {
                if (f1039c == null) {
                    f1039c = new c();
                }
            }
        }
        return f1039c;
    }

    public boolean f() {
        return this.f1042a == 1;
    }

    public void g(IFrameMasterCallback iFrameMasterCallback) {
        d();
        if (f1040d != null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.framemaster.IFrameMaster");
                    parcelObtain.writeStrongBinder(iFrameMasterCallback.asBinder());
                    f1040d.transact(5, parcelObtain, null, 0);
                    v0.b.a(f1038b, "registerFrameMasterCallback");
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    v0.b.c(f1038b, "registerFrameMasterCallback fail");
                }
            } finally {
                parcelObtain.recycle();
            }
        }
    }

    public void h(int i2, int i3, int i4) {
        j(i2, i3, i4, "", "");
    }

    public void i(int i2, int i3, String str, String str2) {
        if (j(3, i2, i3, str, str2)) {
            i.q(str);
        }
    }

    public boolean j(int i2, int i3, int i4, String str, String str2) {
        d();
        if (f1040d != null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.framemaster.IFrameMaster");
                parcelObtain.writeInt(i2);
                parcelObtain.writeInt(i3);
                parcelObtain.writeInt(i4);
                parcelObtain.writeString(str);
                parcelObtain.writeString(str2);
                f1040d.transact(1, parcelObtain, null, 0);
                this.f1042a = i3;
                v0.b.a(f1038b, "setParameters: status " + i3 + ", value " + i4 + ", cmd " + str);
                return true;
            } catch (RemoteException e2) {
                e2.printStackTrace();
                v0.b.c(f1038b, "setParameters error");
            } finally {
                parcelObtain.recycle();
            }
        }
        return false;
    }
}
