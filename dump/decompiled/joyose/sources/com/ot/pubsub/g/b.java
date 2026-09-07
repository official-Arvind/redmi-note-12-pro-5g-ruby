package com.ot.pubsub.g;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.ot.pubsub.util.t;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f521a = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f522b = "content://com.miui.analytics.OneTrackProvider/insId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f523c = "insId";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f524d = "pkg";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f525e = "sign";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile b f526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f527g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f531k = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f529h = com.ot.pubsub.util.b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f530i = com.ot.pubsub.util.b.b();

    private b() {
        f528j = com.ot.pubsub.util.b.e();
    }

    public static b a() {
        if (f526f == null) {
            synchronized (b.class) {
                if (f526f == null) {
                    f526f = new b();
                }
            }
        }
        return f526f;
    }

    private String c() {
        String string = null;
        try {
            Uri.Builder builderBuildUpon = Uri.parse(f522b).buildUpon();
            builderBuildUpon.appendQueryParameter(f524d, f528j);
            builderBuildUpon.appendQueryParameter(f525e, com.ot.pubsub.c.a.a(f523c + f528j));
            Cursor cursorQuery = this.f530i.getContentResolver().query(builderBuildUpon.build(), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(0);
                }
                cursorQuery.close();
            }
        } catch (Throwable th) {
            com.ot.pubsub.util.j.a(f521a, "getRemoteCacheInstanceId e", th.getMessage());
        }
        return string;
    }

    private String d() {
        String strA = t.a(this.f529h);
        if (TextUtils.isEmpty(strA)) {
            return t.f();
        }
        t.e(strA);
        return strA;
    }

    public String b() {
        String strD;
        if (!TextUtils.isEmpty(f527g)) {
            return f527g;
        }
        if (this.f531k) {
            strD = c();
            String strD2 = d();
            if (TextUtils.isEmpty(strD) && !TextUtils.isEmpty(strD2)) {
                b(strD2);
                strD = strD2;
            } else if (!TextUtils.isEmpty(strD) && TextUtils.isEmpty(strD2)) {
                t.e(strD);
            }
        } else {
            strD = d();
        }
        if (TextUtils.isEmpty(strD)) {
            String string = UUID.randomUUID().toString();
            f527g = string;
            if (this.f531k) {
                b(string);
            }
            t.e(f527g);
        } else {
            f527g = strD;
        }
        return f527g;
    }

    public void a(Boolean bool) {
        this.f531k = bool.booleanValue();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f527g = str;
        if (this.f531k) {
            b(str);
        }
        t.e(f527g);
    }

    private void b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Uri uri = Uri.parse(f522b);
            ContentValues contentValues = new ContentValues();
            contentValues.put(f528j, str);
            this.f530i.getContentResolver().insert(uri, contentValues);
        } catch (Exception e2) {
            t.e(str);
            com.ot.pubsub.util.j.a(f521a, "setRemoteCacheInstanceId e", e2);
        }
    }
}
