package com.xiaomi.teg.config.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.teg.config.c.e;
import com.xiaomi.teg.config.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f2769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f2770b = new c(g.a());

    private d() {
    }

    public static d a() {
        if (f2769a == null) {
            synchronized (d.class) {
                if (f2769a == null) {
                    f2769a = new d();
                }
            }
        }
        return f2769a;
    }

    public HashMap<String, a> b() {
        a aVar;
        HashMap<String, a> map = new HashMap<>();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f2770b.getReadableDatabase().query(c.f2761b, new String[]{c.f2765f, c.f2766g}, null, null, null, null, "rule_version ASC");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (map.containsKey(string)) {
                        aVar = map.get(string);
                    } else {
                        a aVar2 = new a();
                        aVar2.f2753a = new ArrayList<>();
                        aVar2.f2754b = new JSONObject();
                        map.put(string, aVar2);
                        aVar = aVar2;
                    }
                    aVar.f2753a.add(string2);
                    try {
                        JSONObject jSONObject = new JSONObject(string2);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            aVar.f2754b.put(next, jSONObject.get(next));
                        }
                    } catch (JSONException e2) {
                        e.e(e2.getMessage());
                    }
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Exception e3) {
            e.e(e3.getMessage());
            if (cursorQuery != null) {
            }
            return map;
        }
        cursorQuery.close();
        return map;
    }

    public boolean a(ArrayList<b> arrayList, ArrayList<b> arrayList2) {
        SQLiteDatabase writableDatabase = this.f2770b.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Iterator<b> it = arrayList.iterator();
            while (it.hasNext()) {
                writableDatabase.delete(c.f2761b, "rule_id=?", new String[]{String.valueOf(it.next().f2756b)});
            }
            for (b bVar : arrayList2) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(c.f2763d, Long.valueOf(bVar.f2756b));
                contentValues.put(c.f2764e, Long.valueOf(bVar.f2757c));
                contentValues.put(c.f2765f, bVar.f2758d);
                contentValues.put(c.f2766g, bVar.f2759e);
                if (DatabaseUtils.queryNumEntries(writableDatabase, c.f2761b, "rule_id=?", new String[]{String.valueOf(bVar.f2756b)}) > 0) {
                    writableDatabase.update(c.f2761b, contentValues, "rule_id=?", new String[]{String.valueOf(bVar.f2756b)});
                } else {
                    writableDatabase.insert(c.f2761b, null, contentValues);
                }
            }
            writableDatabase.setTransactionSuccessful();
            return true;
        } catch (Exception e2) {
            e.e(e2.getMessage());
            return false;
        } finally {
            writableDatabase.endTransaction();
        }
    }
}
