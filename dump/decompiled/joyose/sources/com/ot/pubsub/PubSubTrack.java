package com.ot.pubsub;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ot.pubsub.a.d;
import com.ot.pubsub.b.o;
import com.ot.pubsub.g.i;
import com.ot.pubsub.util.b;
import com.ot.pubsub.util.e;
import com.ot.pubsub.util.j;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class PubSubTrack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f282a = "PubSubAnalytics";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile PubSubTrack f283b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f284c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f286e;

    public interface ICommonPropertyProvider {
        Map<String, Object> getDynamicProperty(String str);
    }

    public interface IEventHook {
        boolean isCustomDauEvent(String str);

        boolean isRecommendEvent(String str);
    }

    public enum NetType {
        NOT_CONNECTED("NONE"),
        MOBILE_2G("2G"),
        MOBILE_3G("3G"),
        MOBILE_4G("4G"),
        MOBILE_5G("5G"),
        WIFI("WIFI"),
        ETHERNET("ETHERNET"),
        UNKNOWN("UNKNOWN");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f289a;

        NetType(String str) {
            this.f289a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f289a;
        }
    }

    private PubSubTrack(Context context, Configuration configuration) {
        this.f285d = configuration;
        o.a().a(configuration);
        b.a(context.getApplicationContext());
        this.f286e = new d(context, configuration);
    }

    private static void a(Context context) {
        if (context == null) {
            throw new IllegalStateException("context is null!");
        }
        b.a(context.getApplicationContext());
    }

    public static PubSubTrack createInstance(Context context, Configuration configuration) {
        if (configuration == null || TextUtils.isEmpty(configuration.getProjectId()) || TextUtils.isEmpty(configuration.getPrivateKeyId())) {
            if (j.f800a) {
                throw new IllegalStateException("PubSubAnalytics init error Configuration , ProjectId , PrivateKeyId can't null !!!");
            }
            Log.e(f282a, "PubSubAnalytics init error ,Configuration , ProjectId , PrivateKeyId can't null !!!");
        }
        return new PubSubTrack(context, configuration);
    }

    public static boolean isDisable() {
        return f284c;
    }

    public static void setAccessNetworkEnable(Context context, final boolean z2) {
        a(context);
        e.a(new Runnable() { // from class: com.ot.pubsub.PubSubTrack.1
            @Override // java.lang.Runnable
            public void run() {
                i.a(z2);
            }
        });
    }

    public static void setDebugMode(boolean z2) {
        j.a(z2);
    }

    public static void setDisable(boolean z2) {
        f284c = z2;
    }

    public static void setTestMode(boolean z2) {
        j.b(z2);
    }

    public void clearCommonProperty() {
        this.f286e.a();
    }

    public String getInstanceId() {
        return this.f286e.b();
    }

    @Deprecated
    public void publish(String str, String str2) {
        publish(str, str2, new HashMap());
    }

    public void removeCommonProperty(String str) {
        this.f286e.a(str);
    }

    public void setCommonProperty(Map<String, Object> map) {
        this.f286e.a(map);
    }

    public void setCustomPrivacyPolicyAccepted(boolean z2) {
        this.f286e.a(z2);
    }

    public void setDynamicCommonProperty(ICommonPropertyProvider iCommonPropertyProvider) {
        this.f286e.a(iCommonPropertyProvider);
    }

    public void setEventHook(IEventHook iEventHook) {
        this.f286e.a(iEventHook);
    }

    public void setInstanceId(String str) {
        this.f286e.b(str);
    }

    public void setUploadInterval(int i2) {
        this.f286e.a(i2);
    }

    public void track(String str, String str2, Map<String, Object> map) {
        track(str, str2, map, new HashMap());
    }

    @Deprecated
    public void publish(String str, String str2, Map<String, String> map) {
        Configuration configuration = this.f285d;
        if (configuration == null || this.f286e == null || TextUtils.isEmpty(configuration.getProjectId()) || TextUtils.isEmpty(this.f285d.getPrivateKeyId()) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || isDisable()) {
            j.a(f282a, "The Configuration or ProjectId or PrivateKeyId or Topic or data is empty, skip it!");
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        this.f286e.a(this.f285d.getProjectId(), str, str2, map, this.f285d.isNeedGzipAndEncrypt());
    }

    public void track(String str, String str2, Map<String, Object> map, Map<String, String> map2) {
        Configuration configuration = this.f285d;
        if (configuration == null || this.f286e == null || TextUtils.isEmpty(configuration.getAppId()) || TextUtils.isEmpty(this.f285d.getProjectId()) || TextUtils.isEmpty(this.f285d.getPrivateKeyId()) || TextUtils.isEmpty(str) || isDisable()) {
            j.a(f282a, "The Configuration or ProjectId or PrivateKeyId or AppId or Topic or data is empty, skip it!");
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, Object> map3 = map;
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        this.f286e.a(this.f285d.getProjectId(), str, str2, map3, map2);
    }
}
