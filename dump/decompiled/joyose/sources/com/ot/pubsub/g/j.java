package com.ot.pubsub.g;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Map f613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ boolean f614f;

    j(String str, String str2, String str3, String str4, Map map, boolean z2) {
        this.f609a = str;
        this.f610b = str2;
        this.f611c = str3;
        this.f612d = str4;
        this.f613e = map;
        this.f614f = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        i.c(this.f609a, this.f610b, this.f611c, this.f612d, this.f613e, this.f614f);
        com.ot.pubsub.util.j.a("NetworkAccessManager", "save data successfully");
    }
}
