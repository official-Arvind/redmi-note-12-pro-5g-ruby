package com.xiaomi.joyose.smartop.gamebooster.scenerecognize;

import android.content.Context;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f1528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f1529d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Pair<Integer, Boolean>> f1530a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1531b;

    private g(Context context) {
        this.f1531b = context.getApplicationContext();
    }

    public static g a(Context context) {
        if (f1528c == null) {
            synchronized (f1529d) {
                if (f1528c == null) {
                    f1528c = new g(context);
                }
            }
        }
        return f1528c;
    }

    public boolean b(String str) {
        Pair<Integer, Boolean> pair = this.f1530a.get(str);
        boolean zBooleanValue = (pair == null || pair.first == null || pair.second == null || com.xiaomi.joyose.utils.c.b(this.f1531b, str) != ((Integer) pair.first).intValue()) ? false : ((Boolean) pair.second).booleanValue();
        v0.b.a("VulkanModeRecognizer", "isVulkanMode, " + str + "-" + zBooleanValue);
        return zBooleanValue;
    }

    public void c(String str, int i2, boolean z2) {
        v0.b.a("VulkanModeRecognizer", "recordVulkanMode, " + str + "-" + i2 + "-" + z2);
        this.f1530a.put(str, new Pair<>(Integer.valueOf(i2), Boolean.valueOf(z2)));
    }
}
