package c0;

import android.content.Context;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f211a;

    public f(Context context) {
        this.f211a = context;
    }

    private TreeMap<String, String> a(String str, String str2, TreeMap<String, TreeMap<String, String>> treeMap) {
        String str3;
        String str4;
        if (com.xiaomi.joyose.utils.x.j(this.f211a, "CALCULATE_TARGET_FPS_" + str)) {
            str3 = "CALCULATE_TARGET_FPS_" + str;
        } else {
            str3 = "TARGET_FPS_" + str;
        }
        String strH = com.xiaomi.joyose.utils.x.h(this.f211a, str3, "60");
        String strQ = com.xiaomi.joyose.utils.z.p(this.f211a).q();
        String str5 = str2 + "#" + strH;
        if ("TGAME".equals(strQ)) {
            str4 = str5;
        } else {
            str4 = str5 + "#" + strQ;
        }
        if (com.xiaomi.joyose.utils.z.p(this.f211a).m().equals("GameAndWechat")) {
            str4 = str5 + "#GameAndWechat";
            strQ = "GameAndWechat";
        }
        if (treeMap == null) {
            return null;
        }
        TreeMap<String, String> treeMap2 = treeMap.get(str4);
        if (treeMap2 == null) {
            treeMap2 = treeMap.get(str4);
        }
        if (treeMap2 == null) {
            treeMap2 = treeMap.get(str5);
        } else {
            str5 = str4;
        }
        if (treeMap2 == null) {
            treeMap2 = treeMap.get(str2);
            str5 = str2;
        }
        v0.b.a("SmartPhoneTag_DCSCmdConfig", "currentConfig: " + str2 + "#" + strH + "#" + strQ + ", trueKey=" + str5 + ", action: " + treeMap2);
        return treeMap2;
    }

    public String[][] b(String str) {
        String[] strArrSplit;
        String[] strArr;
        String[] strArrSplit2;
        String[] strArr2;
        String[] strArr3;
        String[] strArrSplit3;
        String str2;
        String str3;
        String str4;
        String str5;
        TreeMap<String, String> treeMapA = a(str, "booster", b0.r2(this.f211a).r1(str));
        String[] strArrSplit4 = null;
        if (treeMapA == null || treeMapA.isEmpty()) {
            strArrSplit = null;
            strArr = null;
            strArrSplit2 = null;
            strArr2 = null;
            strArr3 = null;
            strArrSplit3 = null;
        } else {
            strArrSplit = null;
            strArr = null;
            strArrSplit2 = null;
            strArr2 = null;
            strArr3 = null;
            strArrSplit3 = null;
            for (String str6 : treeMapA.keySet()) {
                if (str6.equals("fps_thresh") && (str5 = treeMapA.get(str6)) != null) {
                    strArrSplit4 = str5.split(",");
                }
                if (str6.equals("glk_max_range") && (str4 = treeMapA.get(str6)) != null) {
                    strArrSplit = str4.split("-");
                }
                if (str6.equals("boost_interval")) {
                    strArr = new String[]{treeMapA.get(str6)};
                }
                if (str6.equals("disable_scenes") && (str3 = treeMapA.get(str6)) != null) {
                    strArrSplit2 = str3.split(",");
                }
                if (str6.equals("invalid_temp")) {
                    strArr2 = new String[]{treeMapA.get(str6)};
                }
                if (str6.equals("glk_max_change_temp")) {
                    strArr3 = new String[]{treeMapA.get(str6)};
                }
                if (str6.equals("boost_level") && (str2 = treeMapA.get(str6)) != null) {
                    strArrSplit3 = str2.split(",");
                }
            }
        }
        return new String[][]{strArrSplit4, strArrSplit, strArr, strArrSplit2, strArr2, strArr3, strArrSplit3};
    }
}
