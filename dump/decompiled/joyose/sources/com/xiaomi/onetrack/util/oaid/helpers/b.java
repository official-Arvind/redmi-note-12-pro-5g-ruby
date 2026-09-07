package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.q;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f2595a = "b";

    enum a {
        asus("ASUS"),
        huawei("HUAWEI"),
        lenovo("LENOVO"),
        motolora("MOTOLORA"),
        meizu("MEIZU"),
        oppo("OPPO"),
        samsung("SAMSUNG"),
        numbia("NUBIA"),
        vivo("VIVO"),
        xiaomi("XIAOMI"),
        redmi("REDMI"),
        blackshark("BLACKSHARK"),
        oneplus("ONEPLUS"),
        zte("ZTE"),
        freemeos("FERRMEOS"),
        ssui("SSUI");


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final String f2613q;

        a(String str) {
            this.f2613q = str;
        }

        static a b(String str) {
            for (a aVar : values()) {
                if (aVar.f2613q.equals(str)) {
                    return aVar;
                }
            }
            return null;
        }
    }

    private static String c() {
        return Build.MANUFACTURER.toUpperCase();
    }

    public String a(Context context) {
        try {
            return a(context, c());
        } catch (Exception e2) {
            q.a(f2595a, e2.getMessage());
            return "";
        }
    }

    public boolean b() {
        String strA = ac.a("ro.ssui.product");
        return (TextUtils.isEmpty(strA) || strA.equalsIgnoreCase("unknown")) ? false : true;
    }

    String a(Context context, String str) throws Exception {
        a aVarB = a.b(str);
        if (a()) {
            aVarB = a.freemeos;
        }
        if (b()) {
            aVarB = a.ssui;
        }
        if (aVarB != null) {
            switch (c.f2614a[aVarB.ordinal()]) {
                case 1:
                    return new com.xiaomi.onetrack.util.oaid.helpers.a().a(context);
                case 2:
                    return new d().a(context);
                case 3:
                case 4:
                    return new e().a(context);
                case 5:
                    return new f().a(context);
                case 6:
                    return new j().a(context);
                case 7:
                    return new k().a(context);
                case 8:
                    return new h().a(context);
                case 9:
                    return new l().a(context);
                case 10:
                case 11:
                case 12:
                    return o.a(context);
                case 13:
                    return new i().a(context);
                case 14:
                case 15:
                case 16:
                    return new m().a(context);
                default:
                    return "";
            }
        }
        throw new Exception(String.format("undefined oaid method of manufacturer %s", str));
    }

    public boolean a() {
        String strA = ac.a("ro.build.freeme.label");
        return !TextUtils.isEmpty(strA) && strA.equalsIgnoreCase("FREEMEOS");
    }
}
