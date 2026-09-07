package com.xiaomi.joyose;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IJoyoseInterface extends IInterface {
    public static final String DESCRIPTOR = "com.xiaomi.joyose.IJoyoseInterface";

    public static class Default implements IJoyoseInterface {
        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void MiPlatformBoosterForOneway(int i2, String str) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public String MiPlatformBoosterForSync(int i2, String str) {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public boolean checkIfGameIsSupported(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public boolean checkIfSupportFrameInsert(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public boolean checkIfSupportGameRender(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public boolean checkIfsupportxIntfps(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void chooseClusterForTid(String str) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public List<String> getGameMotorAppList() {
            return null;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void getGameRenderAppInfo(String str, int i2, int i3) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void getGameRenderFrameInfo(String str, int i2, int i3, int i4) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void getGameRenderWaitForever(String str) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void handleGameBoosterForOneway(int i2, String str) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public String handleGameBoosterForSync(int i2, String str) {
            return null;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void invokeOneway(String str, Bundle bundle) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public Bundle invokeSync(String str, Bundle bundle) {
            return null;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public boolean isJoyoseQuerySupport(String str) {
            return false;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public int isMiGLEnabled(int i2) {
            return 0;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void predictAppBucketLevel(String str) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void predictAppsBucketLevel(List<String> list, int i2) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public String queryConfigs(int i2) {
            return null;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public String queryForceBuffersUserDimensionsConfig(String str) {
            return null;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public String querySettingsByAppName(String str) {
            return null;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public String queryVKSettingsByAppName(String str) {
            return null;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void rcsInitSuccess(String str) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void registerCallbackInner(int i2, String str, IMiGameBoosterCallback iMiGameBoosterCallback) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void registerGameEngineListener(int i2, IGameEngineCallback iGameEngineCallback) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void registerGameInfoUpdate(String str, IGameInfoUpdate iGameInfoUpdate) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void registerGameStatusChangeCallback(IGameStatusChangeCallback iGameStatusChangeCallback) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void registerMiPlatformBoosterListener(int i2, IMiGameBoosterCallback iMiGameBoosterCallback) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void registerMonitorSurface(String str, IMonitorSurface iMonitorSurface) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public int regulateGameFpsByMiFT(String str, int i2) {
            return 0;
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void sendGyroData(String str) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void setCommonVrsParams(int i2, String str) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void unRegisterCallbackInner(String str, IMiGameBoosterCallback iMiGameBoosterCallback) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void unRegisterGameEngineListener(IGameEngineCallback iGameEngineCallback) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void unRegisterGameStatusChangeCallback(IGameStatusChangeCallback iGameStatusChangeCallback) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void unRegisterMiPlatformBoosterListener(IMiGameBoosterCallback iMiGameBoosterCallback) {
        }

        @Override // com.xiaomi.joyose.IJoyoseInterface
        public void unregisterMonitorSurface(String str, IMonitorSurface iMonitorSurface) {
        }
    }

    public static abstract class Stub extends Binder implements IJoyoseInterface {
        static final int TRANSACTION_MiPlatformBoosterForOneway = 7;
        static final int TRANSACTION_MiPlatformBoosterForSync = 8;
        static final int TRANSACTION_checkIfGameIsSupported = 20;
        static final int TRANSACTION_checkIfSupportFrameInsert = 22;
        static final int TRANSACTION_checkIfSupportGameRender = 38;
        static final int TRANSACTION_checkIfsupportxIntfps = 26;
        static final int TRANSACTION_chooseClusterForTid = 23;
        static final int TRANSACTION_getGameMotorAppList = 9;
        static final int TRANSACTION_getGameRenderAppInfo = 32;
        static final int TRANSACTION_getGameRenderFrameInfo = 33;
        static final int TRANSACTION_getGameRenderWaitForever = 34;
        static final int TRANSACTION_handleGameBoosterForOneway = 3;
        static final int TRANSACTION_handleGameBoosterForSync = 4;
        static final int TRANSACTION_invokeOneway = 16;
        static final int TRANSACTION_invokeSync = 17;
        static final int TRANSACTION_isJoyoseQuerySupport = 25;
        static final int TRANSACTION_isMiGLEnabled = 11;
        static final int TRANSACTION_predictAppBucketLevel = 5;
        static final int TRANSACTION_predictAppsBucketLevel = 6;
        static final int TRANSACTION_queryConfigs = 12;
        static final int TRANSACTION_queryForceBuffersUserDimensionsConfig = 21;
        static final int TRANSACTION_querySettingsByAppName = 13;
        static final int TRANSACTION_queryVKSettingsByAppName = 30;
        static final int TRANSACTION_rcsInitSuccess = 29;
        static final int TRANSACTION_registerCallbackInner = 18;
        static final int TRANSACTION_registerGameEngineListener = 1;
        static final int TRANSACTION_registerGameInfoUpdate = 35;
        static final int TRANSACTION_registerGameStatusChangeCallback = 36;
        static final int TRANSACTION_registerMiPlatformBoosterListener = 14;
        static final int TRANSACTION_registerMonitorSurface = 27;
        static final int TRANSACTION_regulateGameFpsByMiFT = 31;
        static final int TRANSACTION_sendGyroData = 10;
        static final int TRANSACTION_setCommonVrsParams = 24;
        static final int TRANSACTION_unRegisterCallbackInner = 19;
        static final int TRANSACTION_unRegisterGameEngineListener = 2;
        static final int TRANSACTION_unRegisterGameStatusChangeCallback = 37;
        static final int TRANSACTION_unRegisterMiPlatformBoosterListener = 15;
        static final int TRANSACTION_unregisterMonitorSurface = 28;

        private static class Proxy implements IJoyoseInterface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void MiPlatformBoosterForOneway(int i2, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public String MiPlatformBoosterForSync(int i2, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public boolean checkIfGameIsSupported(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public boolean checkIfSupportFrameInsert(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public boolean checkIfSupportGameRender(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_checkIfSupportGameRender, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public boolean checkIfsupportxIntfps(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_checkIfsupportxIntfps, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void chooseClusterForTid(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(23, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public List<String> getGameMotorAppList() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void getGameRenderAppInfo(String str, int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(Stub.TRANSACTION_getGameRenderAppInfo, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void getGameRenderFrameInfo(String str, int i2, int i3, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(33, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void getGameRenderWaitForever(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(34, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IJoyoseInterface.DESCRIPTOR;
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void handleGameBoosterForOneway(int i2, String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public String handleGameBoosterForSync(int i2, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void invokeOneway(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    a.d(parcelObtain, bundle, 0);
                    this.mRemote.transact(16, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public Bundle invokeSync(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    a.d(parcelObtain, bundle, 0);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) a.c(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public boolean isJoyoseQuerySupport(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public int isMiGLEnabled(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void predictAppBucketLevel(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void predictAppsBucketLevel(List<String> list, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public String queryConfigs(int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public String queryForceBuffersUserDimensionsConfig(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public String querySettingsByAppName(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public String queryVKSettingsByAppName(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_queryVKSettingsByAppName, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void rcsInitSuccess(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void registerCallbackInner(int i2, String str, IMiGameBoosterCallback iMiGameBoosterCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iMiGameBoosterCallback);
                    this.mRemote.transact(18, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void registerGameEngineListener(int i2, IGameEngineCallback iGameEngineCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongInterface(iGameEngineCallback);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void registerGameInfoUpdate(String str, IGameInfoUpdate iGameInfoUpdate) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iGameInfoUpdate);
                    this.mRemote.transact(Stub.TRANSACTION_registerGameInfoUpdate, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void registerGameStatusChangeCallback(IGameStatusChangeCallback iGameStatusChangeCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGameStatusChangeCallback);
                    this.mRemote.transact(36, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void registerMiPlatformBoosterListener(int i2, IMiGameBoosterCallback iMiGameBoosterCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongInterface(iMiGameBoosterCallback);
                    this.mRemote.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void registerMonitorSurface(String str, IMonitorSurface iMonitorSurface) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iMonitorSurface);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public int regulateGameFpsByMiFT(String str, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void sendGyroData(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void setCommonVrsParams(int i2, String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(24, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void unRegisterCallbackInner(String str, IMiGameBoosterCallback iMiGameBoosterCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iMiGameBoosterCallback);
                    this.mRemote.transact(19, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void unRegisterGameEngineListener(IGameEngineCallback iGameEngineCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGameEngineCallback);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void unRegisterGameStatusChangeCallback(IGameStatusChangeCallback iGameStatusChangeCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGameStatusChangeCallback);
                    this.mRemote.transact(37, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void unRegisterMiPlatformBoosterListener(IMiGameBoosterCallback iMiGameBoosterCallback) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iMiGameBoosterCallback);
                    this.mRemote.transact(15, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.joyose.IJoyoseInterface
            public void unregisterMonitorSurface(String str, IMonitorSurface iMonitorSurface) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IJoyoseInterface.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iMonitorSurface);
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IJoyoseInterface.DESCRIPTOR);
        }

        public static IJoyoseInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IJoyoseInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IJoyoseInterface)) ? new Proxy(iBinder) : (IJoyoseInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IJoyoseInterface.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IJoyoseInterface.DESCRIPTOR);
                return true;
            }
            switch (i2) {
                case 1:
                    registerGameEngineListener(parcel.readInt(), IGameEngineCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 2:
                    unRegisterGameEngineListener(IGameEngineCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 3:
                    handleGameBoosterForOneway(parcel.readInt(), parcel.readString());
                    return true;
                case 4:
                    String strHandleGameBoosterForSync = handleGameBoosterForSync(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strHandleGameBoosterForSync);
                    return true;
                case 5:
                    predictAppBucketLevel(parcel.readString());
                    return true;
                case 6:
                    predictAppsBucketLevel(parcel.createStringArrayList(), parcel.readInt());
                    return true;
                case 7:
                    MiPlatformBoosterForOneway(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    String strMiPlatformBoosterForSync = MiPlatformBoosterForSync(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMiPlatformBoosterForSync);
                    return true;
                case 9:
                    List<String> gameMotorAppList = getGameMotorAppList();
                    parcel2.writeNoException();
                    parcel2.writeStringList(gameMotorAppList);
                    return true;
                case 10:
                    sendGyroData(parcel.readString());
                    return true;
                case 11:
                    int iIsMiGLEnabled = isMiGLEnabled(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsMiGLEnabled);
                    return true;
                case 12:
                    String strQueryConfigs = queryConfigs(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strQueryConfigs);
                    return true;
                case 13:
                    String strQuerySettingsByAppName = querySettingsByAppName(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strQuerySettingsByAppName);
                    return true;
                case 14:
                    registerMiPlatformBoosterListener(parcel.readInt(), IMiGameBoosterCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 15:
                    unRegisterMiPlatformBoosterListener(IMiGameBoosterCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 16:
                    invokeOneway(parcel.readString(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 17:
                    Bundle bundleInvokeSync = invokeSync(parcel.readString(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    a.d(parcel2, bundleInvokeSync, 1);
                    return true;
                case 18:
                    registerCallbackInner(parcel.readInt(), parcel.readString(), IMiGameBoosterCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 19:
                    unRegisterCallbackInner(parcel.readString(), IMiGameBoosterCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 20:
                    boolean zCheckIfGameIsSupported = checkIfGameIsSupported(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckIfGameIsSupported ? 1 : 0);
                    return true;
                case 21:
                    String strQueryForceBuffersUserDimensionsConfig = queryForceBuffersUserDimensionsConfig(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strQueryForceBuffersUserDimensionsConfig);
                    return true;
                case 22:
                    boolean zCheckIfSupportFrameInsert = checkIfSupportFrameInsert(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckIfSupportFrameInsert ? 1 : 0);
                    return true;
                case 23:
                    chooseClusterForTid(parcel.readString());
                    return true;
                case 24:
                    setCommonVrsParams(parcel.readInt(), parcel.readString());
                    return true;
                case 25:
                    boolean zIsJoyoseQuerySupport = isJoyoseQuerySupport(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsJoyoseQuerySupport ? 1 : 0);
                    return true;
                case TRANSACTION_checkIfsupportxIntfps /* 26 */:
                    boolean zCheckIfsupportxIntfps = checkIfsupportxIntfps(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckIfsupportxIntfps ? 1 : 0);
                    return true;
                case 27:
                    registerMonitorSurface(parcel.readString(), IMonitorSurface.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 28:
                    unregisterMonitorSurface(parcel.readString(), IMonitorSurface.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 29:
                    rcsInitSuccess(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_queryVKSettingsByAppName /* 30 */:
                    String strQueryVKSettingsByAppName = queryVKSettingsByAppName(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strQueryVKSettingsByAppName);
                    return true;
                case 31:
                    int iRegulateGameFpsByMiFT = regulateGameFpsByMiFT(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iRegulateGameFpsByMiFT);
                    return true;
                case TRANSACTION_getGameRenderAppInfo /* 32 */:
                    getGameRenderAppInfo(parcel.readString(), parcel.readInt(), parcel.readInt());
                    return true;
                case 33:
                    getGameRenderFrameInfo(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 34:
                    getGameRenderWaitForever(parcel.readString());
                    return true;
                case TRANSACTION_registerGameInfoUpdate /* 35 */:
                    registerGameInfoUpdate(parcel.readString(), IGameInfoUpdate.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 36:
                    registerGameStatusChangeCallback(IGameStatusChangeCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 37:
                    unRegisterGameStatusChangeCallback(IGameStatusChangeCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case TRANSACTION_checkIfSupportGameRender /* 38 */:
                    boolean zCheckIfSupportGameRender = checkIfSupportGameRender(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckIfSupportGameRender ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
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

    void MiPlatformBoosterForOneway(int i2, String str);

    String MiPlatformBoosterForSync(int i2, String str);

    boolean checkIfGameIsSupported(String str);

    boolean checkIfSupportFrameInsert(String str);

    boolean checkIfSupportGameRender(String str);

    boolean checkIfsupportxIntfps(String str);

    void chooseClusterForTid(String str);

    List<String> getGameMotorAppList();

    void getGameRenderAppInfo(String str, int i2, int i3);

    void getGameRenderFrameInfo(String str, int i2, int i3, int i4);

    void getGameRenderWaitForever(String str);

    void handleGameBoosterForOneway(int i2, String str);

    String handleGameBoosterForSync(int i2, String str);

    void invokeOneway(String str, Bundle bundle);

    Bundle invokeSync(String str, Bundle bundle);

    boolean isJoyoseQuerySupport(String str);

    int isMiGLEnabled(int i2);

    void predictAppBucketLevel(String str);

    void predictAppsBucketLevel(List<String> list, int i2);

    String queryConfigs(int i2);

    String queryForceBuffersUserDimensionsConfig(String str);

    String querySettingsByAppName(String str);

    String queryVKSettingsByAppName(String str);

    void rcsInitSuccess(String str);

    void registerCallbackInner(int i2, String str, IMiGameBoosterCallback iMiGameBoosterCallback);

    void registerGameEngineListener(int i2, IGameEngineCallback iGameEngineCallback);

    void registerGameInfoUpdate(String str, IGameInfoUpdate iGameInfoUpdate);

    void registerGameStatusChangeCallback(IGameStatusChangeCallback iGameStatusChangeCallback);

    void registerMiPlatformBoosterListener(int i2, IMiGameBoosterCallback iMiGameBoosterCallback);

    void registerMonitorSurface(String str, IMonitorSurface iMonitorSurface);

    int regulateGameFpsByMiFT(String str, int i2);

    void sendGyroData(String str);

    void setCommonVrsParams(int i2, String str);

    void unRegisterCallbackInner(String str, IMiGameBoosterCallback iMiGameBoosterCallback);

    void unRegisterGameEngineListener(IGameEngineCallback iGameEngineCallback);

    void unRegisterGameStatusChangeCallback(IGameStatusChangeCallback iGameStatusChangeCallback);

    void unRegisterMiPlatformBoosterListener(IMiGameBoosterCallback iMiGameBoosterCallback);

    void unregisterMonitorSurface(String str, IMonitorSurface iMonitorSurface);
}
