package com.xiaomi.onetrack.b;

import android.database.Cursor;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.q;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class k implements Callable<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f2205b;

    k(h hVar, String str) {
        this.f2205b = hVar;
        this.f2204a = str;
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
                cursorQuery = this.f2205b.f2196b.getWritableDatabase().query("events_cloud", null, "app_id=?", new String[]{this.f2204a}, null, null, null);
                try {
                    int columnIndex = cursorQuery.getColumnIndex("app_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("cloud_data");
                    int columnIndex3 = cursorQuery.getColumnIndex("data_hash");
                    int columnIndex4 = cursorQuery.getColumnIndex("timestamp");
                    if (cursorQuery.moveToNext()) {
                        l lVar = new l();
                        lVar.f2206a = cursorQuery.getString(columnIndex);
                        String string = cursorQuery.getString(columnIndex2);
                        if (!TextUtils.isEmpty(string)) {
                            lVar.f2210e = new JSONObject(string);
                        }
                        lVar.f2207b = h.b(lVar.f2210e);
                        lVar.f2209d = cursorQuery.getString(columnIndex3);
                        lVar.f2208c = cursorQuery.getLong(columnIndex4);
                        try {
                            cursorQuery.close();
                        } catch (Exception unused) {
                            q.a("ConfigDbManager", "getConfig  cursor.close");
                        }
                        return lVar;
                    }
                } catch (Exception e2) {
                    e = e2;
                    q.a("ConfigDbManager", e.getMessage());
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
                        q.a("ConfigDbManager", "getConfig  cursor.close");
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
            q.a("ConfigDbManager", "getConfig  cursor.close");
        }
        return null;
    }
}
