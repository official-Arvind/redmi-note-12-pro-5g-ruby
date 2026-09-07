package com.ot.pubsub.g;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f560a;

    e(c cVar) {
        this.f560a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f560a.f542c == null) {
            return;
        }
        synchronized (this.f560a.f542c) {
            Cursor cursorQuery = null;
            try {
                try {
                    try {
                        SQLiteDatabase writableDatabase = this.f560a.f542c.getWritableDatabase();
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(6, calendar.get(6) - 7);
                        calendar.set(11, 0);
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        String[] strArr = {Long.toString(calendar.getTimeInMillis())};
                        cursorQuery = writableDatabase.query(c.a.f544b, new String[]{"timestamp"}, "timestamp < ? ", strArr, null, null, "timestamp ASC");
                        if (cursorQuery.getCount() != 0) {
                            com.ot.pubsub.util.j.a("MessageManager", "*** deleted obsolete item count=" + writableDatabase.delete(c.a.f544b, "timestamp < ? ", strArr));
                        }
                        long jF = c.a().f();
                        this.f560a.a(jF == 0);
                        com.ot.pubsub.util.j.a("MessageManager", "after delete obsolete record remains=" + jF);
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    com.ot.pubsub.util.j.d("MessageManager", "remove obsolete messages failed with " + e2);
                    if (cursorQuery != null) {
                    }
                }
                cursorQuery.close();
            } catch (Exception unused2) {
            }
        }
    }
}
