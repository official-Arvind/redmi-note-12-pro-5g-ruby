package com.ot.pubsub.i;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f691a = 200;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f692b = 401;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f693c = 404;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f697g;

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f694d == 200) {
                this.f695e = jSONObject.optJSONArray("messageIds");
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                this.f696f = jSONObjectOptJSONObject.optString("message");
                this.f697g = jSONObjectOptJSONObject.optString("status");
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "PublishResponse{code=" + this.f694d + ", messageIds=" + this.f695e + ", message='" + this.f696f + "', status='" + this.f697g + "'}";
    }
}
