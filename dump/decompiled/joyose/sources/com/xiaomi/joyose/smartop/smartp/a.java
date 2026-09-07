package com.xiaomi.joyose.smartop.smartp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;
import com.google.gson.GsonBuilder;
import e.n;

/* JADX INFO: loaded from: classes.dex */
public class a implements BaseColumns {
    public static Cursor a(Context context) {
        return x0.a.f(context).getReadableDatabase().rawQuery("SELECT * FROM cloud_config", null);
    }

    public static Cursor b(Context context, String str) {
        return x0.a.f(context).getReadableDatabase().rawQuery("SELECT * FROM cloud_config where config_name = ?", new String[]{str});
    }

    public static long c(Context context) {
        Cursor cursorRawQuery = x0.a.f(context).getReadableDatabase().rawQuery("SELECT COUNT(*) FROM cloud_config", null);
        if (cursorRawQuery == null) {
            return -1L;
        }
        cursorRawQuery.moveToFirst();
        long j2 = cursorRawQuery.getLong(0);
        cursorRawQuery.close();
        return j2;
    }

    public static long d(Context context, f.b bVar, String str) {
        SQLiteDatabase writableDatabase = x0.a.f(context).getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("config_name", bVar.f2941b);
        contentValues.put("group_name", bVar.f2942c);
        contentValues.put("enable", Integer.valueOf(bVar.f2940a ? 1 : 0));
        contentValues.put("version", Integer.valueOf(bVar.f2943d));
        contentValues.put("with_model", Integer.valueOf(bVar.f2944e ? 1 : 0));
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(f.c.class, new n());
        contentValues.put("model", gsonBuilder.create().toJson(bVar.f2945f));
        contentValues.put("params", str);
        f.a aVar = bVar.f2946g;
        if (aVar != null) {
            contentValues.put("anchor", aVar.f2935a);
            contentValues.put("anchor_percents", aVar.f2936b.toString());
            contentValues.put("anchor_values", aVar.f2937c.toString());
            contentValues.put("value_type", aVar.f2939e);
            contentValues.put("final_value", aVar.f2938d);
        }
        return writableDatabase.insertWithOnConflict("cloud_config", null, contentValues, 5);
    }
}
