package com.xiaomi.joyose.smartop.smartp;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import miui.process.ForegroundInfo;
import miui.process.IForegroundInfoListener;

/* JADX INFO: loaded from: classes.dex */
public class SmartPPkgStatusManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static SmartPPkgStatusManager f1548d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IForegroundInfoListener.Stub f1549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<b> f1551c = new ArrayList();

    private SmartPPkgStatusManager(Context context) {
        this.f1549a = null;
        this.f1550b = context;
        this.f1549a = new IForegroundInfoListener.Stub() { // from class: com.xiaomi.joyose.smartop.smartp.SmartPPkgStatusManager.1
            @Override // miui.process.IForegroundInfoListener
            public void onForegroundInfoChanged(ForegroundInfo foregroundInfo) {
                SmartPPkgStatusManager.this.e(foregroundInfo);
            }
        };
    }

    public static SmartPPkgStatusManager c(Context context) {
        if (f1548d == null) {
            d(context);
        }
        return f1548d;
    }

    public static void d(Context context) {
        f1548d = new SmartPPkgStatusManager(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(ForegroundInfo foregroundInfo) {
        Iterator<b> it = this.f1551c.iterator();
        while (it.hasNext()) {
            it.next().a(foregroundInfo);
        }
    }

    private void g() {
        v0.b.a("SmartPhoneTag_SmartPPkgStatusManager", "registerProcessChangeReceiver");
        try {
            Class.forName("miui.process.ProcessManager").getMethod("registerForegroundInfoListener", Class.forName(IForegroundInfoListener.DESCRIPTOR)).invoke(null, this.f1549a);
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_SmartPPkgStatusManager", "registerProcessChangeReceiver e", e2);
        }
    }

    public String b() {
        try {
            Object objInvoke = Class.forName("miui.process.ProcessManager").getMethod("getForegroundInfo", new Class[0]).invoke(null, new Object[0]);
            Field field = Class.forName("miui.process.ForegroundInfo").getField("mForegroundPackageName");
            field.setAccessible(true);
            return (String) field.get(objInvoke);
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_SmartPPkgStatusManager", "getForegroudPackageName e : " + e2.getMessage());
            return "";
        }
    }

    public void f(b bVar) {
        if (this.f1551c.size() == 0) {
            g();
        }
        if (this.f1551c.contains(bVar)) {
            return;
        }
        this.f1551c.add(bVar);
    }
}
