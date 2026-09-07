package com.xiaomi.onetrack.g;

import android.text.TextUtils;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.d.d;
import com.xiaomi.onetrack.d.f;
import com.xiaomi.onetrack.util.n;
import com.xiaomi.onetrack.util.q;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2418a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2419b = 15000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2420c = "OT_SID";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f2421d = "OT_ts";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2422e = "OT_net";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f2423f = "OT_sender";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f2424g = "OT_protocol";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f2425h = "Connection";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f2426i = "HttpUtil";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f2427j = "GET";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2428k = "POST";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2429l = "&";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f2430m = "=";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f2431n = "UTF-8";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f2432o = "miui_sdkconfig_jafej!@#)(*e@!#";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f2433p = 3;

    private b() {
    }

    public static String a(String str, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        InputStream inputStream;
        q.a(f2426i, "doPost url=" + str + ", len=" + bArr.length);
        InputStream inputStream2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod(f2428k);
                a(httpURLConnection);
                httpURLConnection.setRequestProperty("Content-Type", "application/octet-stream");
                httpURLConnection.setRequestProperty(f2420c, f.a().b()[1]);
                httpURLConnection.setRequestProperty(f2421d, Long.toString(System.currentTimeMillis()));
                httpURLConnection.setRequestProperty(f2422e, c.a(com.xiaomi.onetrack.f.a.b()).toString());
                httpURLConnection.setRequestProperty(f2423f, com.xiaomi.onetrack.f.a.e());
                httpURLConnection.setRequestProperty(f2424g, "3.0");
                outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bArr, 0, bArr.length);
                    outputStream.flush();
                    int responseCode = httpURLConnection.getResponseCode();
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        try {
                            byte[] bArrB = n.b(inputStream);
                            q.a(f2426i, String.format("HttpUtils POST 上传成功 url: %s, code: %s", str, Integer.valueOf(responseCode)));
                            String str2 = new String(bArrB, f2431n);
                            n.a(inputStream);
                            n.a(outputStream);
                            n.a(httpURLConnection);
                            return str2;
                        } catch (IOException e2) {
                            e = e2;
                            q.b(f2426i, String.format("HttpUtils POST 上传失败, url: %s, error: %s", str, e.getMessage()));
                            n.a(inputStream);
                            n.a(outputStream);
                            n.a(httpURLConnection);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        n.a(inputStream2);
                        n.a(outputStream);
                        n.a(httpURLConnection);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    n.a(inputStream2);
                    n.a(outputStream);
                    n.a(httpURLConnection);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                outputStream = null;
                inputStream = outputStream;
                q.b(f2426i, String.format("HttpUtils POST 上传失败, url: %s, error: %s", str, e.getMessage()));
                n.a(inputStream);
                n.a(outputStream);
                n.a(httpURLConnection);
                return null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
            }
        } catch (IOException e5) {
            e = e5;
            httpURLConnection = null;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
            outputStream = null;
        }
    }

    public static String b(String str, Map<String, String> map) {
        return b(str, map, true);
    }

    public static String b(String str, Map<String, String> map, boolean z2) {
        return a(f2428k, str, map, z2);
    }

    public static boolean b(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            q.a(f2426i, "doGetAdMonitor dbUrl is null");
            return true;
        }
        HttpURLConnection httpURLConnection = null;
        int i2 = 0;
        int i3 = 0;
        while (i2 < 3) {
            try {
                try {
                    try {
                        if (i3 / 100 == 3) {
                            i2++;
                            str = httpURLConnection.getHeaderField("Location");
                            q.a(f2426i, "redirect url is:" + str);
                        }
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                        try {
                            httpURLConnection2.setInstanceFollowRedirects(false);
                            httpURLConnection2.setRequestMethod(f2427j);
                            httpURLConnection2.setConnectTimeout(10000);
                            httpURLConnection2.setReadTimeout(15000);
                            int responseCode = httpURLConnection2.getResponseCode();
                            q.a(f2426i, "AdMonitor get 请求url:" + str + "_ResponseCode：" + responseCode);
                            if (responseCode / 100 != 5 && responseCode / 100 != 3) {
                                try {
                                    n.a(httpURLConnection2);
                                } catch (Exception unused) {
                                }
                                return true;
                            }
                            if (responseCode / 100 != 3) {
                                n.a(httpURLConnection2);
                                return false;
                            }
                            i3 = responseCode;
                            httpURLConnection = httpURLConnection2;
                        } catch (ProtocolException e2) {
                            e = e2;
                            httpURLConnection = httpURLConnection2;
                            if (TextUtils.isEmpty(e.getMessage()) && e.getMessage().contains("200 OK")) {
                                q.a(f2426i, "response code is 200, bug status line is invalid.");
                                try {
                                    n.a(httpURLConnection);
                                } catch (Exception unused2) {
                                }
                                return true;
                            }
                            n.a(httpURLConnection);
                        } catch (Exception e3) {
                            e = e3;
                            httpURLConnection = httpURLConnection2;
                            q.b(f2426i, "HttpUtils doGetAdMonitor 上传异常:" + e.getMessage());
                            n.a(httpURLConnection);
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection = httpURLConnection2;
                            try {
                                n.a(httpURLConnection);
                            } catch (Exception unused3) {
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (ProtocolException e4) {
                    e = e4;
                } catch (Exception e5) {
                    e = e5;
                }
            } catch (Exception unused4) {
            }
        }
        q.a(f2426i, "redirectCount >= 3, return true");
        try {
            n.a(httpURLConnection);
        } catch (Exception unused5) {
        }
        return true;
    }

    private static void a(HttpURLConnection httpURLConnection) {
        OneTrack.HttpRequestProperty httpReqPropConnection;
        if (httpURLConnection == null || (httpReqPropConnection = OneTrack.getHttpReqPropConnection()) == null) {
            return;
        }
        try {
            q.a(f2426i, String.format("setCustomRequestProperty->connection: %s", httpReqPropConnection.getType()));
            httpURLConnection.setRequestProperty(f2425h, httpReqPropConnection.getType());
        } catch (Exception e2) {
            q.b(f2426i, "setCustomRequestProperty error: " + e2.getMessage());
        }
    }

    public static String a(String str) {
        return a(str, null, false);
    }

    public static String a(String str, Map<String, String> map) {
        return a(str, map, true);
    }

    public static String a(String str, Map<String, String> map, boolean z2) {
        return a(f2427j, str, map, z2);
    }

    private static String a(String str, String str2, Map<String, String> map, boolean z2) throws Throwable {
        String strA;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        String str3;
        InputStream inputStream2 = null;
        if (map == null) {
            strA = null;
        } else {
            try {
                strA = a(map, z2);
            } catch (Exception e2) {
                e = e2;
                outputStream = null;
                httpURLConnection = null;
                inputStream = null;
                q.b(f2426i, "HttpUtils POST 上传异常", e);
                n.a(inputStream);
                n.a(outputStream);
                n.a(httpURLConnection);
                return null;
            } catch (Throwable th) {
                th = th;
                outputStream = null;
                httpURLConnection = null;
                n.a(inputStream2);
                n.a(outputStream);
                n.a(httpURLConnection);
                throw th;
            }
        }
        if (!f2427j.equals(str) || strA == null) {
            str3 = str2;
        } else {
            str3 = str2 + "? " + strA;
        }
        httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
        try {
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(15000);
            a(httpURLConnection);
            try {
                try {
                    if (f2427j.equals(str)) {
                        httpURLConnection.setRequestMethod(f2427j);
                    } else {
                        if (f2428k.equals(str) && strA != null) {
                            httpURLConnection.setRequestMethod(f2428k);
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpURLConnection.setDoOutput(true);
                            byte[] bytes = strA.getBytes(f2431n);
                            outputStream = httpURLConnection.getOutputStream();
                            try {
                                outputStream.write(bytes, 0, bytes.length);
                                outputStream.flush();
                            } catch (Exception e3) {
                                e = e3;
                                inputStream = null;
                                q.b(f2426i, "HttpUtils POST 上传异常", e);
                                n.a(inputStream);
                                n.a(outputStream);
                                n.a(httpURLConnection);
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                n.a(inputStream2);
                                n.a(outputStream);
                                n.a(httpURLConnection);
                                throw th;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        inputStream = httpURLConnection.getInputStream();
                        byte[] bArrB = n.b(inputStream);
                        q.a(f2426i, String.format("HttpUtils POST 上传成功 url: %s, code: %s", str2, Integer.valueOf(responseCode)));
                        String str4 = new String(bArrB, f2431n);
                        n.a(inputStream);
                        n.a(outputStream);
                        n.a(httpURLConnection);
                        return str4;
                    }
                    byte[] bArrB2 = n.b(inputStream);
                    q.a(f2426i, String.format("HttpUtils POST 上传成功 url: %s, code: %s", str2, Integer.valueOf(responseCode)));
                    String str5 = new String(bArrB2, f2431n);
                    n.a(inputStream);
                    n.a(outputStream);
                    n.a(httpURLConnection);
                    return str5;
                } catch (Exception e4) {
                    e = e4;
                    q.b(f2426i, "HttpUtils POST 上传异常", e);
                    n.a(inputStream);
                    n.a(outputStream);
                    n.a(httpURLConnection);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStream;
                n.a(inputStream2);
                n.a(outputStream);
                n.a(httpURLConnection);
                throw th;
            }
            outputStream = null;
            int responseCode2 = httpURLConnection.getResponseCode();
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception e5) {
            e = e5;
            outputStream = null;
            inputStream = null;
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
                        sb.append(f2429l);
                    }
                    sb.append(URLEncoder.encode(entry.getKey(), f2431n));
                    sb.append(f2430m);
                    sb.append(URLEncoder.encode(entry.getValue() == null ? "null" : entry.getValue(), f2431n));
                }
            } catch (UnsupportedEncodingException unused) {
                q.b(f2426i, "format params failed");
            }
        }
        if (z2) {
            String strA = a(map);
            if (sb.length() > 0) {
                sb.append(f2429l);
            }
            sb.append(URLEncoder.encode("sign", f2431n));
            sb.append(f2430m);
            sb.append(URLEncoder.encode(strA, f2431n));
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
        sb.append(f2432o);
        return d.c(sb.toString());
    }
}
