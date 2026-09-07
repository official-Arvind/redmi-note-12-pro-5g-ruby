package com.xiaomi.joyose.smartop.smartp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.xiaomi.joyose.utils.f;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f1552h = "SmartPhoneTag_" + d.class.getSimpleName();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static d f1553i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1554a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BroadcastReceiver f1557d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f1559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, List<com.xiaomi.joyose.smartop.smartp.b>> f1560g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f1555b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f1556c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f1558e = new b();

    private class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            v0.b.a(d.f1552h, "ActionsBroadcastReceiver onReceive:" + intent.getAction());
            String action = intent.getAction();
            ArrayList arrayList = new ArrayList();
            if (d.this.f1560g.get(action) != null) {
                arrayList.addAll((Collection) d.this.f1560g.get(action));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.xiaomi.joyose.smartop.smartp.b) it.next()).b(intent);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f();
        }
    }

    private d(Context context) {
        v0.b.a(f1552h, "SmartPActionsReceiver");
        this.f1554a = context;
        this.f1557d = new a();
        this.f1559f = new ArrayList();
        this.f1560g = new HashMap();
    }

    public static d d(Context context) {
        if (f1553i == null) {
            f1553i = new d(context);
        }
        return f1553i;
    }

    public void c(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump SmartPActionsReceiver info======================");
        printWriter.println("All Register Actions : ");
        Iterator<String> it = this.f1559f.iterator();
        while (it.hasNext()) {
            printWriter.println(it.next());
        }
        printWriter.flush();
    }

    public void e(List<String> list, com.xiaomi.joyose.smartop.smartp.b bVar) {
        v0.b.a(f1552h, "registerIntentActions");
        synchronized (this.f1555b) {
            for (String str : list) {
                if (this.f1560g.containsKey(str)) {
                    List<com.xiaomi.joyose.smartop.smartp.b> list2 = this.f1560g.get(str);
                    if (!list2.contains(bVar)) {
                        list2.add(bVar);
                    }
                    if (!this.f1559f.contains(str)) {
                        this.f1559f.add(str);
                    }
                } else {
                    this.f1559f.add(str);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bVar);
                    this.f1560g.put(str, arrayList);
                }
            }
        }
        this.f1556c.postDelayed(this.f1558e, 1000L);
    }

    public void f() {
        v0.b.a(f1552h, "startBroadcastReceiver");
        IntentFilter intentFilter = new IntentFilter();
        synchronized (this.f1555b) {
            for (String str : this.f1559f) {
                if (!TextUtils.isEmpty(str) && !intentFilter.hasAction(str)) {
                    intentFilter.addAction(str);
                }
            }
        }
        if (intentFilter.countActions() != 0) {
            f.a(this.f1554a, this.f1557d, intentFilter);
        }
    }

    public void g(com.xiaomi.joyose.smartop.smartp.b bVar) {
        v0.b.a(f1552h, "unregisterIntentActions");
        synchronized (this.f1555b) {
            for (Map.Entry<String, List<com.xiaomi.joyose.smartop.smartp.b>> entry : this.f1560g.entrySet()) {
                String key = entry.getKey();
                List<com.xiaomi.joyose.smartop.smartp.b> value = entry.getValue();
                if (value.contains(bVar)) {
                    value.remove(bVar);
                    if (value.size() == 0) {
                        this.f1559f.remove(key);
                    }
                }
            }
        }
        if (this.f1559f.size() != 0) {
            f();
        } else {
            try {
                this.f1554a.unregisterReceiver(this.f1557d);
            } catch (Exception unused) {
            }
        }
    }
}
