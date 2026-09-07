package com.ot.pubsub.b;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class k implements Callable<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f425b;

    k(h hVar, String str) {
        this.f425b = hVar;
        this.f424a = str;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l call() throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            try {
                cursorQuery = this.f425b.f416b.getWritableDatabase().query("events_cloud", null, "app_id=?", new String[]{this.f424a}, null, null, null);
                try {
                    int columnIndex = cursorQuery.getColumnIndex("app_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("cloud_data");
                    int columnIndex3 = cursorQuery.getColumnIndex("data_hash");
                    int columnIndex4 = cursorQuery.getColumnIndex("timestamp");
                    if (cursorQuery.moveToNext()) {
                        l lVar = new l();
                        lVar.f426a = cursorQuery.getString(columnIndex);
                        String string = cursorQuery.getString(columnIndex2);
                        if (!TextUtils.isEmpty(string)) {
                            lVar.f430e = new JSONObject(string);
                        }
                        lVar.f427b = h.b(lVar.f430e);
                        lVar.f429d = cursorQuery.getString(columnIndex3);
                        lVar.f428c = cursorQuery.getLong(columnIndex4);
                        try {
                            cursorQuery.close();
                        } catch (Exception unused) {
                            com.ot.pubsub.util.j.a("ConfigDbManager", "getConfig  cursor.close");
                        }
                        return lVar;
                    }
                } catch (Exception e2) {
                    e = e2;
                    com.ot.pubsub.util.j.a("ConfigDbManager", e.getMessage());
                    if (cursorQuery != null) {
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        cursor.close();
                    } catch (Exception unused2) {
                        com.ot.pubsub.util.j.a("ConfigDbManager", "getConfig  cursor.close");
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
        try {
            cursorQuery.close();
        } catch (Exception unused3) {
            com.ot.pubsub.util.j.a("ConfigDbManager", "getConfig  cursor.close");
        }
        return null;
    }
}
