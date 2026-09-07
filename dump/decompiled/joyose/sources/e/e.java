package e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.joyose.utils.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e implements h.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile e f2847f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h.b f2850c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f2852e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, List<h.c>> f2848a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, List<h.c>> f2849b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f2851d = new Object();

    private e(Context context) {
        this.f2852e = context.getApplicationContext();
    }

    private boolean e(Map<String, List<h.c>> map, h.c cVar, String str) {
        if (map == null) {
            return false;
        }
        if (!map.containsKey(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVar);
            map.put(str, arrayList);
            return true;
        }
        List<h.c> list = map.get(str);
        if (list == null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(cVar);
            map.put(str, arrayList2);
            return true;
        }
        if (list.contains(cVar)) {
            return false;
        }
        list.add(cVar);
        return true;
    }

    public static h.a f(Context context) {
        if (f2847f == null) {
            synchronized (e.class) {
                if (f2847f == null) {
                    f2847f = new e(context);
                }
            }
        }
        return f2847f;
    }

    private void g(String str, f.b bVar, String str2, boolean z2, int i2) {
        List<h.c> list;
        Map<String, List<h.c>> map = this.f2848a;
        if (map == null || (list = map.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator<h.c> it = list.iterator();
        while (it.hasNext()) {
            it.next().d(str, bVar, str2, z2, i2);
        }
    }

    private void h(String str, String str2, f.b bVar, String str3) {
        List<h.c> list;
        Map<String, List<h.c>> map = this.f2849b;
        if (map == null || (list = map.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator<h.c> it = list.iterator();
        while (it.hasNext()) {
            it.next().c(str, str2, bVar, str3);
        }
    }

    @Override // h.a
    public void a(h.c cVar, String str) {
        i(cVar, str, false);
    }

    @Override // h.a
    public void b(String str, String str2, f.b bVar, String str3, boolean z2, int i2) {
        v0.b.a("CloudControlManager", "notify Observer config_key is " + str + " group_key is " + str2);
        synchronized (this.f2851d) {
            g(str, bVar, str3, z2, i2);
            if (!TextUtils.isEmpty(str2)) {
                h(str2, str, bVar, str3);
            }
        }
    }

    @Override // h.a
    public int c() {
        if (!Utils.u(this.f2852e)) {
            v0.b.d("CloudControlManager", "update config no CTA permission");
            return 1;
        }
        if (!Utils.C(this.f2852e)) {
            v0.b.a("CloudControlManager", "update config no Wifi connection");
            return 2;
        }
        if (this.f2850c == null) {
            return 3;
        }
        v0.b.a("CloudControlManager", "update config and sync cloud");
        this.f2850c.a(false);
        return 0;
    }

    @Override // h.a
    public void d(h.b bVar) {
        v0.b.d("CloudControlManager", "on post cloud manager start");
        if (bVar == null) {
            return;
        }
        v0.b.d("CloudControlManager", "cloud control manager on post start");
        this.f2850c = bVar;
        SharedPreferences sharedPreferences = this.f2852e.getSharedPreferences("config", 0);
        boolean z2 = !sharedPreferences.contains("is_first_startup");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("is_first_startup", z2);
        if (z2) {
            editorEdit.putLong("first_power_on_time", System.currentTimeMillis());
        }
        editorEdit.apply();
        this.f2850c.d();
    }

    public void i(h.c cVar, String str, boolean z2) {
        j(cVar, str, z2, false);
    }

    public void j(h.c cVar, String str, boolean z2, boolean z3) {
        boolean zE;
        h.b bVar;
        synchronized (this.f2851d) {
            try {
                zE = z2 ? e(this.f2849b, cVar, str) : e(this.f2848a, cVar, str);
                if (zE) {
                    v0.b.g("CloudControlManager", "add observer success " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!zE || !z3 || z2 || (bVar = this.f2850c) == null) {
            return;
        }
        bVar.c(str);
    }
}
