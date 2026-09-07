package com.ot.pubsub.j;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ot.pubsub.b.n;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f731a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f732b = 11;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f733c = "UploadTimer";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f734d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f735e = 900;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f736f = 10000;

    public b(Looper looper) {
        super(looper);
    }

    public void a(boolean z2) {
        if (z2) {
            removeMessages(11);
        } else if (hasMessages(11)) {
            com.ot.pubsub.util.j.a(f733c, "has delayed msg, return");
            return;
        }
        a(11, z2 ? 0L : b());
    }

    public int b() {
        return f736f;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        super.handleMessage(message);
        int i2 = message.what;
        if (i2 == 10) {
            d.a().d();
            d.a().a(0);
            d.a().a(1);
            return;
        }
        if (i2 == 11) {
            d.a().d();
            com.ot.pubsub.util.j.a(f733c, "UploadTimer.handleMessage, msg.what=" + message.what);
            return;
        }
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            d.a().a(i2);
            com.ot.pubsub.util.j.a(f733c, "UploadTimer.handleMessage, msg.what=" + message.what);
        }
    }

    public void a(int i2, boolean z2) {
        if (z2) {
            removeMessages(i2);
        } else if (hasMessages(i2)) {
            com.ot.pubsub.util.j.a(f733c, "has delayed msg:" + i2);
            return;
        }
        long jA = z2 ? 0L : n.a(i2);
        com.ot.pubsub.util.j.a(f733c, "will check prio=" + i2 + ", delay=" + jA);
        a(i2, jA);
    }

    public void a() {
        if (hasMessages(10)) {
            com.ot.pubsub.util.j.a(f733c, "has delayed msg, return");
        } else {
            a(10, new Random().nextInt(f734d) * 1000);
        }
    }

    private void a(int i2, long j2) {
        removeMessages(i2);
        com.ot.pubsub.util.j.a(f733c, "will post msg, prio=" + i2 + ", delay=" + j2);
        sendEmptyMessageDelayed(i2, j2);
    }

    public void a(int i2) {
        if (i2 >= f735e) {
            f736f = 900000;
        } else if (i2 <= 1) {
            f736f = 1000;
        } else {
            f736f = i2 * 1000;
        }
    }
}
