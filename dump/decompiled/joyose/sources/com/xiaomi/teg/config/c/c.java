package com.xiaomi.teg.config.c;

import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.teg.config.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2788a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2789b = 15000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2790c = "GET";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2791d = "POST";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2792e = "&";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2793f = "=";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2794g = "UTF-8";

    private c() {
    }

    public static String a(String str) {
        return a(str, null, false);
    }

    public static String b(String str, Map<String, String> map) {
        return b(str, map, true);
    }

    public static String a(String str, Map<String, String> map) {
        return a(str, map, true);
    }

    public static String b(String str, Map<String, String> map, boolean z2) {
        return a(f2791d, str, map, z2);
    }

    public static String a(String str, Map<String, String> map, boolean z2) {
        return a(f2790c, str, map, z2);
    }

    private static String a(String str, String str2, Map<String, String> map, boolean z2) throws Throwable {
        String strA;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        InputStream inputStream;
        String str3;
        InputStream inputStream2 = null;
        if (map == null) {
            strA = null;
        } else {
            try {
                strA = a(map, z2);
            } catch (IOException e2) {
                e = e2;
                httpURLConnection = null;
                outputStream = null;
                inputStream = outputStream;
                e.e(String.format("HttpUtil %s failed, url: %s, error: %s", str, str2, e.getMessage()));
                d.a(inputStream);
                d.a(outputStream);
                d.a(httpURLConnection);
                return null;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = null;
                outputStream = null;
                d.a(inputStream2);
                d.a(outputStream);
                d.a(httpURLConnection);
                throw th;
            }
        }
        if (!f2790c.equals(str) || strA == null) {
            str3 = str2;
        } else {
            str3 = str2 + "? " + strA;
        }
        httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
        try {
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(15000);
            try {
                try {
                    if (f2790c.equals(str)) {
                        httpURLConnection.setRequestMethod(f2790c);
                    } else {
                        if (f2791d.equals(str) && strA != null) {
                            httpURLConnection.setRequestMethod(f2791d);
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpURLConnection.setDoOutput(true);
                            byte[] bytes = strA.getBytes(f2794g);
                            outputStream = httpURLConnection.getOutputStream();
                            try {
                                outputStream.write(bytes, 0, bytes.length);
                                outputStream.flush();
                            } catch (IOException e3) {
                                e = e3;
                                inputStream = null;
                                e.e(String.format("HttpUtil %s failed, url: %s, error: %s", str, str2, e.getMessage()));
                                d.a(inputStream);
                                d.a(outputStream);
                                d.a(httpURLConnection);
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                d.a(inputStream2);
                                d.a(outputStream);
                                d.a(httpURLConnection);
                                throw th;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        inputStream = httpURLConnection.getInputStream();
                        byte[] bArrB = d.b(inputStream);
                        e.b(String.format("HttpUtil %s succeed url: %s, code: %s", str, str2, Integer.valueOf(responseCode)));
                        String str4 = new String(bArrB, f2794g);
                        d.a(inputStream);
                        d.a(outputStream);
                        d.a(httpURLConnection);
                        return str4;
                    }
                    byte[] bArrB2 = d.b(inputStream);
                    e.b(String.format("HttpUtil %s succeed url: %s, code: %s", str, str2, Integer.valueOf(responseCode)));
                    String str5 = new String(bArrB2, f2794g);
                    d.a(inputStream);
                    d.a(outputStream);
                    d.a(httpURLConnection);
                    return str5;
                } catch (IOException e4) {
                    e = e4;
                    e.e(String.format("HttpUtil %s failed, url: %s, error: %s", str, str2, e.getMessage()));
                    d.a(inputStream);
                    d.a(outputStream);
                    d.a(httpURLConnection);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStream;
                d.a(inputStream2);
                d.a(outputStream);
                d.a(httpURLConnection);
                throw th;
            }
            outputStream = null;
            int responseCode2 = httpURLConnection.getResponseCode();
            inputStream = httpURLConnection.getInputStream();
        } catch (IOException e5) {
            e = e5;
            outputStream = null;
            inputStream = outputStream;
            e.e(String.format("HttpUtil %s failed, url: %s, error: %s", str, str2, e.getMessage()));
            d.a(inputStream);
            d.a(outputStream);
            d.a(httpURLConnection);
            return null;
        } catch (Throwable th4) {
            th = th4;
            outputStream = null;
        }
    }

    private static String a(Map<String, String> map, boolean z2) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    if (sb.length() > 0) {
                        sb.append(f2792e);
                    }
                    sb.append(URLEncoder.encode(entry.getKey(), f2794g));
                    sb.append(f2793f);
                    sb.append(URLEncoder.encode(entry.getValue() == null ? "null" : entry.getValue(), f2794g));
                }
            } catch (UnsupportedEncodingException unused) {
                e.e("format params failed");
            }
        }
        if (z2) {
            String strA = a(map);
            if (sb.length() > 0) {
                sb.append(f2792e);
            }
            sb.append(URLEncoder.encode("sign", f2794g));
            sb.append(f2793f);
            sb.append(URLEncoder.encode(strA, f2794g));
        }
        return sb.toString();
    }

    public static String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            ArrayList<String> arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList);
            boolean z2 = true;
            for (String str : arrayList) {
                if (!TextUtils.isEmpty(str)) {
                    if (z2) {
                        z2 = false;
                    } else {
                        sb.append(f2792e);
                    }
                    sb.append(str);
                    sb.append(f2793f);
                    sb.append(map.get(str));
                }
            }
        }
        String packageName = g.a().getPackageName();
        sb.append(f2792e);
        sb.append(packageName);
        return String.format("%1$032X", new BigInteger(1, b.a(Base64.encode(sb.toString().getBytes(), 2))));
    }
}
