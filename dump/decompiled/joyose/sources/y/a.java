package y;

import android.content.Context;
import com.ot.pubsub.PubSubTrack;
import com.ot.pubsub.g.l;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import miui.os.Build;
import y0.f;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static OneTrack f4258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static PubSubTrack f4259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static OneTrack f4260c;

    public static boolean a() {
        return !f.c("persist.sys.sc_allow_conn", false).booleanValue() && Utils.x();
    }

    public static void b(String str, String str2, Map<String, Object> map, Context context) {
        if (f4259b == null) {
            c(context);
        }
        f4259b.track("mqs_game", str2 + "row", map);
    }

    public static void c(Context context) {
        if (!Build.IS_INTERNATIONAL_BUILD || Build.getRegion().equals(l.f617b)) {
            f4258a = OneTrack.createInstance(context, new Configuration.Builder().setAppId("31000000011").setChannel("xiaomi").setMode(OneTrack.Mode.APP).setExceptionCatcherEnable(true).build());
            OneTrack.setDebugMode(false);
        } else {
            f4259b = PubSubTrack.createInstance(context.getApplicationContext(), new com.ot.pubsub.Configuration.Builder().setAppId("31000000959").setChannel("com.xiaomi.joyose").setProjectId("mi-joyose").setPrivateKeyId("3c02a849e72f9c9b8fdc24340a2ac45e9078d68a").build());
            PubSubTrack.setDisable(a());
            PubSubTrack.setDebugMode(false);
        }
    }

    public static void d(Context context) {
        f4260c = OneTrack.createInstance(context, new Configuration.Builder().setAppId("31000000560").setChannel("xiaomi").setMode(OneTrack.Mode.APP).setExceptionCatcherEnable(true).build());
        OneTrack.setDebugMode(false);
    }

    public static void e(String str, Map<String, Object> map) {
        f4258a.track(str, map);
    }

    public static void f(Context context, String str, Map<String, Object> map) {
        if (f4260c == null) {
            d(context);
        }
        f4260c.track(str, map);
    }
}
