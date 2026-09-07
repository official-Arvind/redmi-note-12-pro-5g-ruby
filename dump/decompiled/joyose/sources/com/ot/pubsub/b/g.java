package com.ot.pubsub.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class g extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f404a = "pub_sub_cloud";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f405b = "events_cloud";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f406c = "_id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f407d = "app_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f408e = "cloud_data";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f409f = "data_hash";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f410g = "timestamp";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f411h = "CREATE TABLE events_cloud (_id  INTEGER PRIMARY KEY AUTOINCREMENT,app_id TEXT,cloud_data TEXT,timestamp INTEGER,data_hash TEXT)";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f412i = "ConfigDatabaseHelper";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f413j = 1;

    public g(Context context) {
        super(context, f404a, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f411h);
        Log.d(f412i, "onCreate: ");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }
}
