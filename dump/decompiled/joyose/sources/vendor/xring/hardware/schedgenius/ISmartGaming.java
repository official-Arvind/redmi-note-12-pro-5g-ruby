package vendor.xring.hardware.schedgenius;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public interface ISmartGaming extends IInterface {
    public static final String DESCRIPTOR = "vendor.xring.hardware.schedgenius.ISmartGaming";

    public static class Default implements ISmartGaming {
        @Override // vendor.xring.hardware.schedgenius.ISmartGaming
        public void active(int i2, b bVar) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // vendor.xring.hardware.schedgenius.ISmartGaming
        public void change(int i2, int i3) {
        }

        @Override // vendor.xring.hardware.schedgenius.ISmartGaming
        public void pause() {
        }

        @Override // vendor.xring.hardware.schedgenius.ISmartGaming
        public void sendCmd(String str) {
        }

        @Override // vendor.xring.hardware.schedgenius.ISmartGaming
        public void start(vendor.xring.hardware.schedgenius.a aVar) {
        }
    }

    public static abstract class Stub extends Binder implements ISmartGaming {
        static final int TRANSACTION_active = 2;
        static final int TRANSACTION_change = 3;
        static final int TRANSACTION_pause = 4;
        static final int TRANSACTION_sendCmd = 5;
        static final int TRANSACTION_start = 1;

        private static class Proxy implements ISmartGaming {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // vendor.xring.hardware.schedgenius.ISmartGaming
            public void active(int i2, b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartGaming.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    a.d(parcelObtain, bVar, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // vendor.xring.hardware.schedgenius.ISmartGaming
            public void change(int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartGaming.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISmartGaming.DESCRIPTOR;
            }

            @Override // vendor.xring.hardware.schedgenius.ISmartGaming
            public void pause() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartGaming.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.schedgenius.ISmartGaming
            public void sendCmd(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartGaming.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.schedgenius.ISmartGaming
            public void start(vendor.xring.hardware.schedgenius.a aVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartGaming.DESCRIPTOR);
                    a.d(parcelObtain, aVar, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISmartGaming.DESCRIPTOR);
        }

        public static ISmartGaming asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISmartGaming.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISmartGaming)) ? new Proxy(iBinder) : (ISmartGaming) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(ISmartGaming.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(ISmartGaming.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                start((vendor.xring.hardware.schedgenius.a) a.c(parcel, vendor.xring.hardware.schedgenius.a.CREATOR));
                parcel2.writeNoException();
            } else if (i2 == 2) {
                active(parcel.readInt(), (b) a.c(parcel, b.CREATOR));
            } else if (i2 == 3) {
                change(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
            } else if (i2 == 4) {
                pause();
                parcel2.writeNoException();
            } else {
                if (i2 != 5) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                sendCmd(parcel.readString());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void d(Parcel parcel, T t2, int i2) {
            if (t2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t2.writeToParcel(parcel, i2);
            }
        }
    }

    void active(int i2, b bVar);

    void change(int i2, int i3);

    void pause();

    void sendCmd(String str);

    void start(vendor.xring.hardware.schedgenius.a aVar);
}
