package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.IBinder;
import com.xiaomi.onetrack.util.q;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2628d = "OnePlusDeviceIDHelper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.xiaomi.onetrack.util.oaid.a.d f2629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f2630b = new LinkedBlockingQueue<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ServiceConnection f2631c = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.OnePlusDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f2588a.f2630b.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e2) {
                q.a("OnePlusDeviceIDHelper", e2.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.f2588a.f2629a = null;
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2632e;

    private boolean b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            return packageInfo != null && ((long) packageInfo.versionCode) >= 1;
        } catch (Exception e2) {
            q.a(f2628d, e2.getMessage());
            return true;
        }
    }

    public String a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        String strA = "";
        if (context.bindService(intent, this.f2631c, 1)) {
            try {
                try {
                    try {
                        IBinder iBinderPoll = this.f2630b.poll(1L, TimeUnit.SECONDS);
                        if (iBinderPoll == null) {
                            try {
                                context.unbindService(this.f2631c);
                            } catch (Exception e2) {
                                q.a(f2628d, e2.getMessage());
                            }
                            return "";
                        }
                        com.xiaomi.onetrack.util.oaid.a.d dVarA = com.xiaomi.onetrack.util.oaid.a.d.a.a(iBinderPoll);
                        this.f2629a = dVarA;
                        strA = dVarA != null ? a("OUID", context) : "";
                        context.unbindService(this.f2631c);
                    } catch (Exception e3) {
                        q.a(f2628d, e3.getMessage());
                        context.unbindService(this.f2631c);
                    }
                } catch (Exception e4) {
                    q.a(f2628d, e4.getMessage());
                }
            } catch (Throwable th) {
                try {
                    context.unbindService(this.f2631c);
                } catch (Exception e5) {
                    q.a(f2628d, e5.getMessage());
                }
                throw th;
            }
        }
        return strA;
    }

    private String a(String str, Context context) {
        Signature[] signatureArr;
        String packageName = context.getPackageName();
        if (this.f2632e == null) {
            String string = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Exception e2) {
                q.a(f2628d, e2.getMessage());
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : bArrDigest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        string = sb.toString();
                    }
                } catch (Exception e3) {
                    q.a(f2628d, e3.getMessage());
                }
            }
            this.f2632e = string;
        }
        return ((com.xiaomi.onetrack.util.oaid.a.d.a.C0020a) this.f2629a).a(packageName, this.f2632e, str);
    }
}
