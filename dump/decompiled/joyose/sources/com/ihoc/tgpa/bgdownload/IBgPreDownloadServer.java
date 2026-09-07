package com.ihoc.tgpa.bgdownload;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IBgPreDownloadServer extends IInterface {
    public static final String DESCRIPTOR = "com.ihoc.tgpa.bgdownload.IBgPreDownloadServer";

    public static class Default implements IBgPreDownloadServer {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
        public void deletePreDownloadFiles(String[] strArr) {
        }

        @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
        public void getPreDownloadFilesInfo() {
        }

        @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
        public int getVersion() {
            return 0;
        }

        @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
        public void pausePreDownload() {
        }

        @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
        public void registerPreDownloadEventCallback(IPreDownloadCallback iPreDownloadCallback) {
        }

        @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
        public void startPreDownload(String str) {
        }

        @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
        public void unregisterPreDownloadEventCallback() {
        }
    }

    public static abstract class Stub extends Binder implements IBgPreDownloadServer {
        static final int TRANSACTION_deletePreDownloadFiles = 4;
        static final int TRANSACTION_getPreDownloadFilesInfo = 5;
        static final int TRANSACTION_getVersion = 1;
        static final int TRANSACTION_pausePreDownload = 3;
        static final int TRANSACTION_registerPreDownloadEventCallback = 6;
        static final int TRANSACTION_startPreDownload = 2;
        static final int TRANSACTION_unregisterPreDownloadEventCallback = 7;

        private static class Proxy implements IBgPreDownloadServer {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
            public void deletePreDownloadFiles(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBgPreDownloadServer.DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBgPreDownloadServer.DESCRIPTOR;
            }

            @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
            public void getPreDownloadFilesInfo() {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBgPreDownloadServer.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
            public int getVersion() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBgPreDownloadServer.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
            public void pausePreDownload() {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBgPreDownloadServer.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
            public void registerPreDownloadEventCallback(IPreDownloadCallback iPreDownloadCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBgPreDownloadServer.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iPreDownloadCallback);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
            public void startPreDownload(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBgPreDownloadServer.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ihoc.tgpa.bgdownload.IBgPreDownloadServer
            public void unregisterPreDownloadEventCallback() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBgPreDownloadServer.DESCRIPTOR);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBgPreDownloadServer.DESCRIPTOR);
        }

        public static IBgPreDownloadServer asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBgPreDownloadServer.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBgPreDownloadServer)) ? new Proxy(iBinder) : (IBgPreDownloadServer) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IBgPreDownloadServer.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IBgPreDownloadServer.DESCRIPTOR);
                return true;
            }
            switch (i2) {
                case 1:
                    int version = getVersion();
                    parcel2.writeNoException();
                    parcel2.writeInt(version);
                    return true;
                case 2:
                    startPreDownload(parcel.readString());
                    return true;
                case 3:
                    pausePreDownload();
                    return true;
                case 4:
                    deletePreDownloadFiles(parcel.createStringArray());
                    return true;
                case 5:
                    getPreDownloadFilesInfo();
                    return true;
                case 6:
                    registerPreDownloadEventCallback(IPreDownloadCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    unregisterPreDownloadEventCallback();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }
    }

    void deletePreDownloadFiles(String[] strArr);

    void getPreDownloadFilesInfo();

    int getVersion();

    void pausePreDownload();

    void registerPreDownloadEventCallback(IPreDownloadCallback iPreDownloadCallback);

    void startPreDownload(String str);

    void unregisterPreDownloadEventCallback();
}
