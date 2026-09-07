package com.xiaomi.joyose;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IGameInfoUpdate extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.IGameInfoUpdate";

    public static class Default implements IGameInfoUpdate {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.IGameInfoUpdate
        public void sendToMiGL(String str) {
        }
    }

    public static abstract class Stub extends Binder implements IGameInfoUpdate {
        static final int TRANSACTION_sendToMiGL = 1;

        private static class Proxy implements IGameInfoUpdate {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGameInfoUpdate.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.IGameInfoUpdate
            public void sendToMiGL(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoUpdate.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGameInfoUpdate.DESCRIPTOR);
        }

        public static IGameInfoUpdate asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGameInfoUpdate.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGameInfoUpdate)) ? new Proxy(iBinder) : (IGameInfoUpdate) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGameInfoUpdate.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGameInfoUpdate.DESCRIPTOR);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            sendToMiGL(parcel.readString());
            parcel2.writeNoException();
            return true;
        }
    }

    void sendToMiGL(String str);
}
