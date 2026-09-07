package com.xiaomi.onetrack.util;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import android.os.storage.StorageManager;
import android.preference.PreferenceManager;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2555a = "FbeUtil";

    private j() {
    }

    public static Context a(Context context) {
        if (e(context)) {
            q.a(f2555a, "getSafeContext return origin ctx");
            return context;
        }
        q.a(f2555a, "getSafeContext , create the safe ctx");
        return context.createDeviceProtectedStorageContext();
    }

    public static boolean b(Context context) {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            return a() && keyguardManager != null && keyguardManager.isKeyguardSecure();
        } catch (Exception e2) {
            q.a(f2555a, "FBEDeviceAndSetedUpScreenLock Exception: " + e2.getMessage());
            return false;
        }
    }

    public static boolean c(Context context) {
        return b(context) && !e(context);
    }

    public static boolean d(Context context) {
        return !e(context);
    }

    private static boolean e(Context context) {
        try {
            UserManager userManager = (UserManager) context.getSystemService("user");
            return userManager != null && userManager.isUserUnlocked();
        } catch (Exception e2) {
            q.a(f2555a, "isUserUnlocked Exception: " + e2.getMessage());
            return false;
        }
    }

    private static boolean f(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 24 || i2 == 25) {
            return context.isDeviceProtectedStorage() || !a();
        }
        return i2 <= 25;
    }

    public static boolean a() {
        try {
            return ((Boolean) StorageManager.class.getDeclaredMethod("isFileEncryptedNativeOrEmulated", new Class[0]).invoke(null, new Object[0]).getClass().getDeclaredMethod("isFileEncryptedNativeOrEmulated", Boolean.TYPE).invoke(null, new Object[0])).booleanValue();
        } catch (Exception e2) {
            q.b(f2555a, "*** " + e2);
            return false;
        }
    }

    public static void a(PreferenceManager preferenceManager) {
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = i2 == 24 && a();
        boolean z3 = i2 == 25 && a();
        boolean z4 = i2 > 25;
        if (z2 || z3 || z4) {
            preferenceManager.setStorageDeviceProtected();
        }
    }
}
