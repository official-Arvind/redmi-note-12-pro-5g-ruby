package v;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f4183d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f4185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f4186c;

    /* JADX INFO: renamed from: v.a$a, reason: collision with other inner class name */
    class RunnableC0046a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4188b;

        RunnableC0046a(String str, int i2) {
            this.f4187a = str;
            this.f4188b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.c(this.f4187a)) {
                a.this.e(this.f4187a, this.f4188b);
            }
        }
    }

    private a(Context context) {
        this.f4184a = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("GameHelperServer");
        this.f4185b = handlerThread;
        handlerThread.start();
        this.f4186c = new Handler(this.f4185b.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        for (ApplicationInfo applicationInfo : this.f4184a.getPackageManager().getInstalledApplications(8192)) {
            if (str.equals(applicationInfo.packageName) && (applicationInfo.flags & 2) == 2) {
                return true;
            }
        }
        v0.b.d("GameHelperServer", str + "is not debuggable, set refresh rate failed.");
        return false;
    }

    public static void d(Context context) {
        f4183d = new a(context);
        com.xiaomi.joyose.utils.f.a(context, f4183d, new IntentFilter("com.xiaomi.joyose.CONFIG_DEBUG_INFO"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str, int i2) {
        SharedPreferences.Editor editorEdit = this.f4184a.getSharedPreferences("debuggable_games", 0).edit();
        editorEdit.putString("game", str);
        editorEdit.putInt("fps", i2);
        editorEdit.apply();
        v0.b.d("GameHelperServer", str + ":" + i2 + ", set debuggable refresh rate succeed! Take effect after the reboot.");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.f4186c.post(new RunnableC0046a(intent.getStringExtra("game"), intent.getIntExtra("fps", 0)));
    }
}
