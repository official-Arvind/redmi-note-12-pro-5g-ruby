package com.xiaomi.joyose;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IGameStatusChangeCallback extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.IGameStatusChangeCallback";

    public static class Default implements IGameStatusChangeCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.IGameStatusChangeCallback
        public void onGameStatusChange(int i2, int i3, int i4, double d2) {
        }
    }

    public static abstract class Stub extends Binder implements IGameStatusChangeCallback {
        static final int TRANSACTION_onGameStatusChange = 1;

        private static class Proxy implements IGameStatusChangeCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGameStatusChangeCallback.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.IGameStatusChangeCallback
            public void onGameStatusChange(int i2, int i3, int i4, double d2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameStatusChangeCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeDouble(d2);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGameStatusChangeCallback.DESCRIPTOR);
        }

        public static IGameStatusChangeCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGameStatusChangeCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGameStatusChangeCallback)) ? new Proxy(iBinder) : (IGameStatusChangeCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGameStatusChangeCallback.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGameStatusChangeCallback.DESCRIPTOR);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            onGameStatusChange(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readDouble());
            return true;
        }
    }

    void onGameStatusChange(int i2, int i3, int i4, double d2);
}
