package com.xiaomi.joyose.gameInfo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IGameInfoCallback extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.gameInfo.IGameInfoCallback";

    public static class Default implements IGameInfoCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoCallback
        public void notifyPackageChange(String str, boolean z2) {
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoCallback
        public void onGameInfoUpdateOriginal(String str) {
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoCallback
        public void onGameScenceUpdate(String str) {
        }
    }

    public static abstract class Stub extends Binder implements IGameInfoCallback {
        static final int TRANSACTION_notifyPackageChange = 3;
        static final int TRANSACTION_onGameInfoUpdateOriginal = 2;
        static final int TRANSACTION_onGameScenceUpdate = 1;

        private static class Proxy implements IGameInfoCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGameInfoCallback.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.gameInfo.IGameInfoCallback
            public void notifyPackageChange(String str, boolean z2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.gameInfo.IGameInfoCallback
            public void onGameInfoUpdateOriginal(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.gameInfo.IGameInfoCallback
            public void onGameScenceUpdate(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoCallback.DESCRIPTOR);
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
            attachInterface(this, IGameInfoCallback.DESCRIPTOR);
        }

        public static IGameInfoCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGameInfoCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGameInfoCallback)) ? new Proxy(iBinder) : (IGameInfoCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGameInfoCallback.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGameInfoCallback.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                onGameScenceUpdate(parcel.readString());
                parcel2.writeNoException();
            } else if (i2 == 2) {
                onGameInfoUpdateOriginal(parcel.readString());
                parcel2.writeNoException();
            } else {
                if (i2 != 3) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                notifyPackageChange(parcel.readString(), parcel.readInt() != 0);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void notifyPackageChange(String str, boolean z2);

    void onGameInfoUpdateOriginal(String str);

    void onGameScenceUpdate(String str);
}
