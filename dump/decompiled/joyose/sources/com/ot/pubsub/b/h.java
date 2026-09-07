package com.ot.pubsub.b;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f414a = "ConfigDbManager";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f415e = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, l> f417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<String, Boolean> f418d;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final h f419a = new h(null);

        private a() {
        }
    }

    /* synthetic */ h(i iVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ArrayList<l> arrayList) throws Throwable {
        StringBuilder sb;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.f416b.getWritableDatabase();
                try {
                    writableDatabase.beginTransaction();
                    for (l lVar : arrayList) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", lVar.f426a);
                        contentValues.put("timestamp", Long.valueOf(lVar.f428c));
                        JSONObject jSONObject = lVar.f430e;
                        if (jSONObject != null) {
                            contentValues.put("cloud_data", jSONObject.toString());
                        }
                        String str = lVar.f429d;
                        if (str != null) {
                            contentValues.put("data_hash", str);
                        }
                        if (DatabaseUtils.queryNumEntries(writableDatabase, "events_cloud", "app_id=?", new String[]{lVar.f426a}) > 0) {
                            com.ot.pubsub.util.j.a(f414a, "database updated, row: " + writableDatabase.update("events_cloud", contentValues, "app_id=?", new String[]{lVar.f426a}));
                        } else {
                            com.ot.pubsub.util.j.a(f414a, "database inserted, row: " + writableDatabase.insert("events_cloud", null, contentValues));
                        }
                        this.f418d.put(lVar.f426a, Boolean.TRUE);
                    }
                    writableDatabase.setTransactionSuccessful();
                    try {
                        writableDatabase.endTransaction();
                    } catch (Exception e2) {
                        e = e2;
                        sb = new StringBuilder();
                        sb.append("Exception while endTransaction:");
                        sb.append(e);
                        com.ot.pubsub.util.j.b(f414a, sb.toString());
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLiteDatabase = writableDatabase;
                    com.ot.pubsub.util.j.b(f414a, "updateToDb error: ", e);
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Exception e4) {
                            e = e4;
                            sb = new StringBuilder();
                            sb.append("Exception while endTransaction:");
                            sb.append(e);
                            com.ot.pubsub.util.j.b(f414a, sb.toString());
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    sQLiteDatabase = writableDatabase;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Exception e5) {
                            com.ot.pubsub.util.j.b(f414a, "Exception while endTransaction:" + e5);
                        }
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private JSONObject c(String str, String str2) {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                if (this.f417c.get(str) == null || (this.f418d.containsKey(str) && this.f418d.get(str).booleanValue())) {
                    b(str);
                }
                l lVar = this.f417c.get(str);
                if (lVar != null && (jSONObject = lVar.f430e) != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("events")) != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                        if (TextUtils.equals(str2, jSONObject2.optString("event"))) {
                            if (com.ot.pubsub.util.j.f800a) {
                                com.ot.pubsub.util.j.a(f414a, "getEventConfig:" + jSONObject2.toString());
                            }
                            return jSONObject2;
                        }
                    }
                }
            } catch (Exception e2) {
                Log.e(f414a, "getEventConfig error: " + e2.toString());
            }
        }
        return null;
    }

    public String d(String str) {
        l lVarF = f(str);
        return lVarF != null ? lVarF.f429d : "";
    }

    public int e(String str) {
        JSONObject jSONObject;
        l lVarF = f(str);
        if (lVarF == null || (jSONObject = lVarF.f430e) == null) {
            return 0;
        }
        return jSONObject.optInt("version");
    }

    public l f(String str) {
        com.ot.pubsub.util.j.a(f414a, "getAppConfigData start, appId: " + str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (this.f417c.get(str) == null || (this.f418d.containsKey(str) && this.f418d.get(str).booleanValue())) {
                b(str);
            }
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f414a, "getConfig error: " + e2.getMessage());
        }
        return this.f417c.get(str);
    }

    private h() {
        this.f417c = new ConcurrentHashMap<>();
        this.f418d = new ConcurrentHashMap<>();
        this.f416b = new g(com.ot.pubsub.util.b.a());
    }

    public static h a() {
        return a.f419a;
    }

    public void a(ArrayList<l> arrayList) {
        com.ot.pubsub.g.a.a(new i(this, arrayList));
    }

    public void a(String str) {
        FutureTask futureTask = new FutureTask(new j(this, str), null);
        com.ot.pubsub.g.a.a(futureTask);
        try {
            futureTask.get();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public boolean a(String str, String str2, String str3, boolean z2) {
        try {
            JSONObject jSONObjectC = c(str, str2);
            if (jSONObjectC == null) {
                com.ot.pubsub.util.j.a(f414a, "config not available, use default value");
                return z2;
            }
            return jSONObjectC.getBoolean(str3);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f414a, "getBoolean: " + e2.toString());
            return z2;
        }
    }

    public String c(String str) {
        JSONObject jSONObject;
        l lVarF = f(str);
        return (lVarF == null || (jSONObject = lVarF.f430e) == null) ? "" : jSONObject.optString("bannedParams");
    }

    public String a(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObjectC = c(str, str2);
            if (jSONObjectC == null) {
                com.ot.pubsub.util.j.a(f414a, "config not available, use default value");
                return str4;
            }
            return jSONObjectC.getString(str3);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f414a, "getString: " + e2.toString());
            return str4;
        }
    }

    public int a(String str, String str2, String str3, int i2) {
        try {
            JSONObject jSONObjectC = c(str, str2);
            if (jSONObjectC == null) {
                com.ot.pubsub.util.j.a(f414a, "config not available, use default value");
                return i2;
            }
            return jSONObjectC.getInt(str3);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f414a, "getInt: " + e2.toString());
            return i2;
        }
    }

    public long a(String str, String str2, String str3, long j2) {
        try {
            JSONObject jSONObjectC = c(str, str2);
            if (jSONObjectC == null) {
                com.ot.pubsub.util.j.a(f414a, "config not available, use default value");
                return j2;
            }
            return jSONObjectC.getLong(str3);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f414a, "getLong: " + e2.toString());
            return j2;
        }
    }

    public void b(String str) {
        FutureTask futureTask = new FutureTask(new k(this, str));
        com.ot.pubsub.g.a.a(futureTask);
        try {
            l lVar = (l) futureTask.get(5L, TimeUnit.SECONDS);
            if (lVar != null) {
                this.f417c.put(str, lVar);
                this.f418d.put(str, Boolean.FALSE);
                if (com.ot.pubsub.util.j.f800a) {
                    com.ot.pubsub.util.j.a(f414a, "getConfig   appId :" + str + " config: " + lVar.toString());
                }
            }
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f414a, "getConfig error: " + e2.toString());
        }
    }

    public double a(String str, String str2, String str3, double d2) {
        try {
            JSONObject jSONObjectC = c(str, str2);
            if (jSONObjectC == null) {
                com.ot.pubsub.util.j.a(f414a, "config not available, use default value");
                return d2;
            }
            return jSONObjectC.getDouble(str3);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f414a, "getDouble: " + e2.toString());
            return d2;
        }
    }

    public boolean a(String str, String str2) {
        JSONObject jSONObject;
        try {
            l lVarF = f(str);
            if (lVarF == null || (jSONObject = lVarF.f430e) == null || !jSONObject.has(str2)) {
                return false;
            }
            return lVarF.f430e.optBoolean(str2);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f414a, "getAppLevelBoolean" + e2.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("sample", f415e);
            return (iOptInt < 0 || iOptInt > f415e) ? f415e : iOptInt;
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f414a, "getCommonSample Exception:" + e2.getMessage());
            return f415e;
        }
    }

    public long b(String str, String str2) {
        l lVar;
        if (TextUtils.isEmpty(str)) {
            return 100L;
        }
        try {
            if (this.f417c.get(str) == null) {
                b(str);
            }
            if (this.f417c.get(str) != null) {
                int iA = a(str, str2, "sample", -1);
                if (iA == -1 && (lVar = this.f417c.get(str)) != null) {
                    com.ot.pubsub.util.j.a(f414a, "will return common sample " + lVar.f427b);
                    return lVar.f427b;
                }
                com.ot.pubsub.util.j.a(f414a, "will return event sample " + iA);
                return iA;
            }
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f414a, "getAppEventSample" + e2.toString());
        }
        com.ot.pubsub.util.j.a(f414a, "will return def sample");
        return 100L;
    }
}
