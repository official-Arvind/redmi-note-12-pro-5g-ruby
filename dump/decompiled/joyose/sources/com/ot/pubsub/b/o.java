package com.ot.pubsub.b;

import android.text.TextUtils;
import com.ot.pubsub.Configuration;
import com.ot.pubsub.util.t;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f448a = "ConfigEntityManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile o f449c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, Configuration> f450b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f451d = "project_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f452e = "private_key_id";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f453f = "app_id";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f454g = "international";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f455h = "region";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f456i = "override_miui_region_setting";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f457j = "need_gzip_and_encrypt";

    private o() {
    }

    public static o a() {
        if (f449c == null) {
            synchronized (o.class) {
                if (f449c == null) {
                    f449c = new o();
                }
            }
        }
        return f449c;
    }

    private Configuration b(String str) {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strC = t.c();
            if (TextUtils.isEmpty(strC) || (jSONObjectOptJSONObject = new JSONObject(com.ot.pubsub.c.a.c(strC, com.ot.pubsub.c.a.f461a)).optJSONObject(str)) == null) {
                return null;
            }
            return new Configuration.Builder().setAppId(jSONObjectOptJSONObject.optString(this.f453f)).setProjectId(jSONObjectOptJSONObject.optString(this.f451d)).setPrivateKeyId(jSONObjectOptJSONObject.optString(this.f452e)).setInternational(jSONObjectOptJSONObject.optBoolean(this.f454g)).setRegion(jSONObjectOptJSONObject.optString(this.f455h)).setOverrideMiuiRegionSetting(jSONObjectOptJSONObject.optBoolean(this.f456i)).setNeedGzipAndEncrypt(jSONObjectOptJSONObject.optBoolean(this.f457j)).build();
        } catch (Exception unused) {
            return null;
        }
    }

    public Configuration a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Configuration configuration = this.f450b.get(str);
        return configuration == null ? b(str) : configuration;
    }

    public void a(Configuration configuration) {
        if (configuration == null || TextUtils.isEmpty(configuration.getProjectId())) {
            return;
        }
        this.f450b.put(configuration.getProjectId(), configuration);
        a(configuration.getProjectId(), configuration);
    }

    private void a(String str, Configuration configuration) {
        try {
            if (!TextUtils.isEmpty(str) && configuration != null) {
                com.ot.pubsub.util.e.a(new p(this, configuration, str));
            }
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f448a, "putProjectIdConfigBySP Exception:" + e2.getMessage());
        }
    }

    public JSONObject b(Configuration configuration) {
        if (configuration == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.f453f, configuration.getAppId());
            jSONObject.put(this.f451d, configuration.getProjectId());
            jSONObject.put(this.f452e, configuration.getPrivateKeyId());
            jSONObject.put(this.f454g, configuration.isInternational());
            jSONObject.put(this.f455h, configuration.getRegion());
            jSONObject.put(this.f456i, configuration.isOverrideMiuiRegionSetting());
            jSONObject.put(this.f457j, configuration.isNeedGzipAndEncrypt());
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
