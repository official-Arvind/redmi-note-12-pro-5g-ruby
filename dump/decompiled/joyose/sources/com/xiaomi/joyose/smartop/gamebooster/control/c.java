package com.xiaomi.joyose.smartop.gamebooster.control;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile c f1263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1264c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1265a = false;

    private c() {
    }

    private void a(String str) {
        try {
            int iWaitFor = Runtime.getRuntime().exec(str).waitFor();
            if (iWaitFor != 0) {
                v0.b.c("FCController", String.format("err status was %s", Integer.valueOf(iWaitFor)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static c b() {
        if (f1263b == null) {
            synchronized (f1264c) {
                if (f1263b == null) {
                    f1263b = new c();
                }
            }
        }
        return f1263b;
    }

    public void c(String str, Integer num) {
        if (str == null || str.isEmpty() || num == null) {
            return;
        }
        if (num.intValue() > 0 && num.intValue() < 400) {
            num = 400;
            v0.b.c("FCController", "FC error, min interval is: 400");
        }
        String str2 = "service call SurfaceFlinger 31204 s16 " + str + " i32 " + num;
        a(str2);
        v0.b.d("FCController", "start FC");
        v0.b.a("FCController", "start FC: " + str2);
        this.f1265a = true;
    }

    public void d() {
        if (this.f1265a) {
            a("service call SurfaceFlinger 31204 s16 \"\" i32 -1");
            v0.b.d("FCController", "stop FC");
            v0.b.a("FCController", "stop FC: service call SurfaceFlinger 31204 s16 \"\" i32 -1");
        }
    }
}
