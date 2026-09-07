package com.ot.pubsub.a;

import android.content.Context;
import android.text.TextUtils;
import com.ot.pubsub.Configuration;
import com.ot.pubsub.PubSubTrack;
import com.ot.pubsub.util.DeviceUtil;
import com.ot.pubsub.util.s;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class q implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f358a = "PubSubTrackLocalImp";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f359b = 102400;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f360c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.ot.pubsub.util.q f362e;

    public q(Context context, Configuration configuration, com.ot.pubsub.util.q qVar) {
        this.f361d = configuration;
        this.f362e = qVar;
    }

    private void b(String str, String str2, String str3, String str4, Map<String, String> map) {
        String strA = "";
        if (a(this.f361d.getAppId())) {
            com.ot.pubsub.util.j.a(f358a, "This app disabled tracking data, skip it.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str4);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("H");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("B");
            String strA2 = com.ot.pubsub.b.h.a().a(this.f361d.getAppId(), str3, "needIds", "");
            String strOptString = jSONObjectOptJSONObject2 == null ? "" : jSONObjectOptJSONObject2.optString("tip");
            com.ot.pubsub.util.j.a(f358a, "tip: " + strOptString + ", needIds: " + strA2);
            if (b(strOptString, strA2)) {
                if (c(this.f361d.getAppId(), str3)) {
                    com.ot.pubsub.util.j.a(f358a, " This event disabled tracking data , skip it.");
                    return;
                } else {
                    if (d(this.f361d.getAppId(), str3)) {
                        com.ot.pubsub.util.j.a(f358a, " This event should not upload by sampling , skip it.");
                        return;
                    }
                    strA = com.ot.pubsub.b.h.a().a(this.f361d.getAppId(), str3, "bannedParams", "");
                }
            }
            String strC = com.ot.pubsub.b.h.a().c(this.f361d.getAppId());
            com.ot.pubsub.util.j.a(f358a, "bannedParamsForApp: " + strC + ", bannedParamsForEvent: " + strA);
            Set<String> setA = s.a(strC, strA, ",");
            a(jSONObjectOptJSONObject, setA);
            a(jSONObjectOptJSONObject2, setA);
            com.ot.pubsub.f.b.a(str, str2, this.f361d.getAppId(), com.ot.pubsub.util.b.e(), str3, jSONObject.toString(), map);
        } catch (JSONException e2) {
            com.ot.pubsub.util.j.b(f358a, "checkCloudControl error：" + e2.toString());
        }
    }

    private boolean c(String str, String str2) {
        try {
            return com.ot.pubsub.b.h.a().a(str, str2, "disable_log", false);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f358a, "isDisableTrackForEvent error: " + e2.toString());
            return false;
        }
    }

    private boolean d(String str, String str2) {
        long jB = com.ot.pubsub.b.h.a().b(str, str2);
        long jAbs = Math.abs(DeviceUtil.a(com.ot.pubsub.util.b.b()).hashCode()) % 100;
        boolean z2 = jB > jAbs;
        com.ot.pubsub.util.j.a(f358a, "shouldUploadBySampling " + str2 + ",  shouldUpload=" + z2 + ", sample=" + jB + ", val=" + jAbs);
        return !z2;
    }

    @Override // com.ot.pubsub.a.c
    public void a(String str, String str2, String str3, String str4, Map<String, String> map) {
        com.ot.pubsub.util.q qVar = this.f362e;
        if (qVar != null && !qVar.a(str3)) {
            com.ot.pubsub.util.j.a(f358a, "The privacy policy is not permitted, and the event is not basic or recommend event or custom dau event, skip it.");
            return;
        }
        if (a(str3, str4)) {
            if (!com.ot.pubsub.g.i.a()) {
                com.ot.pubsub.util.j.a(f358a, "track network is unaccessable, cta");
                com.ot.pubsub.g.i.a(str, str2, str3, str4, map, true);
                return;
            }
            com.ot.pubsub.g.i.a(this);
            if (com.ot.pubsub.util.j.f800a) {
                com.ot.pubsub.util.j.a(f358a, "track pb ot data:" + str4);
            }
            com.ot.pubsub.b.e.a();
            com.ot.pubsub.b.a.a().b(this.f361d.getAppId());
            b(str, str2, str3, str4, map);
        }
    }

    @Override // com.ot.pubsub.a.c
    public void a(String str, String str2, String str3, Map<String, String> map, boolean z2) {
        if (!com.ot.pubsub.g.i.a()) {
            com.ot.pubsub.util.j.a(f358a, "network is unaccessable, cta");
            com.ot.pubsub.g.i.a(str, str2, "", str3, map, z2);
            return;
        }
        com.ot.pubsub.g.i.a(this);
        if (com.ot.pubsub.util.j.f800a) {
            com.ot.pubsub.util.j.a(f358a, "track pb data:" + str3);
        }
        com.ot.pubsub.g.c.a().a(str, str2, str3, map, z2);
    }

    @Override // com.ot.pubsub.a.c
    public void a(int i2) {
        if (i2 == 2) {
            com.ot.pubsub.e.a.a(new r(this));
        }
    }

    public boolean a(String str, String str2) {
        if (PubSubTrack.isDisable()) {
            com.ot.pubsub.util.j.a(f358a, "Tracking data is disabled or onetrack use system net traffic only, skip it.");
            return false;
        }
        if (!a()) {
            return false;
        }
        if ((str != null && str.equals("onetrack_bug_report")) || str2 == null || str2.length() * 2 <= f359b) {
            return true;
        }
        com.ot.pubsub.util.j.a(f358a, "Event size exceed limitation!");
        return false;
    }

    private boolean b(String str, String str2) {
        List<String> listA;
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            return strArrSplit != null && strArrSplit.length >= 5 && (listA = s.a(str2, ",")) != null && listA.contains(strArrSplit[4]);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f358a, "isMatchId error：" + e2.toString());
        }
    }

    private boolean a() {
        String strI = com.ot.pubsub.util.l.i();
        if (!TextUtils.isEmpty(strI) && TextUtils.equals(strI.toUpperCase(), com.ot.pubsub.g.l.f617b)) {
            com.ot.pubsub.util.j.a(f358a, "region is RU,Not allowed pubsub");
            return false;
        }
        if (TextUtils.isEmpty(strI) || !TextUtils.equals(strI.toUpperCase(), com.ot.pubsub.g.l.f616a)) {
            return true;
        }
        com.ot.pubsub.util.j.a(f358a, "region is CN,Not allowed pubsub");
        return false;
    }

    private void a(JSONObject jSONObject, Set<String> set) {
        if (jSONObject != null && set != null && set.size() != 0) {
            com.ot.pubsub.util.j.a(f358a, "jsonObject: " + jSONObject.toString() + ", bannedParams: " + set.toString());
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    if (set.contains(itKeys.next())) {
                        itKeys.remove();
                    }
                }
                return;
            } catch (Exception e2) {
                com.ot.pubsub.util.j.b(f358a, "filterParams error：" + e2.toString());
                return;
            }
        }
        com.ot.pubsub.util.j.a(f358a, "jsonObject is null or bannedParams is empty");
    }

    private boolean a(String str) {
        try {
            return com.ot.pubsub.b.h.a().a(str, "disable_log");
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f358a, "isDisableTrackForApp error: " + e2.toString());
            return false;
        }
    }
}
