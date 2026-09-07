package com.xiaomi.joyose.smartop.smartp;

import android.content.Context;
import c0.d0;
import c0.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e implements h.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f1563h = "SmartPhoneTag_" + e.class.getSimpleName();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f1564i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static e f1565j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f1566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartPPkgStatusManager f1567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z f1568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c0.e f1569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d0 f1570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f1571g;

    private e(Context context) {
        v0.b.a(f1563h, "SmartPModeManager onCreate");
        this.f1571g = context;
        this.f1566b = d.d(context);
        this.f1567c = SmartPPkgStatusManager.c(this.f1571g);
        this.f1568d = z.L(this.f1571g);
        this.f1569e = c0.e.l(this.f1571g);
        this.f1570f = new d0(this.f1571g);
        e.e.f(this.f1571g.getApplicationContext()).a(this, "smart_config");
    }

    public static e f(Context context) {
        if (f1565j == null) {
            synchronized (f1564i) {
                if (f1565j == null) {
                    f1565j = new e(context);
                }
            }
        }
        return f1565j;
    }

    public void a(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump SmartPModeManager info======================");
        printWriter.flush();
        this.f1566b.c(fileDescriptor, printWriter, strArr);
        this.f1568d.D(fileDescriptor, printWriter, strArr);
    }

    @Override // h.c
    public void b(String str, long j2, String str2) {
    }

    @Override // h.c
    public void c(String str, String str2, f.b bVar, String str3) {
    }

    @Override // h.c
    public void d(String str, f.b bVar, String str2, boolean z2, int i2) {
        v0.b.a("CloudStrategy", "on config update " + bVar.toString());
        "smart_config".equals(str);
    }

    public String e() {
        return this.f1567c.b();
    }

    public void g(b bVar) {
        this.f1567c.f(bVar);
    }

    public void h(List<String> list, b bVar) {
        this.f1566b.e(list, bVar);
    }

    public void i(b bVar) {
        this.f1566b.g(bVar);
    }

    public void j(String str, Map<String, String> map, boolean z2) {
    }
}
