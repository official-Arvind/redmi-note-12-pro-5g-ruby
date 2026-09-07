package com.ihoc.tgpa.bgdownload;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IPreDownloadCallback extends IInterface {
    public static final String DESCRIPTOR = "com.ihoc.tgpa.bgdownload.IPreDownloadCallback";

    public static class Default implements IPreDownloadCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ihoc.tgpa.bgdownload.IPreDownloadCallback
        public void onEvent(String str, String str2) {
        }
    }

    public static abstract class Stub extends Binder implements IPreDownloadCallback {
        static final int TRANSACTION_onEvent = 1;

        private static class Proxy implements IPreDownloadCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPreDownloadCallback.DESCRIPTOR;
            }

            @Override // com.ihoc.tgpa.bgdownload.IPreDownloadCallback
            public void onEvent(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPreDownloadCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPreDownloadCallback.DESCRIPTOR);
        }

        public static IPreDownloadCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPreDownloadCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPreDownloadCallback)) ? new Proxy(iBinder) : (IPreDownloadCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IPreDownloadCallback.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IPreDownloadCallback.DESCRIPTOR);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            onEvent(parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            return true;
        }
    }

    void onEvent(String str, String str2);
}
