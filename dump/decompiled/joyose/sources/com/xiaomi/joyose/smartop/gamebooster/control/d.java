package com.xiaomi.joyose.smartop.gamebooster.control;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1266a;

    static {
        String str;
        StringBuilder sb = new StringBuilder();
        if (com.xiaomi.joyose.utils.j.g("/sys/module/turbo_sched/parameters/minor_window_app")) {
            str = "/sys/module/turbo_sched/parameters/";
        } else {
            str = com.xiaomi.joyose.utils.j.g("/sys/module/migt/parameters/minor_window_app") ? "/sys/module/migt/parameters/" : "/sys/module/metis/parameters/";
        }
        sb.append(str);
        sb.append("minor_window_app");
        f1266a = sb.toString();
    }
}
