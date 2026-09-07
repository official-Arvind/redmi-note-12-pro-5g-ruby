package com.xiaomi.onetrack.api;

import android.os.Process;
import android.text.TextUtils;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ap implements as.a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1958a = "OneTrackSystemImp";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f1959b = 102400;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f1960c = 512000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f1961d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConcurrentHashMap<String, String> f1962e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Configuration f1963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private as f1964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.xiaomi.onetrack.util.w f1965h;

    public ap(Configuration configuration, com.xiaomi.onetrack.util.w wVar) {
        this.f1963f = configuration;
        this.f1965h = wVar;
        as asVarA = as.a();
        this.f1964g = asVarA;
        asVarA.a(this);
        com.xiaomi.onetrack.util.i.a(new aq(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            com.xiaomi.onetrack.c.l.a().c(this.f1963f.getAppId());
            if (TextUtils.isEmpty(this.f1963f.getAdEventAppId())) {
                return;
            }
            com.xiaomi.onetrack.c.l.a().c(this.f1963f.getAdEventAppId());
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.a(f1958a, "trackCachedEvents: " + e2.toString());
        }
    }

    @Override // com.xiaomi.onetrack.api.j
    public void a(String str, String str2) {
        boolean zA = a(str2);
        com.xiaomi.onetrack.util.w wVar = this.f1965h;
        if (wVar != null && !wVar.a(str) && !zA) {
            com.xiaomi.onetrack.util.q.a(f1958a, "The privacy policy is not permitted, and the event is not basic or recommend event or custom dau event, skip it.");
            return;
        }
        if (a(str, str2, zA)) {
            if (com.xiaomi.onetrack.c.i.b()) {
                com.xiaomi.onetrack.c.i.a(this);
            } else if (!"onetrack_cta_status".equalsIgnoreCase(str)) {
                com.xiaomi.onetrack.c.i.a(str, str2);
                return;
            }
            if (com.xiaomi.onetrack.util.q.f2657a) {
                com.xiaomi.onetrack.util.q.a(f1958a, "track name:" + str + " data :" + str2 + " tid" + Process.myTid());
            }
            if (this.f1964g.a(str, str2, this.f1963f, zA)) {
                return;
            }
            String appId = this.f1963f.getAppId();
            if (zA) {
                appId = this.f1963f.getAdEventAppId();
            }
            com.xiaomi.onetrack.c.l.a().a(appId, str, str2);
            if (com.xiaomi.onetrack.util.q.f2657a) {
                com.xiaomi.onetrack.util.q.a(f1958a, "track mIOneTrackService is null! SystemImpCacheManager cache data:" + str2);
            }
        }
    }

    private boolean a(String str, String str2, boolean z2) {
        if (OneTrack.isDisable()) {
            return false;
        }
        if (str != null && str.equals("onetrack_bug_report")) {
            return true;
        }
        if (z2) {
            if (str2 != null && str2.length() > f1960c) {
                com.xiaomi.onetrack.util.q.a(f1958a, "ad Event size exceed limitation!");
                return false;
            }
        } else if (str2 != null && str2.length() * 2 > f1959b) {
            com.xiaomi.onetrack.util.q.a(f1958a, "Event size exceed limitation!");
            return false;
        }
        return true;
    }

    @Override // com.xiaomi.onetrack.api.j
    public void a(int i2) {
        this.f1964g.a(i2);
    }

    @Override // com.xiaomi.onetrack.api.j
    public void a(boolean z2) {
        com.xiaomi.onetrack.c.i.a(this);
    }

    @Override // com.xiaomi.onetrack.api.as.a
    public void a() {
        com.xiaomi.onetrack.util.i.a(new ar(this));
    }

    private boolean a(String str) {
        try {
            return new JSONObject(str).optJSONObject("H").optBoolean(com.xiaomi.onetrack.f.b.C0017b.F, false);
        } catch (Throwable unused) {
            com.xiaomi.onetrack.util.q.a(f1958a, "");
            return false;
        }
    }
}
