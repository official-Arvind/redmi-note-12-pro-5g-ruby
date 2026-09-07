package com.xiaomi.joyose.gameInfo;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1109a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f1110b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1111c = -1;

    public void a() {
        this.f1109a = "";
        this.f1110b = new HashMap();
        this.f1111c = -1;
    }

    public Map<String, String> b() {
        return this.f1110b;
    }

    public String c() {
        return this.f1109a;
    }

    public int d() {
        return this.f1111c;
    }

    public void e(String str) {
        this.f1109a = str;
    }

    public void f(int i2) {
        this.f1111c = i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.f1110b.entrySet()) {
            sb.append("Key: ");
            sb.append(entry.getKey());
            sb.append(", Value: ");
            sb.append(entry.getValue());
            sb.append("\n");
        }
        return "GameInfoBean{packageName='" + this.f1109a + "', gameInfoMap=" + sb.toString() + ", pid=" + this.f1111c + '}';
    }
}
