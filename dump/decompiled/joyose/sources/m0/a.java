package m0;

import android.content.Context;
import android.os.Bundle;
import c0.b0;
import com.xiaomi.joyose.utils.u;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import y0.d;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3303c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, b> f3301a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, EnumC0034a> f3302b = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List<Integer> f3305e = Arrays.asList(100, 101, 102, 103, 201, 202, 301, 302, Integer.valueOf(com.ot.pubsub.i.a.f692b), 402, 501, 502, 601, 602, 701, 702, 801, 802, 104, 105, 106, 107, 108, 109, 110, 900, 902, 904, 906);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List<Integer> f3306f = Collections.singletonList(102);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    List<Integer> f3307g = Collections.singletonList(100);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    List<Integer> f3308h = Arrays.asList(101, 102, 103);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List<Integer> f3309i = Arrays.asList(701, 702, 711, 712, 731, 732, 751, 752, 753, 754, 755, 756, 757);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<?> f3304d = d.i(ClassLoader.getSystemClassLoader(), "miui.process.ProcessManager");

    /* JADX INFO: renamed from: m0.a$a, reason: collision with other inner class name */
    enum EnumC0034a {
        GAME_STATUS_DEFAULT,
        GAME_FOREGROUND,
        GAME_BACKGROUND,
        GAME_GOTO_FOREGROUND,
        GAME_GOTO_BACKGROUND
    }

    enum b {
        SCENE_ID_DEFAULT,
        SCENE_ID_OTHERS,
        SCENE_ID_DOWNLOADING,
        SCENE_ID_PLAYING,
        SCENE_ID_WATCHING,
        SCENE_ID_HALL
    }

    public a(Context context) {
        this.f3303c = context;
    }

    private b e(String str, int i2) {
        b bVar;
        switch (i2) {
            case 2:
                bVar = b.SCENE_ID_DOWNLOADING;
                break;
            case 3:
            default:
                bVar = b.SCENE_ID_OTHERS;
                break;
            case 4:
                bVar = b.SCENE_ID_HALL;
                break;
            case 5:
            case 6:
            case 7:
                bVar = b.SCENE_ID_PLAYING;
                break;
            case 8:
                bVar = b.SCENE_ID_WATCHING;
                break;
        }
        if (bVar != b.SCENE_ID_OTHERS) {
            return bVar;
        }
        str.hashCode();
        switch (str) {
            case "com.tencent.tmgp.cod":
                return this.f3309i.contains(Integer.valueOf(i2)) ? b.SCENE_ID_PLAYING : bVar;
            case "com.tencent.tmgp.sgame":
                return this.f3306f.contains(Integer.valueOf(i2)) ? b.SCENE_ID_PLAYING : bVar;
            case "com.tencent.tmgp.speedmobile":
                return this.f3308h.contains(Integer.valueOf(i2)) ? b.SCENE_ID_PLAYING : bVar;
            case "com.tencent.lolm":
                return this.f3307g.contains(Integer.valueOf(i2)) ? b.SCENE_ID_PLAYING : bVar;
            case "com.tencent.tmgp.pubgmhd":
                return this.f3305e.contains(Integer.valueOf(i2)) ? b.SCENE_ID_PLAYING : bVar;
            default:
                return bVar;
        }
    }

    private void g(String str, b bVar, EnumC0034a enumC0034a) {
        b bVar2 = this.f3301a.get(str);
        if (bVar2 == null) {
            bVar2 = b.SCENE_ID_DEFAULT;
        }
        EnumC0034a enumC0034a2 = this.f3302b.get(str);
        if (enumC0034a2 == null) {
            enumC0034a2 = EnumC0034a.GAME_STATUS_DEFAULT;
        }
        if (bVar.equals(bVar2) && enumC0034a.equals(enumC0034a2)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("packageName", str);
        bundle.putInt("gameScene", bVar.ordinal());
        bundle.putInt("appState", enumC0034a.ordinal());
        Class<?> cls = this.f3304d;
        if (cls != null) {
            d.c(cls, "reportGameScene", bundle);
            v0.b.d("GameSceneIdSender", "sendGameSceneId, gamePackage: " + str + ", sceneId: " + bVar + "-" + bVar.ordinal() + ", gameStatus: " + enumC0034a + "-" + enumC0034a.ordinal());
        } else {
            v0.b.c("GameSceneIdSender", "sendGameSceneId error, mProcessManager is null");
        }
        this.f3301a.put(str, bVar);
        this.f3302b.put(str, enumC0034a);
    }

    public void a(int i2, String str, int i3) {
        String strF;
        b bVar;
        if (b0.r2(this.f3303c).n4() && (strF = u.f(this.f3303c, i2)) != null) {
            v0.b.a("GameSceneIdSender", "downloadProgressUpdate, gamePackage: " + strF + ", foregroundPackage: " + str + ", downloadProgress: " + i3);
            if (i3 >= 0 && i3 < 99) {
                bVar = b.SCENE_ID_DOWNLOADING;
            } else if (i3 == 99 || i3 == 100) {
                bVar = b.SCENE_ID_OTHERS;
            } else {
                bVar = this.f3301a.get(strF);
                if (bVar == null) {
                    bVar = b.SCENE_ID_DEFAULT;
                }
            }
            g(strF, bVar, strF.equals(str) ? EnumC0034a.GAME_FOREGROUND : EnumC0034a.GAME_BACKGROUND);
        }
    }

    public void b(String str) {
        if (b0.r2(this.f3303c).n4()) {
            v0.b.a("GameSceneIdSender", "gameBackground, gamePackage: " + str);
            b bVar = this.f3301a.get(str);
            if (bVar == null) {
                bVar = b.SCENE_ID_DEFAULT;
            }
            g(str, bVar, EnumC0034a.GAME_GOTO_BACKGROUND);
        }
    }

    public void c(String str) {
        if (b0.r2(this.f3303c).n4()) {
            v0.b.a("GameSceneIdSender", "gameColdStart, gamePackage: " + str);
            g(str, b.SCENE_ID_DEFAULT, EnumC0034a.GAME_GOTO_FOREGROUND);
        }
    }

    public void d(String str) {
        if (b0.r2(this.f3303c).n4()) {
            v0.b.a("GameSceneIdSender", "gameForeground, gamePackage: " + str);
            b bVar = this.f3301a.get(str);
            if (bVar == null) {
                bVar = b.SCENE_ID_DEFAULT;
            }
            g(str, bVar, EnumC0034a.GAME_GOTO_FOREGROUND);
        }
    }

    public void f(int i2, String str, int i3) {
        String strF;
        if (b0.r2(this.f3303c).n4() && (strF = u.f(this.f3303c, i2)) != null) {
            v0.b.a("GameSceneIdSender", "sceneIdUpdate, gamePackage: " + strF + ", foregroundPackage: " + str + ", rawSceneId: " + i3);
            g(strF, e(str, i3), strF.equals(str) ? EnumC0034a.GAME_FOREGROUND : EnumC0034a.GAME_BACKGROUND);
        }
    }
}
