package com.xiaomi.joyose;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IGameEngineCallback extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.IGameEngineCallback";

    public static class Default implements IGameEngineCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.IGameEngineCallback
        public void onApplyHardwareResource(String str) {
        }

        @Override // com.xiaomi.joyose.IGameEngineCallback
        public void onEventHandle(int i2, String str, String str2) {
        }

        @Override // com.xiaomi.joyose.IGameEngineCallback
        public void onRestoreDefaultConfig() {
        }

        @Override // com.xiaomi.joyose.IGameEngineCallback
        public void onUpdateGameInfo(String str) {
        }
    }

    public static abstract class Stub extends Binder implements IGameEngineCallback {
        static final int TRANSACTION_onApplyHardwareResource = 2;
        static final int TRANSACTION_onEventHandle = 4;
        static final int TRANSACTION_onRestoreDefaultConfig = 3;
        static final int TRANSACTION_onUpdateGameInfo = 1;

        private static class Proxy implements IGameEngineCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGameEngineCallback.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.IGameEngineCallback
            public void onApplyHardwareResource(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameEngineCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IGameEngineCallback
            public void onEventHandle(int i2, String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameEngineCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IGameEngineCallback
            public void onRestoreDefaultConfig() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameEngineCallback.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IGameEngineCallback
            public void onUpdateGameInfo(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameEngineCallback.DESCRIPTOR);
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
            attachInterface(this, IGameEngineCallback.DESCRIPTOR);
        }

        public static IGameEngineCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGameEngineCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGameEngineCallback)) ? new Proxy(iBinder) : (IGameEngineCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGameEngineCallback.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGameEngineCallback.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                onUpdateGameInfo(parcel.readString());
                parcel2.writeNoException();
            } else if (i2 == 2) {
                onApplyHardwareResource(parcel.readString());
                parcel2.writeNoException();
            } else if (i2 == 3) {
                onRestoreDefaultConfig();
                parcel2.writeNoException();
            } else {
                if (i2 != 4) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                onEventHandle(parcel.readInt(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void onApplyHardwareResource(String str);

    void onEventHandle(int i2, String str, String str2);

    void onRestoreDefaultConfig();

    void onUpdateGameInfo(String str);
}
