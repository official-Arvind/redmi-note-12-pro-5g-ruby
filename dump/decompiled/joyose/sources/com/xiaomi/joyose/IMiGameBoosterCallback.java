package com.xiaomi.joyose;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public interface IMiGameBoosterCallback extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.IMiGameBoosterCallback";

    public static class Default implements IMiGameBoosterCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.IMiGameBoosterCallback
        public void onEvent(int i2, Bundle bundle) {
        }

        @Override // com.xiaomi.joyose.IMiGameBoosterCallback
        public Bundle onEventSync(int i2, Bundle bundle) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IMiGameBoosterCallback {
        static final int TRANSACTION_onEvent = 1;
        static final int TRANSACTION_onEventSync = 2;

        private static class Proxy implements IMiGameBoosterCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMiGameBoosterCallback.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.IMiGameBoosterCallback
            public void onEvent(int i2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMiGameBoosterCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    a.d(parcelObtain, bundle, 0);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IMiGameBoosterCallback
            public Bundle onEventSync(int i2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMiGameBoosterCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    a.d(parcelObtain, bundle, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) a.c(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IMiGameBoosterCallback.DESCRIPTOR);
        }

        public static IMiGameBoosterCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IMiGameBoosterCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMiGameBoosterCallback)) ? new Proxy(iBinder) : (IMiGameBoosterCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IMiGameBoosterCallback.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IMiGameBoosterCallback.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                onEvent(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
            } else {
                if (i2 != 2) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                Bundle bundleOnEventSync = onEventSync(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                a.d(parcel2, bundleOnEventSync, 1);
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

    void onEvent(int i2, Bundle bundle);

    Bundle onEventSync(int i2, Bundle bundle);
}
