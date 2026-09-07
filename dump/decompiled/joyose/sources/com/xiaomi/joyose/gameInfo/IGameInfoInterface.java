package com.xiaomi.joyose.gameInfo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IGameInfoInterface extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.gameInfo.IGameInfoInterface";

    public static class Default implements IGameInfoInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public String getCurrentScenceInfo() {
            return null;
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public String getGameStatus(String str) {
            return null;
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public int getVersion() {
            return 0;
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public void registerCallback(IGameInfoCallback iGameInfoCallback) {
        }

        @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
        public void unRegisterCallback(IGameInfoCallback iGameInfoCallback) {
        }
    }

    public static abstract class Stub extends Binder implements IGameInfoInterface {
        static final int TRANSACTION_getCurrentScenceInfo = 4;
        static final int TRANSACTION_getGameStatus = 5;
        static final int TRANSACTION_getVersion = 3;
        static final int TRANSACTION_registerCallback = 1;
        static final int TRANSACTION_unRegisterCallback = 2;

        private static class Proxy implements IGameInfoInterface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
            public String getCurrentScenceInfo() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoInterface.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
            public String getGameStatus(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IGameInfoInterface.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
            public int getVersion() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoInterface.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
            public void registerCallback(IGameInfoCallback iGameInfoCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGameInfoCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.gameInfo.IGameInfoInterface
            public void unRegisterCallback(IGameInfoCallback iGameInfoCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameInfoInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGameInfoCallback);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGameInfoInterface.DESCRIPTOR);
        }

        public static IGameInfoInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGameInfoInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGameInfoInterface)) ? new Proxy(iBinder) : (IGameInfoInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGameInfoInterface.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGameInfoInterface.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                registerCallback(IGameInfoCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i2 == 2) {
                unRegisterCallback(IGameInfoCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i2 == 3) {
                int version = getVersion();
                parcel2.writeNoException();
                parcel2.writeInt(version);
            } else if (i2 == 4) {
                String currentScenceInfo = getCurrentScenceInfo();
                parcel2.writeNoException();
                parcel2.writeString(currentScenceInfo);
            } else {
                if (i2 != 5) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                String gameStatus = getGameStatus(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(gameStatus);
            }
            return true;
        }
    }

    String getCurrentScenceInfo();

    String getGameStatus(String str);

    int getVersion();

    void registerCallback(IGameInfoCallback iGameInfoCallback);

    void unRegisterCallback(IGameInfoCallback iGameInfoCallback);
}
