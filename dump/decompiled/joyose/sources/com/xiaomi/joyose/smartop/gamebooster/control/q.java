package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.content.Intent;
import c0.b0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f1470d = new ArrayList(Arrays.asList("com.tencent.tmgp.sgame", "com.tencent.tmgp.pubgmhd", "com.tencent.lolm", "com.miHoYo.Yuanshen", "com.miHoYo.GenshinImpact", "com.miHoYo.ys.mi", "com.miHoYo.ys.bilibili", "com.miHoYo.hkrpg"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Integer> f1472b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1473c = -1;

    public q(Context context) {
        this.f1471a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    private float a() {
        String strT = k0.c.n(this.f1471a).t();
        String str = "GMR";
        float f2 = -1.0f;
        try {
            if (strT != null) {
                str = 1148846080;
                f2 = Float.parseFloat(strT.trim()) / 1000.0f;
            } else {
                v0.b.c("GMR", "get virtual-sensor temp error!");
                str = str;
            }
        } catch (NumberFormatException unused) {
            v0.b.c(str, "parseFloat error!");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return f2;
    }

    private void c(y.c cVar, float f2, float f3) {
        v0.b.d("GMR", "notifyGameBox, currentGameInfo: " + cVar + ", avgFPS: " + f2 + ", currentTemp: " + f3);
        Intent intent = new Intent("com.miui.securitycenter.gtb.RECOMMEND_PERFORMANCE_MODE");
        intent.putExtra("extra_avg_fps", f2);
        intent.putExtra("extra_temperature", f3);
        intent.setPackage("com.miui.securitycenter");
        this.f1471a.sendBroadcast(intent);
    }

    public boolean b(String str) {
        return b0.r2(this.f1471a).f3() >= 0 && b0.r2(this.f1471a).e3() >= 0 && f1470d.contains(str);
    }

    public void d(int i2, String str) {
        int iF3 = b0.r2(this.f1471a).f3();
        int iE3 = b0.r2(this.f1471a).e3();
        if (iF3 < 0 || iE3 < 0) {
            v0.b.a("GMR", "tempThresh or fpsPercentThresh < 0, clear fps list and return");
            this.f1472b.clear();
            return;
        }
        if (str == null || i2 < 0) {
            v0.b.c("GMR", "fps calculator error! clear fps list and return");
            this.f1472b.clear();
            return;
        }
        y.c cVarS = f.v(this.f1471a).s();
        if (!cVarS.c().equals(str)) {
            v0.b.c("GMR", "error game package, clear fps list and return");
            this.f1472b.clear();
            return;
        }
        v0.b.a("GMR", "game: " + str);
        if (!f1470d.contains(str)) {
            v0.b.a("GMR", "not whitelist game, clear fps list and return");
            this.f1472b.clear();
            return;
        }
        v0.b.a("GMR", "sceneId: " + cVarS.d() + ", duration: " + cVarS.b() + "s");
        if (!cVarS.f()) {
            v0.b.a("GMR", "is't gaming, clear fps list and return");
            this.f1472b.clear();
            return;
        }
        int iE = cVarS.e();
        if (iE == -1) {
            iE = cVarS.a();
        }
        v0.b.a("GMR", "targetFps: " + iE + ", tgpaTargetFps: " + cVarS.e() + ", calculatedTargetFps: " + cVarS.a());
        if (iE != this.f1473c) {
            v0.b.d("GMR", "targetFps changed, clear fps list");
            this.f1472b.clear();
            this.f1473c = iE;
        }
        if (iE < 60) {
            if (iE < 0) {
                v0.b.h("GMR", "no targetFps, clear fps list and return");
            } else {
                v0.b.d("GMR", "targetFps < 60, clear fps list and return");
            }
            this.f1472b.clear();
            return;
        }
        this.f1472b.add(Integer.valueOf(i2));
        v0.b.a("GMR", "add fps to list, fps: " + i2 + ", mFPSList.size(): " + this.f1472b.size());
        if (this.f1472b.size() == 180 / h.k(this.f1471a).f1342d) {
            float fA = a();
            v0.b.a("GMR", "currentTemp: " + fA);
            if (fA < 0.0f) {
                v0.b.c("GMR", "virtual temp error, clear fps list and return");
                this.f1472b.clear();
                return;
            }
            if (fA >= iF3) {
                v0.b.a("GMR", "currentTemp >= tempThresh, clear fps list and return");
                this.f1472b.clear();
                return;
            }
            Iterator<Integer> it = this.f1472b.iterator();
            int i3 = 0;
            int i4 = 0;
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (iIntValue <= 20) {
                    i3++;
                }
                i4 += iIntValue;
            }
            if (i3 > 0) {
                v0.b.h("GMR", "abnormalFpsCount > 0, may contain loading scene, clear fps list and return. abnormalFpsCount: " + i3);
                this.f1472b.clear();
                return;
            }
            float size = i4 / this.f1472b.size();
            float f2 = (iE * iE3) / 100.0f;
            if (size < f2) {
                c(cVarS, size, fA);
            } else {
                v0.b.a("GMR", "avgFPS > fpsThresh, avgFPS: " + size + ", fpsThresh: " + f2);
            }
            this.f1472b.clear();
        }
    }

    public void e() {
        v0.b.a("GMR", "stopCalculateFps, clear fps list");
        this.f1472b.clear();
    }
}
