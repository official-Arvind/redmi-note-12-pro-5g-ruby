package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.utils.z;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f1260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1261c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1262a;

    private b(Context context) {
        this.f1262a = context.getApplicationContext();
    }

    public static b a(Context context) {
        if (f1260b == null) {
            synchronized (f1261c) {
                if (f1260b == null) {
                    f1260b = new b(context);
                }
            }
        }
        return f1260b;
    }

    public void b(String str, float f2) {
        String strQ = z.p(this.f1262a).q();
        TreeMap<Float, String> treeMapS1 = b0.r2(this.f1262a).s1(str, strQ);
        if (treeMapS1 == null) {
            v0.b.a("ExecCmdByDFController", "onDFUpdate, dfCmdConfig == null, return");
            return;
        }
        float fG = p0.g.h(this.f1262a).g(str);
        float fC = com.xiaomi.joyose.utils.q.c(this.f1262a);
        v0.b.a("ExecCmdByDFController", "onDFUpdate, packageName: " + str + ", dfVal: " + f2 + ", gameMode: " + strQ + ", dcsInvalidTemp: " + fG + ", curTemp: " + fC);
        if (fC <= fG) {
            v0.b.d("ExecCmdByDFController", "onDFUpdate, curTemp <= dcsInvalidTemp, return");
            return;
        }
        float f3 = -1.0f;
        Iterator<Float> it = treeMapS1.keySet().iterator();
        while (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            if (f2 < fFloatValue) {
                break;
            } else {
                f3 = fFloatValue;
            }
        }
        String str2 = treeMapS1.get(Float.valueOf(f3));
        if (str2 == null) {
            v0.b.h("ExecCmdByDFController", "onDFUpdate, cmdStr is null");
            return;
        }
        v0.b.a("ExecCmdByDFController", "onDFUpdate, dfCmdConfig: " + treeMapS1 + ", packageName: " + str + ", gameMode: " + strQ + ", currentDFVal: " + f2 + ", cmdStr: " + str2);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(strQ);
        sb.append("-");
        sb.append(f2);
        sb.append("-");
        sb.append(str2);
        v0.b.d("ExecCmdByDFController", sb.toString());
        z.j.h(this.f1262a).b(new String[]{str2}, null);
    }
}
