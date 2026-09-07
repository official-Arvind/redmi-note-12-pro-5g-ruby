package com.ot.pubsub.j;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f737a = "%s/v1/projects/%s/topics/%s:publish";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f738b = "https://pubsub.googleapis.com";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f739c = "UTF-8";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile int f740d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f741e = "UploaderDispense";

    public static void a(a aVar) {
        try {
            for (Map.Entry<String, List<com.ot.pubsub.d.c>> entry : c(aVar.f727a).entrySet()) {
                String key = entry.getKey();
                List<com.ot.pubsub.d.c> value = entry.getValue();
                if (value != null && value.size() != 0) {
                    for (Map.Entry<String, List<com.ot.pubsub.d.c>> entry2 : d(value).entrySet()) {
                        String key2 = entry2.getKey();
                        List<com.ot.pubsub.d.c> value2 = entry2.getValue();
                        if (value2 != null && value2.size() != 0) {
                            value2.removeAll(b(key, key2, value2));
                            c(key, key2, value2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(a aVar) {
        try {
            for (Map.Entry<String, List<com.ot.pubsub.d.c>> entry : c(aVar.f727a).entrySet()) {
                String key = entry.getKey();
                List<com.ot.pubsub.d.c> value = entry.getValue();
                if (value != null && value.size() != 0) {
                    for (Map.Entry<String, List<com.ot.pubsub.d.c>> entry2 : d(value).entrySet()) {
                        String key2 = entry2.getKey();
                        List<com.ot.pubsub.d.c> value2 = entry2.getValue();
                        if (value2 != null && value2.size() != 0) {
                            a(key, key2, value2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static List<com.ot.pubsub.d.c> c(String str, String str2, List<com.ot.pubsub.d.c> list) throws Throwable {
        if (list != null && list.size() > 0) {
            d.b bVarD = d(str, str2, list);
            com.ot.pubsub.util.j.a(f741e, "uploadData success:" + bVarD.f755a);
            if (bVarD.f755a) {
                com.ot.pubsub.util.j.a(f741e, "upload deleted:" + com.ot.pubsub.g.c.a().a(list));
            } else if (bVarD.f756b) {
                com.ot.pubsub.util.j.a(f741e, "upload deleted:" + com.ot.pubsub.g.c.a().b(list));
            }
        }
        return list;
    }

    private static Map<String, List<com.ot.pubsub.d.c>> d(List<com.ot.pubsub.d.c> list) {
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.ot.pubsub.d.c cVar = list.get(i2);
            String strD = cVar.d();
            if (map.get(strD) == null) {
                map.put(strD, new ArrayList());
            }
            ((List) map.get(strD)).add(cVar);
        }
        return map;
    }

    private static d.b d(String str, String str2, List<com.ot.pubsub.d.c> list) throws Throwable {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && list != null && list.size() != 0) {
                String strA = com.ot.pubsub.i.b.b.a().a(str);
                if (TextUtils.isEmpty(strA)) {
                    return new d.b(false, false);
                }
                com.ot.pubsub.i.a aVarA = com.ot.pubsub.i.a.b.a(String.format(f737a, f738b, str, str2), a(list), strA);
                if (aVarA != null) {
                    int i2 = aVarA.f694d;
                    if (i2 == 401) {
                        com.ot.pubsub.i.b.b.a().b(str);
                    } else if (i2 == 404) {
                        if ("NOT_FOUND".equals(aVarA.f697g) && !TextUtils.isEmpty(aVarA.f696f) && (aVarA.f696f.contains(str) || aVarA.f696f.contains(str2))) {
                            return new d.b(false, true);
                        }
                    } else if (i2 == 200) {
                        return new d.b(true, false);
                    }
                }
                return new d.b(false, false);
            }
            return new d.b(false, false);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f741e, "Exception while uploading ", e2);
        }
    }

    private static Map<String, List<com.ot.pubsub.d.c>> c(List<com.ot.pubsub.d.c> list) {
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.ot.pubsub.d.c cVar = list.get(i2);
            String strC = cVar.c();
            if (map.get(strC) == null) {
                map.put(strC, new ArrayList());
            }
            ((List) map.get(strC)).add(cVar);
        }
        return map;
    }

    private static List<com.ot.pubsub.d.c> b(String str, String str2, List<com.ot.pubsub.d.c> list) throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (com.ot.pubsub.d.c cVar : list) {
            if (cVar != null && cVar.h() == f740d) {
                arrayList.add(cVar);
            }
        }
        if (arrayList.size() > 0) {
            d.b bVarD = d(str, str2, b(arrayList));
            com.ot.pubsub.util.j.a(f741e, "uploadGzipEncryptData success:" + bVarD.f755a);
            if (bVarD.f755a) {
                com.ot.pubsub.util.j.a(f741e, "uploadGzipEncryptData deleted:" + com.ot.pubsub.g.c.a().a(arrayList));
            } else if (bVarD.f756b) {
                com.ot.pubsub.util.j.a(f741e, "uploadGzipEncryptData deleted:" + com.ot.pubsub.g.c.a().b(arrayList));
            }
        }
        return arrayList;
    }

    private static void a(String str, String str2, List<com.ot.pubsub.d.c> list) throws Throwable {
        if (list == null || list.size() <= 0) {
            return;
        }
        d.b bVarD = d(str, str2, b(list));
        com.ot.pubsub.util.j.a(f741e, "uploadGzipEncryptData success:" + bVarD.f755a);
        if (bVarD.f755a) {
            com.ot.pubsub.util.j.a(f741e, "uploadGzipEncryptData deleted:" + com.ot.pubsub.g.f.a().a(list));
            return;
        }
        if (bVarD.f756b) {
            com.ot.pubsub.util.j.a(f741e, "uploadGzipEncryptData deleted:" + com.ot.pubsub.g.f.a().b(list));
        }
    }

    private static String a(List<com.ot.pubsub.d.c> list) {
        if (list == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (com.ot.pubsub.d.c cVar : list) {
                JSONObject jSONObject2 = new JSONObject();
                Map<String, String> mapF = cVar.f();
                if (mapF != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, String> entry : mapF.entrySet()) {
                        if (!TextUtils.isEmpty(entry.getKey())) {
                            jSONObject3.put(entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject2.put(com.ot.pubsub.g.i.f600h, jSONObject3);
                }
                jSONObject2.put("data", cVar.e());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("messages", jSONArray);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private static List<com.ot.pubsub.d.c> b(List<com.ot.pubsub.d.c> list) throws Throwable {
        if (list != null && list.size() != 0) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            String str = com.ot.pubsub.c.f.a().b()[1];
            String str2 = com.ot.pubsub.c.f.a().b()[0];
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return null;
            }
            try {
                for (com.ot.pubsub.d.c cVar : list) {
                    Map<String, String> mapF = cVar.f();
                    if (mapF != null) {
                        if (map.get(mapF) == null) {
                            map.put(mapF, new JSONArray());
                        }
                        ((JSONArray) map.get(mapF)).put(cVar.e());
                    }
                }
                for (Map.Entry entry : map.entrySet()) {
                    Map map2 = (Map) entry.getKey();
                    map2.put(com.ot.pubsub.util.a.f773a, com.ot.pubsub.util.a.f775c);
                    map2.put(com.ot.pubsub.util.a.f774b, str);
                    JSONArray jSONArray = (JSONArray) entry.getValue();
                    com.ot.pubsub.util.j.a(f741e, "zip before : " + jSONArray.toString().length());
                    byte[] bArrA = a(jSONArray.toString());
                    com.ot.pubsub.util.j.a(f741e, "zip after : " + bArrA.length);
                    arrayList.add(new com.ot.pubsub.d.c(-1L, null, null, com.ot.pubsub.c.c.b(a(bArrA, str2)), map2, 1, -1L));
                }
            } catch (Exception e2) {
                com.ot.pubsub.util.j.a(f741e, "sortByAttribute error: " + e2.getMessage());
            }
            return arrayList;
        }
        com.ot.pubsub.util.j.a(f741e, "messages is empty, return null");
        return null;
    }

    private static byte[] a(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        byte[] byteArray = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(str.getBytes(f739c).length);
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(str.getBytes(f739c));
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                    } catch (Exception e2) {
                        e = e2;
                        com.ot.pubsub.util.j.b(f741e, " zipData failed! " + e.toString());
                    }
                } catch (Exception e3) {
                    e = e3;
                    gZIPOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = null;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    com.ot.pubsub.util.i.a((OutputStream) byteArrayOutputStream2);
                    com.ot.pubsub.util.i.a((OutputStream) gZIPOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
            com.ot.pubsub.util.i.a((OutputStream) byteArrayOutputStream2);
            com.ot.pubsub.util.i.a((OutputStream) gZIPOutputStream);
            throw th;
        }
        com.ot.pubsub.util.i.a((OutputStream) byteArrayOutputStream);
        com.ot.pubsub.util.i.a((OutputStream) gZIPOutputStream);
        return byteArray;
    }

    private static byte[] a(byte[] bArr, String str) {
        if (bArr == null) {
            com.ot.pubsub.util.j.b(f741e, "content is null");
            return null;
        }
        return com.ot.pubsub.c.a.a(bArr, com.ot.pubsub.c.c.a(str));
    }
}
