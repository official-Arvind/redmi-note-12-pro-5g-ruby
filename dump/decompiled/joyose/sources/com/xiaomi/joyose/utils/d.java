package com.xiaomi.joyose.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static JsonObject a(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen == null) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Exception unused) {
                    }
                }
                return null;
            }
            try {
                inputStreamReader = new InputStreamReader(inputStreamOpen);
                try {
                    JsonObject asJsonObject = new JsonParser().parse(inputStreamReader).getAsJsonObject();
                    try {
                        inputStreamReader.close();
                    } catch (Exception unused2) {
                    }
                    try {
                        inputStreamOpen.close();
                    } catch (Exception unused3) {
                    }
                    return asJsonObject;
                } catch (Exception unused4) {
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (Exception unused5) {
                        }
                    }
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Exception unused6) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    inputStreamReader2 = inputStreamReader;
                    if (inputStreamReader2 != null) {
                        try {
                            inputStreamReader2.close();
                        } catch (Exception unused7) {
                        }
                    }
                    if (inputStreamOpen == null) {
                        throw th;
                    }
                    try {
                        inputStreamOpen.close();
                        throw th;
                    } catch (Exception unused8) {
                        throw th;
                    }
                }
            } catch (Exception unused9) {
                inputStreamReader = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused10) {
            inputStreamOpen = null;
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpen = null;
        }
    }
}
