package com.xiaomi.onetrack.api;

import android.content.Context;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.ServiceQualityEvent;
import com.xiaomi.onetrack.util.DeviceUtil;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2062a = "B";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2063b = "H";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2064c = "EventDataBuilder";

    public static String a(String str, JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("H", com.xiaomi.onetrack.f.b.a(str, configuration, iEventHook, wVar, z2, false));
        jSONObject3.put("B", com.xiaomi.onetrack.util.s.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String b(JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("H", com.xiaomi.onetrack.f.b.a("ot_profile_increment", configuration, iEventHook, wVar, z2, false));
        jSONObject3.put("B", com.xiaomi.onetrack.util.s.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String c(JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("H", com.xiaomi.onetrack.f.b.a("ot_login", configuration, iEventHook, wVar, z2, false));
        jSONObject3.put("B", com.xiaomi.onetrack.util.s.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String d(JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("H", com.xiaomi.onetrack.f.b.a("ot_logout", configuration, iEventHook, wVar, z2, false));
        jSONObject3.put("B", com.xiaomi.onetrack.util.s.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(i iVar, JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("H", com.xiaomi.onetrack.f.b.a(iVar, configuration, iEventHook, wVar, z2, false));
        jSONObject3.put("B", com.xiaomi.onetrack.util.s.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(String str, String str2, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject, boolean z2, com.xiaomi.onetrack.util.w wVar, boolean z3) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("H", com.xiaomi.onetrack.f.b.a(str2, configuration, iEventHook, wVar, z3, false));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("class", str);
        jSONObject3.put("type", 1);
        jSONObject3.put("app_start", z2);
        jSONObject2.put("B", com.xiaomi.onetrack.util.s.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(String str, String str2, long j2, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("H", com.xiaomi.onetrack.f.b.a(str2, configuration, iEventHook, wVar, z2, false));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("class", str);
        jSONObject3.put("type", 2);
        jSONObject3.put("duration", j2);
        jSONObject2.put("B", com.xiaomi.onetrack.util.s.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(String str, String str2, String str3, String str4, String str5, long j2, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectA = com.xiaomi.onetrack.f.b.a("onetrack_bug_report", configuration, iEventHook, wVar, z2, false);
        if (str5 != null) {
            jSONObjectA.put(com.xiaomi.onetrack.f.b.C0017b.f2388o, str5);
        }
        jSONObject2.put("H", jSONObjectA);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("exception", str);
        jSONObject3.put("type", str3);
        jSONObject3.put("message", str2);
        jSONObject3.put("feature", str4);
        jSONObject3.put("crashtime", j2);
        jSONObject2.put("B", com.xiaomi.onetrack.util.s.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("H", com.xiaomi.onetrack.f.b.a("onetrack_dau", configuration, iEventHook, wVar, z2, false));
        JSONObject jSONObject3 = new JSONObject();
        Context contextB = com.xiaomi.onetrack.f.a.b();
        boolean zS = com.xiaomi.onetrack.util.ab.s();
        if (zS) {
            com.xiaomi.onetrack.util.ab.c(false);
        }
        jSONObject3.put("first_open", zS);
        if (!(com.xiaomi.onetrack.util.r.b() ? com.xiaomi.onetrack.util.r.k() : configuration.isInternational())) {
            if (configuration.isIMEIEnable()) {
                jSONObject3.put("imeis", DeviceUtil.f(contextB));
            }
            if (configuration.isIMSIEnable()) {
                jSONObject3.put("imsis", DeviceUtil.i(contextB));
            }
        }
        jSONObject3.put("config_status", f.a(configuration));
        jSONObject2.put("B", com.xiaomi.onetrack.util.s.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("H", com.xiaomi.onetrack.f.b.a("ot_profile_set", configuration, iEventHook, wVar, z2, false));
        jSONObject3.put("B", com.xiaomi.onetrack.util.s.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(String str, String str2, JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("H", com.xiaomi.onetrack.f.b.a(str2, configuration, iEventHook, str, wVar, z2, false));
        jSONObject3.put("B", com.xiaomi.onetrack.util.s.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(Configuration configuration, OneTrack.IEventHook iEventHook, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("H", com.xiaomi.onetrack.f.b.a("onetrack_cta_status", configuration, iEventHook, wVar, z2, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("value", com.xiaomi.onetrack.c.i.b());
        jSONObject.put("B", jSONObject2);
        return jSONObject.toString();
    }

    public static String a(ServiceQualityEvent serviceQualityEvent, Configuration configuration, OneTrack.IEventHook iEventHook, com.xiaomi.onetrack.util.w wVar, boolean z2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("H", com.xiaomi.onetrack.f.b.a("ot_service_quality", configuration, iEventHook, wVar, z2, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("scheme", serviceQualityEvent.getScheme());
        jSONObject2.put("host", serviceQualityEvent.getHost());
        jSONObject2.put("port", serviceQualityEvent.getPort());
        jSONObject2.put("path", serviceQualityEvent.getPath());
        jSONObject2.put("ips", serviceQualityEvent.getIps());
        jSONObject2.put("response", serviceQualityEvent.getResponseCode());
        jSONObject2.put("status", serviceQualityEvent.getStatusCode());
        jSONObject2.put("exception", serviceQualityEvent.getExceptionTag());
        jSONObject2.put("result", serviceQualityEvent.getResultType());
        jSONObject2.put("retry", serviceQualityEvent.getRetryCount());
        jSONObject2.put("req_ts", serviceQualityEvent.getRequestTimestamp());
        jSONObject2.put("req_net", serviceQualityEvent.getRequestNetType());
        jSONObject2.put("dns", serviceQualityEvent.getDnsLookupTime());
        jSONObject2.put("tcp_connect", serviceQualityEvent.getTcpConnectTime());
        jSONObject2.put("handshake", serviceQualityEvent.getHandshakeTime());
        jSONObject2.put("res_first_byte", serviceQualityEvent.getReceiveFirstByteTime());
        jSONObject2.put("res_all_byte", serviceQualityEvent.getReceiveAllByteTime());
        jSONObject2.put("req_data_send", serviceQualityEvent.getRequestDataSendTime());
        jSONObject2.put("duration", serviceQualityEvent.getDuration());
        jSONObject2.put("net_sdk_ver", serviceQualityEvent.getNetSdkVersion());
        Map<String, Object> extraParams = serviceQualityEvent.getExtraParams();
        if (extraParams != null && extraParams.size() > 0) {
            for (Map.Entry<String, Object> entry : extraParams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (com.xiaomi.onetrack.util.s.b(value)) {
                    jSONObject2.put(key, value);
                }
            }
        }
        jSONObject.put("B", jSONObject2);
        return jSONObject.toString();
    }

    public static String a(long j2, String str, long j3, long j4, Configuration configuration, OneTrack.IEventHook iEventHook, com.xiaomi.onetrack.util.w wVar, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("H", com.xiaomi.onetrack.f.b.a("onetrack_upgrade", configuration, iEventHook, wVar, z2, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("last_ver_code", j2);
        jSONObject2.put("last_ver_name", str);
        jSONObject2.put("cur_ver_code", j3);
        jSONObject2.put("last_upgrade_time", j4);
        jSONObject.put("B", jSONObject2);
        return jSONObject.toString();
    }

    public static String a(String str, JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.w wVar, JSONArray jSONArray, boolean z2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObjectA = com.xiaomi.onetrack.f.b.a(str, configuration, iEventHook, wVar, z2, true);
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONObjectA.put(com.xiaomi.onetrack.f.b.C0017b.H, jSONArray);
        }
        jSONObject3.put("H", jSONObjectA);
        jSONObject3.put("B", com.xiaomi.onetrack.util.s.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }
}
