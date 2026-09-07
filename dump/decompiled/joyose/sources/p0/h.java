package p0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.system.ErrnoException;
import android.system.Os;
import c0.b0;
import com.xiaomi.joyose.utils.z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static h f3651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f3652k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3654b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3656d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3655c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f3657e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HandlerThread f3658f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3659g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3660h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3661i = 0;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            synchronized (h.f3652k) {
                h.this.g();
                h.this.f3657e.sendEmptyMessageDelayed(1, 10000L);
            }
        }
    }

    public h(Context context) {
        this.f3653a = context;
    }

    private void c() throws Throwable {
        this.f3660h = -1;
        i(this.f3653a, null, -1);
    }

    public static h f(Context context) {
        if (f3651j == null) {
            f3651j = new h(context);
        }
        return f3651j;
    }

    public void d(String str) {
        if (this.f3658f != null) {
            if (this.f3657e.hasMessages(1)) {
                this.f3657e.removeMessages(1);
            }
            this.f3658f.quit();
            this.f3658f = null;
        }
        c();
    }

    public void e(String str) {
        this.f3654b = str;
        String strQ = z.p(this.f3653a).q();
        TreeMap<Integer, TreeMap<Float, String>> treeMapQ3 = b0.r2(this.f3653a).Q3(this.f3654b, strQ);
        TreeMap<Integer, TreeMap<Float, String>> treeMapR3 = b0.r2(this.f3653a).R3(this.f3654b, strQ);
        if ((treeMapQ3 == null || treeMapQ3.isEmpty()) && (treeMapR3 == null || treeMapR3.isEmpty())) {
            v0.b.a("GameDFIMonitor", "gameForeground, tempDFIIntervalConfig is null or empty, return");
            return;
        }
        HandlerThread handlerThread = this.f3658f;
        if (handlerThread == null || !handlerThread.isAlive()) {
            h();
            HandlerThread handlerThread2 = new HandlerThread("game_DFI_monitor_thread");
            this.f3658f = handlerThread2;
            handlerThread2.start();
            a aVar = new a(this.f3658f.getLooper());
            this.f3657e = aVar;
            aVar.sendEmptyMessage(1);
        }
    }

    public void g() throws Throwable {
        String strQ = z.p(this.f3653a).q();
        this.f3656d = com.xiaomi.joyose.utils.q.c(this.f3653a);
        this.f3655c = com.xiaomi.joyose.utils.q.b(this.f3653a, this.f3654b);
        this.f3661i = t.e.c();
        TreeMap<Integer, TreeMap<Float, String>> treeMapQ3 = b0.r2(this.f3653a).Q3(this.f3654b, strQ);
        TreeMap<Integer, TreeMap<Float, String>> treeMapR3 = b0.r2(this.f3653a).R3(this.f3654b, strQ);
        if (this.f3661i == 1 && treeMapR3 != null && !treeMapR3.isEmpty()) {
            treeMapQ3 = treeMapR3;
        }
        if (treeMapQ3 == null || treeMapQ3.isEmpty()) {
            v0.b.a("GameDFIMonitor", "onTempDFIIntervalUpdate, tempDFIIntervalConfig is null or empty, return");
            return;
        }
        TreeMap<Float, String> treeMap = treeMapQ3.get(Integer.valueOf(this.f3655c));
        if (treeMap == null) {
            v0.b.a("GameDFIMonitor", "onTempDFIIntervalUpdate, tempCmdMap is null, return");
            return;
        }
        float f2 = -1.0f;
        Iterator<Float> it = treeMap.keySet().iterator();
        while (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            if (this.f3656d < fFloatValue) {
                break;
            } else {
                f2 = fFloatValue;
            }
        }
        String orDefault = treeMap.getOrDefault(Float.valueOf(f2), null);
        if (orDefault == null) {
            v0.b.a("GameDFIMonitor", "onTempDFIIntervalUpdate, cmdStr is null, return");
            return;
        }
        try {
            this.f3659g = Integer.parseInt(orDefault);
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            v0.b.c("GameDFIMonitor", "onTempDFIIntervalUpdate parseInt error: " + e2);
        }
        int i2 = this.f3659g;
        if (i2 != this.f3660h) {
            i(this.f3653a, this.f3654b, i2);
            this.f3660h = this.f3659g;
        }
        v0.b.a("GameDFIMonitor", "onTempDFIIntervalUpdate, tempDFIIntervalConfig: " + treeMapQ3 + ", packageName: " + this.f3654b + ", SRStatus: " + this.f3661i + ", gameMode: " + strQ + ", targetFps: " + this.f3655c + ", virtualGameTemp: " + this.f3656d + ", dfiInterval: " + this.f3659g);
        StringBuilder sb = new StringBuilder();
        sb.append("onTempDFIIntervalUpdate, packageName: ");
        sb.append(this.f3654b);
        sb.append(", SRStatus: ");
        sb.append(this.f3661i);
        sb.append(", gameMode: ");
        sb.append(strQ);
        sb.append(", targetFps: ");
        sb.append(this.f3655c);
        sb.append(", virtualGameTemp: ");
        sb.append(this.f3656d);
        sb.append(", dfiInterval: ");
        sb.append(this.f3659g);
        v0.b.d("GameDFIMonitor", sb.toString());
    }

    public void h() {
        File file = new File("/data/system/mcd/dfi");
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x005e -> B:39:0x0061). Please report as a decompilation issue!!! */
    public void i(Context context, String str, int i2) throws Throwable {
        ?? r1 = 0;
        StringBuilder sb = null;
        OutputStreamWriter outputStreamWriter = null;
        OutputStreamWriter outputStreamWriter2 = null;
        r1 = 0;
        try {
            try {
                try {
                    OutputStreamWriter outputStreamWriter3 = new OutputStreamWriter(new FileOutputStream("/data/system/mcd/dfi", false), "UTF-8");
                    try {
                        if (str != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str);
                            sb2.append(" ");
                            sb2.append(i2);
                            outputStreamWriter3.write(sb2.toString());
                            sb = sb2;
                        } else {
                            outputStreamWriter3.write("");
                        }
                        outputStreamWriter3.flush();
                        outputStreamWriter3.close();
                        Os.chmod("/data/system/mcd/dfi", 438);
                        outputStreamWriter3.close();
                        r1 = sb;
                    } catch (ErrnoException e2) {
                        e = e2;
                        outputStreamWriter = outputStreamWriter3;
                        e.printStackTrace();
                        r1 = outputStreamWriter;
                        if (outputStreamWriter != null) {
                            outputStreamWriter.close();
                            r1 = outputStreamWriter;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        outputStreamWriter2 = outputStreamWriter3;
                        e.printStackTrace();
                        r1 = outputStreamWriter2;
                        if (outputStreamWriter2 != null) {
                            outputStreamWriter2.close();
                            r1 = outputStreamWriter2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r1 = outputStreamWriter3;
                        if (r1 != 0) {
                            try {
                                r1.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (ErrnoException e5) {
                e = e5;
            } catch (IOException e6) {
                e = e6;
            }
        } catch (IOException e7) {
            e7.printStackTrace();
            r1 = r1;
        }
    }
}
