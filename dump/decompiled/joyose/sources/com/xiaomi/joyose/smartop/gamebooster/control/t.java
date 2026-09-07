package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import com.xiaomi.joyose.utils.b0;
import com.xiaomi.joyose.utils.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p0.v;
import p0.x;

/* JADX INFO: loaded from: classes.dex */
public class t implements v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f1490h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static t f1491i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f1496e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<Integer> f1492a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<Integer> f1493b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, ArrayList<Integer>> f1494c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, ArrayList<Integer>> f1495d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1497f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1498g = -1;

    private t(Context context) {
        this.f1496e = context.getApplicationContext();
    }

    public static t c(Context context) {
        if (f1491i == null) {
            synchronized (f1490h) {
                if (f1491i == null) {
                    f1491i = new t(context);
                }
            }
        }
        return f1491i;
    }

    private ArrayList<Integer> d(String str) {
        ArrayList<Integer> arrayList;
        String str2;
        String strQ = z.p(this.f1496e).q();
        if ("TGAME".equals(strQ)) {
            arrayList = this.f1494c.get(str);
            if (arrayList == null || arrayList.size() != 8) {
                arrayList = this.f1492a;
                str2 = "common_TLC_T";
            } else {
                str2 = "TLC_T";
            }
        } else {
            if (!"MGAME".equals(strQ)) {
                v0.b.c("TLC", "unknown mode! don't send thermal level!");
                return null;
            }
            arrayList = this.f1495d.get(str);
            if (arrayList == null || arrayList.size() != 8) {
                arrayList = this.f1493b;
                str2 = "common_TLC_M";
            } else {
                str2 = "TLC_M";
            }
        }
        v0.b.a("TLC", "TLC type: " + str2 + ", TLC content: " + arrayList);
        return arrayList;
    }

    @Override // p0.v
    public void a(float f2) {
        String str = this.f1497f;
        if (str == null || str.isEmpty()) {
            return;
        }
        ArrayList<Integer> arrayListD = d(this.f1497f);
        if (arrayListD == null || arrayListD.size() != 8) {
            v0.b.c("TLC", "thermalLevelConfig error!");
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 8 && arrayListD.get(i3).intValue() <= f2; i3++) {
            i2 = i3;
        }
        v0.b.a("TLC", "TLC content: " + arrayListD + " temp: " + f2 + ", level: " + i2);
        if (this.f1498g != i2) {
            this.f1498g = i2;
            b0.b(this.f1496e).a("5", i2 + "");
            a0.d.e().u(i2);
            v0.b.d("TLC", "T level: " + i2);
        }
    }

    public void b(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump TLC_Controller start======================");
        printWriter.println("TLC_T: " + this.f1494c);
        printWriter.println("common_TLC_T: " + this.f1492a);
        printWriter.println("TLC_M: " + this.f1493b);
        printWriter.println("common_TLC_M: " + this.f1495d);
        printWriter.println("===================dump TLC_Controller end======================");
    }

    public boolean e(String str) {
        ArrayList<Integer> arrayList = this.f1494c.get(str);
        ArrayList<Integer> arrayList2 = this.f1495d.get(str);
        boolean z2 = arrayList != null && arrayList.size() == 8;
        boolean z3 = arrayList2 != null && arrayList2.size() == 8;
        ArrayList<Integer> arrayList3 = this.f1492a;
        boolean z4 = arrayList3 != null && arrayList3.size() == 8;
        ArrayList<Integer> arrayList4 = this.f1493b;
        return z2 || z3 || z4 || (arrayList4 != null && arrayList4.size() == 8);
    }

    public void f(String str, ArrayList<Integer> arrayList) {
        this.f1495d.put(str, arrayList);
    }

    public void g(String str, ArrayList<Integer> arrayList) {
        this.f1494c.put(str, arrayList);
    }

    public void h(String str) {
        this.f1498g = -1;
        this.f1497f = str;
        x.d(this.f1496e).f(this);
    }

    public void i(ArrayList<Integer> arrayList) {
        this.f1493b = arrayList;
    }

    public void j(ArrayList<Integer> arrayList) {
        this.f1492a = arrayList;
    }

    public void k() {
        x.d(this.f1496e).i(this);
    }
}
