package com.xiaomi.joyose.utils;

import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final String a(String str) {
        return new String(Base64.decode(str, 0));
    }

    public static final String b(String str) {
        return Base64.encodeToString(str.getBytes(), 2);
    }
}
