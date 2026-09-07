package t;

import android.content.Context;
import android.system.ErrnoException;
import android.system.Os;
import c0.b0;
import com.xiaomi.joyose.utils.j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import n0.q;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static void a(Context context, String str) {
        if (f(context, str)) {
            h(str, 0);
        }
    }

    public static void b(Context context, String str, String str2) {
        if (f(context, str) && "TGAME".equals(str2)) {
            h(str, 1);
        }
    }

    public static int c() {
        String[] strArrSplit;
        String strH = j.h("/data/system/mcd/sr");
        if (strH == null || (strArrSplit = strH.split(" ")) == null) {
            return -1;
        }
        try {
            if (strArrSplit.length == 2) {
                return Integer.valueOf(strArrSplit[1]).intValue();
            }
            return -1;
        } catch (NumberFormatException e2) {
            v0.b.c("SmartPhoneTag_XiaomiSRUtil", "getMISRStatus Exception, " + e2.getMessage());
            return -1;
        }
    }

    public static void d() {
        g();
    }

    public static boolean e(Context context) {
        Iterator<q> it = b0.r2(context).u2().values().iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (it.next().W()) {
                z2 = true;
            }
        }
        v0.b.d("SmartPhoneTag_XiaomiSRUtil", "isSupportMiSR: " + z2);
        return z2;
    }

    public static boolean f(Context context, String str) {
        boolean zW;
        for (q qVar : b0.r2(context).u2().values()) {
            if (qVar.F().contains(str)) {
                zW = qVar.W();
                v0.b.d("SmartPhoneTag_XiaomiSRUtil", "hasMiGLSRConfig: " + zW);
                v0.b.d("SmartPhoneTag_XiaomiSRUtil", "isSupportMiSR: " + zW);
                return zW;
            }
        }
        zW = false;
        v0.b.d("SmartPhoneTag_XiaomiSRUtil", "isSupportMiSR: " + zW);
        return zW;
    }

    public static void g() {
        File file = new File("/data/system/mcd/sr");
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
            h(null, 0);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0061 -> B:37:0x0064). Please report as a decompilation issue!!! */
    public static void h(String str, int i2) {
        g();
        ?? r1 = 0;
        StringBuilder sb = null;
        OutputStreamWriter outputStreamWriter = null;
        OutputStreamWriter outputStreamWriter2 = null;
        r1 = 0;
        try {
            try {
                try {
                    OutputStreamWriter outputStreamWriter3 = new OutputStreamWriter(new FileOutputStream("/data/system/mcd/sr", false), "UTF-8");
                    try {
                        if (str != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str);
                            sb2.append(" ");
                            sb2.append(i2);
                            outputStreamWriter3.write(sb2.toString());
                            sb = sb2;
                        } else {
                            outputStreamWriter3.write("null -1");
                        }
                        outputStreamWriter3.flush();
                        outputStreamWriter3.close();
                        Os.chmod("/data/system/mcd/sr", 438);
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
