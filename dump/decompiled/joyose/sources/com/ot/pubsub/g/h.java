package com.ot.pubsub.g;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f592a;

    h(f fVar) {
        this.f592a = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f592a.f571c) {
            if (this.f592a.f571c == null) {
                return;
            }
            Cursor cursorQuery = null;
            try {
                try {
                    try {
                        SQLiteDatabase writableDatabase = this.f592a.f571c.getWritableDatabase();
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(6, calendar.get(6) - 7);
                        calendar.set(11, 0);
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        String[] strArr = {Long.toString(calendar.getTimeInMillis())};
                        cursorQuery = writableDatabase.query(f.a.f573b, new String[]{"timestamp"}, "timestamp < ? ", strArr, null, null, "timestamp ASC");
                        if (cursorQuery.getCount() != 0) {
                            com.ot.pubsub.util.j.a("MessageOTManager", "*** deleted obsolete item count=" + writableDatabase.delete(f.a.f573b, "timestamp < ? ", strArr));
                        }
                        long jE = f.a().e();
                        this.f592a.a(jE == 0);
                        com.ot.pubsub.util.j.a("MessageOTManager", "after delete obsolete record remains=" + jE);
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
                    com.ot.pubsub.util.j.d("MessageOTManager", "remove obsolete messages failed with " + e2);
                    if (cursorQuery != null) {
                    }
                }
                cursorQuery.close();
            } catch (Exception unused2) {
            }
        }
    }
}
