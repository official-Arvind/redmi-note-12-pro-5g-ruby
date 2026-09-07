package vendor.xring.hardware.gamingplus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.reflect.InvocationTargetException;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public interface IGamingStatusChangeCallback extends IInterface {
    public static final String DESCRIPTOR = "vendor.xring.hardware.gamingplus.IGamingStatusChangeCallback";

    public static class Default implements IGamingStatusChangeCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingStatusChangeCallback
        public void onGamingStatusChangeCallback(String str) {
        }
    }

    public static abstract class Stub extends Binder implements IGamingStatusChangeCallback {
        static final int TRANSACTION_onGamingStatusChangeCallback = 1;

        private static class Proxy implements IGamingStatusChangeCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGamingStatusChangeCallback.DESCRIPTOR;
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingStatusChangeCallback
            public void onGamingStatusChangeCallback(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingStatusChangeCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            try {
                Class.forName("android.os.Binder").getMethod("markVintfStability", new Class[0]).invoke(this, new Object[0]);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                b.c("SmartPhoneTag_IGamingStatusChangeCallback", e2.getMessage());
            }
            attachInterface(this, IGamingStatusChangeCallback.DESCRIPTOR);
        }

        public static IGamingStatusChangeCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGamingStatusChangeCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGamingStatusChangeCallback)) ? new Proxy(iBinder) : (IGamingStatusChangeCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGamingStatusChangeCallback.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGamingStatusChangeCallback.DESCRIPTOR);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            onGamingStatusChangeCallback(parcel.readString());
            return true;
        }
    }

    void onGamingStatusChangeCallback(String str);
}
