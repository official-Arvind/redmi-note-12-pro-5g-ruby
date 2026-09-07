package com.xiaomi.joyose.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.joyose.R;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static a f1572g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f1574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1575c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f1576d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownTimer f1577e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1578f;

    /* JADX INFO: renamed from: com.xiaomi.joyose.ui.a$a, reason: collision with other inner class name */
    class HandlerC0013a extends Handler {

        /* JADX INFO: renamed from: com.xiaomi.joyose.ui.a$a$a, reason: collision with other inner class name */
        class CountDownTimerC0014a extends CountDownTimer {
            CountDownTimerC0014a(long j2, long j3) {
                super(j2, j3);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                a.this.f1576d = 0L;
                if (a.this.f1575c) {
                    b.a("CountDown", "show done.");
                    a aVar = a.this;
                    aVar.p(aVar.f1573a.getString(R.string.resurged_title), a.this.f1573a.getString(R.string.resurged_content), a.this.f1578f);
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                a.this.f1576d = j2;
                b.a("CountDown", "LAST: " + j2 + " show: " + a.this.f1575c);
                if (a.this.f1575c) {
                    b.a("CountDown", "showing...: " + a.this.f1575c);
                    String str = (Math.round(j2) / 1000) + "s";
                    a aVar = a.this;
                    aVar.p(aVar.f1573a.getString(R.string.not_resurge_title), str, a.this.f1578f);
                }
            }
        }

        HandlerC0013a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1) {
                Bundle data = message.getData();
                int i3 = data.getInt("kResurgenceTime");
                a.this.f1578f = data.getString("kResurgenceTimePkg");
                a.this.f1577e = new CountDownTimerC0014a(i3, 1000L);
                a.this.f1577e.start();
                return;
            }
            if (i2 == 2) {
                a.this.f1575c = true;
                return;
            }
            if (i2 == 3) {
                a.this.f1575c = false;
                return;
            }
            if (i2 != 4 || a.this.f1577e == null || a.this.f1578f == null) {
                return;
            }
            a.this.f1577e.cancel();
            a.this.f1576d = 0L;
            a aVar = a.this;
            aVar.p(aVar.f1573a.getString(R.string.end_title), "", a.this.f1578f);
        }
    }

    private a(Context context) {
        this.f1573a = context;
        m();
    }

    public static a l(Context context) {
        if (f1572g == null) {
            f1572g = new a(context);
        }
        return f1572g;
    }

    private void m() {
        this.f1574b = new HandlerC0013a(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT > 29) {
            Bundle bundle = new Bundle();
            bundle.putString("title", str);
            bundle.putString("content", str2);
            bundle.putBoolean("launchSmallFreeFormWindow", true);
            bundle.putInt("flash_window_type", 1);
            Intent intent = new Intent();
            intent.setClassName("com.miui.freeform", "com.miui.flashback.MiuiFlashbackWindowService");
            intent.putExtra("MiuiFlashbackContent", bundle);
            intent.putExtra("SenderPackageName", str3);
            this.f1573a.startService(intent);
        }
    }

    public void j() {
        Handler handler;
        if (this.f1576d <= 0 || (handler = this.f1574b) == null) {
            return;
        }
        handler.sendEmptyMessage(4);
    }

    public void k() {
        this.f1574b.sendEmptyMessage(3);
    }

    public void n() {
        if (this.f1576d > 0) {
            this.f1574b.sendEmptyMessage(2);
        }
    }

    public void o(int i2, String str) {
        Message messageObtainMessage = this.f1574b.obtainMessage(1);
        Bundle bundle = new Bundle();
        bundle.putInt("kResurgenceTime", i2);
        bundle.putString("kResurgenceTimePkg", str);
        messageObtainMessage.setData(bundle);
        this.f1574b.sendMessage(messageObtainMessage);
    }
}
