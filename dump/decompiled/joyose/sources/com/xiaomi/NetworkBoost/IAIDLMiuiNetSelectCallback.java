package com.xiaomi.NetworkBoost;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IAIDLMiuiNetSelectCallback extends IInterface {

    public static abstract class Stub extends Binder implements IAIDLMiuiNetSelectCallback {

        public static class a implements IAIDLMiuiNetSelectCallback {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static IAIDLMiuiNetSelectCallback f910b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f911a;

            public a(IBinder iBinder) {
                this.f911a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f911a;
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback
            public final void avaliableBssidCb(List<String> list) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback");
                    parcelObtain.writeStringList(list);
                    if (this.f911a.transact(1, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().avaliableBssidCb(list);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback
            public final void connectionStatusCb(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback");
                    parcelObtain.writeInt(i2);
                    if (this.f911a.transact(2, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().connectionStatusCb(i2);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback");
        }

        public static IAIDLMiuiNetSelectCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAIDLMiuiNetSelectCallback)) ? new a(iBinder) : (IAIDLMiuiNetSelectCallback) iInterfaceQueryLocalInterface;
        }

        public static IAIDLMiuiNetSelectCallback getDefaultImpl() {
            return a.f910b;
        }

        public static boolean setDefaultImpl(IAIDLMiuiNetSelectCallback iAIDLMiuiNetSelectCallback) {
            if (a.f910b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iAIDLMiuiNetSelectCallback == null) {
                return false;
            }
            a.f910b = iAIDLMiuiNetSelectCallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 == 1) {
                parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback");
                avaliableBssidCb(parcel.createStringArrayList());
                return true;
            }
            if (i2 == 2) {
                parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback");
                connectionStatusCb(parcel.readInt());
                return true;
            }
            if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            parcel2.writeString("com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback");
            return true;
        }
    }

    void avaliableBssidCb(List<String> list);

    void connectionStatusCb(int i2);
}
