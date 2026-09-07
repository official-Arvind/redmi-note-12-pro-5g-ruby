package com.ot.pubsub.d;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f506g;

    public c(long j2, String str, String str2, String str3, Map<String, String> map, int i2, long j3) {
        this.f500a = j2;
        this.f501b = str;
        this.f502c = str2;
        this.f503d = str3;
        this.f504e = map;
        this.f506g = i2;
        this.f505f = j3;
    }

    public boolean a() {
        return (TextUtils.isEmpty(this.f501b) || TextUtils.isEmpty(this.f502c) || TextUtils.isEmpty(this.f503d)) ? false : true;
    }

    public long b() {
        return this.f500a;
    }

    public String c() {
        return this.f501b;
    }

    public String d() {
        return this.f502c;
    }

    public String e() {
        return this.f503d;
    }

    public Map<String, String> f() {
        return this.f504e;
    }

    public long g() {
        return this.f505f;
    }

    public int h() {
        return this.f506g;
    }

    public String toString() {
        return "PSMessage{mId=" + this.f500a + ", mProjectID='" + this.f501b + "', mTopic='" + this.f502c + "', mData='" + this.f503d + "', mAttributes=" + this.f504e + ", mGzipAndEncrypt=" + this.f506g + ", mTimestamp=" + this.f505f + '}';
    }

    public void a(long j2) {
        this.f500a = j2;
    }

    public void b(String str) {
        this.f502c = str;
    }

    public void c(String str) {
        this.f503d = str;
    }

    public void a(String str) {
        this.f501b = str;
    }

    public void b(long j2) {
        this.f505f = this.f505f;
    }

    public void a(Map<String, String> map) {
        this.f504e = map;
    }

    public void a(int i2) {
        this.f506g = i2;
    }
}
