package com.miHoYo.GameStateService;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IGameStateService extends IInterface {
    public static final String DESCRIPTOR = "com.miHoYo.GameStateService.IGameStateService";

    public static class Default implements IGameStateService {
        @Override // com.miHoYo.GameStateService.IGameStateService
        public String GetApiVersion() {
            return null;
        }

        @Override // com.miHoYo.GameStateService.IGameStateService
        public boolean RegisterReceiver(IGameStateServiceReceiver iGameStateServiceReceiver) {
            return false;
        }

        @Override // com.miHoYo.GameStateService.IGameStateService
        public void SendRequestToGame(int i2, String str) {
        }

        @Override // com.miHoYo.GameStateService.IGameStateService
        public void UnRegisterReceiver(IGameStateServiceReceiver iGameStateServiceReceiver) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IGameStateService {
        static final int TRANSACTION_GetApiVersion = 3;
        static final int TRANSACTION_RegisterReceiver = 1;
        static final int TRANSACTION_SendRequestToGame = 4;
        static final int TRANSACTION_UnRegisterReceiver = 2;

        private static class Proxy implements IGameStateService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.miHoYo.GameStateService.IGameStateService
            public String GetApiVersion() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameStateService.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miHoYo.GameStateService.IGameStateService
            public boolean RegisterReceiver(IGameStateServiceReceiver iGameStateServiceReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameStateService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGameStateServiceReceiver);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miHoYo.GameStateService.IGameStateService
            public void SendRequestToGame(int i2, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameStateService.DESCRIPTOR);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miHoYo.GameStateService.IGameStateService
            public void UnRegisterReceiver(IGameStateServiceReceiver iGameStateServiceReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGameStateService.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iGameStateServiceReceiver);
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
                return IGameStateService.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IGameStateService.DESCRIPTOR);
        }

        public static IGameStateService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGameStateService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGameStateService)) ? new Proxy(iBinder) : (IGameStateService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(IGameStateService.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(IGameStateService.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                boolean zRegisterReceiver = RegisterReceiver(IGameStateServiceReceiver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zRegisterReceiver ? 1 : 0);
            } else if (i2 == 2) {
                UnRegisterReceiver(IGameStateServiceReceiver.Stub.asInterface(parcel.readStrongBinder()));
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
                parcel2.writeNoException();
            }
            return true;
        }
    }

    String GetApiVersion();

    boolean RegisterReceiver(IGameStateServiceReceiver iGameStateServiceReceiver);

    void SendRequestToGame(int i2, String str);

    void UnRegisterReceiver(IGameStateServiceReceiver iGameStateServiceReceiver);
}
