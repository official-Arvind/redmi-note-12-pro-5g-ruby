package vendor.xring.hardware.gamingplus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.reflect.InvocationTargetException;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public interface IGamingFeatureChangeCallback extends IInterface {
    public static final String DESCRIPTOR = "vendor.xring.hardware.gamingplus.IGamingFeatureChangeCallback";

    public static class Default implements IGamingFeatureChangeCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingFeatureChangeCallback
        public void onGamingFeatureChangeCallback(String str) {
        }
    }

    public static abstract class Stub extends Binder implements IGamingFeatureChangeCallback {
        static final int TRANSACTION_onGamingFeatureChangeCallback = 1;

        private static class Proxy implements IGamingFeatureChangeCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGamingFeatureChangeCallback.DESCRIPTOR;
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingFeatureChangeCallback
            public void onGamingFeatureChangeCallback(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingFeatureChangeCallback.DESCRIPTOR);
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
                b.c("SmartPhoneTag_IGamingFeatureChangeCallback", e2.getMessage());
            }
            attachInterface(this, IGamingFeatureChangeCallback.DESCRIPTOR);
        }

        public static IGamingFeatureChangeCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGamingFeatureChangeCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGamingFeatureChangeCallback)) ? new Proxy(iBinder) : (IGamingFeatureChangeCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGamingFeatureChangeCallback.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGamingFeatureChangeCallback.DESCRIPTOR);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            onGamingFeatureChangeCallback(parcel.readString());
            return true;
        }
    }

    void onGamingFeatureChangeCallback(String str);
}
