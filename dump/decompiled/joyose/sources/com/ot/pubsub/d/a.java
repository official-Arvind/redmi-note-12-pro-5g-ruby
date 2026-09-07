package com.ot.pubsub.d;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, String> f495d;

    public a(long j2, String str, String str2, Map<String, String> map) {
        this.f492a = j2;
        this.f493b = str;
        this.f494c = str2;
        this.f495d = map;
    }

    public boolean a() {
        return (TextUtils.isEmpty(this.f493b) || TextUtils.isEmpty(this.f494c)) ? false : true;
    }

    public long b() {
        return this.f492a;
    }

    public String c() {
        return this.f493b;
    }

    public String d() {
        return this.f494c;
    }

    public Map<String, String> e() {
        return this.f495d;
    }

    public String toString() {
        return "Message{mId=" + this.f492a + ", mTopic='" + this.f493b + "', mData='" + this.f494c + "', mAttributes=" + this.f495d + '}';
    }

    public void a(long j2) {
        this.f492a = j2;
    }

    public void b(String str) {
        this.f494c = str;
    }

    public void a(String str) {
        this.f493b = str;
    }

    public void a(Map<String, String> map) {
        this.f495d = map;
    }
}
