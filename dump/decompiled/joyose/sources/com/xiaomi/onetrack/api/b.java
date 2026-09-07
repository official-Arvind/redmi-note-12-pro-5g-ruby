package com.xiaomi.onetrack.api;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
class b implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f2011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f2012b;

    b(a aVar, Intent intent) {
        this.f2012b = aVar;
        this.f2011a = intent;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00d1 A[PHI: r7 r8
  0x00d1: PHI (r7v4 java.lang.String) = (r7v2 java.lang.String), (r7v11 java.lang.String) binds: [B:34:0x00ef, B:20:0x00cf] A[DONT_GENERATE, DONT_INLINE]
  0x00d1: PHI (r8v4 android.database.Cursor) = (r8v3 android.database.Cursor), (r8v10 android.database.Cursor) binds: [B:34:0x00ef, B:20:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String call() throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        String string = "";
        try {
            try {
                try {
                    if (!a.f()) {
                        return "";
                    }
                    String stringExtra = this.f2011a.getStringExtra("package");
                    String stringExtra2 = this.f2011a.getStringExtra("installer");
                    String stringExtra3 = this.f2011a.getStringExtra("miuiActiveId");
                    long longExtra = this.f2011a.getLongExtra("miuiActiveTime", -1L);
                    long longExtra2 = this.f2011a.getLongExtra("activeTime", -1L);
                    int intExtra = this.f2011a.getIntExtra("userId", -1);
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    try {
                        Uri.Builder builderBuildUpon = Uri.parse("content://com.miui.analytics.OneTrackProvider/traceId").buildUpon();
                        try {
                            builderBuildUpon.appendQueryParameter("pkg", a.f1903j);
                            builderBuildUpon.appendQueryParameter("sign", com.xiaomi.onetrack.d.a.a("traceId" + a.f1903j + strValueOf));
                            builderBuildUpon.appendQueryParameter("package", stringExtra);
                            builderBuildUpon.appendQueryParameter("installer", stringExtra2);
                            builderBuildUpon.appendQueryParameter("miuiActiveId", stringExtra3);
                            builderBuildUpon.appendQueryParameter("miuiActiveTime", String.valueOf(longExtra));
                            builderBuildUpon.appendQueryParameter("activeTime", String.valueOf(longExtra2));
                            builderBuildUpon.appendQueryParameter("userId", String.valueOf(intExtra));
                            builderBuildUpon.appendQueryParameter("queryTime", strValueOf);
                            cursorQuery = this.f2012b.f1913i.getContentResolver().query(builderBuildUpon.build(), null, null, null, null);
                            string = "";
                            if (cursorQuery != null) {
                                while (cursorQuery.moveToNext()) {
                                    try {
                                        string = cursorQuery.getString(0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        com.xiaomi.onetrack.util.q.b("AppActiveBroadcastManager", "exception while getTraceId", e);
                                        if (cursorQuery != null) {
                                        }
                                        return string;
                                    }
                                }
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } catch (Exception e3) {
                            e = e3;
                            string = "";
                            cursorQuery = null;
                            com.xiaomi.onetrack.util.q.b("AppActiveBroadcastManager", "exception while getTraceId", e);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return string;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                    return string;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e5) {
                e = e5;
            }
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        if (0 != 0) {
            cursor.close();
        }
        throw th;
    }
}
