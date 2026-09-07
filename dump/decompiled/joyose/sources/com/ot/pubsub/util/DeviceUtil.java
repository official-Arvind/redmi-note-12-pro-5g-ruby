package com.ot.pubsub.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class DeviceUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f764a = "DeviceUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f765b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f767d;

    static {
        try {
            f766c = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
        } catch (Throwable th) {
            j.b(f764a, "sGetProp init failed ex: " + th.getMessage());
        }
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f767d)) {
            return f767d;
        }
        if (GAIDClient.b(context)) {
            return "";
        }
        String strA = GAIDClient.a(context);
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        f767d = strA;
        return strA;
    }

    public static String b() {
        return a("ro.product.marketname");
    }

    public static String c() {
        return Build.MANUFACTURER;
    }

    private static String a(String str) {
        try {
            Method method = f766c;
            if (method != null) {
                return String.valueOf(method.invoke(null, str));
            }
        } catch (Exception e2) {
            j.a(f764a, "getProp failed ex: " + e2.getMessage());
        }
        return null;
    }

    public static String a() {
        return Build.MODEL;
    }

    private static class GAIDClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f768a = "GAIDClient";

        private static final class AdvertisingConnection implements ServiceConnection {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final int f769a = 30000;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f770b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private IBinder f771c;

            private AdvertisingConnection() {
                this.f770b = false;
            }

            public IBinder a() {
                IBinder iBinder = this.f771c;
                if (iBinder != null) {
                    return iBinder;
                }
                if (iBinder == null && !this.f770b) {
                    synchronized (this) {
                        wait(30000L);
                        if (this.f771c == null) {
                            throw new InterruptedException("Not connect or connect timeout to google play service");
                        }
                    }
                }
                return this.f771c;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                synchronized (this) {
                    this.f771c = iBinder;
                    notifyAll();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                this.f770b = true;
                this.f771c = null;
            }
        }

        private GAIDClient() {
        }

        static String a(Context context) {
            if (!c(context)) {
                j.a(f768a, "Google play service is not available");
                return "";
            }
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                try {
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    if (context.bindService(intent, advertisingConnection, 1)) {
                        return new a(advertisingConnection.a()).a();
                    }
                } catch (Exception e2) {
                    j.a(f768a, "Query Google ADID failed ", e2);
                }
                return "";
            } finally {
                context.unbindService(advertisingConnection);
            }
        }

        static boolean b(Context context) {
            if (!c(context)) {
                j.a(f768a, "Google play service is not available");
                return false;
            }
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                try {
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    if (context.bindService(intent, advertisingConnection, 1)) {
                        return new a(advertisingConnection.a()).a(true);
                    }
                } catch (Exception e2) {
                    j.a(f768a, "Query Google isLimitAdTrackingEnabled failed ", e2);
                }
                return false;
            } finally {
                context.unbindService(advertisingConnection);
            }
        }

        private static boolean c(Context context) {
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 16384);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }

        private static final class a implements IInterface {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f772a;

            public a(IBinder iBinder) {
                this.f772a = iBinder;
            }

            public String a() {
                if (this.f772a == null) {
                    return "";
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    this.f772a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f772a;
            }

            public boolean a(boolean z2) {
                if (this.f772a == null) {
                    return false;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.f772a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
