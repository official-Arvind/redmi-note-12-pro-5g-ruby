package com.xiaomi.joyose.securitycenter;

import android.content.Context;
import android.content.Intent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static void a(Context context, int i2, String str) {
        if (context == null || str == null || str.isEmpty()) {
            return;
        }
        Intent intent = new Intent("com.xiaomi.joyose.ACTION_CALLBACK");
        intent.setPackage("com.miui.securitycenter");
        intent.putExtra("type", i2);
        intent.putExtra("data", str);
        context.sendBroadcast(intent);
    }

    public static String b(List<vendor.xring.hardware.gamingplus.a> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (vendor.xring.hardware.gamingplus.a aVar : list) {
            sb.append(aVar.f4219a);
            sb.append(":");
            sb.append(aVar.f4220b);
            sb.append(",");
        }
        return sb.toString();
    }
}
