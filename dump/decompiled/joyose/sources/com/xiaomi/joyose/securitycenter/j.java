package com.xiaomi.joyose.securitycenter;

import android.content.Context;
import com.xiaomi.joyose.utils.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1190b = "j";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, List<vendor.xring.hardware.gamingplus.a>> f1191a;

    public j() {
        HashMap map = new HashMap();
        this.f1191a = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(b("xsrl", 1));
        map.put("com.tencent.tmgp.sgame", arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(b("pfm", 1));
        arrayList2.add(b("hdr", 0));
        map.put("com.tencent.tmgp.pubgmhd", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(b("xsrl", 1));
        map.put("com.miHoYo.Yuanshen", arrayList3);
        map.put("com.miHoYo.ys.bilibili", arrayList3);
        map.put("com.miHoYo.ys.mi", arrayList3);
        map.put("com.miHoYo.GenshinImpact", arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(b("xsrl", 1));
        map.put("com.miHoYo.hkrpg", arrayList4);
    }

    private vendor.xring.hardware.gamingplus.a b(String str, int i2) {
        vendor.xring.hardware.gamingplus.a aVar = new vendor.xring.hardware.gamingplus.a();
        aVar.f4219a = str;
        aVar.f4220b = i2;
        return aVar;
    }

    public List<vendor.xring.hardware.gamingplus.a> a(String str) {
        return this.f1191a.getOrDefault(str, new ArrayList());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.xiaomi.joyose.securitycenter.j] */
    public List<vendor.xring.hardware.gamingplus.a> c(List<HashMap<String, String>> list) {
        HashMap<String, String> next;
        int i2;
        Iterator<HashMap<String, String>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null && "GLES".equals(next.get("api"))) {
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (next != null) {
            String str = next.get("DisablePrivateProfileData");
            int i3 = 0;
            arrayList.add(b("vrs", str != null ? str.equals("FALSE") : 0));
            String str2 = next.get("TextureMaxAniso");
            if (str2 != null) {
                String strTrim = str2.trim();
                if (strTrim.isEmpty()) {
                    i2 = 0;
                } else {
                    try {
                        i2 = (int) Float.parseFloat(strTrim);
                    } catch (NumberFormatException e2) {
                        e2.printStackTrace();
                        i2 = 0;
                    }
                }
            } else {
                i2 = 0;
            }
            arrayList.add(b("anisotropy", i2));
            String str3 = next.get("TextureFilteringQuality");
            int i4 = 1;
            if (str3 != null) {
                switch (str3) {
                    case "Balanced":
                        break;
                    case "Default":
                    case " ":
                    case "Fastest":
                    default:
                        i4 = 0;
                        break;
                }
            } else {
                i4 = 0;
            }
            arrayList.add(b("nol", 0));
            arrayList.add(b("pfm", i4));
            String str4 = next.get("MaxSamples");
            if (str4 != null) {
                String strTrim2 = str4.trim();
                if (!strTrim2.isEmpty()) {
                    try {
                        i3 = Integer.parseInt(strTrim2);
                    } catch (NumberFormatException e3) {
                        e3.printStackTrace();
                    }
                }
            }
            arrayList.add(b("msaa", i3));
        }
        v0.b.a(f1190b, "q2x, input: " + list + ", output: " + arrayList);
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public List<HashMap<String, String>> d(Context context, List<vendor.xring.hardware.gamingplus.a> list, String str) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        map.put("api", "GLES");
        HashMap map2 = new HashMap();
        map2.put("api", "Vulkan");
        Iterator<vendor.xring.hardware.gamingplus.a> it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            byte b2 = 1;
            if (!it.hasNext()) {
                String str2 = i2 == 0 ? " " : i2 + ".0";
                map.put("TextureMaxAniso", str2);
                map2.put("ro.vendor.qcom.adreno.qgl.MaxTextureAnisotropy", str2);
                String strH = x.h(context.getApplicationContext(), "TF_MODE" + str, " ");
                map.put("TextureFilteringQuality", strH);
                map2.put("ro.vendor.qcom.adreno.qgl.TextureFilteringQuality", strH);
                String strValueOf = i3 != 0 ? String.valueOf(i3) : " ";
                map.put("MaxSamples", strValueOf);
                map2.put("ro.vendor.qcom.adreno.qgl.MaxSamples", strValueOf);
                String str3 = i4 == 1 ? "FALSE" : "TRUE";
                map.put("DisablePrivateProfileData", str3);
                map2.put("ro.vendor.qcom.adreno.qgl.DisablePrivateProfileData", str3);
                arrayList.add(map);
                arrayList.add(map2);
                v0.b.a(f1190b, "x2q, input: " + list + ", output: " + arrayList);
                return arrayList;
            }
            vendor.xring.hardware.gamingplus.a next = it.next();
            String str4 = next.f4219a;
            switch (str4.hashCode()) {
                case -1693867046:
                    b2 = !str4.equals("mmLODBias") ? (byte) -1 : (byte) 7;
                    break;
                case 103158:
                    b2 = !str4.equals("hdr") ? (byte) -1 : (byte) 6;
                    break;
                case 109259:
                    if (!str4.equals("nol")) {
                        b2 = -1;
                    }
                    break;
                case 110903:
                    b2 = !str4.equals("pfm") ? (byte) -1 : (byte) 2;
                    break;
                case 112766:
                    b2 = !str4.equals("rdp") ? (byte) -1 : (byte) 8;
                    break;
                case 117047:
                    b2 = !str4.equals("vrs") ? (byte) -1 : (byte) 4;
                    break;
                case 118587:
                    b2 = !str4.equals("xfi") ? (byte) -1 : (byte) 9;
                    break;
                case 2994311:
                    b2 = !str4.equals("aisr") ? (byte) -1 : (byte) 5;
                    break;
                case 3360838:
                    b2 = !str4.equals("msaa") ? (byte) -1 : (byte) 3;
                    break;
                case 3689073:
                    b2 = !str4.equals("xsrh") ? (byte) -1 : (byte) 10;
                    break;
                case 3689077:
                    b2 = !str4.equals("xsrl") ? (byte) -1 : (byte) 11;
                    break;
                case 1745201474:
                    b2 = !str4.equals("anisotropy") ? (byte) -1 : (byte) 0;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            if (b2 == 0) {
                i2 = next.f4220b;
            } else if (b2 == 3) {
                i3 = next.f4220b;
            } else if (b2 == 4) {
                i4 = next.f4220b;
            }
        }
    }
}
