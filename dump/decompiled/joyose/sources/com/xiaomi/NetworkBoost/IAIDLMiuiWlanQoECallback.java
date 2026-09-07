package com.xiaomi.NetworkBoost;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public interface IAIDLMiuiWlanQoECallback extends IInterface {

    public static abstract class Stub extends Binder implements IAIDLMiuiWlanQoECallback {

        public static class a implements IAIDLMiuiWlanQoECallback {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static IAIDLMiuiWlanQoECallback f916b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f917a;

            public a(IBinder iBinder) {
                this.f917a = iBinder;
            }

            public static /* synthetic */ void a(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            public static /* synthetic */ void b(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f917a;
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback
            public final void wlanQoEReportUpdateMaster(Map<String, String> map) {
                final Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback");
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new BiConsumer() { // from class: b.m
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IAIDLMiuiWlanQoECallback.Stub.a.a(parcelObtain, (String) obj, (String) obj2);
                            }
                        });
                    }
                    if (this.f917a.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().wlanQoEReportUpdateMaster(map);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback
            public final void wlanQoEReportUpdateSlave(Map<String, String> map) {
                final Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback");
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new BiConsumer() { // from class: b.n
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IAIDLMiuiWlanQoECallback.Stub.a.b(parcelObtain, (String) obj, (String) obj2);
                            }
                        });
                    }
                    if (this.f917a.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().wlanQoEReportUpdateSlave(map);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback");
        }

        public static IAIDLMiuiWlanQoECallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAIDLMiuiWlanQoECallback)) ? new a(iBinder) : (IAIDLMiuiWlanQoECallback) iInterfaceQueryLocalInterface;
        }

        public static IAIDLMiuiWlanQoECallback getDefaultImpl() {
            return a.f916b;
        }

        public static boolean setDefaultImpl(IAIDLMiuiWlanQoECallback iAIDLMiuiWlanQoECallback) {
            if (a.f916b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iAIDLMiuiWlanQoECallback == null) {
                return false;
            }
            a.f916b = iAIDLMiuiWlanQoECallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, final Parcel parcel, Parcel parcel2, int i3) {
            final HashMap map;
            if (i2 == 1) {
                parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback");
                int i4 = parcel.readInt();
                map = i4 >= 0 ? new HashMap() : null;
                IntStream.range(0, i4).forEach(new IntConsumer() { // from class: b.l
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i5) {
                        Parcel parcel3 = parcel;
                        map.put(parcel3.readString(), parcel3.readString());
                    }
                });
                wlanQoEReportUpdateMaster(map);
                parcel2.writeNoException();
                return true;
            }
            if (i2 != 2) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString("com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback");
                return true;
            }
            parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback");
            int i5 = parcel.readInt();
            map = i5 >= 0 ? new HashMap() : null;
            IntStream.range(0, i5).forEach(new IntConsumer() { // from class: b.k
                @Override // java.util.function.IntConsumer
                public final void accept(int i6) {
                    Parcel parcel3 = parcel;
                    map.put(parcel3.readString(), parcel3.readString());
                }
            });
            wlanQoEReportUpdateSlave(map);
            parcel2.writeNoException();
            return true;
        }
    }

    void wlanQoEReportUpdateMaster(Map<String, String> map);

    void wlanQoEReportUpdateSlave(Map<String, String> map);
}
