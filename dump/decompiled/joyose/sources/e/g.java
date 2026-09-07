package e;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class g implements h.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile g f2875e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f2878c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<Long, a> f2876a = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f2879d = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f2880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f2882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f2883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f2884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        h.d f2885f;

        public a(String str, String str2, int i2, long j2, h.d dVar, Bundle bundle) {
            this.f2880a = str;
            this.f2883d = str2;
            this.f2881b = i2;
            this.f2882c = j2;
            this.f2884e = bundle;
            this.f2885f = dVar;
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            g.this.c(intent.getLongExtra("extra_download_id", -1L));
        }
    }

    private g(Context context) {
        this.f2877b = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j2) {
        synchronized (this.f2878c) {
            a aVar = this.f2876a.get(Long.valueOf(j2));
            if (aVar == null) {
                return;
            }
            this.f2876a.remove(Long.valueOf(j2));
            if (this.f2876a.isEmpty()) {
                this.f2877b.unregisterReceiver(this.f2879d);
            }
            DownloadManager downloadManager = (DownloadManager) this.f2877b.getSystemService("download");
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(j2);
            Cursor cursorQuery = downloadManager.query(query);
            if (cursorQuery == null) {
                v0.b.c("CloudDownloadManager", "onDownloadCompleted Cursor is null");
                return;
            }
            if (cursorQuery.moveToFirst()) {
                int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                if (i2 == 8) {
                    v0.b.d("CloudDownloadManager", "onDownloadCompleted success, id : " + j2);
                    f(aVar);
                } else if (i2 == 16) {
                    v0.b.c("CloudDownloadManager", "onDownloadCompleted fail status:" + i2);
                    e(aVar);
                } else {
                    v0.b.c("CloudDownloadManager", "onDownloadCompleted status:" + i2);
                }
            } else {
                v0.b.c("CloudDownloadManager", "onDownloadCompleted cursor is empty");
            }
            cursorQuery.close();
        }
    }

    public static h.e d(Context context) {
        if (f2875e == null) {
            synchronized (g.class) {
                if (f2875e == null) {
                    f2875e = new g(context);
                }
            }
        }
        return f2875e;
    }

    private void e(a aVar) {
        File file = new File(aVar.f2883d);
        if (file.exists()) {
            file.delete();
        }
        aVar.f2885f.e(aVar.f2881b, aVar.f2882c, aVar.f2884e);
    }

    private void f(a aVar) {
        aVar.f2885f.b(aVar.f2881b, aVar.f2882c, aVar.f2883d, aVar.f2884e);
    }

    @Override // h.e
    public void a(String str, int i2, Bundle bundle, h.d dVar) {
        if (TextUtils.isEmpty(str)) {
            v0.b.a("CloudDownloadManager", "you want me to download but give me an empty uri");
            return;
        }
        if (str.startsWith("http") || str.startsWith("https")) {
            Uri uri = Uri.parse(str);
            String lastPathSegment = uri.getLastPathSegment();
            File externalFilesDir = this.f2877b.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            String string = null;
            if (externalFilesDir.exists() || externalFilesDir.mkdirs()) {
                string = externalFilesDir.toString();
            }
            if (TextUtils.isEmpty(string)) {
                v0.b.d("CloudDownloadManager", "could not locate download path");
                return;
            }
            if (TextUtils.isEmpty(lastPathSegment)) {
                v0.b.d("CloudDownloadManager", "you give me en empty filename,we generate a new name for it");
                lastPathSegment = dVar.getClass().toString() + "_" + new SimpleDateFormat("yyyy-MM-dd-HHmmss").format(new Date(System.currentTimeMillis()));
            }
            synchronized (this.f2878c) {
                if (this.f2876a.isEmpty()) {
                    com.xiaomi.joyose.utils.f.a(this.f2877b, this.f2879d, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
                }
            }
            try {
                DownloadManager downloadManager = (DownloadManager) this.f2877b.getSystemService("download");
                DownloadManager.Request request = new DownloadManager.Request(uri);
                request.setAllowedNetworkTypes(2);
                request.setAllowedOverMetered(false);
                request.setNotificationVisibility(2);
                request.setVisibleInDownloadsUi(false);
                request.setDestinationInExternalFilesDir(this.f2877b, Environment.DIRECTORY_DOWNLOADS, lastPathSegment);
                long jEnqueue = downloadManager.enqueue(request);
                a aVar = new a(str, string + File.separator + lastPathSegment, i2, jEnqueue, dVar, bundle);
                synchronized (this.f2878c) {
                    this.f2876a.put(Long.valueOf(jEnqueue), aVar);
                }
            } catch (Exception unused) {
            }
        }
    }
}
