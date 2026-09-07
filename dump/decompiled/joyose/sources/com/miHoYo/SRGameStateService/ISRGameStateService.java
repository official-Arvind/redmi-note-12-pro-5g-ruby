package com.miHoYo.SRGameStateService;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface ISRGameStateService extends IInterface {
    public static final String DESCRIPTOR = "com.miHoYo.SRGameStateService.ISRGameStateService";

    public static class Default implements ISRGameStateService {
        @Override // com.miHoYo.SRGameStateService.ISRGameStateService
        public String GetApiVersion() {
            return null;
        }

        @Override // com.miHoYo.SRGameStateService.ISRGameStateService
        public boolean RegisterReceiver(ISRGameStateServiceReceiver iSRGameStateServiceReceiver) {
            return false;
        }

        @Override // com.miHoYo.SRGameStateService.ISRGameStateService
        public void SendRequestToGame(int i2, String str) {
        }

        @Override // com.miHoYo.SRGameStateService.ISRGameStateService
        public void UnRegisterReceiver(ISRGameStateServiceReceiver iSRGameStateServiceReceiver) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISRGameStateService {
        static final int TRANSACTION_GetApiVersion = 3;
        static final int TRANSACTION_RegisterReceiver = 1;
        static final int TRANSACTION_SendRequestToGame = 4;
        static final int TRANSACTION_UnRegisterReceiver = 2;

        private static class Proxy implements ISRGameStateService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.miHoYo.SRGameStateService.ISRGameStateService
            public String GetApiVersion() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISRGameStateService.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miHoYo.SRGameStateService.ISRGameStateService
            public boolean RegisterReceiver(ISRGameStateServiceReceiver iSRGameStateServiceReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISRGameStateService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSRGameStateServiceReceiver);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miHoYo.SRGameStateService.ISRGameStateService
            public void SendRequestToGame(int i2, String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISRGameStateService.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.miHoYo.SRGameStateService.ISRGameStateService
            public void UnRegisterReceiver(ISRGameStateServiceReceiver iSRGameStateServiceReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISRGameStateService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSRGameStateServiceReceiver);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISRGameStateService.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, ISRGameStateService.DESCRIPTOR);
        }

        public static ISRGameStateService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISRGameStateService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISRGameStateService)) ? new Proxy(iBinder) : (ISRGameStateService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(ISRGameStateService.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(ISRGameStateService.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                boolean zRegisterReceiver = RegisterReceiver(ISRGameStateServiceReceiver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zRegisterReceiver ? 1 : 0);
            } else if (i2 == 2) {
                UnRegisterReceiver(ISRGameStateServiceReceiver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i2 == 3) {
                String strGetApiVersion = GetApiVersion();
                parcel2.writeNoException();
                parcel2.writeString(strGetApiVersion);
            } else {
                if (i2 != 4) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                SendRequestToGame(parcel.readInt(), parcel.readString());
            }
            return true;
        }
    }

    String GetApiVersion();

    boolean RegisterReceiver(ISRGameStateServiceReceiver iSRGameStateServiceReceiver);

    void SendRequestToGame(int i2, String str);

    void UnRegisterReceiver(ISRGameStateServiceReceiver iSRGameStateServiceReceiver);
}
