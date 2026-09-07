package k0;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import com.xiaomi.joyose.utils.x;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Adler32;
import java.util.zip.CheckedOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static g f3217j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3220b = 40;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3221c = 1440;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f3222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f3223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HandlerThread f3224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f3214g = g.class.getSimpleName() + "_AT";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f3215h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f3216i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f3218k = new Object();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f3226b;

        /* JADX INFO: renamed from: k0.g$a$a, reason: collision with other inner class name */
        class C0031a implements FilenameFilter {
            C0031a() {
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return !str.endsWith(".zip");
            }
        }

        a(String str, Context context) {
            this.f3225a = str;
            this.f3226b = context;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String str = "mv /data/local/traces/MiGame-* /data/system/whetstone/at/" + this.f3225a;
            v0.b.a(g.f3214g, "mvAndDeleteOlderTraces, cmd: " + str);
            c.n(this.f3226b).e(new String[]{"sh", "-c", str});
            g gVar = g.this;
            StringBuilder sb = new StringBuilder();
            sb.append("/data/system/whetstone/at/");
            sb.append(this.f3225a);
            String str2 = File.separator;
            sb.append(str2);
            gVar.k(sb.toString(), k0.b.c().h());
            File[] fileArrListFiles = new File("/data/system/whetstone/at/" + this.f3225a + str2).listFiles(new C0031a());
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    v0.b.a(g.f3214g, "compressFileByZIP, ret: " + g.i(file.getAbsolutePath()));
                }
            }
        }
    }

    static class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            g.f3216i = true;
        }
    }

    private g(Context context) {
        this.f3219a = "gfx,input,view,audio,hal,power,sched,freq,idle,binder_driver,binder_lock";
        this.f3222d = context;
        HandlerThread handlerThread = new HandlerThread("AT_worker_thread");
        this.f3224f = handlerThread;
        handlerThread.start();
        this.f3223e = new b(this.f3224f.getLooper());
        this.f3219a = k0.b.c().j();
    }

    private void e() {
        v0.b.d(f3214g, "__traceDelete");
        Intent intent = new Intent("com.android.traceur.AppReceiver");
        intent.setPackage("com.android.traceur");
        intent.putExtra("ACTION", "traceutil_delete");
        intent.putExtra("ACTION_DELETE_FILE", "MiGame-");
        this.f3222d.sendBroadcast(intent);
    }

    private boolean f() {
        v0.b.d(f3214g, "__traceDump");
        Intent intent = new Intent("com.android.traceur.AppReceiver");
        intent.setPackage("com.android.traceur");
        intent.putExtra("ACTION", "traceutil_dump");
        intent.putExtra("FILE_PREFIX", "MiGame-");
        this.f3222d.sendBroadcast(intent);
        return true;
    }

    private void g() {
        v0.b.d(f3214g, "__traceStart");
        Intent intent = new Intent("com.android.traceur.AppReceiver");
        intent.setPackage("com.android.traceur");
        intent.putExtra("ACTION", "traceutil_start");
        intent.putExtra("TAGS", this.f3219a);
        intent.putExtra("SINGLE_CPU_BUFFER", 4096);
        intent.putExtra("MAX_FILE_SIZE_MB", this.f3220b);
        intent.putExtra("ATRACE_APPS", true);
        intent.putExtra("LONG_TRACE", false);
        intent.putExtra("DURATION_MIN", this.f3221c);
        this.f3222d.sendBroadcast(intent);
    }

    private void h() {
        v0.b.d(f3214g, "__traceStop");
        Intent intent = new Intent("com.android.traceur.AppReceiver");
        intent.setPackage("com.android.traceur");
        intent.putExtra("ACTION", "traceutil_stop");
        this.f3222d.sendBroadcast(intent);
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd A[Catch: IOException -> 0x0101, TRY_ENTER, TRY_LEAVE, TryCatch #10 {IOException -> 0x0101, blocks: (B:75:0x00fd, B:47:0x00cc), top: B:110:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:98:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0107: MOVE (r0 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:264), block:B:81:0x0107 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.OutputStream, java.util.zip.CheckedOutputStream] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.FileInputStream] */
    public static String i(String str) throws Throwable {
        ?? checkedOutputStream;
        ZipOutputStream zipOutputStream;
        ?? r3;
        Object obj;
        ?? fileInputStream;
        IOException e2;
        v0.b.a(f3214g, "compressFileByZIP, " + str);
        if (str == null) {
            return "error";
        }
        File file = new File(str);
        String str2 = str + ".zip";
        ArrayList<File> arrayList = new ArrayList();
        boolean zIsDirectory = file.isDirectory();
        if (zIsDirectory) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return "error";
            }
            arrayList.addAll(Arrays.asList(fileArrListFiles));
            checkedOutputStream = fileArrListFiles;
        } else {
            arrayList.add(file);
            checkedOutputStream = zIsDirectory;
        }
        ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        try {
            try {
                try {
                    checkedOutputStream = new CheckedOutputStream(new FileOutputStream(str2), new Adler32());
                    try {
                        zipOutputStream = new ZipOutputStream(checkedOutputStream);
                        try {
                            for (File file2 : arrayList) {
                                if (!file2.isDirectory()) {
                                    zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
                                    fileInputStream = new FileInputStream(file2);
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (fileInputStream.read(bArr) != -1) {
                                            zipOutputStream.write(bArr);
                                        }
                                        r1 = fileInputStream;
                                    } catch (IOException e3) {
                                        e2 = e3;
                                        e2.printStackTrace();
                                        if (fileInputStream != 0) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e4) {
                                                e4.printStackTrace();
                                            }
                                        }
                                        if (checkedOutputStream != 0) {
                                            try {
                                                checkedOutputStream.close();
                                            } catch (IOException e5) {
                                                e5.printStackTrace();
                                            }
                                        }
                                        if (zipOutputStream != null) {
                                            zipOutputStream.close();
                                        }
                                        return str2;
                                    }
                                }
                            }
                            byte[] bArr2 = new byte[1024];
                            while (r1 != 0 && r1.read(bArr2) != -1) {
                                zipOutputStream.write(bArr2);
                            }
                            if (r1 != 0) {
                                r1.close();
                            }
                            zipOutputStream.close();
                            checkedOutputStream.close();
                            file.delete();
                            if (r1 != 0) {
                                try {
                                    r1.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            try {
                                checkedOutputStream.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                            zipOutputStream.close();
                        } catch (IOException e8) {
                            e = e8;
                            fileInputStream = r1;
                            checkedOutputStream = checkedOutputStream;
                            e2 = e;
                            e2.printStackTrace();
                            if (fileInputStream != 0) {
                                fileInputStream.close();
                            }
                            if (checkedOutputStream != 0) {
                                checkedOutputStream.close();
                            }
                            if (zipOutputStream != null) {
                                zipOutputStream.close();
                            }
                            return str2;
                        } catch (Throwable th) {
                            th = th;
                            if (r1 != 0) {
                                try {
                                    r1.close();
                                } catch (IOException e9) {
                                    e9.printStackTrace();
                                }
                            }
                            if (checkedOutputStream != 0) {
                                try {
                                    checkedOutputStream.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                            }
                            if (zipOutputStream == null) {
                                throw th;
                            }
                            try {
                                zipOutputStream.close();
                                throw th;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (IOException e12) {
                        e = e12;
                        zipOutputStream = null;
                        r3 = checkedOutputStream;
                        fileInputStream = zipOutputStream;
                        checkedOutputStream = r3;
                        e2 = e;
                        e2.printStackTrace();
                        if (fileInputStream != 0) {
                            fileInputStream.close();
                        }
                        if (checkedOutputStream != 0) {
                            checkedOutputStream.close();
                        }
                        if (zipOutputStream != null) {
                            zipOutputStream.close();
                        }
                        return str2;
                    } catch (Throwable th2) {
                        th = th2;
                        zipOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r1 = obj;
                }
            } catch (IOException e13) {
                e = e13;
                r3 = 0;
                zipOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                checkedOutputStream = 0;
                zipOutputStream = null;
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        }
        return str2;
    }

    static boolean j() {
        File file = new File("/data/system/whetstone/at/");
        if (file.exists()) {
            return true;
        }
        v0.b.a(f3214g, "createDir: /data/system/whetstone/at/");
        return file.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str, int i2) {
        String[] list = new File(str).list();
        if (list != null) {
            Arrays.sort(list);
            for (int i3 = 0; i3 < list.length - i2; i3++) {
                boolean zDelete = new File(str + list[i3]).delete();
                String str2 = f3214g;
                StringBuilder sb = new StringBuilder();
                sb.append("delete ");
                sb.append(list[i3]);
                sb.append(zDelete ? " success" : " failed");
                v0.b.a(str2, sb.toString());
            }
        }
    }

    static void l() {
        c.d(new File("/data/system/whetstone/at/"));
    }

    public static g q(Context context) {
        if (f3217j == null) {
            synchronized (f3218k) {
                if (f3217j == null) {
                    f3217j = new g(context);
                }
            }
        }
        return f3217j;
    }

    private void s() {
        int iK = k0.b.c().k();
        f3216i = false;
        this.f3223e.sendEmptyMessageDelayed(1, ((long) iK) * 1000);
    }

    public boolean m(String str) {
        if (!f3216i) {
            v0.b.d(f3214g, "AT rest");
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!f3215h) {
            v0.b.h(f3214g, "AT not start");
            return false;
        }
        boolean zF = f();
        s();
        t(this.f3222d);
        return zF;
    }

    public void n(Context context) {
        h();
        f3215h = false;
        x.n(context, "trace_status", false);
    }

    public void o(Context context) {
        if (Settings.Global.getInt(context.getContentResolver(), "performance_version_state", 0) != 1) {
            v0.b.c(f3214g, "is not perf version");
            return;
        }
        v0.b.d(f3214g, "traceEnd");
        Intent intent = new Intent("com.android.traceur.PgcReceiver");
        intent.setPackage("com.android.traceur");
        intent.putExtra("ACTION", "trace_start");
        intent.putExtra("trace_max_size", 2);
        context.sendBroadcast(intent);
    }

    public void p(Context context) {
        if (Settings.Global.getInt(context.getContentResolver(), "performance_version_state", 0) != 1) {
            v0.b.c(f3214g, "is not perf version");
            return;
        }
        v0.b.d(f3214g, "traceStart");
        Intent intent = new Intent("com.android.traceur.PgcReceiver");
        intent.setPackage("com.android.traceur");
        intent.putExtra("ACTION", "trace_start");
        intent.putExtra("pgc_overlay_default_tags", "gfx,input,view,audio,hal,power,sched,freq,idle,binder_driver,binder_lock");
        intent.putExtra("trace_max_size", 1);
        context.sendBroadcast(intent);
    }

    public void r(Context context, String str) {
        Thread thread = new Thread(new a(str, context));
        thread.setName("TRACE-PROCESS-THREAD");
        thread.start();
    }

    public void t(Context context) {
        f3215h = true;
        x.n(context, "trace_status", true);
        g();
    }

    public void u(Context context, String str) {
        q(this.f3222d).r(this.f3222d, str);
        if (f3215h) {
            h();
        }
        f3215h = false;
        x.n(context, "trace_status", false);
    }
}
