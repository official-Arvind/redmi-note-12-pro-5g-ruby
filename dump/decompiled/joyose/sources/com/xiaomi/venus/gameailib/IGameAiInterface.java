package com.xiaomi.venus.gameailib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IGameAiInterface extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.venus.gameailib.IGameAiInterface";

    public static class Default implements IGameAiInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.venus.gameailib.IGameAiInterface
        public boolean changeForegroundApp(String str) {
            return false;
        }

        @Override // com.xiaomi.venus.gameailib.IGameAiInterface
        public boolean changeForegroundAppWithState(String str, boolean z2) {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements IGameAiInterface {
        static final int TRANSACTION_changeForegroundApp = 1;
        static final int TRANSACTION_changeForegroundAppWithState = 2;

        private static class Proxy implements IGameAiInterface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xiaomi.venus.gameailib.IGameAiInterface
            public boolean changeForegroundApp(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameAiInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.venus.gameailib.IGameAiInterface
            public boolean changeForegroundAppWithState(String str, boolean z2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameAiInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IGameAiInterface.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IGameAiInterface.DESCRIPTOR);
        }

        public static IGameAiInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGameAiInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGameAiInterface)) ? new Proxy(iBinder) : (IGameAiInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGameAiInterface.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGameAiInterface.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                boolean zChangeForegroundApp = changeForegroundApp(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zChangeForegroundApp ? 1 : 0);
            } else {
                if (i2 != 2) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                boolean zChangeForegroundAppWithState = changeForegroundAppWithState(parcel.readString(), parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(zChangeForegroundAppWithState ? 1 : 0);
            }
            return true;
        }
    }

    boolean changeForegroundApp(String str);

    boolean changeForegroundAppWithState(String str, boolean z2);
}
