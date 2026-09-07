package android.os.irisconfig;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IIrisConfigService extends IInterface {
    public static final String DESCRIPTOR = "android.os.irisconfig.IIrisConfigService";

    public static class Default implements IIrisConfigService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.os.irisconfig.IIrisConfigService
        public int irisConfigureGet(int i2, int[] iArr) {
            return 0;
        }

        @Override // android.os.irisconfig.IIrisConfigService
        public int irisConfigureSet(int i2, int[] iArr) {
            return 0;
        }

        @Override // android.os.irisconfig.IIrisConfigService
        public int registerListener(IIrisConfigStateListener iIrisConfigStateListener) {
            return 0;
        }

        @Override // android.os.irisconfig.IIrisConfigService
        public int unregisterListener(IIrisConfigStateListener iIrisConfigStateListener) {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IIrisConfigService {
        static final int TRANSACTION_irisConfigureGet = 2;
        static final int TRANSACTION_irisConfigureSet = 1;
        static final int TRANSACTION_registerListener = 3;
        static final int TRANSACTION_unregisterListener = 4;

        private static class Proxy implements IIrisConfigService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IIrisConfigService.DESCRIPTOR;
            }

            @Override // android.os.irisconfig.IIrisConfigService
            public int irisConfigureGet(int i2, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisConfigService.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeIntArray(iArr);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i3 = parcelObtain2.readInt();
                    parcelObtain2.readIntArray(iArr);
                    return i3;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.irisconfig.IIrisConfigService
            public int irisConfigureSet(int i2, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisConfigService.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeIntArray(iArr);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.irisconfig.IIrisConfigService
            public int registerListener(IIrisConfigStateListener iIrisConfigStateListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisConfigService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iIrisConfigStateListener);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.irisconfig.IIrisConfigService
            public int unregisterListener(IIrisConfigStateListener iIrisConfigStateListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisConfigService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iIrisConfigStateListener);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IIrisConfigService.DESCRIPTOR);
        }

        public static IIrisConfigService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IIrisConfigService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IIrisConfigService)) ? new Proxy(iBinder) : (IIrisConfigService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IIrisConfigService.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IIrisConfigService.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                int iIrisConfigureSet = irisConfigureSet(parcel.readInt(), parcel.createIntArray());
                parcel2.writeNoException();
                parcel2.writeInt(iIrisConfigureSet);
            } else if (i2 == 2) {
                int i4 = parcel.readInt();
                int[] iArrCreateIntArray = parcel.createIntArray();
                int iIrisConfigureGet = irisConfigureGet(i4, iArrCreateIntArray);
                parcel2.writeNoException();
                parcel2.writeInt(iIrisConfigureGet);
                parcel2.writeIntArray(iArrCreateIntArray);
            } else if (i2 == 3) {
                int iRegisterListener = registerListener(IIrisConfigStateListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(iRegisterListener);
            } else {
                if (i2 != 4) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                int iUnregisterListener = unregisterListener(IIrisConfigStateListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(iUnregisterListener);
            }
            return true;
        }
    }

    int irisConfigureGet(int i2, int[] iArr);

    int irisConfigureSet(int i2, int[] iArr);

    int registerListener(IIrisConfigStateListener iIrisConfigStateListener);

    int unregisterListener(IIrisConfigStateListener iIrisConfigStateListener);
}
