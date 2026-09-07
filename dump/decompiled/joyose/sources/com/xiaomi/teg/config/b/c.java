package com.xiaomi.teg.config.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
public class c extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2760a = "teg_config.db";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2761b = "rules";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2762c = "_id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f2763d = "rule_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2764e = "rule_version";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f2765f = "rule_module";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f2766g = "rule_content";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f2767h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f2768i = "CREATE TABLE rules (_id INTEGER PRIMARY KEY AUTOINCREMENT,rule_id INTEGER,rule_version INTEGER,rule_module TEXT,rule_content TEXT)";

    public c(Context context) {
        super(context, f2760a, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f2768i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }
}
