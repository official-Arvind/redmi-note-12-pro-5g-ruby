package com.xiaomi.joyose.smartop.gamebooster.scenerecognize;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<Integer> f1522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f1523c;

    public d(String str, List<Integer> list, Long l2) {
        this.f1521a = str;
        this.f1522b = list;
        this.f1523c = l2;
    }

    public String toString() {
        return "ScenePhashInfo{mSceneName='" + this.f1521a + "', mSubImgPos=" + this.f1522b + ", mHash=" + this.f1523c + '}';
    }
}
