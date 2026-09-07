package com.xiaomi.joyose.smartop.gamebooster.scenerecognize;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import c0.b0;
import java.util.Map;
import n0.q;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f1512b = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1513a;

    public a(Context context) {
        this.f1513a = context;
    }

    private boolean a(String str, Map<Point, Integer> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapA = f.a(this.f1513a, str);
        boolean z2 = false;
        if (bitmapA == null) {
            v0.b.c("BossRecognize", "screenBitmap is null");
            return false;
        }
        for (Point point : map.keySet()) {
            Integer num = map.get(point);
            int pixel = bitmapA.getPixel(point.x, point.y);
            if (num == null || pixel != num.intValue()) {
                v0.b.a("BossRecognize", "color mismatch, expectColor: " + num + ", color: " + pixel);
                bitmapA.recycle();
                v0.b.a("BossRecognize", "recognizeBoss result: " + z2 + ", time consume: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                return z2;
            }
        }
        z2 = true;
        bitmapA.recycle();
        v0.b.a("BossRecognize", "recognizeBoss result: " + z2 + ", time consume: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        return z2;
    }

    public static int b() {
        return f1512b;
    }

    public static void d(int i2) {
        f1512b = i2;
    }

    public boolean c(String str) {
        q qVar = b0.r2(this.f1513a).u2().get("yuanshen");
        if (qVar == null || !qVar.F().contains(str) || !qVar.Y()) {
            v0.b.h("BossRecognize", "recognize boss config error, return false!");
            return false;
        }
        int i2 = this.f1513a.getResources().getDisplayMetrics().densityDpi;
        Map<Point, Integer> mapU = qVar.U(this.f1513a, i2);
        v0.b.a("BossRecognize", "recognizeBoss, density: " + i2 + ", pixelColorMap: " + mapU);
        if (mapU == null || mapU.size() == 0) {
            return false;
        }
        boolean zA = false;
        for (int i3 = 0; i3 < 1 && !(zA = a(str, mapU)); i3++) {
        }
        return zA;
    }
}
