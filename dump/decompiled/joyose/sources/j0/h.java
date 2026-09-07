package j0;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public enum h {
    REPLAY,
    PLAYING;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Boolean> f3063a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ConcurrentLinkedDeque<a> f3064b;

    h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(String str, a aVar) {
        aVar.onScenarioChanged(str, this.f3063a.getOrDefault(str, Boolean.FALSE).booleanValue());
    }

    boolean c(String str) {
        return this.f3063a.getOrDefault(str, Boolean.FALSE).booleanValue();
    }

    public void f(a aVar) {
        if (this.f3064b == null) {
            this.f3064b = new ConcurrentLinkedDeque<>();
        }
        if (this.f3064b.contains(aVar)) {
            return;
        }
        this.f3064b.add(aVar);
    }

    public void g(final String str, final boolean z2) {
        if (this.f3063a.getOrDefault(str, Boolean.FALSE).booleanValue() == z2) {
            v0.b.a(name(), "status no changed, nothing to do");
            return;
        }
        this.f3063a.put(str, Boolean.valueOf(z2));
        v0.b.a(name(), "goto " + z2);
        ConcurrentLinkedDeque<a> concurrentLinkedDeque = this.f3064b;
        if (concurrentLinkedDeque != null) {
            concurrentLinkedDeque.forEach(new Consumer() { // from class: j0.f
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((a) obj).onScenarioChanged(str, z2);
                }
            });
        }
    }

    void h(final String str) {
        ConcurrentLinkedDeque<a> concurrentLinkedDeque = this.f3064b;
        if (concurrentLinkedDeque != null) {
            concurrentLinkedDeque.forEach(new Consumer() { // from class: j0.g
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f3058a.e(str, (a) obj);
                }
            });
        }
    }

    public void i(a aVar) {
        ConcurrentLinkedDeque<a> concurrentLinkedDeque = this.f3064b;
        if (concurrentLinkedDeque == null) {
            return;
        }
        concurrentLinkedDeque.remove(aVar);
    }
}
