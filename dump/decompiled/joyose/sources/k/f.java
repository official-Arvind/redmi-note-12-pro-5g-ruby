package k;

import android.content.Context;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public class f implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3094d = "Enhance_" + f.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static f f3095e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3097b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, a> f3098c;

    private f(Context context) {
        this.f3096a = context;
    }

    public static f l(Context context) {
        if (f3095e == null) {
            synchronized (f.class) {
                if (f3095e == null) {
                    f3095e = new f(context);
                }
            }
        }
        return f3095e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(String str, String str2, a aVar) {
        v0.b.a(f3094d, "enhance: " + str2 + ", strategy: " + aVar);
        aVar.c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(String str, String str2, a aVar) {
        v0.b.a(f3094d, "stop enhance: " + str2 + ", strategy: " + aVar);
        aVar.b(str);
    }

    @Override // k.a
    public int a() {
        Map<String, a> map = this.f3098c;
        int iA = 0;
        if (map == null || map.isEmpty()) {
            return 0;
        }
        for (a aVar : this.f3098c.values()) {
            if (aVar.e()) {
                iA += aVar.a();
            }
        }
        if (iA == 3) {
            return 4;
        }
        return iA;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(final String str) {
        if (this.f3097b == 2) {
            v0.b.a(f3094d, "already stop");
            return;
        }
        if (this.f3098c.isEmpty()) {
            v0.b.h(f3094d, "no strategy");
            this.f3097b = 2;
            return;
        }
        j.a aVarE = j.e.j(this.f3096a).e(str);
        if (aVarE == null) {
            return;
        }
        this.f3098c.forEach(new BiConsumer() { // from class: k.e
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                f.n(str, (String) obj, (a) obj2);
            }
        });
        this.f3097b = 2;
        aVarE.i(0);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(final String str) {
        if (this.f3097b == 1) {
            v0.b.h(f3094d, "already enhance way");
            return;
        }
        j.a aVarE = j.e.j(this.f3096a).e(str);
        if (aVarE == null) {
            return;
        }
        Map<String, a> map = this.f3098c;
        if (map == null || map.isEmpty()) {
            v0.b.h(f3094d, "no strategy");
            this.f3097b = 2;
        } else {
            this.f3098c.forEach(new BiConsumer() { // from class: k.d
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    f.m(str, (String) obj, (a) obj2);
                }
            });
            this.f3097b = 1;
            aVarE.i(a());
        }
    }

    @Override // k.a
    public void d(String str, String str2, Object obj) {
        Map<String, a> map = this.f3098c;
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator<a> it = this.f3098c.values().iterator();
        while (it.hasNext()) {
            it.next().d(str, str2, obj);
        }
    }

    @Override // k.a
    public boolean e() {
        return this.f3097b == 1;
    }

    @Override // k.a
    public void g(String str, boolean z2) {
        Map<String, a> map = this.f3098c;
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator<a> it = this.f3098c.values().iterator();
        while (it.hasNext()) {
            it.next().g(str, z2);
        }
    }

    public void o(Map<String, a> map) {
        this.f3098c = map;
    }
}
