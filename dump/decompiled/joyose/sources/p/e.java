package p;

import android.content.Context;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.xiaomi.joyose.enhance.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3532c = "Enhance_" + e.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f3533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static e f3534e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3535a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, com.xiaomi.joyose.enhance.f> f3536b;

    public static e l(Context context) {
        f3533d = context;
        if (f3534e == null) {
            f3534e = new e();
        }
        return f3534e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(String str, String str2, com.xiaomi.joyose.enhance.f fVar) {
        v0.b.a(f3532c, "enhance: " + str2 + ", strategy: " + fVar);
        fVar.c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(String str, String str2, com.xiaomi.joyose.enhance.f fVar) {
        v0.b.a(f3532c, "stop enhance: " + str2 + ", strategy: " + fVar);
        fVar.b(str);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(final String str) {
        if (this.f3535a == 2) {
            v0.b.a(f3532c, "already stop");
            return;
        }
        if (this.f3536b.size() == 0) {
            v0.b.h(f3532c, "no strategy");
            this.f3535a = 2;
        } else {
            if (this.f3536b.size() > 0) {
                this.f3536b.forEach(new BiConsumer() { // from class: p.c
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        e.o(str, (String) obj, (com.xiaomi.joyose.enhance.f) obj2);
                    }
                });
            }
            this.f3535a = 2;
        }
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(final String str) {
        if (this.f3535a == 1) {
            v0.b.h(f3532c, "already enhance way");
            return;
        }
        if (this.f3536b.size() == 0) {
            v0.b.h(f3532c, "no strategy");
            this.f3535a = 2;
        } else {
            v0.b.a(f3532c, "enhanceWay free");
            this.f3536b.forEach(new BiConsumer() { // from class: p.d
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    e.n(str, (String) obj, (com.xiaomi.joyose.enhance.f) obj2);
                }
            });
            this.f3535a = 1;
        }
    }

    public Map<String, com.xiaomi.joyose.enhance.f> m() {
        return this.f3536b;
    }

    public void p(Map<String, com.xiaomi.joyose.enhance.f> map) {
        this.f3536b = map;
    }
}
