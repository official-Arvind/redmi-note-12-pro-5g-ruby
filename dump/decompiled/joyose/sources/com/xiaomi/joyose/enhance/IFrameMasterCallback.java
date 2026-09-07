package com.xiaomi.joyose.enhance;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public interface IFrameMasterCallback extends IInterface {

    public static class Default implements IFrameMasterCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.joyose.enhance.IFrameMasterCallback
        public void frameMasterInfoChanged(int i2, int i3, int i4, String str) {
        }
    }

    public static abstract class Stub extends Binder implements IFrameMasterCallback {
        private static final String DESCRIPTOR = "vendor.xiaomi.hardware.framemaster.IFrameMasterCallback";
        static final int TRANSACTION_frameMasterInfoChanged = 1;

        public Stub() {
            try {
                Class.forName("android.os.Binder").getMethod("markVintfStability", new Class[0]).invoke(this, new Object[0]);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                v0.b.c("SmartPhoneTag_IFrameMasterCallback", e2.getMessage());
            }
            attachInterface(this, DESCRIPTOR);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                frameMasterInfoChanged(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString());
                return true;
            }
            if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
    }

    void frameMasterInfoChanged(int i2, int i3, int i4, String str);
}
