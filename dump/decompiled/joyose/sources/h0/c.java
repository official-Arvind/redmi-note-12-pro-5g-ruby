package h0;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.utils.t;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f2987i = "SmartPhoneTag_" + c.class.getSimpleName();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f2988j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f2989k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f2990l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static c f2991m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Vibrator f2992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2993b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2995d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2996e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2997f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2998g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2999h = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f2994c = new b(y0.a.a().getLooper());

    class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Handler f3000a;

        public a(Handler handler) {
            super(handler);
            this.f3000a = handler;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2, Uri uri) {
            c cVar = c.this;
            cVar.f2995d = t.b(cVar.f2993b.getContentResolver(), "audio_game_4d", 0, -2);
            v0.b.d(c.f2987i, "audio_game_4d change enable == " + c.this.f2995d);
        }
    }

    class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            message.getData();
            int i2 = message.what;
            if (i2 == 1) {
                c.this.i(message.arg1, message.arg2);
            } else {
                if (i2 != 2) {
                    if ((i2 == 3 || i2 == 4) && c.this.f2996e != 0) {
                        c.this.f2996e = 0;
                        c.this.f2997f = 0;
                        return;
                    }
                    return;
                }
                c.this.f2996e = message.arg1;
                c.this.f2997f = message.arg2;
                c cVar = c.this;
                cVar.h(cVar.f2996e, c.this.f2997f);
            }
        }
    }

    public c(Context context) {
        this.f2993b = context;
        this.f2992a = (Vibrator) context.getSystemService("vibrator");
        this.f2993b.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("audio_game_4d"), true, new a(new Handler()));
    }

    public static c j(Context context) {
        if (f2991m == null) {
            f2991m = new c(context);
        }
        return f2991m;
    }

    public void h(int i2, int i3) {
        try {
            if (this.f2995d != 1) {
                v0.b.d(f2987i, "The user dont open the switch");
                return;
            }
            if (i2 < 0) {
                v0.b.c(f2987i, "The vibrator effectId is error");
                return;
            }
            int iM6 = b0.r2(this.f2993b).m6(this.f2999h, 1003, i2);
            if (iM6 < 0) {
                v0.b.c(f2987i, "The vibrator id is not mapped");
                return;
            }
            String str = f2987i;
            v0.b.a(str, "customLongVibrator miId = " + iM6);
            Class<?> cls = Class.forName("android.os.VibrationEffect");
            Class<?> cls2 = Integer.TYPE;
            VibrationEffect vibrationEffect = (VibrationEffect) cls.getMethod("get", cls2).invoke(null, Integer.valueOf(iM6));
            if (vibrationEffect == null) {
                v0.b.c(str, "Get the vibrationEffect error");
                return;
            }
            if (i3 > 0 && i3 < 4) {
                Class.forName("android.os.VibrationEffect$Prebaked").getMethod("setEffectStrength", cls2).invoke(vibrationEffect, Integer.valueOf(i3 - 1));
            }
            Class.forName("android.os.VibrationEffect$Prebaked").getMethod("setState", cls2).invoke(vibrationEffect, 3);
            Vibrator vibrator = this.f2992a;
            if (vibrator != null) {
                vibrator.vibrate(vibrationEffect, new AudioAttributes.Builder().setUsage(13).build());
            } else {
                v0.b.c(str, "The vibration service is null");
            }
        } catch (Exception e2) {
            v0.b.c(f2987i, "customVibrator Exception " + e2.toString());
        }
    }

    public void i(int i2, int i3) {
        try {
            if (this.f2995d != 1) {
                v0.b.d(f2987i, "The user dont open the switch");
                return;
            }
            if (i2 < 0) {
                v0.b.c(f2987i, "The vibrator effectId is error");
                return;
            }
            int iM6 = b0.r2(this.f2993b).m6(this.f2999h, 1003, i2);
            if (iM6 < 0) {
                v0.b.c(f2987i, "The vibrator id is not mapped");
                return;
            }
            String str = f2987i;
            v0.b.a(str, "customLongVibrator miId = " + iM6);
            Class<?> cls = Class.forName("android.os.VibrationEffect");
            Class<?> cls2 = Integer.TYPE;
            VibrationEffect vibrationEffect = (VibrationEffect) cls.getMethod("get", cls2).invoke(null, Integer.valueOf(iM6));
            if (vibrationEffect == null) {
                v0.b.c(str, "Get the vibrationEffect error");
                return;
            }
            if (i3 > 0 && i3 < 4) {
                Class.forName("android.os.VibrationEffect$Prebaked").getMethod("setEffectStrength", cls2).invoke(vibrationEffect, Integer.valueOf(i3 - 1));
            }
            Vibrator vibrator = this.f2992a;
            if (vibrator != null) {
                vibrator.vibrate(vibrationEffect, new AudioAttributes.Builder().setUsage(13).build());
            } else {
                v0.b.c(str, "The vibration service is null");
            }
        } catch (Exception e2) {
            v0.b.c(f2987i, "customVibrator Exception " + e2.toString());
        }
    }

    public void k(int i2, int i3) {
        if (i2 == f2988j) {
            if (this.f2995d == 1) {
                this.f2992a.vibrate(new long[]{0, i3, 0, 0}, -1);
            }
        } else if (i2 == f2989k) {
            v0.b.a(f2987i, "setColorfulLight game mode");
            h0.a.a(this.f2993b, 2);
        }
    }

    public void l(int i2, int i3) {
        if (i2 <= 0) {
            v0.b.c(f2987i, "startLongVibrator effect id error");
            return;
        }
        this.f2998g = true;
        Message message = new Message();
        message.what = 2;
        message.arg1 = i2;
        message.arg2 = i3;
        this.f2994c.sendMessage(message);
    }

    public void m(int i2, int i3) {
        if (i2 <= 0) {
            v0.b.c(f2987i, "startShortVibrator effect id error");
            return;
        }
        Message message = new Message();
        message.what = 1;
        message.arg1 = i2;
        message.arg2 = i3;
        this.f2994c.sendMessage(message);
    }

    public void n(int i2) {
        if (i2 == 0 || i2 == this.f2996e) {
            Message message = new Message();
            message.what = 4;
            this.f2994c.sendMessage(message);
            this.f2998g = false;
            this.f2992a.cancel();
        }
    }

    public void o() {
        this.f2995d = t.b(this.f2993b.getContentResolver(), "audio_game_4d", 0, -2);
        v0.b.a(f2987i, "audio_game_4d change enable == " + this.f2995d);
    }
}
