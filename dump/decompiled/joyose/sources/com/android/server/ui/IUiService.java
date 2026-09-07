package com.android.server.ui;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IUiService extends IInterface {
    public static final String DESCRIPTOR = "com.android.server.ui.IUiService";

    public static class Default implements IUiService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.server.ui.IUiService
        public void notifyFcmStatus(int i2) {
        }

        @Override // com.android.server.ui.IUiService
        public void notifyGestureChange(String str) {
        }

        @Override // com.android.server.ui.IUiService
        public void notifyThermalListmiStatus(int i2) {
        }

        @Override // com.android.server.ui.IUiService
        public void setNTParamters(String str, String str2, int i2, boolean z2) {
        }

        @Override // com.android.server.ui.IUiService
        public void setPerformancePolicy(String str, int i2) {
        }
    }

    public static abstract class Stub extends Binder implements IUiService {
        static final int TRANSACTION_notifyFcmStatus = 4;
        static final int TRANSACTION_notifyGestureChange = 2;
        static final int TRANSACTION_notifyThermalListmiStatus = 3;
        static final int TRANSACTION_setNTParamters = 1;
        static final int TRANSACTION_setPerformancePolicy = 5;

        private static class Proxy implements IUiService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IUiService.DESCRIPTOR;
            }

            @Override // com.android.server.ui.IUiService
            public void notifyFcmStatus(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUiService.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.server.ui.IUiService
            public void notifyGestureChange(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUiService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.server.ui.IUiService
            public void notifyThermalListmiStatus(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUiService.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.server.ui.IUiService
            public void setNTParamters(String str, String str2, int i2, boolean z2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUiService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.server.ui.IUiService
            public void setPerformancePolicy(String str, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUiService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IUiService.DESCRIPTOR);
        }

        public static IUiService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IUiService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IUiService)) ? new Proxy(iBinder) : (IUiService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IUiService.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IUiService.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                setNTParamters(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
                parcel2.writeNoException();
            } else if (i2 == 2) {
                notifyGestureChange(parcel.readString());
                parcel2.writeNoException();
            } else if (i2 == 3) {
                notifyThermalListmiStatus(parcel.readInt());
                parcel2.writeNoException();
            } else if (i2 == 4) {
                notifyFcmStatus(parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i2 != 5) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                setPerformancePolicy(parcel.readString(), parcel.readInt());
            }
            return true;
        }
    }

    void notifyFcmStatus(int i2);

    void notifyGestureChange(String str);

    void notifyThermalListmiStatus(int i2);

    void setNTParamters(String str, String str2, int i2, boolean z2);

    void setPerformancePolicy(String str, int i2);
}
