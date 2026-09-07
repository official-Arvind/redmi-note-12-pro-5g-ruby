package com.miui.powerkeeper;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.miui.powerkeeper.ui.AppStateInfo;
import com.miui.powerkeeper.ui.IAppActiveUIChangedListener;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IPowerKeeper extends IInterface {
    public static final String DESCRIPTOR = "com.miui.powerkeeper.IPowerKeeper";

    public static class Default implements IPowerKeeper {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.powerkeeper.IPowerKeeper
        public List<AppStateInfo> getHideModeAppInfoList() {
            return null;
        }

        @Override // com.miui.powerkeeper.IPowerKeeper
        public int getPowerSaveAppConfigure(Bundle bundle, Bundle bundle2) {
            return 0;
        }

        @Override // com.miui.powerkeeper.IPowerKeeper
        public boolean isSupportVideoEnhancePkg(String str) {
            return false;
        }

        @Override // com.miui.powerkeeper.IPowerKeeper
        public void registerAppActiveState(IAppActiveUIChangedListener iAppActiveUIChangedListener) {
        }

        @Override // com.miui.powerkeeper.IPowerKeeper
        public void restrictAppQuick(int i2) {
        }

        @Override // com.miui.powerkeeper.IPowerKeeper
        public int setPowerSaveAppConfigure(Bundle bundle) {
            return 0;
        }

        @Override // com.miui.powerkeeper.IPowerKeeper
        public void unRegisterAppActiveState(IAppActiveUIChangedListener iAppActiveUIChangedListener) {
        }
    }

    public static abstract class Stub extends Binder implements IPowerKeeper {
        static final int TRANSACTION_getHideModeAppInfoList = 4;
        static final int TRANSACTION_getPowerSaveAppConfigure = 3;
        static final int TRANSACTION_isSupportVideoEnhancePkg = 7;
        static final int TRANSACTION_registerAppActiveState = 5;
        static final int TRANSACTION_restrictAppQuick = 1;
        static final int TRANSACTION_setPowerSaveAppConfigure = 2;
        static final int TRANSACTION_unRegisterAppActiveState = 6;

        private static class Proxy implements IPowerKeeper {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.powerkeeper.IPowerKeeper
            public List<AppStateInfo> getHideModeAppInfoList() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPowerKeeper.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(AppStateInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IPowerKeeper.DESCRIPTOR;
            }

            @Override // com.miui.powerkeeper.IPowerKeeper
            public int getPowerSaveAppConfigure(Bundle bundle, Bundle bundle2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPowerKeeper.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i2 = parcelObtain2.readInt();
                    if (parcelObtain2.readInt() != 0) {
                        bundle2.readFromParcel(parcelObtain2);
                    }
                    return i2;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miui.powerkeeper.IPowerKeeper
            public boolean isSupportVideoEnhancePkg(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPowerKeeper.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miui.powerkeeper.IPowerKeeper
            public void registerAppActiveState(IAppActiveUIChangedListener iAppActiveUIChangedListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPowerKeeper.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iAppActiveUIChangedListener);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miui.powerkeeper.IPowerKeeper
            public void restrictAppQuick(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPowerKeeper.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miui.powerkeeper.IPowerKeeper
            public int setPowerSaveAppConfigure(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPowerKeeper.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miui.powerkeeper.IPowerKeeper
            public void unRegisterAppActiveState(IAppActiveUIChangedListener iAppActiveUIChangedListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPowerKeeper.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iAppActiveUIChangedListener);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPowerKeeper.DESCRIPTOR);
        }

        public static IPowerKeeper asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPowerKeeper.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPowerKeeper)) ? new Proxy(iBinder) : (IPowerKeeper) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IPowerKeeper.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IPowerKeeper.DESCRIPTOR);
                return true;
            }
            switch (i2) {
                case 1:
                    restrictAppQuick(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    int powerSaveAppConfigure = setPowerSaveAppConfigure((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(powerSaveAppConfigure);
                    return true;
                case 3:
                    Bundle bundle = (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR);
                    Bundle bundle2 = new Bundle();
                    int powerSaveAppConfigure2 = getPowerSaveAppConfigure(bundle, bundle2);
                    parcel2.writeNoException();
                    parcel2.writeInt(powerSaveAppConfigure2);
                    _Parcel.writeTypedObject(parcel2, bundle2, 1);
                    return true;
                case 4:
                    List<AppStateInfo> hideModeAppInfoList = getHideModeAppInfoList();
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, hideModeAppInfoList, 1);
                    return true;
                case 5:
                    registerAppActiveState(IAppActiveUIChangedListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    unRegisterAppActiveState(IAppActiveUIChangedListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    boolean zIsSupportVideoEnhancePkg = isSupportVideoEnhancePkg(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSupportVideoEnhancePkg ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> list, int i2) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i3 = 0; i3 < size; i3++) {
                writeTypedObject(parcel, list.get(i3), i2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t2, int i2) {
            if (t2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t2.writeToParcel(parcel, i2);
            }
        }
    }

    List<AppStateInfo> getHideModeAppInfoList();

    int getPowerSaveAppConfigure(Bundle bundle, Bundle bundle2);

    boolean isSupportVideoEnhancePkg(String str);

    void registerAppActiveState(IAppActiveUIChangedListener iAppActiveUIChangedListener);

    void restrictAppQuick(int i2);

    int setPowerSaveAppConfigure(Bundle bundle);

    void unRegisterAppActiveState(IAppActiveUIChangedListener iAppActiveUIChangedListener);
}
