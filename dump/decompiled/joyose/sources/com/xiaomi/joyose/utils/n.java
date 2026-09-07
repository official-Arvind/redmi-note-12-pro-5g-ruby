package com.xiaomi.joyose.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static n f1665n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static HandlerThread f1666o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Handler f1667p = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f1669r = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1675b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1676c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1677d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1678e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Timer f1679f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Timer f1680g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<Integer, Integer> f1681h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<Integer, Boolean> f1682i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<Integer, Integer> f1683j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<Integer, Boolean> f1684k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<Integer, Integer> f1685l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map<Integer, Integer> f1686m = new HashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f1668q = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final List<String> f1670s = Arrays.asList("com.tencent.tmgp.speedmobile");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final List<String> f1671t = Arrays.asList("com.tencent.tmgp.cod");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final List<String> f1672u = Arrays.asList("com.tencent.tmgp.cod");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Map<Integer, Boolean> f1673v = new HashMap(4);

    class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1689c;

        a(int i2, int i3) {
            this.f1688b = i2;
            this.f1689c = i3;
            this.f1687a = i2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i2 = this.f1687a;
            if (i2 > 0) {
                int i3 = i2 - 1000;
                this.f1687a = i3;
                if (i3 > 0) {
                    n.this.p(this.f1689c, 1, 1, i3);
                    v0.b.d("GameUpdateNotifyUtil", "Remaining rebirth time: " + this.f1687a + " ms");
                }
                if (this.f1687a <= 0) {
                    this.f1687a = 0;
                    n.this.x(this.f1689c);
                }
            }
        }
    }

    class b extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1691a;

        b(int i2) {
            this.f1691a = i2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (n.this.f1677d) {
                return;
            }
            n.this.v(this.f1691a);
            n.this.f1677d = true;
        }
    }

    private class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            int i2 = message.arg1;
            int i3 = message.what;
            if (i3 == 1) {
                if (n.this.j(str) && !n.this.f1678e) {
                    n.this.p(i2, 0, 0, -1.0d);
                }
                n.this.r(str, 1);
                n.f1673v.put(Integer.valueOf(i2), Boolean.FALSE);
                return;
            }
            if (i3 != 2) {
                return;
            }
            if (n.f1670s.contains(str)) {
                n.f1673v.put(Integer.valueOf(i2), Boolean.TRUE);
            }
            v0.b.a("GameUpdateNotifyUtil", str + "has been updated for 15 min, and the update is considered complete");
        }
    }

    private n(Context context) {
        this.f1674a = context;
    }

    private boolean A(int i2, String str, int i3) {
        if (!i(str)) {
            return true;
        }
        if (!this.f1684k.get(Integer.valueOf(i2)).booleanValue()) {
            if (i3 == 0) {
                this.f1683j.put(Integer.valueOf(i2), Integer.valueOf(this.f1683j.getOrDefault(Integer.valueOf(i2), 0).intValue() + 1));
            }
            if (this.f1683j.get(Integer.valueOf(i2)).intValue() > 1) {
                this.f1684k.put(Integer.valueOf(i2), Boolean.TRUE);
                v0.b.d("GameUpdateNotifyUtil", "uid: " + i2 + " count of 0 is: " + this.f1683j.get(Integer.valueOf(i2)));
            }
        }
        return this.f1684k.get(Integer.valueOf(i2)).booleanValue();
    }

    private void B(int i2, int i3) {
        Timer timer = new Timer();
        this.f1679f = timer;
        timer.schedule(new a(i3, i2), 0L, 1000L);
    }

    private void C(Message message, long j2) {
        HandlerThread handlerThread = f1666o;
        if (handlerThread != null && handlerThread.isAlive()) {
            f1667p.sendMessageDelayed(message, j2);
            return;
        }
        if (f1666o == null) {
            HandlerThread handlerThread2 = new HandlerThread("FreeFormRecommendThread");
            f1666o = handlerThread2;
            handlerThread2.start();
        }
        if (f1667p == null) {
            f1667p = new c(f1666o.getLooper());
        }
        f1667p.sendMessageDelayed(message, j2);
    }

    private boolean i(String str) {
        return f1672u.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(String str) {
        return f1671t.contains(str);
    }

    public static n l(Context context) {
        if (f1665n == null) {
            synchronized (f1668q) {
                if (f1665n == null) {
                    f1665n = new n(context);
                }
            }
        }
        return f1665n;
    }

    private boolean n(Integer num) {
        if (!f1673v.containsKey(num)) {
            f1673v.put(num, Boolean.TRUE);
            v0.b.d("GameUpdateNotifyUtil", "isSendBroadcast: " + num + " is true");
        }
        return f1673v.get(num).booleanValue();
    }

    private boolean o(int i2, int i3, int i4, double d2) {
        if (i3 != 0) {
            return true;
        }
        if (i4 == 0) {
            this.f1685l.put(Integer.valueOf(i2), Integer.valueOf(i4));
            v0.b.d("GameUpdateNotifyUtil", "uid: " + i2 + "statusRecorded: " + this.f1685l.get(Integer.valueOf(i2)));
        } else if (this.f1685l.get(Integer.valueOf(i2)) == null) {
            v0.b.d("GameUpdateNotifyUtil", "uid: " + i2 + "statusRecorded is null");
            return false;
        }
        if (i4 != 2) {
            return true;
        }
        if (this.f1686m.get(Integer.valueOf(i2)) != null) {
            v0.b.d("GameUpdateNotifyUtil", "uid: " + i2 + "statusEndRecorded is not null");
            return false;
        }
        this.f1686m.put(Integer.valueOf(i2), Integer.valueOf(i4));
        v0.b.d("GameUpdateNotifyUtil", "uid: " + i2 + "statusEndRecorded: " + this.f1686m.get(Integer.valueOf(i2)));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i2, int i3, int i4, double d2) {
        if (!o(i2, i3, i4, d2)) {
            v0.b.d("GameUpdateNotifyUtil", "skip gameStatusChanged for UID: " + i2 + ", sceneType: " + i3 + ", sceneStatus: " + i4 + ", sceneProgress: " + d2);
            return;
        }
        a0.f.b(this.f1674a).a(i2, i3, i4, d2);
        v0.b.d("GameUpdateNotifyUtil", "notifyGameStatusChanged: uid: " + i2 + " sceneType: " + i3 + " sceneStatus: " + i4 + " sceneProgress: " + d2);
    }

    private void q(String str, int i2) {
        if (n(Integer.valueOf(i2))) {
            Message message = new Message();
            message.what = 1;
            message.obj = str;
            message.arg1 = i2;
            C(message, 5000L);
            if (f1670s.contains(str)) {
                Message message2 = new Message();
                message2.what = 2;
                message2.obj = str;
                C(message2, 900000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str, int i2) {
        if (str == null) {
            return;
        }
        Intent intent = new Intent("com.miui.freeform_recommend");
        intent.putExtra("senderPackageName", str);
        intent.putExtra("recommendTransactionType", i2);
        intent.putExtra("recommendScene", 2);
        this.f1674a.sendBroadcast(intent);
        v0.b.d("MultiWindowRecommend", "sendBroadcast senderPackageName= " + str + " recommendTransactionType= " + i2 + " recommendScene = 2");
        v0.b.d("GameUpdateNotifyUtil", "sendBroadcast senderPackageName= " + str + " recommendTransactionType= " + i2 + " recommendScene = 2 ");
    }

    public void k(int i2) {
        Timer timer = new Timer();
        this.f1680g = timer;
        timer.schedule(new b(i2), 50000L);
    }

    public void m(int i2, String str, String str2) {
        int i3;
        v0.b.d("handleGameBoosterMessage", "uid: " + i2 + " gamePkg: " + u.f(this.f1674a, i2) + " data: " + str2);
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("75")) {
                w(i2, str, Integer.parseInt(jSONObject.getString("75")));
            }
            if (jSONObject.has("16")) {
                int i4 = Integer.parseInt(jSONObject.getString("16"));
                if (i4 == 1) {
                    x(i2);
                    v0.b.d("GameUpdateNotifyUtil", "Person rebirth");
                }
                if (i4 == 0) {
                    y(i2, str, this.f1675b);
                }
            }
            if (!jSONObject.has("39") || (i3 = Integer.parseInt(jSONObject.getString("39"))) <= 0) {
                return;
            }
            this.f1675b = i3;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void s(int i2) {
        p(i2, 2, 2, 0.0d);
        Timer timer = this.f1680g;
        if (timer != null) {
            timer.cancel();
            this.f1680g = null;
            v0.b.d("GameUpdateNotifyUtil", "Exit the match, the timer is reset to zero.");
        }
    }

    public void t(int i2) {
        p(i2, 2, 0, -1.0d);
        k(i2);
    }

    public void u(int i2, int i3) {
        Timer timer;
        String strF = u.f(this.f1674a, i2);
        v0.b.d("GameUpdateNotifyUtil", "sceneId: " + i3 + " pkg: " + strF);
        if (strF == null) {
            return;
        }
        if (i3 == 1) {
            f1669r = -2;
        }
        if (i3 == 4 && (timer = this.f1679f) != null) {
            timer.cancel();
            this.f1679f = null;
            p(i2, 1, 2, 0.0d);
            v0.b.d("GameUpdateNotifyUtil", "Game over, the timer is reset to zero.");
        }
        if (i3 == 3 || i3 == 5) {
            if (j(strF)) {
                p(i2, 0, 2, -1.0d);
            }
            r(strF, 3);
        }
        if (i(strF) && i3 == 2) {
            this.f1684k.put(Integer.valueOf(i2), Boolean.FALSE);
            this.f1683j.put(Integer.valueOf(i2), 0);
            if (this.f1685l.containsKey(Integer.valueOf(i2))) {
                this.f1685l.remove(Integer.valueOf(i2));
            }
            if (this.f1686m.containsKey(Integer.valueOf(i2))) {
                this.f1686m.remove(Integer.valueOf(i2));
            }
        }
        if (strF.equals("com.tencent.tmgp.pubgmhd")) {
            if (i3 == 5) {
                t(i2);
                this.f1676c = true;
                this.f1677d = false;
            }
            if (i3 == 3 && this.f1676c) {
                s(i2);
                this.f1676c = false;
            }
            if (i3 != 101 || this.f1677d) {
                return;
            }
            v(i2);
            this.f1677d = true;
        }
    }

    public void v(int i2) {
        p(i2, 2, 2, -1.0d);
    }

    public void w(int i2, String str, int i3) {
        String strF = u.f(this.f1674a, i2);
        if (A(i2, strF, i3)) {
            if (this.f1682i.containsKey(Integer.valueOf(i2)) && this.f1681h.get(Integer.valueOf(i2)).equals(Integer.valueOf(i3))) {
                return;
            }
            f1669r = i3;
            this.f1681h.put(Integer.valueOf(i2), Integer.valueOf(i3));
            Map<Integer, Boolean> map = this.f1682i;
            Integer numValueOf = Integer.valueOf(i2);
            Boolean bool = Boolean.TRUE;
            map.put(numValueOf, bool);
            boolean zJ = j(strF);
            if (strF == null) {
                return;
            }
            if (i3 == 0) {
                v0.b.d("GameUpdateNotifyUtil", strF + " start update");
                q(strF, i2);
                a0.d.e().s(strF, true);
                this.f1678e = false;
            }
            int i4 = 99;
            if (i3 <= 0 || i3 > 90 || !zJ) {
                i4 = 99;
            } else {
                if (i3 % 5 == 0) {
                    p(i2, 0, 1, f1669r);
                }
                if (i3 > 50 && i3 < i4 && !this.f1678e) {
                    this.f1678e = true;
                }
            }
            if (i3 > 90 && i3 <= i4 && zJ) {
                p(i2, 0, 1, f1669r);
            }
            if (i3 == i4 || i3 == 100) {
                v0.b.d("GameUpdateNotifyUtil", strF + " update complete");
                a0.d.e().s(strF, false);
                if (zJ) {
                    p(i2, 0, 2, -1.0d);
                }
                r(strF, 3);
                f1673v.put(Integer.valueOf(i2), bool);
            }
        }
    }

    public void x(int i2) {
        Timer timer = this.f1679f;
        if (timer != null) {
            timer.cancel();
            this.f1679f = null;
            p(i2, 1, 2, -1.0d);
        }
    }

    public void y(int i2, String str, int i3) {
        v0.b.d("GameUpdateNotifyUtil", "Person died, total rebirth time: " + i3 + " ms");
        p(i2, 1, 0, -1.0d);
        B(i2, i3);
    }

    public void z() {
        v0.b.d("GameUpdateNotifyUtil", "Screen off");
        Handler handler = f1667p;
        if (handler == null || !handler.hasMessages(1)) {
            return;
        }
        f1667p.removeMessages(1);
    }
}
