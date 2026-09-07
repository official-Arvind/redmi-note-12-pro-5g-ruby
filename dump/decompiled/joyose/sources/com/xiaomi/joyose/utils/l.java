package com.xiaomi.joyose.utils;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public static void a(Context context, String str) {
        String strB = b(context);
        if (strB != null && !strB.equals("")) {
            str = strB + "_" + str;
        }
        y.d(context, "com.miui.game.allowlist", str);
        v0.b.a("FPW", "add processFrozenWhitelist: " + str);
    }

    public static String b(Context context) {
        return y.b(context, "com.miui.game.allowlist");
    }

    public static List<String> c(Context context) {
        String strB = y.b(context, "com.miui.game.allowlist");
        v0.b.a("FPW", "get processFrozenWhitelist: " + strB);
        ArrayList arrayList = new ArrayList();
        if (strB != null && !strB.equals("")) {
            arrayList.toArray(strB.trim().split("_"));
        }
        return arrayList;
    }

    public static void d(Context context) {
        y.d(context, "com.miui.game.allowlist", "");
    }

    public static void e(Context context, String str) {
        String str2;
        List<String> listC = c(context);
        if (listC.size() <= 0 || !listC.contains(str)) {
            return;
        }
        listC.remove(str);
        if (listC.size() > 1) {
            str2 = (String) listC.stream().collect(Collectors.joining("_"));
        } else {
            str2 = listC.size() == 1 ? listC.get(0) : "";
        }
        v0.b.a("FPW", "remove processFrozenWhitelist: " + str2);
        y.d(context, "com.miui.game.allowlist", str2);
    }
}
