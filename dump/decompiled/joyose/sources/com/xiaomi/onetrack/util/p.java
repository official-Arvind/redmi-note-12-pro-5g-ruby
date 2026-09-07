package com.xiaomi.onetrack.util;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2646a = "p";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2647b = "content://com.miui.analytics.OneTrackProvider/insId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2648c = "insId";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2649d = "pkg";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2650e = "sign";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile p f2651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f2652g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f2653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2656k = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f2654h = com.xiaomi.onetrack.f.a.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f2655i = com.xiaomi.onetrack.f.a.b();

    private p() {
        f2653j = com.xiaomi.onetrack.f.a.e();
    }

    public static p a() {
        if (f2651f == null) {
            synchronized (p.class) {
                if (f2651f == null) {
                    f2651f = new p();
                }
            }
        }
        return f2651f;
    }

    private String c() {
        String string = null;
        try {
            Uri.Builder builderBuildUpon = Uri.parse(f2647b).buildUpon();
            builderBuildUpon.appendQueryParameter(f2649d, f2653j);
            builderBuildUpon.appendQueryParameter(f2650e, com.xiaomi.onetrack.d.a.a(f2648c + f2653j));
            Cursor cursorQuery = this.f2655i.getContentResolver().query(builderBuildUpon.build(), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(0);
                }
                cursorQuery.close();
            }
        } catch (Exception e2) {
            q.a(f2646a, "getRemoteCacheInstanceId e", e2);
        }
        return string;
    }

    private String d() {
        String strA = ab.a(this.f2654h);
        if (TextUtils.isEmpty(strA)) {
            return ab.m();
        }
        ab.e(strA);
        return strA;
    }

    public String b() {
        String strD;
        if (!TextUtils.isEmpty(f2652g)) {
            return f2652g;
        }
        if (this.f2656k) {
            strD = c();
            String strD2 = d();
            if (TextUtils.isEmpty(strD) && !TextUtils.isEmpty(strD2)) {
                b(strD2);
                strD = strD2;
            } else if (!TextUtils.isEmpty(strD) && TextUtils.isEmpty(strD2)) {
                ab.e(strD);
            }
        } else {
            strD = d();
        }
        if (TextUtils.isEmpty(strD)) {
            String string = UUID.randomUUID().toString();
            f2652g = string;
            if (this.f2656k) {
                b(string);
            }
            ab.e(f2652g);
        } else {
            f2652g = strD;
        }
        return f2652g;
    }

    public void a(Boolean bool) {
        this.f2656k = bool.booleanValue();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f2652g = str;
        if (this.f2656k) {
            b(str);
        }
        ab.e(f2652g);
    }

    private void b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Uri uri = Uri.parse(f2647b);
            ContentValues contentValues = new ContentValues();
            contentValues.put(f2653j, str);
            this.f2655i.getContentResolver().insert(uri, contentValues);
        } catch (Exception e2) {
            ab.e(str);
            q.a(f2646a, "setRemoteCacheInstanceId e", e2);
        }
    }
}
