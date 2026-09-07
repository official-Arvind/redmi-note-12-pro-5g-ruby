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
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f561a = "MessageOTManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f562b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f563d = 1000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f564e = 512000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f565f = 1024000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f566g = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f567h = "priority ASC, _id ASC";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile boolean f568i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile int f569j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile int f570k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f571c = new a(com.ot.pubsub.util.b.a());

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f572a = "othbpubsub.db";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f573b = "othbpubsub";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f574c = "_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f575d = "appid";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f576e = "package";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f577f = "projectid";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f578g = "topic";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f579h = "data";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f580i = "attribute";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f581j = "gzipandencrypt";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f582k = "timestamp";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final String f583l = "event_name";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f584m = "priority";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f585n = 1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f586o = "CREATE TABLE othbpubsub (_id INTEGER PRIMARY KEY AUTOINCREMENT,appid TEXT,package TEXT,event_name TEXT,projectid TEXT,topic TEXT,data BLOB,attribute BLOB,gzipandencrypt INTEGER,priority INTEGER,timestamp INTEGER)";

        public a(Context context) {
            super(context, f572a, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f586o);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        }
    }

    private f() {
        c();
    }

    public static void b() {
        if (f562b == null) {
            synchronized (f.class) {
                if (f562b == null) {
                    f562b = new f();
                }
            }
        }
    }

    private void f() {
        try {
            this.f571c.getWritableDatabase().delete(a.f573b, null, null);
            a(true);
            com.ot.pubsub.util.j.a(f561a, "delete table othbpubsub");
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f561a, "delete table error: " + e2.getMessage());
        }
    }

    public void c() {
        com.ot.pubsub.g.a.a(new h(this));
    }

    public synchronized boolean d() {
        return f568i;
    }

    public long e() {
        return DatabaseUtils.queryNumEntries(this.f571c.getReadableDatabase(), a.f573b);
    }

    public static f a() {
        if (f562b == null) {
            b();
        }
        return f562b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str, String str2, com.ot.pubsub.h.a aVar, Map<String, String> map) {
        try {
            synchronized (this.f571c) {
                if (aVar != null) {
                    if (aVar.i() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        byte[] bArrA = a(aVar.f().toString());
                        if (bArrA.length > f564e) {
                            com.ot.pubsub.util.j.b(f561a, "Too large data, discard ***");
                            return false;
                        }
                        SQLiteDatabase writableDatabase = this.f571c.getWritableDatabase();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("appid", aVar.b());
                        contentValues.put("package", aVar.c());
                        contentValues.put("event_name", aVar.d());
                        contentValues.put("projectid", str);
                        contentValues.put("topic", str2);
                        contentValues.put("attribute", com.ot.pubsub.util.c.a((Object) map));
                        contentValues.put("gzipandencrypt", Integer.valueOf(f569j));
                        contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                        contentValues.put("data", bArrA);
                        contentValues.put("priority", Integer.valueOf(aVar.e()));
                        long jInsert = writableDatabase.insert(a.f573b, null, contentValues);
                        com.ot.pubsub.util.j.a(f561a, "DB-Thread: addOTMessageToDatabase , row=" + jInsert);
                        if (jInsert != -1) {
                            if (com.ot.pubsub.util.j.f800a) {
                                com.ot.pubsub.util.j.a(f561a, "添加后，DB 中事件个数为 " + e());
                            }
                            a(false);
                        }
                        return jInsert != -1;
                    }
                }
                com.ot.pubsub.util.j.c(f561a, "addEventToDatabase message is inValid. topic:" + str2 + ", data EventName:" + aVar.d());
                return false;
            }
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f561a, "addEvent exception: ", e2);
            return false;
        }
    }

    public synchronized void a(String str, String str2, com.ot.pubsub.h.a aVar, Map<String, String> map) {
        com.ot.pubsub.g.a.a(new g(this, map, str, str2, aVar));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0105  */
    /* JADX WARN: Code duplicated, block: B:38:0x011f A[LOOP:0: B:5:0x0063->B:38:0x011f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x010a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0174: MOVE (r11 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:70:0x0174 */
    public com.ot.pubsub.j.a a(int i2) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        boolean z2;
        Map map;
        Map map2;
        int length;
        int i3;
        com.ot.pubsub.j.a aVar = null;
        try {
            try {
                cursorQuery = this.f571c.getReadableDatabase().query(a.f573b, null, null, null, null, null, f567h);
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    cursorQuery.getColumnIndex("appid");
                    int columnIndex2 = cursorQuery.getColumnIndex("projectid");
                    int columnIndex3 = cursorQuery.getColumnIndex("topic");
                    int columnIndex4 = cursorQuery.getColumnIndex("data");
                    int columnIndex5 = cursorQuery.getColumnIndex("attribute");
                    int columnIndex6 = cursorQuery.getColumnIndex("gzipandencrypt");
                    int columnIndex7 = cursorQuery.getColumnIndex("timestamp");
                    int columnIndex8 = cursorQuery.getColumnIndex("priority");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    boolean z3 = true;
                    boolean z4 = true;
                    int i4 = 0;
                    int i5 = 0;
                    while (cursorQuery.moveToNext()) {
                        long j2 = cursorQuery.getLong(columnIndex);
                        String string = cursorQuery.getString(columnIndex2);
                        String string2 = cursorQuery.getString(columnIndex3);
                        byte[] blob = cursorQuery.getBlob(columnIndex5);
                        int i6 = cursorQuery.getInt(columnIndex6);
                        byte[] blob2 = cursorQuery.getBlob(columnIndex4);
                        long j3 = cursorQuery.getLong(columnIndex7);
                        if (z4) {
                            int i7 = cursorQuery.getInt(columnIndex8);
                            if (i7 > i2) {
                                com.ot.pubsub.util.j.a(f561a, "No records of priority[" + i2 + "], first record priority=" + i7);
                                try {
                                    cursorQuery.close();
                                } catch (Exception unused) {
                                }
                                return aVar;
                            }
                            z2 = false;
                        } else {
                            z2 = z4;
                        }
                        String strA = blob2 != null ? a(blob2) : aVar;
                        Object objA = com.ot.pubsub.util.c.a(blob);
                        try {
                            if (objA != null && (objA instanceof Map)) {
                                map2 = (Map) objA;
                            } else {
                                if (objA == null) {
                                    map2 = new HashMap();
                                } else {
                                    map = null;
                                }
                                arrayList.add(new com.ot.pubsub.d.c(j2, string, string2, strA, map, i6, j3));
                                arrayList2.add(Long.valueOf(j2));
                                i4++;
                                length = i5 + strA.length();
                                i3 = columnIndex;
                                if (arrayList.size() < 1000) {
                                    break;
                                }
                                if (length >= f565f) {
                                    com.ot.pubsub.util.j.a(f561a, "reached max len: " + length);
                                    break;
                                }
                                columnIndex = i3;
                                aVar = null;
                                i5 = length;
                                z4 = z2;
                            }
                            arrayList.add(new com.ot.pubsub.d.c(j2, string, string2, strA, map, i6, j3));
                            arrayList2.add(Long.valueOf(j2));
                            i4++;
                        } catch (Exception e2) {
                            com.ot.pubsub.util.j.b(f561a, "*** error ***", e2);
                        }
                        map = map2;
                        length = i5 + strA.length();
                        i3 = columnIndex;
                        if (arrayList.size() < 1000) {
                            break;
                            break;
                        }
                        if (length >= f565f) {
                            com.ot.pubsub.util.j.a(f561a, "reached max len: " + length);
                            break;
                        }
                        columnIndex = i3;
                        aVar = null;
                        i5 = length;
                        z4 = z2;
                    }
                    int i8 = i4;
                    if (arrayList2.size() > 0) {
                        if (cursorQuery.isAfterLast()) {
                            com.ot.pubsub.util.j.a(f561a, "cursor isAfterLast");
                        } else if (cursorQuery.getInt(columnIndex8) <= i2) {
                            z3 = false;
                        }
                        com.ot.pubsub.j.a aVar2 = new com.ot.pubsub.j.a(arrayList, i8, arrayList2, z3);
                        try {
                            cursorQuery.close();
                        } catch (Exception unused2) {
                        }
                        return aVar2;
                    }
                } catch (SQLiteBlobTooBigException e3) {
                    e = e3;
                    com.ot.pubsub.util.j.b(f561a, "blob too big ***", e);
                    f();
                    if (cursorQuery == null) {
                        return null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    com.ot.pubsub.util.j.a(f561a, "", e);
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
                    } catch (Exception unused3) {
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
        } catch (Exception unused4) {
            return null;
        }
    }

    public int b(List<com.ot.pubsub.d.c> list) {
        synchronized (this.f571c) {
            if (list != null) {
                if (list.size() != 0) {
                    try {
                        SQLiteDatabase writableDatabase = this.f571c.getWritableDatabase();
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
                        com.ot.pubsub.util.j.a(f561a, "*** *** deleted events sb id " + sb.toString());
                        int iDelete = writableDatabase.delete(a.f573b, sb.toString(), null);
                        com.ot.pubsub.util.j.a(f561a, "*** *** deleted events count " + iDelete);
                        long jE = a().e();
                        if (jE != 0) {
                            z2 = false;
                        }
                        a(z2);
                        com.ot.pubsub.util.j.a(f561a, "after delete DB record remains=" + jE);
                        return iDelete;
                    } catch (Exception e2) {
                        com.ot.pubsub.util.j.b(f561a, "e=" + e2);
                        return 0;
                    }
                }
            }
            return 0;
        }
    }

    public int a(List<com.ot.pubsub.d.c> list) {
        synchronized (this.f571c) {
            if (list != null) {
                if (list.size() != 0) {
                    try {
                        SQLiteDatabase writableDatabase = this.f571c.getWritableDatabase();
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
                        int iDelete = writableDatabase.delete(a.f573b, sb.toString(), null);
                        com.ot.pubsub.util.j.a(f561a, "*** *** deleted events count " + iDelete);
                        long jE = a().e();
                        if (jE != 0) {
                            z2 = false;
                        }
                        a(z2);
                        com.ot.pubsub.util.j.a(f561a, "after delete DB record remains=" + jE);
                        return iDelete;
                    } catch (Exception e2) {
                        com.ot.pubsub.util.j.b(f561a, "e=" + e2);
                        return 0;
                    }
                }
            }
            return 0;
        }
    }

    public synchronized void a(boolean z2) {
        f568i = z2;
    }

    public static byte[] a(String str) {
        return com.ot.pubsub.c.a.a(str.getBytes(), com.ot.pubsub.c.d.a(com.ot.pubsub.c.c.a(), true).getBytes());
    }

    public static String a(byte[] bArr) {
        return new String(com.ot.pubsub.c.a.b(bArr, com.ot.pubsub.c.d.a(com.ot.pubsub.c.c.a(), true).getBytes()));
    }
}
