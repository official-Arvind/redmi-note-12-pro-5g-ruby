package u0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<a> f4182a = new ArrayList();

    public interface a {
        void a();
    }

    default void a() {
        Iterator<a> it = f4182a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    default void e(a aVar) {
        List<a> list = f4182a;
        if (list.contains(aVar)) {
            return;
        }
        list.add(aVar);
    }
}
