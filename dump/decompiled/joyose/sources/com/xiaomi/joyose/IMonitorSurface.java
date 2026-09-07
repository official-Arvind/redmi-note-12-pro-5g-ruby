package com.xiaomi.joyose;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IMonitorSurface extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.IMonitorSurface";

    public static class Default implements IMonitorSurface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.IMonitorSurface
        public void getdyFps(int i2) {
        }
    }

    public static abstract class Stub extends Binder implements IMonitorSurface {
        static final int TRANSACTION_getdyFps = 1;

        private static class Proxy implements IMonitorSurface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMonitorSurface.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.IMonitorSurface
            public void getdyFps(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMonitorSurface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IMonitorSurface.DESCRIPTOR);
        }

        public static IMonitorSurface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IMonitorSurface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMonitorSurface)) ? new Proxy(iBinder) : (IMonitorSurface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IMonitorSurface.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IMonitorSurface.DESCRIPTOR);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            getdyFps(parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    void getdyFps(int i2);
}
