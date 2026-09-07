package com.xiaomi.onetrack.c;

import android.os.HandlerThread;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.y;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2311a = "config";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2312b = "appId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2313c = "version";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2314d = "UploaderEngine";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2315e = "code";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2316f = "UTF-8";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p f2317g;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final s f2318a = new s();

        private a() {
        }
    }

    public static s a() {
        return a.f2318a;
    }

    private void b() {
        HandlerThread handlerThread = new HandlerThread("onetrack_uploader_worker");
        handlerThread.start();
        this.f2317g = new p(handlerThread.getLooper());
    }

    private s() {
        b();
    }

    public synchronized void a(int i2, boolean z2) {
        p pVar = this.f2317g;
        if (pVar != null) {
            pVar.a(i2, z2);
        } else {
            com.xiaomi.onetrack.util.q.b(f2314d, "*** impossible, upload timer should not be null");
        }
    }

    private boolean b(String str) {
        boolean z2 = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code");
            if (iOptInt == 0) {
                com.xiaomi.onetrack.util.q.a(f2314d, "成功发送数据到服务端");
                com.xiaomi.onetrack.b.a.a().a(jSONObject);
                z2 = true;
            } else if (iOptInt == -3) {
                com.xiaomi.onetrack.util.q.b(f2314d, "signature expired, will update");
                com.xiaomi.onetrack.d.f.a().c();
            } else {
                com.xiaomi.onetrack.util.q.b(f2314d, "Error: status code=" + iOptInt);
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2314d, "parseUploadingResult exception ", e2);
        }
        return z2;
    }

    public void a(boolean z2) {
        p pVar = this.f2317g;
        if (pVar != null) {
            pVar.a(z2);
        } else {
            com.xiaomi.onetrack.util.q.b(f2314d, "*** impossible, upload timer should not be null");
        }
    }

    public boolean a(int i2) {
        h hVarA;
        com.xiaomi.onetrack.util.q.a(f2314d, "即将读取数据库并上传数据");
        do {
            hVarA = c.a().a(i2);
            if (hVarA == null) {
                com.xiaomi.onetrack.util.q.a(f2314d, "满足条件的记录为空，即将返回, priority=" + i2);
                return true;
            }
            ArrayList<Long> arrayList = hVarA.f2263c;
            boolean zA = a(hVarA.f2261a);
            com.xiaomi.onetrack.util.q.a(f2314d, "upload success:" + zA);
            if (!zA) {
                return false;
            }
            if (c.a().a(arrayList) == 0) {
                com.xiaomi.onetrack.util.q.b(f2314d, "delete DB failed!", new Throwable());
            }
            return true;
        } while (!hVarA.f2264d);
        com.xiaomi.onetrack.util.q.a(f2314d, "No more records for prio=" + i2);
        return true;
    }

    private boolean a(JSONArray jSONArray) {
        try {
            String strB = y.a().b();
            String string = jSONArray.toString();
            com.xiaomi.onetrack.util.q.a(f2314d, " payload:" + string);
            byte[] bArrA = a(a(string));
            com.xiaomi.onetrack.util.q.a(f2314d, "before zip and encrypt, len=" + string.length() + ", after=" + bArrA.length);
            String strA = com.xiaomi.onetrack.g.b.a(strB, bArrA);
            StringBuilder sb = new StringBuilder();
            sb.append("sendDataToServer response: ");
            sb.append(strA);
            com.xiaomi.onetrack.util.q.a(f2314d, sb.toString());
            if (TextUtils.isEmpty(strA)) {
                return false;
            }
            return b(strA);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2314d, "Exception while uploading ", e2);
            return false;
        }
    }

    private static byte[] a(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        byte[] byteArray = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(str.getBytes(f2316f).length);
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(str.getBytes(f2316f));
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                    } catch (Exception e2) {
                        e = e2;
                        com.xiaomi.onetrack.util.q.b(f2314d, " zipData failed! " + e.toString());
                    }
                } catch (Exception e3) {
                    e = e3;
                    gZIPOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = null;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    com.xiaomi.onetrack.util.n.a((OutputStream) byteArrayOutputStream2);
                    com.xiaomi.onetrack.util.n.a((OutputStream) gZIPOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
            com.xiaomi.onetrack.util.n.a((OutputStream) byteArrayOutputStream2);
            com.xiaomi.onetrack.util.n.a((OutputStream) gZIPOutputStream);
            throw th;
        }
        com.xiaomi.onetrack.util.n.a((OutputStream) byteArrayOutputStream);
        com.xiaomi.onetrack.util.n.a((OutputStream) gZIPOutputStream);
        return byteArray;
    }

    private byte[] a(byte[] bArr) {
        if (bArr == null) {
            com.xiaomi.onetrack.util.q.b(f2314d, "content is null");
            return null;
        }
        return com.xiaomi.onetrack.d.a.a(bArr, com.xiaomi.onetrack.d.c.a(com.xiaomi.onetrack.d.f.a().b()[0]));
    }
}
