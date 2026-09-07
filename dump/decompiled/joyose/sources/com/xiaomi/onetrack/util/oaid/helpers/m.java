package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.xiaomi.onetrack.util.q;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2642d = "ZTEDeviceIDHelper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f2643a = "com.mdid.msa";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f2644b = new LinkedBlockingQueue<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ServiceConnection f2645c = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.ZTEDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f2591a.f2644b.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e2) {
                q.a("ZTEDeviceIDHelper", e2.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    private void a(String str, Context context) {
        Intent intent = new Intent();
        intent.setClassName(this.f2643a, "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            context.startService(intent);
        } catch (Exception e2) {
            q.a(f2642d, e2.getMessage());
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:38:0x0091 */
    /* JADX WARN: Multi-variable type inference failed */
    public String a(Context context) {
        try {
            context.getPackageManager().getPackageInfo(this.f2643a, 0);
        } catch (Exception e2) {
            q.a(f2642d, e2.getMessage());
        }
        String packageName = context.getPackageName();
        a(packageName, context);
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", packageName);
        String strB = "";
        try {
            try {
                if (context.bindService(intent, this.f2645c, 1)) {
                    try {
                        IBinder iBinderPoll = this.f2644b.poll(1L, TimeUnit.SECONDS);
                        if (iBinderPoll == null) {
                            try {
                                context.unbindService(this.f2645c);
                            } catch (Exception e3) {
                                q.a(f2642d, e3.getMessage());
                            }
                            return "";
                        }
                        strB = new com.xiaomi.onetrack.util.oaid.a.g.a.C0022a(iBinderPoll).b();
                        context.unbindService(this.f2645c);
                        context = context;
                    } catch (Exception e4) {
                        q.a(f2642d, e4.getMessage());
                        context.unbindService(this.f2645c);
                        context = context;
                    }
                }
            } catch (Throwable th) {
                try {
                    context.unbindService(this.f2645c);
                } catch (Exception e5) {
                    q.a(f2642d, e5.getMessage());
                }
                throw th;
            }
        } catch (Exception e6) {
            String message = e6.getMessage();
            q.a(f2642d, message);
            context = message;
        }
        return strB;
    }
}
