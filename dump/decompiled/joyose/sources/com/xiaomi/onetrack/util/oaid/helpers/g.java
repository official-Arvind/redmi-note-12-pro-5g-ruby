package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.Context;
import com.xiaomi.onetrack.util.q;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2620b = "MsaSDKHelper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue<a> f2621a = new LinkedBlockingQueue<>(1);

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f2622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Method f2623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object[] f2624c;

        public a(Object obj, Method method, Object[] objArr) {
            this.f2622a = obj;
            this.f2623b = method;
            this.f2624c = objArr;
        }
    }

    public class b implements InvocationHandler {
        public b() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            try {
                g.this.f2621a.offer(g.this.new a(obj, method, objArr), 1L, TimeUnit.SECONDS);
                return null;
            } catch (Exception e2) {
                try {
                    e2.printStackTrace();
                    return null;
                } catch (Exception e3) {
                    q.a(g.f2620b, e3.getMessage());
                    return null;
                }
            }
        }
    }

    public String a(Context context) {
        try {
            Class<?> cls = Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
            Class<?> cls2 = Class.forName("com.bun.supplier.IIdentifierListener");
            cls.getDeclaredMethod("InitSdk", Context.class, Boolean.TYPE, cls2).invoke(cls, context, Boolean.TRUE, Proxy.newProxyInstance(context.getClassLoader(), new Class[]{cls2}, new b()));
            a aVarPoll = this.f2621a.poll(1L, TimeUnit.SECONDS);
            return aVarPoll != null ? aVarPoll.f2624c[1].getClass().getMethod("getOAID", new Class[0]).invoke(aVarPoll.f2624c[1], new Object[0]).toString() : "";
        } catch (Throwable th) {
            q.a(f2620b, th.getMessage());
            return "";
        }
    }
}
