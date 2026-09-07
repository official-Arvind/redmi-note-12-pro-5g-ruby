package com.xiaomi.joyose.securitycenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IGPUTunerInterface extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.securitycenter.IGPUTunerInterface";

    public static class Default implements IGPUTunerInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean checkSupportGpuTuner() {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean checkSupportUgd() {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean deleteProfile(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean enableSuperResolutionWithFrameInsert(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean getAlrState(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public float getAppScale(String str) {
            return 0.0f;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public int getFrameInsertingOrSuperResolution(String str) {
            return 0;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public int[] getPictureEnhanceSupportType(String str) {
            return null;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean getPictureEnhancement(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public List<b> getProfile(String str) {
            return null;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public List<String> getProfiles() {
            return null;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public int getSpecialUIMessageType(String str) {
            return 0;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public String getSupportUPQModeAppList() {
            return null;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public String getSupportVRSAppStatus() {
            return null;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean isSupportAlr(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public int isSupportGameEnhancePkg(String str) {
            return 0;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean isSupportSuperResolutionWithFrameInsert(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void removeGraphicMode(String str) {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void resetAppScale(String str) {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean saveProfile(String str, List<b> list) {
            return false;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setAlrState(String str, boolean z2) {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setAppScale(String str, float f2) {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setFrameInsertingOrSuperResolution(String str, int i2) {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setGraphicMode(String str) {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setPerformancePolicy(String str, int i2) {
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setPictureEnhancement(String str, boolean z2) {
        }
    }

    public static abstract class Stub extends Binder implements IGPUTunerInterface {
        static final int TRANSACTION_checkSupportGpuTuner = 10;
        static final int TRANSACTION_checkSupportUgd = 11;
        static final int TRANSACTION_deleteProfile = 5;
        static final int TRANSACTION_enableSuperResolutionWithFrameInsert = 19;
        static final int TRANSACTION_getAlrState = 25;
        static final int TRANSACTION_getAppScale = 3;
        static final int TRANSACTION_getFrameInsertingOrSuperResolution = 15;
        static final int TRANSACTION_getPictureEnhanceSupportType = 20;
        static final int TRANSACTION_getPictureEnhancement = 13;
        static final int TRANSACTION_getProfile = 7;
        static final int TRANSACTION_getProfiles = 6;
        static final int TRANSACTION_getSpecialUIMessageType = 23;
        static final int TRANSACTION_getSupportUPQModeAppList = 17;
        static final int TRANSACTION_getSupportVRSAppStatus = 18;
        static final int TRANSACTION_isSupportAlr = 24;
        static final int TRANSACTION_isSupportGameEnhancePkg = 16;
        static final int TRANSACTION_isSupportSuperResolutionWithFrameInsert = 21;
        static final int TRANSACTION_removeGraphicMode = 9;
        static final int TRANSACTION_resetAppScale = 2;
        static final int TRANSACTION_saveProfile = 4;
        static final int TRANSACTION_setAlrState = 26;
        static final int TRANSACTION_setAppScale = 1;
        static final int TRANSACTION_setFrameInsertingOrSuperResolution = 14;
        static final int TRANSACTION_setGraphicMode = 8;
        static final int TRANSACTION_setPerformancePolicy = 22;
        static final int TRANSACTION_setPictureEnhancement = 12;

        private static class Proxy implements IGPUTunerInterface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean checkSupportGpuTuner() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean checkSupportUgd() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean deleteProfile(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean enableSuperResolutionWithFrameInsert(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean getAlrState(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public float getAppScale(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readFloat();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public int getFrameInsertingOrSuperResolution(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IGPUTunerInterface.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public int[] getPictureEnhanceSupportType(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean getPictureEnhancement(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public List<b> getProfile(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(b.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public List<String> getProfiles() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public int getSpecialUIMessageType(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public String getSupportUPQModeAppList() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public String getSupportVRSAppStatus() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean isSupportAlr(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public int isSupportGameEnhancePkg(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean isSupportSuperResolutionWithFrameInsert(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public void removeGraphicMode(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public void resetAppScale(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public boolean saveProfile(String str, List<b> list) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    a.b(parcelObtain, list, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public void setAlrState(String str, boolean z2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_setAlrState, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public void setAppScale(String str, float f2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeFloat(f2);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public void setFrameInsertingOrSuperResolution(String str, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public void setGraphicMode(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public void setPerformancePolicy(String str, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(22, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
            public void setPictureEnhancement(String str, boolean z2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGPUTunerInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGPUTunerInterface.DESCRIPTOR);
        }

        public static IGPUTunerInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGPUTunerInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGPUTunerInterface)) ? new Proxy(iBinder) : (IGPUTunerInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGPUTunerInterface.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGPUTunerInterface.DESCRIPTOR);
                return true;
            }
            switch (i2) {
                case 1:
                    setAppScale(parcel.readString(), parcel.readFloat());
                    return true;
                case 2:
                    resetAppScale(parcel.readString());
                    return true;
                case 3:
                    float appScale = getAppScale(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeFloat(appScale);
                    return true;
                case 4:
                    boolean zSaveProfile = saveProfile(parcel.readString(), parcel.createTypedArrayList(b.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zSaveProfile ? 1 : 0);
                    return true;
                case 5:
                    boolean zDeleteProfile = deleteProfile(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zDeleteProfile ? 1 : 0);
                    return true;
                case 6:
                    List<String> profiles = getProfiles();
                    parcel2.writeNoException();
                    parcel2.writeStringList(profiles);
                    return true;
                case 7:
                    List<b> profile = getProfile(parcel.readString());
                    parcel2.writeNoException();
                    a.b(parcel2, profile, 1);
                    return true;
                case 8:
                    setGraphicMode(parcel.readString());
                    return true;
                case 9:
                    removeGraphicMode(parcel.readString());
                    return true;
                case 10:
                    boolean zCheckSupportGpuTuner = checkSupportGpuTuner();
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckSupportGpuTuner ? 1 : 0);
                    return true;
                case 11:
                    boolean zCheckSupportUgd = checkSupportUgd();
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckSupportUgd ? 1 : 0);
                    return true;
                case 12:
                    setPictureEnhancement(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    boolean pictureEnhancement = getPictureEnhancement(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(pictureEnhancement ? 1 : 0);
                    return true;
                case 14:
                    setFrameInsertingOrSuperResolution(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    int frameInsertingOrSuperResolution = getFrameInsertingOrSuperResolution(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(frameInsertingOrSuperResolution);
                    return true;
                case 16:
                    int iIsSupportGameEnhancePkg = isSupportGameEnhancePkg(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsSupportGameEnhancePkg);
                    return true;
                case 17:
                    String supportUPQModeAppList = getSupportUPQModeAppList();
                    parcel2.writeNoException();
                    parcel2.writeString(supportUPQModeAppList);
                    return true;
                case 18:
                    String supportVRSAppStatus = getSupportVRSAppStatus();
                    parcel2.writeNoException();
                    parcel2.writeString(supportVRSAppStatus);
                    return true;
                case 19:
                    boolean zEnableSuperResolutionWithFrameInsert = enableSuperResolutionWithFrameInsert(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zEnableSuperResolutionWithFrameInsert ? 1 : 0);
                    return true;
                case 20:
                    int[] pictureEnhanceSupportType = getPictureEnhanceSupportType(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeIntArray(pictureEnhanceSupportType);
                    return true;
                case 21:
                    boolean zIsSupportSuperResolutionWithFrameInsert = isSupportSuperResolutionWithFrameInsert(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSupportSuperResolutionWithFrameInsert ? 1 : 0);
                    return true;
                case 22:
                    setPerformancePolicy(parcel.readString(), parcel.readInt());
                    return true;
                case 23:
                    int specialUIMessageType = getSpecialUIMessageType(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(specialUIMessageType);
                    return true;
                case 24:
                    boolean zIsSupportAlr = isSupportAlr(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSupportAlr ? 1 : 0);
                    return true;
                case 25:
                    boolean alrState = getAlrState(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(alrState ? 1 : 0);
                    return true;
                case TRANSACTION_setAlrState /* 26 */:
                    setAlrState(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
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

    boolean checkSupportGpuTuner();

    boolean checkSupportUgd();

    boolean deleteProfile(String str);

    boolean enableSuperResolutionWithFrameInsert(String str);

    boolean getAlrState(String str);

    float getAppScale(String str);

    int getFrameInsertingOrSuperResolution(String str);

    int[] getPictureEnhanceSupportType(String str);

    boolean getPictureEnhancement(String str);

    List<b> getProfile(String str);

    List<String> getProfiles();

    int getSpecialUIMessageType(String str);

    String getSupportUPQModeAppList();

    String getSupportVRSAppStatus();

    boolean isSupportAlr(String str);

    int isSupportGameEnhancePkg(String str);

    boolean isSupportSuperResolutionWithFrameInsert(String str);

    void removeGraphicMode(String str);

    void resetAppScale(String str);

    boolean saveProfile(String str, List<b> list);

    void setAlrState(String str, boolean z2);

    void setAppScale(String str, float f2);

    void setFrameInsertingOrSuperResolution(String str, int i2);

    void setGraphicMode(String str);

    void setPerformancePolicy(String str, int i2);

    void setPictureEnhancement(String str, boolean z2);
}
