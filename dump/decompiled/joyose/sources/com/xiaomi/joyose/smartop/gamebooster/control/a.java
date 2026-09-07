package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static a f1243p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1244a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f1250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f1251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f1252i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Handler f1256m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private HandlerThread f1257n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b0 f1258o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1245b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1246c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1247d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Integer> f1248e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f1249f = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f1253j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<String> f1254k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<Boolean> f1255l = new ArrayList();

    /* JADX INFO: renamed from: com.xiaomi.joyose.smartop.gamebooster.control.a$a, reason: collision with other inner class name */
    class HandlerC0012a extends Handler {
        public HandlerC0012a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                a.this.f1256m.sendEmptyMessageDelayed(0, ((long) a.this.f1246c) * 1000);
                a aVar = a.this;
                if (aVar.k(aVar.f1245b)) {
                    if (a.this.f1255l.size() != a.this.f1251h.length || a.this.f1255l.size() != a.this.f1252i.length) {
                        v0.b.c("SmartPhoneTag_CpuFreqAbnormalMonitor", "error! mFreqStatusFlagArr:" + a.this.f1255l.size());
                        return;
                    }
                    StringBuilder sb = new StringBuilder("glk#MA#");
                    for (int i2 = 0; i2 < a.this.f1255l.size(); i2++) {
                        if (((Boolean) a.this.f1255l.get(i2)).booleanValue()) {
                            sb.append(a.this.f1251h[i2]);
                            sb.append(",");
                        } else {
                            sb.append(a.this.f1252i[i2]);
                            sb.append(",");
                        }
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    z.j.h(a.this.f1244a).b(new String[]{sb.toString()}, null);
                    v0.b.d("SmartPhoneTag_CpuFreqAbnormalMonitor", "cpu freq abnormal, limit freq to " + ((Object) sb));
                    v0.b.f("SmartPhoneTag_CpuFreqAbnormalMonitor", "cpu freq abnormal, limit freq to " + ((Object) sb));
                }
            }
        }
    }

    private a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f1244a = applicationContext;
        this.f1258o = b0.r2(applicationContext);
        j();
    }

    public static a i(Context context) {
        if (f1243p == null) {
            f1243p = new a(context);
        }
        return f1243p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(String str) {
        l();
        for (int i2 = 0; i2 < this.f1250g.length; i2++) {
            try {
                int i3 = Integer.parseInt(this.f1249f.get(i2));
                if (i3 >= Integer.parseInt(this.f1250g[i2])) {
                    List<Integer> list = this.f1248e;
                    list.set(i2, Integer.valueOf(list.get(i2).intValue() + 1));
                    if (this.f1248e.get(i2).intValue() >= this.f1247d) {
                        this.f1255l.set(i2, Boolean.TRUE);
                        v0.b.d("SmartPhoneTag_CpuFreqAbnormalMonitor", "core cpu freq abnormal, mCpufreq: " + i3);
                        v0.b.f("SmartPhoneTag_CpuFreqAbnormalMonitor", "core cpu freq abnormal, mCpufreq: " + i3);
                        this.f1248e.set(i2, 0);
                    } else {
                        this.f1255l.set(i2, Boolean.FALSE);
                    }
                } else {
                    this.f1255l.set(i2, Boolean.FALSE);
                    this.f1248e.set(i2, 0);
                }
            } catch (NumberFormatException e2) {
                v0.b.c("SmartPhoneTag_CpuFreqAbnormalMonitor", "string conversion to integer is error: " + e2.toString());
            }
        }
        boolean z2 = false;
        for (int i4 = 0; i4 < this.f1255l.size(); i4++) {
            if (this.f1255l.get(i4).booleanValue()) {
                z2 = true;
            }
        }
        return z2;
    }

    public void j() {
        String[] strArrE = com.xiaomi.joyose.utils.j.e("/sys/devices/system/cpu/cpufreq");
        if (strArrE == null) {
            v0.b.d("SmartPhoneTag_CpuFreqAbnormalMonitor", "cpu_cpufreq policy is null, error!");
            v0.b.f("SmartPhoneTag_CpuFreqAbnormalMonitor", "cpu_cpufreq policy is null, error!");
            return;
        }
        this.f1254k.clear();
        for (int i2 = 0; i2 < strArrE.length; i2++) {
            if (strArrE[i2].startsWith("policy")) {
                this.f1254k.add(strArrE[i2]);
            }
        }
    }

    public void l() {
        this.f1249f.clear();
        for (int i2 = 0; i2 < this.f1254k.size(); i2++) {
            String strH = com.xiaomi.joyose.utils.j.h(MessageFormat.format("/sys/devices/system/cpu/cpufreq/{0}/scaling_cur_freq", this.f1254k.get(i2)));
            if (strH != null) {
                this.f1249f.add(strH);
            }
        }
    }

    public void m(String str) {
        this.f1245b = str;
        this.f1246c = this.f1258o.l1(str);
        this.f1247d = this.f1258o.m1(this.f1245b);
        String strP1 = this.f1258o.p1(this.f1245b);
        String strO1 = this.f1258o.o1(this.f1245b);
        String strN1 = this.f1258o.n1(this.f1245b);
        if (this.f1245b == null || this.f1246c < 0 || this.f1247d < 0 || strP1 == null || strO1 == null || strN1 == null) {
            v0.b.c("SmartPhoneTag_CpuFreqAbnormalMonitor", "cloud control config is error");
            return;
        }
        this.f1250g = strP1.trim().split(",");
        this.f1251h = strO1.trim().split(",");
        this.f1252i = strN1.trim().split(",");
        if (this.f1250g.length != this.f1254k.size() || this.f1251h.length != this.f1254k.size() || this.f1252i.length != this.f1254k.size()) {
            v0.b.c("SmartPhoneTag_CpuFreqAbnormalMonitor", "cloud control config is error");
            return;
        }
        this.f1248e.clear();
        for (int i2 = 0; i2 < this.f1250g.length; i2++) {
            this.f1248e.add(0);
        }
        for (int i3 = 0; i3 < this.f1250g.length; i3++) {
            this.f1255l.add(Boolean.FALSE);
        }
        HandlerThread handlerThread = this.f1257n;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread("CpuFreqAbnormalMonitor");
            this.f1257n = handlerThread2;
            handlerThread2.start();
            HandlerC0012a handlerC0012a = new HandlerC0012a(this.f1257n.getLooper());
            this.f1256m = handlerC0012a;
            handlerC0012a.sendEmptyMessage(0);
        }
    }

    public void n() {
        if (this.f1257n != null) {
            if (this.f1256m.hasMessages(0)) {
                this.f1256m.removeMessages(0);
            }
            this.f1256m = null;
            HandlerThread handlerThread = this.f1257n;
            if (handlerThread == null || !handlerThread.isAlive()) {
                return;
            }
            this.f1257n.quit();
            this.f1257n = null;
        }
    }
}
