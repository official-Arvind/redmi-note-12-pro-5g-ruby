package v0;

import android.os.SystemClock;
import java.io.PrintWriter;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deque<String> f4214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4216c;

    public a(int i2) {
        this(i2, true);
    }

    private synchronized void a(String str) {
        while (this.f4214a.size() >= this.f4215b) {
            this.f4214a.remove();
        }
        this.f4214a.add(str);
    }

    public synchronized void b(PrintWriter printWriter) {
        c("", printWriter);
    }

    public synchronized void c(String str, PrintWriter printWriter) {
        Iterator<String> it = this.f4214a.iterator();
        while (it.hasNext()) {
            printWriter.printf("%s%s\n", str, it.next());
        }
    }

    public void d(String str) {
        String str2;
        if (this.f4215b <= 0) {
            return;
        }
        if (this.f4216c) {
            str2 = LocalDateTime.now() + " - " + str;
        } else {
            str2 = SystemClock.elapsedRealtime() + " / " + Instant.now() + " - " + str;
        }
        a(str2);
    }

    public a(int i2, boolean z2) {
        int iMax = Math.max(0, i2);
        this.f4215b = iMax;
        this.f4214a = new ArrayDeque(iMax);
        this.f4216c = z2;
    }
}
