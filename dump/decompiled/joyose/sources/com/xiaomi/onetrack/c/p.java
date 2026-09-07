package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class p extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2299a = "UploadTimer";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2300b = 5000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2301c = 15000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2302d = 1200000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f2305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AtomicBoolean f2307i;

    public p(Looper looper) {
        super(looper);
        this.f2303e = 1000;
        this.f2304f = 10000;
        this.f2305g = f2302d;
        this.f2306h = 10000;
        this.f2307i = new AtomicBoolean(false);
    }

    private void b() {
        if (s.a().a(2)) {
            this.f2306h = 10000;
            com.xiaomi.onetrack.util.q.a(f2299a, "retry success");
            return;
        }
        removeMessages(1000);
        int i2 = this.f2306h * 2;
        this.f2306h = i2;
        if (i2 > f2302d) {
            this.f2306h = f2302d;
        }
        com.xiaomi.onetrack.util.q.a(f2299a, "will restart retry msg after " + this.f2306h);
        sendEmptyMessageDelayed(1000, (long) this.f2306h);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (!com.xiaomi.onetrack.b.n.a() || !com.xiaomi.onetrack.g.c.a() || com.xiaomi.onetrack.b.n.b()) {
            com.xiaomi.onetrack.util.q.a(f2299a, "不用处理消息, available=" + com.xiaomi.onetrack.b.n.a() + ", 是否有网=" + com.xiaomi.onetrack.g.c.a() + ", 数据库是否为空=" + com.xiaomi.onetrack.b.n.b());
            return;
        }
        int i2 = message.what;
        if (i2 == 1000) {
            b();
            return;
        }
        boolean zA = s.a().a(i2);
        com.xiaomi.onetrack.util.q.a(f2299a, "handleCheckUpload ret=" + zA + ", prio=" + i2);
        if (zA) {
            return;
        }
        com.xiaomi.onetrack.util.q.a(f2299a, "handleCheckUpload failed, will check if need to send retry msg");
        if (hasMessages(1000)) {
            return;
        }
        sendEmptyMessageDelayed(1000, this.f2306h);
        com.xiaomi.onetrack.util.q.a(f2299a, "fire retry timer after " + this.f2306h);
    }

    public void a(int i2, boolean z2) {
        if (hasMessages(1000)) {
            com.xiaomi.onetrack.util.q.a(f2299a, "in retry mode, return, prio=" + i2);
            return;
        }
        if (z2) {
            removeMessages(i2);
        }
        if (hasMessages(i2)) {
            return;
        }
        long jA = z2 ? 0L : com.xiaomi.onetrack.b.n.a(i2);
        com.xiaomi.onetrack.util.q.a(f2299a, "will check prio=" + i2 + ", delay=" + jA);
        a(i2, jA);
    }

    private void a(int i2, long j2) {
        removeMessages(i2);
        com.xiaomi.onetrack.util.q.a(f2299a, "will post msg, prio=" + i2 + ", delay=" + j2);
        sendEmptyMessageDelayed(i2, j2);
    }

    public void a(boolean z2) {
        a.a(new q(this, z2));
    }

    public void a() {
        com.xiaomi.onetrack.util.i.a(new r(this));
    }
}
