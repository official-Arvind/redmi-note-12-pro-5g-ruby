package com.xiaomi.joyose.smartop.gamebooster.scenerecognize;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import com.xiaomi.joyose.utils.u;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import miui.process.ForegroundInfo;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile b f1515e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f1518b = new a(y0.a.a().getLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1519c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<String> f1514d = new HashSet(Arrays.asList("com.android.camera", "com.miui.mediaeditor"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f1516f = new Object();

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002c  */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z2;
            if (message.what != 1) {
                return;
            }
            String str = (String) message.obj;
            List<String> list = null;
            if (!u.i() || Build.VERSION.SDK_INT < 32) {
                z2 = false;
            } else {
                List<String> listH = u.h(b.this.f1517a);
                if (listH.contains(str)) {
                    list = listH;
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            v0.b.d("HeavyPackageIdentify", "splitMode: " + z2 + ", splitPackages: " + list + ", foregroundPkg: " + str);
            if (!z2) {
                if (!b.this.f1519c && b.this.j(str)) {
                    b.this.f1519c = true;
                    b bVar = b.this;
                    bVar.m(bVar.f1517a, "com.xiaomi.aicr.overload_scene_notification", 1);
                    return;
                } else {
                    if (!b.this.f1519c || b.this.j(str)) {
                        return;
                    }
                    b.this.f1519c = false;
                    b bVar2 = b.this;
                    bVar2.m(bVar2.f1517a, "com.xiaomi.aicr.overload_scene_notification", 2);
                    return;
                }
            }
            boolean zG = b.this.g(list);
            if (!b.this.f1519c && zG) {
                b.this.f1519c = true;
                b bVar3 = b.this;
                bVar3.m(bVar3.f1517a, "com.xiaomi.aicr.overload_scene_notification", 1);
            } else {
                if (!b.this.f1519c || zG) {
                    return;
                }
                b.this.f1519c = false;
                b bVar4 = b.this;
                bVar4.m(bVar4.f1517a, "com.xiaomi.aicr.overload_scene_notification", 2);
            }
        }
    }

    private b(Context context) {
        this.f1517a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (b0.r2(this.f1517a).A3().contains(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static b h(Context context) {
        if (f1515e == null) {
            synchronized (f1516f) {
                if (f1515e == null) {
                    f1515e = new b(context);
                }
            }
        }
        return f1515e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(String str) {
        return b0.r2(this.f1517a).A3().contains(str) || b0.r2(this.f1517a).p2().contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Context context, String str, int i2) {
        v0.b.d("HeavyPackageIdentify", "sendBroadCast, overloadStatus: " + i2);
        Intent intent = new Intent(str);
        intent.putExtra("overload_status", i2);
        intent.putExtra("source", "com.xiaomi.joyose");
        intent.setPackage("com.xiaomi.aicr");
        context.sendBroadcast(intent);
    }

    public int i() {
        return this.f1519c ? 1 : 2;
    }

    public void k(ForegroundInfo foregroundInfo) {
        String str = foregroundInfo.mForegroundPackageName;
        Message messageObtainMessage = this.f1518b.obtainMessage(1);
        messageObtainMessage.obj = str;
        this.f1518b.sendMessageDelayed(messageObtainMessage, 200L);
    }

    public void l() {
        String strC = u.c(this.f1517a);
        v0.b.a("HeavyPackageIdentify", "onServiceCreated, foregroundPackageName: " + strC);
        Message messageObtainMessage = this.f1518b.obtainMessage(1);
        messageObtainMessage.obj = strC;
        this.f1518b.sendMessage(messageObtainMessage);
    }
}
