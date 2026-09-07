package com.xiaomi.NetworkBoost;

/* JADX INFO: loaded from: classes.dex */
public class Version {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f924a;

    public static int getServiceVersion() {
        return f924a;
    }

    public static boolean isSupport(int i2) {
        return i2 <= f924a;
    }

    public static void setServiceVersion(int i2) {
        f924a = i2;
    }
}
