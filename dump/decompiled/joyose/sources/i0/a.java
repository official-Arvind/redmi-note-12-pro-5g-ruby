package i0;

import android.content.Context;
import v0.b;
import y0.d;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f3010b = "SmartPhoneTag_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f3011c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f3012a;

    private a(Context context) {
        a();
    }

    private void a() {
        try {
            this.f3012a = d.d(Class.forName("miui.telephony.TelephonyManagerEx"), "getDefault", null, new Object[0]);
            b.a(f3010b, "get mTelephonyManagerEx success");
        } catch (Exception e2) {
            b.c(f3010b, "get mTelephonyManagerEx failed : " + e2.toString());
        }
    }

    public static a c(Context context) {
        if (f3011c == null) {
            f3011c = new a(context);
        }
        return f3011c;
    }

    public int b() {
        try {
            Object objD = d.d(Class.forName("miui.telephony.DefaultSimManager"), "getDefaultDataSlotId", null, new Object[0]);
            b.a(f3010b, "call getDefaultDataSlotId success and default data slotId is : " + objD.toString());
            return Integer.parseInt(objD.toString());
        } catch (Exception e2) {
            b.c(f3010b, "call getDefaultDataSlotId failed : " + e2.toString());
            return -1;
        }
    }

    public String d(int i2) {
        try {
            Object obj = this.f3012a;
            if (obj == null) {
                return null;
            }
            Object objA = d.a(obj, "getMobileNetworkCapability", new Class[]{Integer.TYPE}, Integer.valueOf(i2));
            b.a(f3010b, "call getMobileNetworkCapability success and network cap is : " + objA.toString());
            return objA.toString();
        } catch (Exception e2) {
            b.c(f3010b, "call getMobileNetworkCapability failed : " + e2.toString());
            return null;
        }
    }

    public boolean e() {
        try {
            Object obj = this.f3012a;
            if (obj == null) {
                return false;
            }
            Object objA = d.a(obj, "isFiveGCapable", null, new Object[0]);
            b.a(f3010b, "get isFiveGCapable res : " + objA.toString());
            return Boolean.parseBoolean(objA.toString());
        } catch (Exception e2) {
            b.c(f3010b, "call isFiveGCapable failed : " + e2.toString());
            return false;
        }
    }

    public void f(String str) {
        try {
            Object obj = this.f3012a;
            if (obj != null) {
                d.a(obj, "setMobileNetworkCapability", new Class[]{String.class}, str);
                b.a(f3010b, "call setMobileNetworkCapability success");
            }
        } catch (Exception e2) {
            b.c(f3010b, "call setMobileNetworkCapability failed : " + e2.toString());
        }
    }
}
