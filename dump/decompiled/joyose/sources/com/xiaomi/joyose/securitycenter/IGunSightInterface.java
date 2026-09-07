package com.xiaomi.joyose.securitycenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IGunSightInterface extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.securitycenter.IGunSightInterface";

    public static class Default implements IGunSightInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
        public void setBinder(IBinder iBinder) {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
        public void startGunSight() {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
        public void stopGunSight() {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
        public void updateGunSightConfig(int i2, int i3, int i4) {
        }
    }

    public static abstract class Stub extends Binder implements IGunSightInterface {
        static final int TRANSACTION_setBinder = 4;
        static final int TRANSACTION_startGunSight = 1;
        static final int TRANSACTION_stopGunSight = 2;
        static final int TRANSACTION_updateGunSightConfig = 3;

        private static class Proxy implements IGunSightInterface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGunSightInterface.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
            public void setBinder(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGunSightInterface.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
            public void startGunSight() {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGunSightInterface.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
            public void stopGunSight() {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGunSightInterface.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGunSightInterface
            public void updateGunSightConfig(int i2, int i3, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGunSightInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGunSightInterface.DESCRIPTOR);
        }

        public static IGunSightInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGunSightInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGunSightInterface)) ? new Proxy(iBinder) : (IGunSightInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGunSightInterface.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGunSightInterface.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                startGunSight();
            } else if (i2 == 2) {
                stopGunSight();
            } else if (i2 == 3) {
                updateGunSightConfig(parcel.readInt(), parcel.readInt(), parcel.readInt());
            } else {
                if (i2 != 4) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                setBinder(parcel.readStrongBinder());
            }
            return true;
        }
    }

    void setBinder(IBinder iBinder);

    void startGunSight();

    void stopGunSight();

    void updateGunSightConfig(int i2, int i3, int i4);
}
