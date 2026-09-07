package com.ot.pubsub.i.a;

import android.text.TextUtils;
import com.ot.pubsub.c.d;
import com.ot.pubsub.util.i;
import com.ot.pubsub.util.j;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f703a = 30000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f704b = 60000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f705c = 30000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f706d = 60000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f707e = "HttpUtil";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f708f = "UTF-8";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f709g = "&";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f710h = "=";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f711i = "miui_sdkconfig_jafej!@#)(*e@!#";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f712j = "POST";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f713k = "GET";

    private b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.io.OutputStream] */
    public static com.ot.pubsub.i.a a(String str, String str2, String str3) throws Throwable {
        HttpURLConnection httpURLConnection;
        ?? outputStream;
        InputStream inputStream;
        ?? r1;
        InputStream inputStream2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setRequestMethod(f712j);
                httpURLConnection.setRequestProperty("accept", "*/*");
                httpURLConnection.setRequestProperty("connection", "Keep-Alive");
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                httpURLConnection.setRequestProperty("Authorization", str3);
                httpURLConnection.setDoOutput(true);
                byte[] bytes = str2.getBytes(f708f);
                outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bytes, 0, bytes.length);
                    outputStream.flush();
                    int responseCode = httpURLConnection.getResponseCode();
                    com.ot.pubsub.i.a aVar = new com.ot.pubsub.i.a();
                    aVar.f694d = responseCode;
                    InputStream errorStream = responseCode != 200 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                    try {
                        aVar.a(new String(i.c(errorStream), f708f));
                        if (aVar.f694d == 200) {
                            j.a(f707e, "POST 成功 publishResponse:" + aVar.toString());
                        } else {
                            j.b(f707e, "POST 失败 publishResponse:" + aVar.toString());
                        }
                        i.a(errorStream);
                        i.a((OutputStream) outputStream);
                        i.a(httpURLConnection);
                        return aVar;
                    } catch (Exception e2) {
                        inputStream = errorStream;
                        e = e2;
                        r1 = outputStream;
                        try {
                            j.b(f707e, "HttpUtils POST 上传异常", e.getMessage());
                            i.a(inputStream);
                            i.a((OutputStream) r1);
                            i.a(httpURLConnection);
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            inputStream2 = inputStream;
                            outputStream = r1;
                            i.a(inputStream2);
                            i.a((OutputStream) outputStream);
                            i.a(httpURLConnection);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        inputStream2 = errorStream;
                        th = th2;
                        i.a(inputStream2);
                        i.a((OutputStream) outputStream);
                        i.a(httpURLConnection);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    r1 = outputStream;
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e4) {
                e = e4;
                inputStream = null;
                r1 = inputStream;
                j.b(f707e, "HttpUtils POST 上传异常", e.getMessage());
                i.a(inputStream);
                i.a((OutputStream) r1);
                i.a(httpURLConnection);
                return null;
            } catch (Throwable th4) {
                th = th4;
                outputStream = 0;
            }
        } catch (Exception e5) {
            e = e5;
            httpURLConnection = null;
            inputStream = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
            outputStream = 0;
        }
    }

    public static String a(String str, String str2, Map<String, String> map) throws Throwable {
        String strA;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        InputStream inputStream;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        InputStream inputStream2 = null;
        if (map == null) {
            strA = null;
        } else {
            try {
                strA = a(map, true);
            } catch (Exception e2) {
                e = e2;
                inputStream = null;
                httpURLConnection = null;
                outputStream = null;
                j.b(f707e, "HttpUtils POST 上传异常", e);
                i.a(inputStream);
                i.a(outputStream);
                i.a(httpURLConnection);
                return null;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = null;
                outputStream = null;
                i.a(inputStream2);
                i.a(outputStream);
                i.a(httpURLConnection);
                throw th;
            }
        }
        httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
        try {
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setRequestMethod(f712j);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Authorization", "Bearer " + str);
            httpURLConnection.setDoOutput(true);
            byte[] bytes = strA.getBytes(f708f);
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bytes, 0, bytes.length);
                outputStream.flush();
                int responseCode = httpURLConnection.getResponseCode();
                j.a(f707e, "postGetToken responseData statusCode:" + responseCode);
                inputStream = httpURLConnection.getInputStream();
                try {
                    try {
                        String str3 = new String(i.c(inputStream), f708f);
                        i.a(inputStream);
                        i.a(outputStream);
                        i.a(httpURLConnection);
                        return str3;
                    } catch (Exception e3) {
                        e = e3;
                        j.b(f707e, "HttpUtils POST 上传异常", e);
                        i.a(inputStream);
                        i.a(outputStream);
                        i.a(httpURLConnection);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    i.a(inputStream2);
                    i.a(outputStream);
                    i.a(httpURLConnection);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                inputStream = null;
            } catch (Throwable th3) {
                th = th3;
                i.a(inputStream2);
                i.a(outputStream);
                i.a(httpURLConnection);
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            inputStream = null;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            outputStream = null;
        }
    }

    public static String a(String str, Map<String, String> map, boolean z2) {
        return a(f712j, str, map, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    private static String a(String str, String str2, Map<String, String> map, boolean z2) throws Throwable {
        String strA;
        InputStream inputStream;
        String str3;
        ?? r2 = 0;
        r2 = 0;
        r2 = 0;
        try {
            if (map == 0) {
                strA = null;
            } else {
                try {
                    strA = a(map, z2);
                } catch (Exception e2) {
                    e = e2;
                    map = 0;
                    z2 = 0;
                    inputStream = null;
                    j.b(f707e, "HttpUtils POST 上传异常", e);
                    i.a(inputStream);
                    i.a((OutputStream) map);
                    i.a((HttpURLConnection) z2);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    map = 0;
                    z2 = 0;
                    i.a((InputStream) r2);
                    i.a((OutputStream) map);
                    i.a((HttpURLConnection) z2);
                    throw th;
                }
            }
            if (!f713k.equals(str) || strA == null) {
                str3 = str2;
            } else {
                str3 = str2 + "? " + strA;
            }
            z2 = (HttpURLConnection) new URL(str3).openConnection();
            try {
                z2.setConnectTimeout(30000);
                z2.setReadTimeout(30000);
                try {
                    if (f713k.equals(str)) {
                        z2.setRequestMethod(f713k);
                    } else {
                        if (f712j.equals(str) && strA != null) {
                            z2.setRequestMethod(f712j);
                            z2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            z2.setDoOutput(true);
                            byte[] bytes = strA.getBytes(f708f);
                            map = z2.getOutputStream();
                            try {
                                map.write(bytes, 0, bytes.length);
                                map.flush();
                                map = map;
                            } catch (Exception e3) {
                                e = e3;
                                inputStream = null;
                                j.b(f707e, "HttpUtils POST 上传异常", e);
                                i.a(inputStream);
                                i.a((OutputStream) map);
                                i.a((HttpURLConnection) z2);
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                i.a((InputStream) r2);
                                i.a((OutputStream) map);
                                i.a((HttpURLConnection) z2);
                                throw th;
                            }
                        }
                        int responseCode = z2.getResponseCode();
                        inputStream = z2.getInputStream();
                        byte[] bArrC = i.c(inputStream);
                        j.a(f707e, String.format("HttpUtils POST 上传成功 url: %s, code: %s", str2, Integer.valueOf(responseCode)));
                        String str4 = new String(bArrC, f708f);
                        i.a(inputStream);
                        i.a((OutputStream) map);
                        i.a((HttpURLConnection) z2);
                        return str4;
                    }
                    byte[] bArrC2 = i.c(inputStream);
                    j.a(f707e, String.format("HttpUtils POST 上传成功 url: %s, code: %s", str2, Integer.valueOf(responseCode)));
                    String str5 = new String(bArrC2, f708f);
                    i.a(inputStream);
                    i.a((OutputStream) map);
                    i.a((HttpURLConnection) z2);
                    return str5;
                } catch (Exception e4) {
                    e = e4;
                    j.b(f707e, "HttpUtils POST 上传异常", e);
                    i.a(inputStream);
                    i.a((OutputStream) map);
                    i.a((HttpURLConnection) z2);
                    return null;
                }
                map = 0;
                int responseCode2 = z2.getResponseCode();
                inputStream = z2.getInputStream();
            } catch (Exception e5) {
                e = e5;
                map = 0;
                inputStream = null;
            } catch (Throwable th3) {
                th = th3;
                map = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            r2 = f712j;
        }
    }

    private static String a(Map<String, String> map, boolean z2) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    if (sb.length() > 0) {
                        sb.append(f709g);
                    }
                    sb.append(URLEncoder.encode(entry.getKey(), f708f));
                    sb.append(f710h);
                    sb.append(URLEncoder.encode(entry.getValue() == null ? "null" : entry.getValue(), f708f));
                }
            } catch (UnsupportedEncodingException unused) {
                j.b(f707e, "format params failed");
            }
        }
        if (z2) {
            String strA = a(map);
            if (sb.length() > 0) {
                sb.append(f709g);
            }
            sb.append(URLEncoder.encode("sign", f708f));
            sb.append(f710h);
            sb.append(URLEncoder.encode(strA, f708f));
        }
        return sb.toString();
    }

    public static String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            ArrayList<String> arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList);
            for (String str : arrayList) {
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    sb.append(map.get(str));
                }
            }
        }
        sb.append(f711i);
        return d.c(sb.toString());
    }
}
