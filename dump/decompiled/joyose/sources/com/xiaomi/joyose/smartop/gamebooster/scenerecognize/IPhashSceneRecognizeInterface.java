package com.xiaomi.joyose.smartop.gamebooster.scenerecognize;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IPhashSceneRecognizeInterface extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.smartop.gamebooster.scenerecognize.IPhashSceneRecognizeInterface";

    public static class Default implements IPhashSceneRecognizeInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.smartop.gamebooster.scenerecognize.IPhashSceneRecognizeInterface
        public String recognizeScene(String str) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPhashSceneRecognizeInterface {
        static final int TRANSACTION_recognizeScene = 1;

        private static class Proxy implements IPhashSceneRecognizeInterface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPhashSceneRecognizeInterface.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.smartop.gamebooster.scenerecognize.IPhashSceneRecognizeInterface
            public String recognizeScene(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPhashSceneRecognizeInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPhashSceneRecognizeInterface.DESCRIPTOR);
        }

        public static IPhashSceneRecognizeInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPhashSceneRecognizeInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPhashSceneRecognizeInterface)) ? new Proxy(iBinder) : (IPhashSceneRecognizeInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IPhashSceneRecognizeInterface.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IPhashSceneRecognizeInterface.DESCRIPTOR);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            String strRecognizeScene = recognizeScene(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strRecognizeScene);
            return true;
        }
    }

    String recognizeScene(String str);
}
