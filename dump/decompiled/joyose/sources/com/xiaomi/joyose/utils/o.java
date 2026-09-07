package com.xiaomi.joyose.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import miui.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class o {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static String a(String str) {
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1897523141:
                if (str.equals("staging")) {
                    b2 = 0;
                }
                break;
            case -919652293:
                if (str.equals("russia")) {
                    b2 = 1;
                }
                break;
            case -765289749:
                if (str.equals("official")) {
                    b2 = 2;
                }
                break;
            case 2064805518:
                if (str.equals("international")) {
                    b2 = 3;
                }
                break;
        }
        String str2 = "kCllm7nTH";
        switch (b2) {
            case 0:
                str2 = "QLiYTc2Z2";
                break;
            case 1:
                str2 = "U0R7cj7G9";
                break;
            case 3:
                str2 = "cS2ri4dKQ";
                break;
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            String strA = Utils.a(str2 + strValueOf);
            sb.append("&r=");
            sb.append(strValueOf);
            sb.append("&t=");
            sb.append(strA);
        }
        return sb.toString();
    }

    public static Map<String, String> b() {
        String str = String.format("%s__%s__%s__%s", Utils.m(), Utils.q(), Utils.k(), Utils.l());
        HashMap map = new HashMap();
        map.put("CCPINF", str);
        return map;
    }

    public static String c(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append("mod-" + Utils.m() + "__");
        sb.append("avs-" + u.a() + "__");
        sb.append("bvs-" + Utils.q() + "__");
        sb.append("mnc-" + Utils.l() + "__");
        sb.append("mcc-" + Utils.k() + "__");
        sb.append("jvs-" + u.b(context) + "__");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rgn-");
        sb2.append(Utils.o());
        sb.append(sb2.toString());
        return sb.toString();
    }

    public static String d(String str) {
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        str.hashCode();
        switch (str) {
            case "staging":
                iArr = e.d.f2845d;
                break;
            case "russia":
                iArr = e.d.f2846e;
                break;
            case "official":
                iArr = e.d.f2843b;
                break;
            case "international":
                iArr = e.d.f2844c;
                break;
            default:
                return null;
        }
        v0.b.d("HttpUtils", "url server: " + str);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("url token: ");
            sb2.append(iArr[i2]);
            sb2.append(" get: ");
            String[] strArr = e.d.f2842a;
            sb2.append(strArr[iArr[i2]]);
            v0.b.a("HttpUtils", sb2.toString());
            sb.append(strArr[iArr[i2]]);
            if (i2 != iArr.length - 1) {
                sb.append(".");
            }
        }
        sb.append("/");
        sb.append("api/profile/getProfile.do?");
        return sb.toString();
    }

    public static String e(Context context, int[] iArr, String str) {
        return f(context, iArr, "joyose", str);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b5 A[Catch: all -> 0x01cf, TRY_LEAVE, TryCatch #8 {all -> 0x01cf, blocks: (B:80:0x01ab, B:82:0x01b5), top: B:122:0x01ab }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.BufferedReader] */
    public static String f(Context context, int[] iArr, String str, String str2) throws Throwable {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        ?? r4;
        InputStream inputStream2;
        String str3;
        ?? r5;
        HttpURLConnection httpURLConnection;
        ?? bufferedReader;
        String str4;
        ?? r6;
        String str5;
        StringBuilder sb = new StringBuilder();
        String string = context.getSharedPreferences("config", 0).getString("server_name", y0.f.b("ro.miui.region", "unknown").equals(com.ot.pubsub.g.l.f617b) ? "russia" : Build.IS_INTERNATIONAL_BUILD ? "international" : "official");
        String strD = d(string);
        HttpURLConnection httpURLConnection2 = null;
        InputStream inputStream3 = null;
        httpURLConnection2 = null;
        if (strD == null) {
            return null;
        }
        sb.append(strD);
        sb.append("uuid=" + h());
        sb.append("&upid=" + g(context));
        sb.append("&regionName=Joyose");
        sb.append("&bucketName=Joyose");
        sb.append("&typeReg=" + c(context));
        sb.append(a(string));
        try {
            URL url = new URL(sb.toString());
            Log.d("HttpUtils", "currUrl : " + url);
            try {
                if (url.getProtocol().toLowerCase().equals("https")) {
                    httpURLConnection = (HttpsURLConnection) url.openConnection();
                    try {
                        Log.i("HttpUtils", "use HTTPS protocol");
                    } catch (Exception e2) {
                        e = e2;
                        str3 = null;
                        inputStreamReader = null;
                        r5 = 0;
                        httpURLConnection2 = httpURLConnection;
                        inputStream2 = null;
                        try {
                            e.printStackTrace();
                            Log.e("HttpUtils", "httpGet", e);
                            if (iArr != null) {
                                iArr[0] = -103;
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (IOException unused) {
                                }
                            }
                            if (inputStreamReader != null) {
                                try {
                                    inputStreamReader.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (r5 != 0) {
                                try {
                                    r5.close();
                                } catch (IOException unused3) {
                                }
                            }
                            return str3;
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStream2;
                            r4 = r5;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused4) {
                                }
                            }
                            if (inputStreamReader != null) {
                                try {
                                    inputStreamReader.close();
                                } catch (IOException unused5) {
                                }
                            }
                            if (r4 != 0) {
                                throw th;
                            }
                            try {
                                r4.close();
                                throw th;
                            } catch (IOException unused6) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                        inputStreamReader = null;
                        bufferedReader = inputStreamReader;
                        httpURLConnection2 = httpURLConnection;
                        r4 = bufferedReader;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (r4 != 0) {
                            throw th;
                        }
                        r4.close();
                        throw th;
                    }
                } else {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                }
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoOutput(false);
                Map<String, String> mapB = b();
                if (mapB != null && mapB.size() > 0) {
                    for (String str6 : mapB.keySet()) {
                        httpURLConnection.addRequestProperty(str6, mapB.get(str6));
                    }
                }
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                Log.i("HttpUtils", "response code is " + responseCode);
                if (responseCode == 200) {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        inputStreamReader = new InputStreamReader(inputStream);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            try {
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    stringBuffer.append(line);
                                }
                                String string2 = stringBuffer.toString();
                                if (iArr != null) {
                                    if (string2.length() == 0) {
                                        iArr[0] = -102;
                                    } else {
                                        iArr[0] = 200;
                                    }
                                }
                                str4 = string2;
                                inputStream3 = inputStream;
                                r6 = bufferedReader;
                            } catch (Exception e3) {
                                httpURLConnection2 = httpURLConnection;
                                inputStream2 = inputStream;
                                e = e3;
                                str3 = null;
                                r5 = bufferedReader;
                                e.printStackTrace();
                                Log.e("HttpUtils", "httpGet", e);
                                if (iArr != null) {
                                    iArr[0] = -103;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (r5 != 0) {
                                    r5.close();
                                }
                                return str3;
                            } catch (Throwable th3) {
                                th = th3;
                                httpURLConnection2 = httpURLConnection;
                                r4 = bufferedReader;
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (r4 != 0) {
                                    throw th;
                                }
                                r4.close();
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str5 = null;
                            httpURLConnection2 = httpURLConnection;
                            inputStream2 = inputStream;
                            e = e;
                            str3 = str5;
                            r5 = str5;
                            e.printStackTrace();
                            Log.e("HttpUtils", "httpGet", e);
                            if (iArr != null) {
                                iArr[0] = -103;
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            if (inputStream2 != null) {
                                inputStream2.close();
                            }
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (r5 != 0) {
                                r5.close();
                            }
                            return str3;
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader = 0;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        inputStreamReader = null;
                        str5 = null;
                    } catch (Throwable th5) {
                        th = th5;
                        inputStreamReader = null;
                        bufferedReader = inputStreamReader;
                        httpURLConnection2 = httpURLConnection;
                        r4 = bufferedReader;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (r4 != 0) {
                            throw th;
                        }
                        r4.close();
                        throw th;
                    }
                } else {
                    if (iArr != null) {
                        iArr[0] = responseCode;
                    }
                    str4 = null;
                    inputStreamReader = null;
                    r6 = 0;
                }
                httpURLConnection.disconnect();
                if (inputStream3 != null) {
                    try {
                        inputStream3.close();
                    } catch (IOException unused7) {
                    }
                }
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (IOException unused8) {
                    }
                }
                if (r6 == 0) {
                    return str4;
                }
                try {
                    r6.close();
                    return str4;
                } catch (IOException unused9) {
                    return str4;
                }
            } catch (Exception e6) {
                e = e6;
                inputStream2 = null;
                str3 = null;
                inputStreamReader = null;
                r5 = 0;
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
                inputStreamReader = null;
                r4 = 0;
            }
        } catch (MalformedURLException unused10) {
            return null;
        }
    }

    public static String g(Context context) {
        return x.h(context, "upid", "");
    }

    public static String h() {
        return "";
    }

    public static void i(Context context, String str) {
        if (str != null) {
            x.t(context, "upid", str);
        }
    }
}
