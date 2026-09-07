package com.miHoYo.SRGameStateService;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface ISRGameStateServiceReceiver extends IInterface {
    public static final String DESCRIPTOR = "com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver";

    public static class Default implements ISRGameStateServiceReceiver {
        @Override // com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver
        public void OnGameReady() {
        }

        @Override // com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver
        public void OnGameState(String str) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISRGameStateServiceReceiver {
        static final int TRANSACTION_OnGameReady = 1;
        static final int TRANSACTION_OnGameState = 2;

        private static class Proxy implements ISRGameStateServiceReceiver {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver
            public void OnGameReady() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISRGameStateServiceReceiver.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver
            public void OnGameState(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISRGameStateServiceReceiver.DESCRIPTOR);
                    parcelObtain.writeString(str);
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
                return ISRGameStateServiceReceiver.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, ISRGameStateServiceReceiver.DESCRIPTOR);
        }

        public static ISRGameStateServiceReceiver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISRGameStateServiceReceiver.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISRGameStateServiceReceiver)) ? new Proxy(iBinder) : (ISRGameStateServiceReceiver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(ISRGameStateServiceReceiver.DESCRIPTOR);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(ISRGameStateServiceReceiver.DESCRIPTOR);
                return true;
            }
            if (i2 == 1) {
                OnGameReady();
                parcel2.writeNoException();
            } else {
                if (i2 != 2) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                OnGameState(parcel.readString());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void OnGameReady();

    void OnGameState(String str);
}
