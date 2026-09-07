package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import com.xiaomi.joyose.utils.z;
import p0.x;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1463b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1464c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1465d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1466e = -1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1468g = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f1467f = new a(y0.a.a().getLooper());

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (!"com.tencent.tmgp.sgame".equals(p.this.f1463b)) {
                v0.b.d("SmartPhoneTag_SgameThreadAbnormalMonitor", "sgame is not foreground, return");
                return;
            }
            if (message.what == 0) {
                String strH = com.xiaomi.joyose.utils.j.h("/sys/module/migt/parameters/abnormal_status");
                if (strH == null) {
                    v0.b.a("SmartPhoneTag_SgameThreadAbnormalMonitor", "get result error, return");
                    return;
                }
                switch (strH) {
                    case "0":
                        v0.b.d("SmartPhoneTag_SgameThreadAbnormalMonitor", "sgame thread normal");
                        p.this.f1468g = false;
                        break;
                    case "1":
                        v0.b.d("SmartPhoneTag_SgameThreadAbnormalMonitor", "abnormal status is not changed");
                        p.this.f1468g = false;
                        break;
                    case "2":
                        p.this.f1468g = true;
                        String strQ = z.p(p.this.f1462a).q();
                        float fE = x.d(p.this.f1462a).e();
                        float fH = p.this.h(strQ);
                        if (fH > 0.0f && fE < fH) {
                            z.j.h(p.this.f1462a).b(new String[]{"glk#MA#" + p.this.f1464c}, null);
                            v0.b.d("SmartPhoneTag_SgameThreadAbnormalMonitor", "sgame thread abnormal, currentTemp: " + fE + ", limit freq to " + p.this.f1464c);
                            v0.b.f("SmartPhoneTag_SgameThreadAbnormalMonitor", "sgame thread abnormal, currentTemp: " + fE + ", limit freq to " + p.this.f1464c);
                            break;
                        } else {
                            v0.b.d("SmartPhoneTag_SgameThreadAbnormalMonitor", "sgame thread abnormal, currentTemp: " + fE + ", don't limit freq");
                            v0.b.f("SmartPhoneTag_SgameThreadAbnormalMonitor", "sgame thread abnormal, currentTemp: " + fE + ", don't limit freq");
                            break;
                        }
                        break;
                    default:
                        v0.b.c("SmartPhoneTag_SgameThreadAbnormalMonitor", "read abnormal_status file error!");
                        p.this.f1468g = false;
                        break;
                }
                p.this.f1467f.sendEmptyMessageDelayed(0, 5000L);
            }
        }
    }

    public p(Context context) {
        this.f1462a = context;
    }

    public void f() {
        if ("com.tencent.tmgp.sgame".equals(this.f1463b) && this.f1467f.hasMessages(0)) {
            this.f1467f.removeMessages(0);
        }
        this.f1463b = "";
        this.f1468g = false;
    }

    public void g(String str) {
        this.f1463b = str;
        if ("com.tencent.tmgp.sgame".equals(str)) {
            this.f1464c = b0.r2(this.f1462a).t3(this.f1463b);
            this.f1465d = b0.r2(this.f1462a).s3(this.f1463b);
            this.f1466e = b0.r2(this.f1462a).r3(this.f1463b);
        }
    }

    public float h(String str) {
        if ("TGAME".equals(str)) {
            return this.f1465d;
        }
        if ("MGAME".equals(str)) {
            return this.f1466e;
        }
        return -1.0f;
    }

    public String i() {
        return this.f1464c;
    }

    public boolean j() {
        return this.f1468g;
    }

    public void k(int i2) {
        String str = this.f1464c;
        if (str == null || str.isEmpty() || this.f1465d <= 0.0f || this.f1466e <= 0.0f || !"com.tencent.tmgp.sgame".equals(this.f1463b)) {
            return;
        }
        if (i2 == 3 || i2 == 5) {
            if ("0".equals(com.xiaomi.joyose.utils.j.h("/sys/module/migt/parameters/abnormal_status"))) {
                com.xiaomi.joyose.utils.j.l("/sys/module/migt/parameters/abnormal_status", new String[]{"1"}, false);
                v0.b.d("SmartPhoneTag_SgameThreadAbnormalMonitor", "modify abnormal_status to 1");
            }
            if (this.f1467f.hasMessages(0)) {
                this.f1467f.removeMessages(0);
            }
            this.f1467f.sendEmptyMessageDelayed(0, 110000L);
        }
    }
}
