package k0;

import android.content.Context;
import c0.b0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static a f3102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f3103h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3104a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f3107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f3108e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f3106c = new StringBuilder();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, e> f3109f = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f3105b = b.c();

    private a(Context context) {
        this.f3104a = context;
        this.f3108e = d.n(context);
        a();
    }

    private void a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("UnityMain");
        arrayList.add("UnityGfxDeviceW");
        e eVar = new e("com.tencent.tmgp.sgame", y.b.f4263c, 7, 4, 0, new LinkedBlockingDeque(), arrayList);
        this.f3109f.put(eVar.c(), eVar);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Thread-2");
        arrayList2.add("RenderThread 1");
        List<Integer> list = y.b.f4265e;
        e eVar2 = new e("com.tencent.tmgp.pubgmhd", list, 102, 3, 2, new LinkedBlockingDeque(), arrayList2);
        this.f3109f.put(eVar2.c(), eVar2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("Thread-12");
        arrayList3.add("RenderThread 2");
        e eVar3 = new e("com.tencent.ig", list, 102, 3, 2, new LinkedBlockingDeque(), arrayList3);
        this.f3109f.put(eVar3.c(), eVar3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add("UnityMain");
        arrayList4.add("Thread-32");
        List<Integer> list2 = y.b.f4264d;
        e eVar4 = new e("com.tencent.lolm", list2, 7, 4, 2, new LinkedBlockingDeque(), arrayList4);
        this.f3109f.put(eVar4.c(), eVar4);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add("UnityMain");
        arrayList5.add("Thread-13");
        e eVar5 = new e("com.riotgames.league.wildrift", list2, 7, 4, 2, new LinkedBlockingDeque(), arrayList5);
        this.f3109f.put(eVar5.c(), eVar5);
        e eVar6 = new e("com.miHoYo.Yuanshen", new ArrayList(), -1, -1, 0, new LinkedBlockingDeque(), new ArrayList());
        this.f3109f.put(eVar6.c(), eVar6);
        e eVar7 = new e("com.miHoYo.ys.mi", new ArrayList(), -1, -1, 0, new LinkedBlockingDeque(), new ArrayList());
        this.f3109f.put(eVar7.c(), eVar7);
        e eVar8 = new e("com.miHoYo.ys.bilibili", new ArrayList(), -1, -1, 0, new LinkedBlockingDeque(), new ArrayList());
        this.f3109f.put(eVar8.c(), eVar8);
        e eVar9 = new e("com.miHoYo.GenshinImpact", new ArrayList(), -1, -1, 0, new LinkedBlockingDeque(), new ArrayList());
        this.f3109f.put(eVar9.c(), eVar9);
        e eVar10 = new e("com.miHoYo.hkrpg", new ArrayList(), -1, -1, 0, new LinkedBlockingDeque(), new ArrayList());
        this.f3109f.put(eVar10.c(), eVar10);
    }

    public static a d(Context context) {
        if (f3102g == null) {
            synchronized (f3103h) {
                if (f3102g == null) {
                    f3102g = new a(context);
                }
            }
        }
        return f3102g;
    }

    public void b(int i2, int i3, String str) {
        String str2;
        e eVar;
        if (!this.f3105b.b() || (str2 = this.f3107d) == null || (eVar = this.f3109f.get(str2)) == null) {
            return;
        }
        this.f3108e.q(eVar);
        this.f3108e.f(str);
    }

    public void c(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump JoyoseGameBoosterMsgCollect info======================");
        printWriter.println("dump JoyoseGameBoosterDebugLogCollect start:");
        b bVarC = b.c();
        StringBuilder sb = this.f3106c;
        sb.append("DebugLogSwitch: ");
        sb.append(bVarC.b());
        sb.append("\n");
        StringBuilder sb2 = this.f3106c;
        sb2.append("L1ThresholdJankPercent: ");
        sb2.append(bVarC.d());
        sb2.append("\n");
        StringBuilder sb3 = this.f3106c;
        sb3.append("L2ThresholdJankPercent: ");
        sb3.append(bVarC.e());
        sb3.append("\n");
        StringBuilder sb4 = this.f3106c;
        sb4.append("TopProcessNum: ");
        sb4.append(bVarC.i());
        sb4.append("\n");
        StringBuilder sb5 = this.f3106c;
        sb5.append("LogKeepDays: ");
        sb5.append(bVarC.g());
        sb5.append("\n");
        StringBuilder sb6 = this.f3106c;
        sb6.append("L3JankDebugLogEnable: ");
        sb6.append(bVarC.m());
        sb6.append("\n");
        StringBuilder sb7 = this.f3106c;
        sb7.append("L3ThresholdJankPercent: ");
        sb7.append(bVarC.f());
        sb7.append("\n");
        StringBuilder sb8 = this.f3106c;
        sb8.append("AT_rest_time_by_second: ");
        sb8.append(bVarC.k());
        sb8.append("\n");
        StringBuilder sb9 = this.f3106c;
        sb9.append("AT_max_file_num: ");
        sb9.append(bVarC.h());
        sb9.append("\n");
        StringBuilder sb10 = this.f3106c;
        sb10.append("AT_events: ");
        sb10.append(bVarC.j());
        sb10.append("\n");
        long size = 0;
        for (Map.Entry<String, e> entry : this.f3109f.entrySet()) {
            StringBuilder sb11 = this.f3106c;
            sb11.append("---------- ");
            sb11.append(entry.getKey());
            sb11.append(" ----------");
            sb11.append("\n\n");
            BlockingQueue<e.a> blockingQueueA = entry.getValue().a();
            for (e.a aVar : blockingQueueA) {
                StringBuilder sb12 = this.f3106c;
                sb12.append(aVar);
                sb12.append("\n\n");
            }
            size += (long) blockingQueueA.size();
        }
        StringBuilder sb13 = this.f3106c;
        sb13.append("\ntotal log num: ");
        sb13.append(size);
        sb13.append("\n");
        printWriter.println(this.f3106c);
        StringBuilder sb14 = this.f3106c;
        sb14.delete(0, sb14.length());
        this.f3108e.k(printWriter);
        this.f3108e.j(printWriter);
        if (b0.r2(this.f3104a).A1()) {
            f.g().f(printWriter);
        }
        printWriter.println("dump JoyoseGameBoosterDebugLogCollect end!");
    }

    public void e(String str) {
        if (str.equalsIgnoreCase(this.f3107d)) {
            return;
        }
        this.f3107d = str;
    }
}
