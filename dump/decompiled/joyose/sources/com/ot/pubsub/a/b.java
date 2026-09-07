package com.ot.pubsub.a;

import com.ot.pubsub.Configuration;
import com.ot.pubsub.PubSubTrack;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f316a = "B";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f317b = "H";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f318c = "EventDataBuilder";

    public static String a(String str, JSONObject jSONObject, Configuration configuration, PubSubTrack.IEventHook iEventHook, JSONObject jSONObject2, com.ot.pubsub.util.q qVar) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("H", com.ot.pubsub.h.a.a(str, configuration, iEventHook, qVar));
        jSONObject3.put("B", com.ot.pubsub.util.m.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }
}
