package com.xiaomi.joyose.securitycenter;

import android.content.Context;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1186b = "h";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h f1187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f1188d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XGamingPlusClient f1189a;

    private h() {
        this.f1189a = null;
        XGamingPlusClient xGamingPlusClientD = XGamingPlusClient.d();
        this.f1189a = xGamingPlusClientD;
        if (xGamingPlusClientD.b()) {
            return;
        }
        v0.b.c(f1186b, "bindGamingPlusService fail");
    }

    public static h e() {
        if (f1187c == null) {
            synchronized (f1188d) {
                if (f1187c == null) {
                    f1187c = new h();
                }
            }
        }
        return f1187c;
    }

    @Override // com.xiaomi.joyose.securitycenter.f
    public boolean a(Context context, String str) {
        return this.f1189a.c(context, str);
    }

    @Override // com.xiaomi.joyose.securitycenter.f
    public List<String> b(Context context) {
        return this.f1189a.f();
    }

    @Override // com.xiaomi.joyose.securitycenter.f
    public List<HashMap<String, String>> c(Context context, String str) {
        return this.f1189a.e(context, str);
    }

    @Override // com.xiaomi.joyose.securitycenter.f
    public boolean d(Context context, String str, List<HashMap<String, String>> list) {
        return this.f1189a.i(str, list);
    }

    public void f(String str, String str2) {
        this.f1189a.h(str, str2);
    }

    public boolean g(String str, int i2) {
        return this.f1189a.j(str, i2);
    }

    public boolean h(Context context, String str, List<vendor.xring.hardware.gamingplus.a> list) {
        return this.f1189a.k(str, list);
    }

    public boolean i(String str, int i2) {
        return this.f1189a.l(str, i2);
    }
}
