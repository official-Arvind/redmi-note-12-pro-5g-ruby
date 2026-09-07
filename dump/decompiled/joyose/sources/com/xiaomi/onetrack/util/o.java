package com.xiaomi.onetrack.util;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2567a = "IdentifierManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f2568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f2569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f2570d;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f2569c = cls;
            f2568b = cls.newInstance();
            f2570d = f2569c.getMethod("getOAID", Context.class);
        } catch (Exception e2) {
            q.a(f2567a, "reflect exception!", e2);
        }
    }

    public static boolean a() {
        return (f2569c == null || f2568b == null) ? false : true;
    }

    public static String a(Context context) {
        return a(context, f2570d);
    }

    private static String a(Context context, Method method) {
        Object obj;
        if (context == null || (obj = f2568b) == null || method == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            return objInvoke != null ? (String) objInvoke : "";
        } catch (Throwable th) {
            q.a(f2567a, "oaid invoke exception!", th);
            return "";
        }
    }
}
