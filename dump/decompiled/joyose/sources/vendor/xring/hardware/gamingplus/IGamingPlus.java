package vendor.xring.hardware.gamingplus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IGamingPlus extends IInterface {
    public static final String DESCRIPTOR = "vendor.xring.hardware.gamingplus.IGamingPlus";

    public static class Default implements IGamingPlus {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public boolean deleteProfile(String str) {
            return false;
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public List<vendor.xring.hardware.gamingplus.a> getProfile(String str) {
            return null;
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public String getProfileStr() {
            return null;
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public List<String> getProfiles() {
            return null;
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public void notifyGamingPlusMsg(String str, String str2) {
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public void registerChangeCallback(IGamingFeatureChangeCallback iGamingFeatureChangeCallback, String str) {
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public void registerMsgCallback(IGamingStatusChangeCallback iGamingStatusChangeCallback, String str) {
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public void releasePerfPolicy(String str, int i2) {
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public void sendSmartGamingCmd(String str) {
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public void setClientBinder(IBinder iBinder) {
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public int setPerfPolicy(String str, int i2) {
            return 0;
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingPlus
        public boolean setProfile(String str, List<vendor.xring.hardware.gamingplus.a> list) {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements IGamingPlus {
        static final int TRANSACTION_deleteProfile = 2;
        static final int TRANSACTION_getProfile = 3;
        static final int TRANSACTION_getProfileStr = 4;
        static final int TRANSACTION_getProfiles = 5;
        static final int TRANSACTION_notifyGamingPlusMsg = 11;
        static final int TRANSACTION_registerChangeCallback = 7;
        static final int TRANSACTION_registerMsgCallback = 12;
        static final int TRANSACTION_releasePerfPolicy = 9;
        static final int TRANSACTION_sendSmartGamingCmd = 10;
        static final int TRANSACTION_setClientBinder = 6;
        static final int TRANSACTION_setPerfPolicy = 8;
        static final int TRANSACTION_setProfile = 1;

        private static class Proxy implements IGamingPlus {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public boolean deleteProfile(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IGamingPlus.DESCRIPTOR;
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public List<vendor.xring.hardware.gamingplus.a> getProfile(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(vendor.xring.hardware.gamingplus.a.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public String getProfileStr() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public List<String> getProfiles() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public void notifyGamingPlusMsg(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public void registerChangeCallback(IGamingFeatureChangeCallback iGamingFeatureChangeCallback, String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGamingFeatureChangeCallback);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public void registerMsgCallback(IGamingStatusChangeCallback iGamingStatusChangeCallback, String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGamingStatusChangeCallback);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public void releasePerfPolicy(String str, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public void sendSmartGamingCmd(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public void setClientBinder(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public int setPerfPolicy(String str, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xring.hardware.gamingplus.IGamingPlus
            public boolean setProfile(String str, List<vendor.xring.hardware.gamingplus.a> list) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGamingPlus.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    a.b(parcelObtain, list, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGamingPlus.DESCRIPTOR);
        }

        public static IGamingPlus asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGamingPlus.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGamingPlus)) ? new Proxy(iBinder) : (IGamingPlus) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGamingPlus.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGamingPlus.DESCRIPTOR);
                return true;
            }
            switch (i2) {
                case 1:
                    boolean profile = setProfile(parcel.readString(), parcel.createTypedArrayList(vendor.xring.hardware.gamingplus.a.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(profile ? 1 : 0);
                    return true;
                case 2:
                    boolean zDeleteProfile = deleteProfile(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zDeleteProfile ? 1 : 0);
                    return true;
                case 3:
                    List<vendor.xring.hardware.gamingplus.a> profile2 = getProfile(parcel.readString());
                    parcel2.writeNoException();
                    a.b(parcel2, profile2, 1);
                    return true;
                case 4:
                    String profileStr = getProfileStr();
                    parcel2.writeNoException();
                    parcel2.writeString(profileStr);
                    return true;
                case 5:
                    List<String> profiles = getProfiles();
                    parcel2.writeNoException();
                    parcel2.writeStringList(profiles);
                    return true;
                case 6:
                    setClientBinder(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    registerChangeCallback(IGamingFeatureChangeCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                    return true;
                case 8:
                    int perfPolicy = setPerfPolicy(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(perfPolicy);
                    return true;
                case 9:
                    releasePerfPolicy(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    sendSmartGamingCmd(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    notifyGamingPlusMsg(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    registerMsgCallback(IGamingStatusChangeCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }
    }

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void b(Parcel parcel, List<T> list, int i2) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i3 = 0; i3 < size; i3++) {
                c(parcel, list.get(i3), i2);
            }
        }

        private static <T extends Parcelable> void c(Parcel parcel, T t2, int i2) {
            if (t2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t2.writeToParcel(parcel, i2);
            }
        }
    }

    boolean deleteProfile(String str);

    List<vendor.xring.hardware.gamingplus.a> getProfile(String str);

    String getProfileStr();

    List<String> getProfiles();

    void notifyGamingPlusMsg(String str, String str2);

    void registerChangeCallback(IGamingFeatureChangeCallback iGamingFeatureChangeCallback, String str);

    void registerMsgCallback(IGamingStatusChangeCallback iGamingStatusChangeCallback, String str);

    void releasePerfPolicy(String str, int i2);

    void sendSmartGamingCmd(String str);

    void setClientBinder(IBinder iBinder);

    int setPerfPolicy(String str, int i2);

    boolean setProfile(String str, List<vendor.xring.hardware.gamingplus.a> list);
}
