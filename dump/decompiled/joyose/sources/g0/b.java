package g0;

import android.content.Context;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.i;
import com.xiaomi.joyose.smartop.gamebooster.control.k;
import com.xiaomi.joyose.utils.j;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f2974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static b f2975g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f2977a = new a(y0.a.a().getLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileObserverC0028b f2978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f2979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2973e = "SmartPhoneTag_" + b.class.getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f2976h = new Object();

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            b.this.f();
        }
    }

    /* JADX INFO: renamed from: g0.b$b, reason: collision with other inner class name */
    class FileObserverC0028b extends FileObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2982a;

        public FileObserverC0028b(String str) {
            super(str);
            this.f2982a = str;
        }

        @Override // android.os.FileObserver
        public void onEvent(int i2, String str) {
            if (i2 != 2) {
                return;
            }
            String strH = j.h(this.f2982a);
            if (strH == null) {
                v0.b.c(b.f2973e, "get sconfig error");
            }
            v0.b.a(b.f2973e, "sconfig: " + strH);
            switch (strH) {
                case "9":
                case "10":
                case "13":
                case "16":
                    b.this.g(1);
                    break;
                default:
                    b.this.g(0);
                    break;
            }
        }
    }

    private b(Context context) {
        this.f2979c = context;
        FileObserverC0028b fileObserverC0028b = new FileObserverC0028b("/sys/class/thermal/thermal_message/sconfig");
        this.f2978b = fileObserverC0028b;
        fileObserverC0028b.startWatching();
    }

    public static b b(Context context) {
        if (f2975g == null) {
            synchronized (f2976h) {
                if (f2975g == null) {
                    f2975g = new b(context);
                }
            }
        }
        return f2975g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        String str = f2973e;
        v0.b.a(str, "setFstbList, MODE: " + f2974f + " pkgName: " + this.f2980d);
        c cVarX1 = b0.r2(this.f2979c).X1(this.f2980d);
        if (cVarX1 == null) {
            v0.b.c(str, "fstbRule is null");
            return;
        }
        v0.b.a(str, "fstb rule: " + cVarX1.toString());
        String strB = cVarX1.b();
        if (strB != null) {
            z.j.h(this.f2979c).b(new String[]{strB}, null);
        }
        if (f2974f != 0) {
            v0.b.a(str, "performance mode");
            return;
        }
        v0.b.a(str, "normal mode");
        i iVar = k.v(this.f2979c).f1437q.get(this.f2980d);
        if (iVar == null) {
            v0.b.h(str, "gameBoosterRecord is null, pkg: " + this.f2980d);
        }
        for (Map.Entry<g0.a, String> entry : cVarX1.a().entrySet()) {
            g0.a key = entry.getKey();
            if (key != null && key.a(iVar)) {
                String str2 = f2973e;
                v0.b.a(str2, "condition match, do fstb action");
                String[] strArr = {entry.getValue()};
                v0.b.a(str2, "fstb cmd: " + Arrays.toString(strArr));
                z.j.h(this.f2979c).b(strArr, null);
                return;
            }
        }
    }

    public void c() {
        this.f2980d = "";
        v0.b.a(f2973e, "gameBackground " + this.f2980d);
    }

    public void d(String str) {
        this.f2980d = str;
        v0.b.a(f2973e, "gameForeground " + this.f2980d);
        this.f2977a.sendEmptyMessageDelayed(0, 1000L);
    }

    public void e() {
        f();
    }

    public void g(int i2) {
        v0.b.a(f2973e, "mode: " + i2);
        f2974f = i2;
    }
}
