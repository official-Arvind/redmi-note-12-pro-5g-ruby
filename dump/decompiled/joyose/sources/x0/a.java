package x0;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public class a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f4255c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4257b;

    private a(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 15);
        this.f4257b = 511;
        this.f4256a = context;
        b.a("SmartPhoneTag__SmartPDBHelper", "SmartPDBHelper()");
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE cloud_config ADD COLUMN anchor TEXT;");
        sQLiteDatabase.execSQL("ALTER TABLE cloud_config ADD COLUMN anchor_percents TEXT;");
        sQLiteDatabase.execSQL("ALTER TABLE cloud_config ADD COLUMN anchor_values TEXT;");
        sQLiteDatabase.execSQL("ALTER TABLE cloud_config ADD COLUMN value_type TEXT;");
        sQLiteDatabase.execSQL("ALTER TABLE cloud_config ADD COLUMN final_value TEXT;");
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE smart_bucket_predict_history ADD COLUMN bucket_detail TEXT;");
    }

    private void c(SQLiteDatabase sQLiteDatabase) {
        b.a("SmartPhoneTag__SmartPDBHelper", "bootstrapDB(): version: 15");
        d(sQLiteDatabase, this.f4257b);
    }

    private void d(SQLiteDatabase sQLiteDatabase, int i2) {
        if ((i2 & 1) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_storage (_id INTEGER PRIMARY KEY AUTOINCREMENT,body TEXT NOT NULL);");
        }
        if ((i2 & 2) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_storage_previous_days_max_data (_id INTEGER PRIMARY KEY AUTOINCREMENT,body TEXT NOT NULL);");
        }
        if ((i2 & 4) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_storage_user_habit (_id INTEGER PRIMARY KEY AUTOINCREMENT,body TEXT NOT NULL);");
        }
        if ((i2 & 8) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_sleep_sensor_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,body TEXT NOT NULL);");
        }
        if ((i2 & 16) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_wifi_info_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,ssid TEXT NOT NULL,bssid TEXT NOT NULL,connect_sleep INTEGER DEFAULT 0, disconnect_sleep INTEGER DEFAULT 0, connect_time TEXT NOT NULL,disconnect_time TEXT NOT NULL);");
        }
        if ((i2 & 32) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_place_info_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,name INTEGER DEFAULT 0,time TEXT NOT NULL,type INTEGER DEFAULT 0);");
        }
        if ((i2 & 64) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_sleep_economy_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,screenoff INTEGER DEFAULT 0,enter INTEGER DEFAULT 0,exit INTEGER DEFAULT 0);");
        }
        if ((i2 & 128) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_bucket_predict_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT NOT NULL,time TEXT NOT NULL,type INTEGER DEFAULT 0,count INTEGER DEFAULT 0,firsttime TEXT NOT NULL);");
        }
        if ((i2 & 256) != 0) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cloud_config (_id INTEGER PRIMARY KEY AUTOINCREMENT, config_name TEXT UNIQUE, group_name TEXT, enable INTEGER, version INTEGER, with_model INTEGER, model TEXT, params TEXT);");
        }
    }

    private void e(SQLiteDatabase sQLiteDatabase, int i2) {
        if ((i2 & 1) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS smart_storage");
        }
        if ((i2 & 2) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS smart_storage_previous_days_max_data");
        }
        if ((i2 & 4) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS smart_storage_user_habit");
        }
        if ((i2 & 8) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS smart_sleep_sensor_history");
        }
        if ((i2 & 16) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS smart_wifi_info_history");
        }
        if ((i2 & 32) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS smart_place_info_history");
        }
        if ((i2 & 64) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS smart_sleep_economy_history");
        }
        if ((i2 & 128) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS smart_bucket_predict_history");
        }
        if ((i2 & 256) != 0) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cloud_config");
        }
    }

    public static synchronized a f(Context context) {
        if (f4255c == null) {
            f4255c = new a(context, "SmartP.db");
        }
        return f4255c;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        b.a("SmartPhoneTag__SmartPDBHelper", "onCreate()");
        sQLiteDatabase.beginTransaction();
        try {
            try {
                e(sQLiteDatabase, this.f4257b);
                c(sQLiteDatabase);
                a(sQLiteDatabase);
                b(sQLiteDatabase);
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e2) {
                b.c("SmartPhoneTag__SmartPDBHelper", e2.getMessage());
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        b.a("SmartPhoneTag__SmartPDBHelper", "onDowngrade(): downgrade DB from version " + i2 + " to " + i3);
        sQLiteDatabase.beginTransaction();
        try {
            try {
                e(sQLiteDatabase, this.f4257b);
                d(sQLiteDatabase, this.f4257b);
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e2) {
                b.c("SmartPhoneTag__SmartPDBHelper", e2.getMessage());
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        b.a("SmartPhoneTag__SmartPDBHelper", "onOpen()");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        b.a("SmartPhoneTag__SmartPDBHelper", "onUpgrade(): upgrade DB from version " + i2 + " to " + i3);
        sQLiteDatabase.beginTransaction();
        try {
            if (i2 < 10) {
                try {
                    e(sQLiteDatabase, this.f4257b);
                    d(sQLiteDatabase, this.f4257b);
                } catch (Exception e2) {
                    b.c("SmartPhoneTag__SmartPDBHelper", e2.getMessage());
                }
            }
            if (i2 <= 10 && (this.f4257b & 64) != 0) {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_sleep_economy_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,screenoff INTEGER DEFAULT 0,enter INTEGER DEFAULT 0,exit INTEGER DEFAULT 0);");
            }
            if (i2 <= 11 && (this.f4257b & 128) != 0) {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS smart_bucket_predict_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT NOT NULL,time TEXT NOT NULL,type INTEGER DEFAULT 0,count INTEGER DEFAULT 0,firsttime TEXT NOT NULL);");
            }
            if (i2 < 13 && (this.f4257b & 256) != 0) {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cloud_config (_id INTEGER PRIMARY KEY AUTOINCREMENT, config_name TEXT UNIQUE, group_name TEXT, enable INTEGER, version INTEGER, with_model INTEGER, model TEXT, params TEXT);");
            }
            if (i2 < 14 && (this.f4257b & 256) != 0) {
                a(sQLiteDatabase);
            }
            if (i2 < 15 && (this.f4257b & 128) != 0) {
                b(sQLiteDatabase);
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }
}
