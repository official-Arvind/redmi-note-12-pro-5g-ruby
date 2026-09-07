package com.miui.powerkeeper.ui;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IAppActiveUIChangedListener extends IInterface {
    public static final String DESCRIPTOR = "com.miui.powerkeeper.ui.IAppActiveUIChangedListener";

    public static class Default implements IAppActiveUIChangedListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAppActiveUIChangedListener {

        private static class Proxy implements IAppActiveUIChangedListener {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAppActiveUIChangedListener.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IAppActiveUIChangedListener.DESCRIPTOR);
        }

        public static IAppActiveUIChangedListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IAppActiveUIChangedListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAppActiveUIChangedListener)) ? new Proxy(iBinder) : (IAppActiveUIChangedListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            parcel2.writeString(IAppActiveUIChangedListener.DESCRIPTOR);
            return true;
        }
    }
}
