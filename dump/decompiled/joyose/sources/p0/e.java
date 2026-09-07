package p0;

import android.content.Context;
import android.os.BatteryManager;
import c0.b0;
import c0.z;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static e f3607e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private z f3608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.xiaomi.joyose.smartop.gamebooster.control.k f3609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b0 f3610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f3611d;

    private e(Context context) {
        this.f3611d = context;
        this.f3610c = b0.r2(context);
        this.f3609b = com.xiaomi.joyose.smartop.gamebooster.control.k.v(this.f3611d);
        this.f3608a = z.L(this.f3611d);
    }

    private int a() {
        return ((BatteryManager) this.f3611d.getSystemService("batterymanager")).getIntProperty(4);
    }

    public static e c(Context context) {
        if (f3607e == null) {
            f3607e = new e(context);
        }
        return f3607e;
    }

    public int b(String str) {
        int iIntValue;
        int i2 = -1;
        if (this.f3609b.w()) {
            v0.b.a("SmartPhoneTag_GameBatteryMonitor", "Charging, stopping dynamicFpsByBattery");
            return -1;
        }
        if (o.d.g(this.f3611d).q(str) && com.xiaomi.joyose.enhance.a.p(this.f3611d).t(str)) {
            v0.b.a("SmartPhoneTag_GameBatteryMonitor", "MiFrameInsert on, stop dynamicFpsByBattery");
            return -1;
        }
        String strQ = com.xiaomi.joyose.utils.z.p(this.f3611d).q();
        TreeMap<Float, Integer> treeMap = null;
        TreeMap<Float, Integer> treeMap2 = new TreeMap<>();
        TreeMap<Float, Integer> treeMap3 = new TreeMap<>();
        TreeMap<Integer, String> treeMapD1 = this.f3610c.D1(str);
        TreeMap<Integer, String> treeMapC1 = this.f3610c.C1(str);
        int iA = a();
        if (treeMapD1 != null && !treeMapD1.isEmpty() && treeMapC1 != null && !treeMapC1.isEmpty()) {
            if ("MGAME".equals(strQ)) {
                if (!treeMapC1.isEmpty()) {
                    for (Integer num : treeMapC1.keySet()) {
                        if (com.xiaomi.joyose.utils.q.b(this.f3611d, str) == num.intValue()) {
                            this.f3608a.E(treeMapC1.get(num), treeMap3);
                        }
                    }
                }
                treeMap = treeMap3;
            }
            if (!"TGAME".equals(strQ)) {
                treeMap2 = treeMap;
            } else if (!treeMapD1.isEmpty()) {
                for (Integer num2 : treeMapD1.keySet()) {
                    if (com.xiaomi.joyose.utils.q.b(this.f3611d, str) == num2.intValue()) {
                        this.f3608a.E(treeMapD1.get(num2), treeMap2);
                    }
                }
            }
            if (treeMap2 == null || treeMap2.isEmpty()) {
                iIntValue = -1;
            } else {
                iIntValue = -1;
                for (Float f2 : treeMap2.keySet()) {
                    if (iA < f2.floatValue()) {
                        break;
                    }
                    iIntValue = treeMap2.get(f2).intValue();
                }
            }
            i2 = iIntValue != 0 ? iIntValue : -1;
            v0.b.a("SmartPhoneTag_GameBatteryMonitor", "dynamicByBatteryTemp: " + treeMap2 + " batteryLevel: " + iA + " limitFpsByBattery: " + i2 + " getChargeStatus(): " + this.f3609b.w());
        }
        return i2;
    }
}
