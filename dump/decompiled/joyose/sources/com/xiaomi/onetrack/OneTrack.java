package com.xiaomi.onetrack;

import android.content.Context;
import android.content.Intent;
import com.xiaomi.onetrack.api.m;
import com.xiaomi.onetrack.util.i;
import com.xiaomi.onetrack.util.q;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OneTrack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f1787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int f1788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f1789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f1790d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static HttpRequestProperty f1791f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f1792e;

    public enum HttpRequestProperty {
        KEEP_ALIVE("keep-alive"),
        CLOSE("close");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1795a;

        HttpRequestProperty(String str) {
            this.f1795a = str;
        }

        public String getType() {
            return this.f1795a;
        }
    }

    public interface ICommonPropertyProvider {
        Map<String, Object> getDynamicProperty(String str);
    }

    public interface IEventHook {
        boolean isCustomDauEvent(String str);

        boolean isRecommendEvent(String str);
    }

    public enum Mode {
        APP("app"),
        PLUGIN("plugin"),
        SDK("sdk");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1797a;

        Mode(String str) {
            this.f1797a = str;
        }

        public String getType() {
            return this.f1797a;
        }
    }

    public enum NetType {
        NOT_CONNECTED("NONE"),
        MOBILE_2G("2G"),
        MOBILE_3G("3G"),
        MOBILE_4G("4G"),
        MOBILE_5G("5G"),
        WIFI("WIFI"),
        ETHERNET("ETHERNET"),
        UNKNOWN("UNKNOWN"),
        CONNECTED("CONNECTED");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1799a;

        NetType(String str) {
            this.f1799a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f1799a;
        }
    }

    public enum UserIdType {
        XIAOMI("xiaomi"),
        PHONE_NUMBER("phone_number"),
        WEIXIN("weixin"),
        WEIBO("weibo"),
        QQ("qq"),
        OTHER("other");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1801a;

        UserIdType(String str) {
            this.f1801a = str;
        }

        public String getUserIdType() {
            return this.f1801a;
        }
    }

    private OneTrack(Context context, Configuration configuration) {
        com.xiaomi.onetrack.f.a.a(context.getApplicationContext());
        this.f1792e = new m(context, configuration);
        setEventHook(new DefaultEventHook());
    }

    private static void a(Context context) {
        if (context == null) {
            throw new IllegalStateException("context is null!");
        }
        com.xiaomi.onetrack.f.a.a(context.getApplicationContext());
    }

    public static OneTrack createInstance(Context context, Configuration configuration) {
        return new OneTrack(context, configuration);
    }

    public static int getGlobalBasicModeEnable() {
        return f1788b;
    }

    public static HttpRequestProperty getHttpReqPropConnection() {
        return f1791f;
    }

    public static boolean isDisable() {
        return f1787a;
    }

    public static boolean isRestrictGetNetworkInfo() {
        return f1790d;
    }

    public static boolean isUseSystemNetTrafficOnly() {
        return f1789c;
    }

    public static void registerCrashHook(Context context) {
        CrashAnalysis.a(context);
    }

    public static String sdkVersion() {
        return BuildConfig.SDK_VERSION;
    }

    public static void setAccessNetworkEnable(Context context, final boolean z2) {
        a(context);
        i.a(new Runnable() { // from class: com.xiaomi.onetrack.OneTrack.1
            @Override // java.lang.Runnable
            public void run() {
                com.xiaomi.onetrack.c.i.a(z2);
                com.xiaomi.onetrack.c.i.b(z2);
            }
        });
    }

    public static void setDebugMode(boolean z2) {
        q.a(z2);
    }

    public static void setDisable(boolean z2) {
        f1787a = z2;
    }

    public static void setGlobalBasicModeEnable(boolean z2) {
        if (z2) {
            f1788b = 2;
        } else {
            f1788b = 1;
        }
    }

    public static void setHttpReqPropConnection(HttpRequestProperty httpRequestProperty) {
        f1791f = httpRequestProperty;
    }

    public static void setRestrictGetNetworkInfo(boolean z2) {
        f1790d = z2;
    }

    public static void setTestMode(boolean z2) {
        q.b(z2);
    }

    public static void setUseSystemNetTrafficOnly() {
        f1789c = true;
    }

    public void adTrack(String str, Map<String, Object> map) {
        this.f1792e.a(str, map, (List<String>) null);
    }

    public String appActiveBroadcast(Intent intent) {
        return this.f1792e.a(intent);
    }

    public void clearCommonProperty() {
        this.f1792e.a();
    }

    public String getAndroidId(Context context) {
        return this.f1792e.b(context);
    }

    public String getInstanceId() {
        return this.f1792e.c();
    }

    public String getOAID(Context context) {
        return this.f1792e.a(context);
    }

    public boolean hasMemoryOaid() {
        return this.f1792e.e();
    }

    public void login(String str, UserIdType userIdType, Map<String, Object> map, boolean z2) {
        this.f1792e.a(str, userIdType, map, z2);
    }

    public void logout() {
        logout(null, false);
    }

    public void refreshGetOaidTime() {
        this.f1792e.d();
    }

    public void removeCommonProperty(String str) {
        this.f1792e.b(str);
    }

    public void setBasicModeEnable(boolean z2) {
        this.f1792e.c(z2);
    }

    public void setCloseOaidDependMsaSDK(boolean z2) {
        this.f1792e.d(z2);
    }

    public void setCommonProperty(Map<String, Object> map) {
        this.f1792e.c(map);
    }

    public void setCustomPrivacyPolicyAccepted(boolean z2) {
        this.f1792e.b(z2);
    }

    public void setDynamicCommonProperty(ICommonPropertyProvider iCommonPropertyProvider) {
        this.f1792e.a(iCommonPropertyProvider);
    }

    public void setEventHook(IEventHook iEventHook) {
        this.f1792e.a(iEventHook);
    }

    public void setInstanceId(String str) {
        this.f1792e.c(str);
    }

    public void setUserProfile(Map<String, Object> map) {
        this.f1792e.a(map);
    }

    public void track(String str, Map<String, Object> map) {
        this.f1792e.a(str, map);
    }

    public void trackEventFromH5(String str) {
        this.f1792e.a(str);
    }

    public void trackPluginEvent(String str, String str2, Map<String, Object> map) {
        this.f1792e.a(str, str2, map);
    }

    public void trackServiceQualityEvent(ServiceQualityEvent serviceQualityEvent) {
        this.f1792e.a(serviceQualityEvent);
    }

    public void userProfileIncrement(Map<String, ? extends Number> map) {
        this.f1792e.b(map);
    }

    public void adTrack(String str, Map<String, Object> map, List<String> list) {
        this.f1792e.a(str, map, list);
    }

    public void login(String str, UserIdType userIdType, Map<String, Object> map) {
        login(str, userIdType, map, false);
    }

    public void logout(Map<String, Object> map, boolean z2) {
        this.f1792e.a(map, z2);
    }

    public void setUserProfile(String str, Object obj) {
        this.f1792e.a(str, obj);
    }

    public void track(String str, List<String> list, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("exp_id", a.a(",", list));
        this.f1792e.a(str, (Map<String, Object>) map2);
    }

    public void userProfileIncrement(String str, Number number) {
        this.f1792e.a(str, number);
    }
}
