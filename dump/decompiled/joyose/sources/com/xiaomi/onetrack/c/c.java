package com.xiaomi.onetrack.c;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2234a = "EventManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f2235b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2236c = 204800;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2237d = 307200;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2238e = 300;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2239f = 300;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2240g = "priority ASC, _id ASC";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f2241h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static c f2242i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static BroadcastReceiver f2243k = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f2244j;

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f2245a = "onetrack";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f2246b = "events";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f2247c = "_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f2248d = "appid";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f2249e = "package";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f2250f = "event_name";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f2251g = "priority";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f2252h = "data";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f2253i = "timestamp";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f2254j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2255k = "CREATE TABLE events (_id INTEGER PRIMARY KEY AUTOINCREMENT,appid TEXT,package TEXT,event_name TEXT,priority INTEGER,data BLOB,timestamp INTEGER)";

        public a(Context context) {
            super(context, f2245a, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f2255k);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        }
    }

    private c() {
        Context contextA = com.xiaomi.onetrack.f.a.a();
        this.f2244j = new a(contextA);
        b();
        b(contextA);
    }

    private static void b(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.registerReceiver(f2243k, intentFilter);
    }

    private void d() {
        try {
            this.f2244j.getWritableDatabase().delete("events", null, null);
            com.xiaomi.onetrack.util.q.a(f2234a, "delete table events");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public long c() {
        try {
            return DatabaseUtils.queryNumEntries(this.f2244j.getReadableDatabase(), "events");
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2234a, "getTotalEventsNumberSync failed with " + e2.getMessage());
            return 0L;
        }
    }

    public static c a() {
        if (f2242i == null) {
            a(com.xiaomi.onetrack.f.a.b());
        }
        return f2242i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.xiaomi.onetrack.f.b bVar) {
        synchronized (this.f2244j) {
            if (!bVar.i()) {
                com.xiaomi.onetrack.util.q.c(f2234a, "addEventToDatabase event is inValid, event:" + bVar.e());
                return;
            }
            SQLiteDatabase writableDatabase = this.f2244j.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("appid", bVar.c());
            contentValues.put("package", bVar.d());
            contentValues.put("event_name", bVar.e());
            contentValues.put("priority", Integer.valueOf(bVar.f()));
            contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            byte[] bArrA = a(bVar.g().toString());
            if (bArrA.length > f2236c) {
                com.xiaomi.onetrack.util.q.b(f2234a, "Too large data, discard ***");
                return;
            }
            contentValues.put("data", bArrA);
            long jInsert = writableDatabase.insert("events", null, contentValues);
            com.xiaomi.onetrack.util.q.a(f2234a, "DB-Thread: EventManager.addEventToDatabase , row=" + jInsert);
            if (jInsert != -1) {
                if (com.xiaomi.onetrack.util.q.f2657a) {
                    com.xiaomi.onetrack.util.q.a(f2234a, "添加后，DB 中事件个数为 " + c());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (com.xiaomi.onetrack.util.a.f2473c.equals(bVar.e())) {
                    ab.a(jCurrentTimeMillis);
                }
                com.xiaomi.onetrack.b.n.a(false);
            }
        }
    }

    public static void a(Context context) {
        if (f2242i == null) {
            synchronized (c.class) {
                if (f2242i == null) {
                    f2242i = new c();
                }
            }
        }
    }

    public synchronized void a(com.xiaomi.onetrack.f.b bVar) {
        b.a(new f(this, bVar));
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0133  */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0130: MOVE (r12 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:61:0x0130 */
    public h a(int i2) {
        Cursor cursorQuery;
        Cursor cursor;
        boolean z2;
        boolean z3;
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = this.f2244j.getReadableDatabase().query("events", null, null, null, null, null, f2240g, String.valueOf(300));
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("appid");
                    cursorQuery.getColumnIndex("package");
                    cursorQuery.getColumnIndex("event_name");
                    int columnIndex3 = cursorQuery.getColumnIndex("priority");
                    int columnIndex4 = cursorQuery.getColumnIndex("data");
                    int columnIndex5 = cursorQuery.getColumnIndex("timestamp");
                    JSONArray jSONArray = new JSONArray();
                    ArrayList arrayList = new ArrayList();
                    boolean z4 = true;
                    int i3 = 0;
                    int i4 = 0;
                    while (cursorQuery.moveToNext()) {
                        long j2 = cursorQuery.getLong(columnIndex);
                        cursorQuery.getLong(columnIndex5);
                        cursorQuery.getString(columnIndex2);
                        byte[] blob = cursorQuery.getBlob(columnIndex4);
                        String strA = blob != null ? a(blob) : null;
                        if (z4) {
                            int i5 = cursorQuery.getInt(columnIndex3);
                            if (i5 > i2) {
                                com.xiaomi.onetrack.util.q.a(f2234a, "No records of priority[" + i2 + "], first record priority=" + i5);
                                cursorQuery.close();
                                return null;
                            }
                            z3 = false;
                        } else {
                            z3 = z4;
                        }
                        try {
                            jSONArray.put(new JSONObject(strA));
                            arrayList.add(Long.valueOf(j2));
                            i3++;
                        } catch (Exception e2) {
                            com.xiaomi.onetrack.util.q.b(f2234a, "*** error ***", e2);
                        }
                        int length = i4 + strA.length();
                        if (length >= f2237d) {
                            com.xiaomi.onetrack.util.q.a(f2234a, "reached max len: " + length);
                            break;
                        }
                        i4 = length;
                        z4 = z3;
                    }
                    int i6 = i3;
                    if (arrayList.size() > 0) {
                        if (!cursorQuery.isAfterLast()) {
                            z2 = cursorQuery.getInt(columnIndex3) > i2;
                        } else if (i6 == 300) {
                            com.xiaomi.onetrack.util.q.a(f2234a, "cursor max one query number");
                        } else {
                            com.xiaomi.onetrack.util.q.a(f2234a, "cursor isAfterLast");
                        }
                        h hVar = new h(jSONArray, i6, arrayList, z2);
                        cursorQuery.close();
                        return hVar;
                    }
                } catch (SQLiteBlobTooBigException e3) {
                    e = e3;
                    com.xiaomi.onetrack.util.q.b(f2234a, "blob too big ***", e);
                    d();
                    if (cursorQuery != null) {
                    }
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    com.xiaomi.onetrack.util.q.a(f2234a, "", e);
                    if (cursorQuery != null) {
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteBlobTooBigException e5) {
            e = e5;
            cursorQuery = null;
        } catch (Exception e6) {
            e = e6;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        cursorQuery.close();
        return null;
    }

    public void b() {
        b.a(new g(this), 1000L);
    }

    public int a(ArrayList<Long> arrayList) {
        synchronized (this.f2244j) {
            if (arrayList != null) {
                if (arrayList.size() != 0) {
                    try {
                        SQLiteDatabase writableDatabase = this.f2244j.getWritableDatabase();
                        boolean z2 = true;
                        StringBuilder sb = new StringBuilder(((Long.toString(arrayList.get(0).longValue()).length() + 1) * arrayList.size()) + 16);
                        sb.append("_id");
                        sb.append(" in (");
                        sb.append(arrayList.get(0));
                        int size = arrayList.size();
                        for (int i2 = 1; i2 < size; i2++) {
                            sb.append(",");
                            sb.append(arrayList.get(i2));
                        }
                        sb.append(")");
                        int iDelete = writableDatabase.delete("events", sb.toString(), null);
                        com.xiaomi.onetrack.util.q.a(f2234a, "deleted events count " + iDelete);
                        long jC = a().c();
                        if (jC != 0) {
                            z2 = false;
                        }
                        com.xiaomi.onetrack.b.n.a(z2);
                        com.xiaomi.onetrack.util.q.a(f2234a, "after delete DB record remains=" + jC);
                        return iDelete;
                    } catch (Exception e2) {
                        com.xiaomi.onetrack.util.q.b(f2234a, "e=" + e2);
                        return 0;
                    }
                }
            }
            return 0;
        }
    }

    public static byte[] a(String str) {
        return com.xiaomi.onetrack.d.a.a(str.getBytes(), com.xiaomi.onetrack.d.d.a(com.xiaomi.onetrack.d.c.a(), true).getBytes());
    }

    public static String a(byte[] bArr) {
        return new String(com.xiaomi.onetrack.d.a.b(bArr, com.xiaomi.onetrack.d.d.a(com.xiaomi.onetrack.d.c.a(), true).getBytes()));
    }
}
