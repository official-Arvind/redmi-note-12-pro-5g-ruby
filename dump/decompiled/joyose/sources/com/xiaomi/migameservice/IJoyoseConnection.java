package com.xiaomi.migameservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IJoyoseConnection extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.migameservice.IJoyoseConnection";

    public static class Default implements IJoyoseConnection {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.migameservice.IJoyoseConnection
        public void gameSceneId(int i2) {
        }

        @Override // com.xiaomi.migameservice.IJoyoseConnection
        public int recognizeSgameDiedTimerNumber() {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IJoyoseConnection {
        static final int TRANSACTION_gameSceneId = 2;
        static final int TRANSACTION_recognizeSgameDiedTimerNumber = 1;

        private static class Proxy implements IJoyoseConnection {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xiaomi.migameservice.IJoyoseConnection
            public void gameSceneId(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseConnection.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IJoyoseConnection.DESCRIPTOR;
            }

            @Override // com.xiaomi.migameservice.IJoyoseConnection
            public int recognizeSgameDiedTimerNumber() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseConnection.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IJoyoseConnection.DESCRIPTOR);
        }

        public static IJoyoseConnection asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IJoyoseConnection.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IJoyoseConnection)) ? new Proxy(iBinder) : (IJoyoseConnection) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IJoyoseConnection.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IJoyoseConnection.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                int iRecognizeSgameDiedTimerNumber = recognizeSgameDiedTimerNumber();
                parcel2.writeNoException();
                parcel2.writeInt(iRecognizeSgameDiedTimerNumber);
            } else {
                if (i2 != 2) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                gameSceneId(parcel.readInt());
            }
            return true;
        }
    }

    void gameSceneId(int i2);

    int recognizeSgameDiedTimerNumber();
}
