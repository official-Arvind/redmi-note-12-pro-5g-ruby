package com.xiaomi.onetrack.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.xiaomi.onetrack.b.n;
import com.xiaomi.onetrack.util.q;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1849a = "AdMonitorManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f1850b = 204800;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f1851c = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f1852d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f1853e = 300;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f1854f = "_id ASC";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f1855g = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f1856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0015a f1857i = new C0015a(com.xiaomi.onetrack.f.a.a());

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.xiaomi.onetrack.a.a$a, reason: collision with other inner class name */
    static class C0015a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f1858a = "onetrack_ad";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f1859b = "monitor";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f1860c = "_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f1861d = "appid";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f1862e = "package";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f1863f = "event_name";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f1864g = "url";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f1865h = "timestamp";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f1866i = "send_count";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f1867j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f1868k = "CREATE TABLE monitor (_id INTEGER PRIMARY KEY AUTOINCREMENT,appid TEXT,package TEXT,event_name TEXT,url TEXT,send_count INTEGER DEFAULT 0,timestamp INTEGER)";

        public C0015a(Context context) {
            super(context, f1858a, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f1868k);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        }
    }

    private a() {
        c();
    }

    private void f() {
        try {
            this.f1857i.getWritableDatabase().delete(C0015a.f1859b, null, null);
            q.a(f1849a, "delete table monitor");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e3 A[Catch: all -> 0x0102, PHI: r9
  0x00e3: PHI (r9v4 android.database.Cursor) = (r9v3 android.database.Cursor), (r9v5 android.database.Cursor) binds: [B:36:0x00e1, B:42:0x00f4] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0102, blocks: (B:24:0x00cc, B:25:0x00cf, B:37:0x00e3, B:44:0x00f7, B:49:0x00fe, B:50:0x0101), top: B:54:0x0008 }] */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00fa: MOVE (r17 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:47:0x00fa */
    public com.xiaomi.onetrack.a.c.a b() {
        Cursor cursor;
        Cursor cursorQuery;
        int i2;
        synchronized (this.f1857i) {
            Cursor cursor2 = null;
            try {
                try {
                    try {
                        cursorQuery = this.f1857i.getReadableDatabase().query(C0015a.f1859b, null, null, null, null, null, f1854f);
                        try {
                            int columnIndex = cursorQuery.getColumnIndex("_id");
                            cursorQuery.getColumnIndex("appid");
                            cursorQuery.getColumnIndex("package");
                            cursorQuery.getColumnIndex("event_name");
                            int columnIndex2 = cursorQuery.getColumnIndex("timestamp");
                            int columnIndex3 = cursorQuery.getColumnIndex(C0015a.f1864g);
                            int columnIndex4 = cursorQuery.getColumnIndex(C0015a.f1866i);
                            ArrayList arrayList = new ArrayList();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int i3 = 0;
                            while (true) {
                                if (!cursorQuery.moveToNext()) {
                                    i2 = i3;
                                    break;
                                }
                                int i4 = cursorQuery.getInt(columnIndex4);
                                long j2 = cursorQuery.getLong(columnIndex2);
                                if (a(jCurrentTimeMillis, j2, i4)) {
                                    int i5 = cursorQuery.getInt(columnIndex);
                                    String string = cursorQuery.getString(columnIndex3);
                                    com.xiaomi.onetrack.a.b.a aVar = new com.xiaomi.onetrack.a.b.a();
                                    aVar.b(string);
                                    aVar.a(i5);
                                    aVar.a(j2);
                                    aVar.b(i4);
                                    arrayList.add(aVar);
                                    i2 = i3 + 1;
                                    if (i2 >= f1851c) {
                                        break;
                                    }
                                    i3 = i2;
                                }
                            }
                            boolean z2 = true;
                            if (arrayList.size() > 0) {
                                q.a(f1849a, "get ad monitor size :" + arrayList.size());
                                if (cursorQuery.isAfterLast()) {
                                    q.a(f1849a, "cursor isAfterLast");
                                } else {
                                    z2 = false;
                                }
                            }
                            com.xiaomi.onetrack.a.c.a aVar2 = new com.xiaomi.onetrack.a.c.a(i2, arrayList, z2);
                            cursorQuery.close();
                            return aVar2;
                        } catch (SQLiteBlobTooBigException e2) {
                            e = e2;
                            q.b(f1849a, "blob too big ***", e);
                            f();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        } catch (Exception e3) {
                            e = e3;
                            q.a(f1849a, "", e);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (SQLiteBlobTooBigException e4) {
                    e = e4;
                    cursorQuery = null;
                } catch (Exception e5) {
                    e = e5;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursor;
            }
        }
    }

    public void c() {
        com.xiaomi.onetrack.a.a.a.a(new c(this), 1000L);
    }

    public void d() {
        synchronized (this.f1857i) {
            Cursor cursorQuery = null;
            try {
                try {
                    SQLiteDatabase writableDatabase = this.f1857i.getWritableDatabase();
                    String[] strArr = {Long.toString(4L)};
                    cursorQuery = writableDatabase.query(C0015a.f1859b, new String[]{"timestamp"}, "send_count >= ? ", strArr, null, null, f1854f);
                    if (cursorQuery.getCount() != 0) {
                        q.a(f1849a, "*** deleted obsolete ad monitor count=" + writableDatabase.delete(C0015a.f1859b, "send_count >= ? ", strArr));
                    }
                    if (q.f2657a) {
                        q.a(f1849a, "after delete obsolete ad monitor record remains=" + e());
                    }
                } catch (Exception e2) {
                    q.d(f1849a, "remove obsolete ad monitor failed with " + e2);
                    if (cursorQuery != null) {
                    }
                }
                cursorQuery.close();
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        }
    }

    public long e() {
        try {
            return DatabaseUtils.queryNumEntries(this.f1857i.getReadableDatabase(), C0015a.f1859b);
        } catch (Exception e2) {
            q.b(f1849a, "getTotalEventsNumberSync failed with " + e2.getMessage());
            return 0L;
        }
    }

    public static a a() {
        if (f1856h == null) {
            a(com.xiaomi.onetrack.f.a.a());
        }
        return f1856h;
    }

    public static void a(Context context) {
        if (f1856h == null) {
            synchronized (a.class) {
                if (f1856h == null) {
                    f1856h = new a();
                }
            }
        }
    }

    public void a(com.xiaomi.onetrack.f.b bVar) {
        try {
            com.xiaomi.onetrack.a.a.a.a(new b(this, bVar));
        } catch (Throwable th) {
            q.a(f1849a, "filterAdMonitor Throwable：" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(com.xiaomi.onetrack.a.b.a aVar) {
        synchronized (this.f1857i) {
            try {
                if (!aVar.h()) {
                    q.c(f1849a, "addAdMonitorToDatabase event is inValid, event:" + aVar.a());
                    return -1L;
                }
                SQLiteDatabase writableDatabase = this.f1857i.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("appid", aVar.e());
                contentValues.put("package", aVar.f());
                contentValues.put("event_name", aVar.a());
                contentValues.put("timestamp", Long.valueOf(aVar.d()));
                contentValues.put(C0015a.f1864g, aVar.c());
                long jInsert = writableDatabase.insert(C0015a.f1859b, null, contentValues);
                q.a(f1849a, "DB-Thread: AdMonitorManager.addAdMonitorToDatabase , row=" + jInsert);
                if (q.f2657a) {
                    q.a(f1849a, "添加后，ad monitor url 中事件个数为 " + e());
                }
                return jInsert;
            } catch (Throwable th) {
                q.a(f1849a, "addAdMonitorToDatabase Throwable：" + th.getMessage());
                return -1L;
            }
        }
    }

    public int a(ArrayList<Integer> arrayList) {
        synchronized (this.f1857i) {
            if (arrayList != null) {
                if (arrayList.size() != 0) {
                    try {
                        SQLiteDatabase writableDatabase = this.f1857i.getWritableDatabase();
                        StringBuilder sb = new StringBuilder(((Long.toString(arrayList.get(0).intValue()).length() + 1) * arrayList.size()) + 16);
                        sb.append("_id");
                        sb.append(" in (");
                        sb.append(arrayList.get(0));
                        int size = arrayList.size();
                        for (int i2 = 1; i2 < size; i2++) {
                            sb.append(",");
                            sb.append(arrayList.get(i2));
                        }
                        sb.append(")");
                        int iDelete = writableDatabase.delete(C0015a.f1859b, sb.toString(), null);
                        q.a(f1849a, "*** *** deleted ad monitor count " + iDelete);
                        if (q.f2657a) {
                            q.a(f1849a, "after delete ad monitor record remains=" + e());
                        }
                        return iDelete;
                    } catch (Exception e2) {
                        q.b(f1849a, "e=" + e2);
                        return 0;
                    }
                }
            }
            return 0;
        }
    }

    public void b(ArrayList<Integer> arrayList) {
        String str;
        String str2;
        synchronized (this.f1857i) {
            if (arrayList != null) {
                try {
                    if (arrayList.size() > 0) {
                        SQLiteDatabase writableDatabase = null;
                        try {
                            try {
                                writableDatabase = this.f1857i.getWritableDatabase();
                                writableDatabase.beginTransaction();
                                Iterator<Integer> it = arrayList.iterator();
                                while (it.hasNext()) {
                                    writableDatabase.execSQL(String.format("update %s set %s = %s + 1 where %s = %s", C0015a.f1859b, C0015a.f1866i, C0015a.f1866i, "_id", Integer.valueOf(it.next().intValue())));
                                }
                                writableDatabase.setTransactionSuccessful();
                                try {
                                    writableDatabase.endTransaction();
                                    writableDatabase.close();
                                } catch (Exception e2) {
                                    str = f1849a;
                                    str2 = "addAdMonitorsRetryCount endTransaction error: " + e2.getMessage();
                                    q.b(str, str2);
                                }
                            } catch (Exception e3) {
                                q.b(f1849a, "addAdMonitorsRetryCount Exception: " + e3.getMessage());
                                if (writableDatabase != null) {
                                    try {
                                        writableDatabase.endTransaction();
                                        writableDatabase.close();
                                    } catch (Exception e4) {
                                        str = f1849a;
                                        str2 = "addAdMonitorsRetryCount endTransaction error: " + e4.getMessage();
                                        q.b(str, str2);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            if (writableDatabase != null) {
                                try {
                                    writableDatabase.endTransaction();
                                    writableDatabase.close();
                                } catch (Exception e5) {
                                    q.b(f1849a, "addAdMonitorsRetryCount endTransaction error: " + e5.getMessage());
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    q.a(f1849a, "addAdMonitorsRetryCount Throwable:" + th2.getMessage());
                }
            }
        }
    }

    public boolean a(long j2, long j3, int i2) {
        if (i2 <= 0) {
            return true;
        }
        if (i2 < 4) {
            return Math.abs(j2 - j3) >= ((long) n.a(i2 - 1));
        }
        return false;
    }
}
