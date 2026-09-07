package com.ot.pubsub.g;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.ot.pubsub.util.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f532a = "MessageManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f533b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f534d = 1000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f535e = 512000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f536f = 1024000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f537g = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f538h = "timestamp";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile boolean f539i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile int f540j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile int f541k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f542c = new a(com.ot.pubsub.util.b.a());

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f543a = "otpubsub.db";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f544b = "otpubsub";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f545c = "_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f546d = "projectid";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f547e = "topic";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f548f = "data";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f549g = "attribute";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f550h = "gzipandencrypt";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f551i = "timestamp";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f552j = 2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f553k = "CREATE TABLE otpubsub (_id INTEGER PRIMARY KEY AUTOINCREMENT,projectid TEXT,topic TEXT,data BLOB,attribute BLOB,gzipandencrypt INTEGER,timestamp INTEGER)";

        public a(Context context) {
            super(context, f543a, (SQLiteDatabase.CursorFactory) null, 2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f553k);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            com.ot.pubsub.util.j.a(c.f532a, "onUpgrade, old=" + i2 + ", new = " + i3);
            if (i3 == 2 && i2 == 1) {
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE otpubsub ADD COLUMN gzipandencrypt INTEGER DEFAULT 0");
                } catch (Throwable th) {
                    com.ot.pubsub.util.j.b(c.f532a, "onUpgrade Throwable" + th.getMessage());
                }
            }
        }
    }

    private c() {
        d();
    }

    public static void b() {
        if (f533b == null) {
            synchronized (c.class) {
                if (f533b == null) {
                    f533b = new c();
                }
            }
        }
    }

    private void g() {
        try {
            this.f542c.getWritableDatabase().delete(a.f544b, null, null);
            a(true);
            com.ot.pubsub.util.j.a(f532a, "delete table otpubsub");
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f532a, "delete table error: " + e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00db A[LOOP:0: B:5:0x004e->B:30:0x00db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0120: MOVE (r10 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:289), block:B:59:0x0120 */
    public com.ot.pubsub.j.a c() throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        boolean z2;
        Map map;
        Map map2;
        int length;
        try {
            try {
                cursorQuery = this.f542c.getReadableDatabase().query(a.f544b, null, null, null, null, null, "timestamp");
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("projectid");
                    int columnIndex3 = cursorQuery.getColumnIndex("topic");
                    int columnIndex4 = cursorQuery.getColumnIndex("data");
                    int columnIndex5 = cursorQuery.getColumnIndex("attribute");
                    int columnIndex6 = cursorQuery.getColumnIndex("gzipandencrypt");
                    int columnIndex7 = cursorQuery.getColumnIndex("timestamp");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i2 = 0;
                    int i3 = 0;
                    while (cursorQuery.moveToNext()) {
                        long j2 = cursorQuery.getLong(columnIndex);
                        String string = cursorQuery.getString(columnIndex2);
                        String string2 = cursorQuery.getString(columnIndex3);
                        byte[] blob = cursorQuery.getBlob(columnIndex5);
                        int i4 = cursorQuery.getInt(columnIndex6);
                        byte[] blob2 = cursorQuery.getBlob(columnIndex4);
                        long j3 = cursorQuery.getLong(columnIndex7);
                        String strA = blob2 != null ? a(blob2) : null;
                        Object objA = com.ot.pubsub.util.c.a(blob);
                        try {
                            if (objA == null || !(objA instanceof Map)) {
                                if (objA == null) {
                                    map2 = new HashMap();
                                } else {
                                    map = null;
                                }
                                arrayList.add(new com.ot.pubsub.d.c(j2, string, string2, strA, map, i4, j3));
                                arrayList2.add(Long.valueOf(j2));
                                i2++;
                                length = i3 + strA.length();
                                if (arrayList.size() < 1000) {
                                    break;
                                }
                                if (length >= f536f) {
                                    com.ot.pubsub.util.j.a(f532a, "reached max len: " + length);
                                    break;
                                }
                                i3 = length;
                            } else {
                                map2 = (Map) objA;
                            }
                            arrayList.add(new com.ot.pubsub.d.c(j2, string, string2, strA, map, i4, j3));
                            arrayList2.add(Long.valueOf(j2));
                            i2++;
                        } catch (Exception e2) {
                            com.ot.pubsub.util.j.b(f532a, "*** error ***", e2);
                        }
                        map = map2;
                        length = i3 + strA.length();
                        if (arrayList.size() < 1000) {
                            break;
                            break;
                        }
                        if (length >= f536f) {
                            com.ot.pubsub.util.j.a(f532a, "reached max len: " + length);
                            break;
                        }
                        i3 = length;
                    }
                    if (arrayList2.size() > 0) {
                        if (cursorQuery.isAfterLast()) {
                            com.ot.pubsub.util.j.a(f532a, "cursor isAfterLast");
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        com.ot.pubsub.j.a aVar = new com.ot.pubsub.j.a(arrayList, i2, arrayList2, z2);
                        try {
                            cursorQuery.close();
                        } catch (Exception unused) {
                        }
                        return aVar;
                    }
                } catch (SQLiteBlobTooBigException e3) {
                    e = e3;
                    com.ot.pubsub.util.j.b(f532a, "blob too big ***", e);
                    g();
                    if (cursorQuery == null) {
                        return null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    com.ot.pubsub.util.j.a(f532a, "", e);
                    if (cursorQuery == null) {
                        return null;
                    }
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursor2;
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception unused2) {
                    }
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
            cursor = null;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        try {
            cursorQuery.close();
            return null;
        } catch (Exception unused3) {
            return null;
        }
    }

    public void d() {
        com.ot.pubsub.g.a.a(new e(this));
    }

    public synchronized boolean e() {
        return f539i;
    }

    public long f() {
        return DatabaseUtils.queryNumEntries(this.f542c.getReadableDatabase(), a.f544b);
    }

    public static c a() {
        if (f533b == null) {
            b();
        }
        return f533b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str, String str2, String str3, Map<String, String> map, boolean z2) {
        try {
            synchronized (this.f542c) {
                if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    com.ot.pubsub.util.j.c(f532a, "addEventToDatabase message is inValid. topic:" + str2 + ", data:" + str3);
                    return false;
                }
                if (!z2) {
                    str3 = com.ot.pubsub.c.c.b(str3);
                }
                byte[] bArrA = a(str3);
                if (bArrA.length > f535e) {
                    com.ot.pubsub.util.j.b(f532a, "Too large data, discard ***");
                    return false;
                }
                int i2 = f541k;
                if (z2) {
                    i2 = f540j;
                }
                SQLiteDatabase writableDatabase = this.f542c.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("projectid", str);
                contentValues.put("topic", str2);
                contentValues.put("attribute", com.ot.pubsub.util.c.a((Object) map));
                contentValues.put("gzipandencrypt", Integer.valueOf(i2));
                contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("data", bArrA);
                long jInsert = writableDatabase.insert(a.f544b, null, contentValues);
                com.ot.pubsub.util.j.a(f532a, "DB-Thread: EventManager.addEventToDatabase , row=" + jInsert);
                if (jInsert != -1) {
                    if (com.ot.pubsub.util.j.f800a) {
                        com.ot.pubsub.util.j.a(f532a, "添加后，DB 中事件个数为 " + f());
                    }
                    a(false);
                }
                return jInsert != -1;
            }
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f532a, "EventManager.addEvent exception: ", e2);
            return false;
        }
    }

    public synchronized void a(String str, String str2, String str3, Map<String, String> map, boolean z2) {
        com.ot.pubsub.g.a.a(new d(this, map, str, str2, str3, z2));
    }

    public int a(List<com.ot.pubsub.d.c> list) {
        synchronized (this.f542c) {
            if (list != null) {
                if (list.size() != 0) {
                    try {
                        SQLiteDatabase writableDatabase = this.f542c.getWritableDatabase();
                        boolean z2 = true;
                        StringBuilder sb = new StringBuilder(((Long.toString(list.get(0).b()).length() + 1) * list.size()) + 16);
                        sb.append("_id");
                        sb.append(" in (");
                        sb.append(list.get(0).b());
                        int size = list.size();
                        for (int i2 = 1; i2 < size; i2++) {
                            sb.append(",");
                            sb.append(list.get(i2).b());
                        }
                        sb.append(")");
                        int iDelete = writableDatabase.delete(a.f544b, sb.toString(), null);
                        com.ot.pubsub.util.j.a(f532a, "*** *** deleted events count " + iDelete);
                        long jF = a().f();
                        if (jF != 0) {
                            z2 = false;
                        }
                        a(z2);
                        com.ot.pubsub.util.j.a(f532a, "after delete DB record remains=" + jF);
                        return iDelete;
                    } catch (Exception e2) {
                        com.ot.pubsub.util.j.b(f532a, "e=" + e2);
                        return 0;
                    }
                }
            }
            return 0;
        }
    }

    public synchronized void a(boolean z2) {
        f539i = z2;
    }

    public static byte[] a(String str) {
        return com.ot.pubsub.c.a.a(str.getBytes(), com.ot.pubsub.c.d.a(com.ot.pubsub.c.c.a(), true).getBytes());
    }

    public int b(List<com.ot.pubsub.d.c> list) {
        synchronized (this.f542c) {
            if (list != null) {
                if (list.size() != 0) {
                    try {
                        SQLiteDatabase writableDatabase = this.f542c.getWritableDatabase();
                        boolean z2 = true;
                        StringBuilder sb = new StringBuilder(((Long.toString(list.get(0).b()).length() + 1) * list.size()) + 16);
                        sb.append("_id");
                        sb.append(" in (");
                        int size = list.size();
                        boolean z3 = false;
                        for (int i2 = 0; i2 < size; i2++) {
                            if (v.a(list.get(i2).g(), v.f901b)) {
                                if (i2 == size - 1) {
                                    sb.append(list.get(i2).b());
                                } else {
                                    sb.append(list.get(i2).b());
                                    sb.append(",");
                                }
                                z3 = true;
                            }
                        }
                        sb.append(")");
                        if (!z3) {
                            return 0;
                        }
                        com.ot.pubsub.util.j.a(f532a, "*** *** deleted events sb id " + sb.toString());
                        int iDelete = writableDatabase.delete(a.f544b, sb.toString(), null);
                        com.ot.pubsub.util.j.a(f532a, "*** *** deleted events count " + iDelete);
                        long jF = a().f();
                        if (jF != 0) {
                            z2 = false;
                        }
                        a(z2);
                        com.ot.pubsub.util.j.a(f532a, "after delete DB record remains=" + jF);
                        return iDelete;
                    } catch (Exception e2) {
                        com.ot.pubsub.util.j.b(f532a, "e=" + e2);
                        return 0;
                    }
                }
            }
            return 0;
        }
    }

    public static String a(byte[] bArr) {
        return new String(com.ot.pubsub.c.a.b(bArr, com.ot.pubsub.c.d.a(com.ot.pubsub.c.c.a(), true).getBytes()));
    }
}
