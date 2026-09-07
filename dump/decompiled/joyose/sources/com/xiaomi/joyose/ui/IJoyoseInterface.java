package com.xiaomi.joyose.ui;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IJoyoseInterface extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.ui.IJoyoseInterface";

    public static class Default implements IJoyoseInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.ui.IJoyoseInterface
        public void gameSceneId(int i2) {
        }

        @Override // com.xiaomi.joyose.ui.IJoyoseInterface
        public int recognizeSgameDiedTimerNumber() {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IJoyoseInterface {
        static final int TRANSACTION_gameSceneId = 2;
        static final int TRANSACTION_recognizeSgameDiedTimerNumber = 1;

        private static class Proxy implements IJoyoseInterface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xiaomi.joyose.ui.IJoyoseInterface
            public void gameSceneId(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IJoyoseInterface.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.ui.IJoyoseInterface
            public int recognizeSgameDiedTimerNumber() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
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
            attachInterface(this, IJoyoseInterface.DESCRIPTOR);
        }

        public static IJoyoseInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IJoyoseInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IJoyoseInterface)) ? new Proxy(iBinder) : (IJoyoseInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IJoyoseInterface.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IJoyoseInterface.DESCRIPTOR);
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
