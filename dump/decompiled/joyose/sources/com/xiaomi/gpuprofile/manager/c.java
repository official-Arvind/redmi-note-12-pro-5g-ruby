package com.xiaomi.gpuprofile.manager;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class c {
    private static a.e.b a(a.e eVar) {
        a.e.b bVarJ = a.e.j();
        if (eVar != null) {
            Iterator<a.c> it = eVar.i().iterator();
            while (it.hasNext()) {
                bVarJ.a(it.next().toBuilder().h());
            }
        }
        return bVarJ;
    }

    private static a.c.b b(a.EnumC0002a enumC0002a, HashMap<String, String> map) {
        a.c.b bVarR;
        try {
            bVarR = a.c.r();
            try {
                bVarR.r(enumC0002a);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        a.d.b bVarX = a.d.x();
                        if (!entry.getKey().equalsIgnoreCase("api")) {
                            bVarX.q(entry.getKey());
                            bVarX.t(entry.getValue());
                            bVarR.a(bVarX);
                        }
                    }
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            bVarR = null;
        }
        return bVarR;
    }

    private static int c(a.e.b bVar, a.EnumC0002a enumC0002a) {
        for (int i2 = 0; i2 < bVar.l(); i2++) {
            if (enumC0002a == bVar.k(i2).j()) {
                return i2;
            }
        }
        return -1;
    }

    static List<HashMap<String, String>> d(InputStream inputStream) {
        a.e eVarF = f(inputStream);
        if (eVarF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (a.c cVar : eVarF.i()) {
            HashMap map = new HashMap();
            map.put("api", cVar.j().name());
            for (a.d dVar : cVar.p()) {
                map.put(dVar.t(), dVar.getValue());
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    static Object e(Object obj, List<HashMap<String, String>> list) {
        if (obj == null && list == null) {
            return null;
        }
        a.e eVar = (a.e) obj;
        a.e.b bVarJ = eVar == null ? a.e.j() : a(eVar);
        if (list != null) {
            for (HashMap<String, String> map : list) {
                a.EnumC0002a enumC0002aValueOf = a.EnumC0002a.valueOf(map.get("api"));
                a.c.b bVarB = b(enumC0002aValueOf, map);
                if (bVarB != null) {
                    int iC = c(bVarJ, enumC0002aValueOf);
                    if (iC >= 0) {
                        a.c cVarK = bVarJ.k(iC);
                        bVarJ.r(iC);
                        bVarB.u(cVarK.n());
                    }
                    bVarJ.a(bVarB);
                }
            }
        }
        return bVarJ.build();
    }

    static a.e f(InputStream inputStream) {
        if (inputStream != null) {
            try {
                return a.e.m(inputStream);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    static Object g(Context context, String str) {
        return f(b.e(context, str));
    }

    static void h(Context context, String str, Object obj) throws Throwable {
        OutputStream outputStreamG;
        try {
            outputStreamG = b.g(context, str);
            try {
                i(outputStreamG, obj);
                if (outputStreamG != null) {
                    try {
                        outputStreamG.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (outputStreamG != null) {
                    try {
                        outputStreamG.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStreamG = null;
        }
    }

    static void i(OutputStream outputStream, Object obj) {
        a.e eVar = (a.e) obj;
        if (eVar != null) {
            eVar.writeTo(outputStream);
        }
    }
}
