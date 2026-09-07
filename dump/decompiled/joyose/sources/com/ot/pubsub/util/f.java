package com.ot.pubsub.util;

import android.content.Context;
import android.os.UserManager;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f791a = "FbeUtil";

    private f() {
    }

    public static Context a(Context context) {
        if (c(context)) {
            j.a(f791a, "getSafeContext return origin ctx");
            return context;
        }
        j.a(f791a, "getSafeContext , create the safe ctx");
        return context.createDeviceProtectedStorageContext();
    }

    public static boolean b(Context context) {
        return !c(context);
    }

    private static boolean c(Context context) {
        UserManager userManager = (UserManager) context.getSystemService("user");
        return userManager != null && userManager.isUserUnlocked();
    }
}
