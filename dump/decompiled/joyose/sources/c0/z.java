package c0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.xiaomi.gpuprofile.manager.ProfileManager;
import com.xiaomi.joyose.utils.Utils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z implements h.c {
    private static volatile z A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static HashMap<String, Integer> f231x = new HashMap<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static HashMap<Integer, z0.a<String, String>> f232y = new HashMap<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f233z = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f234b = new ArrayList(Arrays.asList("20", "25", "30", "40", "45", "60", "90", "120", "144", "165"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f235c = new ArrayList(Arrays.asList("TGAME", "MGAME", "CGAME"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<String> f236d = new ArrayList(Arrays.asList("SPEEDOFF", "SPEEDON"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f237e = new ArrayList(Arrays.asList("HDR", "HDROFF"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f238f = new ArrayList(Arrays.asList("8G", "12G", "16G"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<String> f239g = new ArrayList(Arrays.asList("POWERSAVE", "BALANCE", "STANDARD", "CUSTOMIZE", "HIGH_QUALITY"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<String> f240h = new ArrayList(Arrays.asList("ED", "FI", "SR", "SP", "FISR"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<String> f241i = new ArrayList(Arrays.asList("leave", "GameAndWechat", "GameAndCall", "GameAndWechatVideoCall", "GameAndWechatVoiceCall"));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<String> f242j = new ArrayList(Arrays.asList("DEFNONE", "SMOOTH", "BALANCED", "HD", "HDHDR", "UHD"));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<String> f243k = new ArrayList(Arrays.asList("DDRNONE", "QCOMDDR4", "QCOMDDR5"));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<String> f244l = new ArrayList(Arrays.asList("DEN_NONE", "DEN_420", "DEN_480", "DEN_560"));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<String> f245m = new ArrayList(Arrays.asList("YS_RE_NONE", "YS_RE_1", "YS_RE_2", "YS_RE_3", "YS_RE_4", "YS_RE_5"));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<String> f246n = new ArrayList(Arrays.asList("VK", "GL"));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<String> f247o = new ArrayList(Arrays.asList("MISR_NONE", "MISR_OFF", "MISR_ON"));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<String> f248p = new ArrayList(Arrays.asList("K_ON", "K_OFF"));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<String> f249q = new ArrayList(Arrays.asList("YSRS_-1", "YSRS_0", "YSRS_1", "YSRS_2", "YSRS_3", "YSRS_4", "YSRS_5"));

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List<String> f250r = new ArrayList(Arrays.asList("FOLDNONE", "FOLD", "UNFOLD"));

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<String> f251s = new ArrayList(Arrays.asList("5V5", "10V10"));

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<String> f252t = new ArrayList(Arrays.asList("P2POFF", "P2P"));

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Set<g.b> f253u = new HashSet();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f254v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Context f255w;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActivityManager f256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f257b;

        a(ActivityManager activityManager, ArrayList arrayList) {
            this.f256a = activityManager;
            this.f257b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2 = false;
            int i2 = 0;
            while (!z2 && i2 < 10) {
                try {
                    Thread.sleep(1000L);
                    Iterator<ActivityManager.RunningServiceInfo> it = this.f256a.getRunningServices(100).iterator();
                    while (it.hasNext()) {
                        if (it.next().service.toString().contains("PowerStateMachineService")) {
                            z.this.u0(this.f257b);
                            v0.b.d("SmartPhoneTag_GameBoosterCloudManager", "high: get Pk service");
                            z2 = true;
                            break;
                        }
                    }
                    if (!z2) {
                        i2++;
                    }
                } catch (Exception e2) {
                    v0.b.c("SmartPhoneTag_GameBoosterCloudManager", "error on high list: " + e2);
                    return;
                }
            }
            if (z2) {
                return;
            }
            z.this.u0(this.f257b);
            v0.b.d("SmartPhoneTag_GameBoosterCloudManager", "high: not found Pk service, but still try to send");
        }
    }

    private z(Context context) {
        this.f254v = "";
        this.f255w = context;
        e.e.f(context.getApplicationContext()).a(this, "booster_config");
        this.f254v = Utils.g();
        Q();
        R();
    }

    private void A(ArrayList<String> arrayList) {
        SharedPreferences sharedPreferences = this.f255w.getSharedPreferences("debuggable_games", 0);
        String string = sharedPreferences.getString("game", "");
        int i2 = sharedPreferences.getInt("fps", 0);
        if (string.isEmpty() || i2 <= 0) {
            return;
        }
        arrayList.add(string + ":" + i2);
    }

    private boolean B(long j2) {
        return ((long) com.xiaomi.joyose.utils.x.c(this.f255w, "cc_version", -1)) != j2;
    }

    private void C(Set<String> set) {
        if (set != null) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                ProfileManager.l(this.f255w, it.next(), false);
            }
        }
    }

    private void F(String str, TreeMap<Integer, String> treeMap) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split(";(?=([^\\']*\\'[^\\']*\\')*[^\\']*$)")) == null) {
            return;
        }
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("#(?=([^\\']*\\'[^\\']*\\')*[^\\']*$)");
            if (strArrSplit2.length == 2) {
                try {
                    treeMap.put(Integer.valueOf(strArrSplit2[0].trim()), strArrSplit2[1].trim());
                } catch (Exception e2) {
                    v0.b.c("SmartPhoneTag_GameBoosterCloudManager", "parse dynamicTargetFpsCpuMap error : " + e2.toString());
                }
            }
        }
    }

    private void G(String str, TreeMap<Integer, String> treeMap) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split(";")) == null) {
            return;
        }
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("#");
            if (strArrSplit2.length == 2) {
                treeMap.put(Integer.valueOf(strArrSplit2[0].trim()), strArrSplit2[1].trim());
            }
        }
    }

    public static int H() {
        return f233z;
    }

    private List<c0.a> I(JSONObject jSONObject, String str) {
        ArrayList arrayList = null;
        if (jSONObject == null || str == null) {
            return null;
        }
        try {
            if (!jSONObject.has(str)) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                if (jSONArray != null) {
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        if (jSONObject2 != null) {
                            arrayList2.add(new c0.a(jSONObject2.optString("permission", null), m0(jSONObject2.optString("cmd", null))));
                        }
                    }
                }
                return arrayList2;
            } catch (Exception unused) {
                arrayList = arrayList2;
            }
        } catch (Exception unused2) {
        }
        v0.b.c("SmartPhoneTag_GameBoosterCloudManager", "getBoosterCmdList fail");
        return arrayList;
    }

    private TreeMap<String, String> J(JSONObject jSONObject, String str) {
        TreeMap<String, String> treeMap = null;
        if (jSONObject == null || str == null) {
            return null;
        }
        try {
            if (!jSONObject.has(str)) {
                return null;
            }
            TreeMap<String, String> treeMap2 = new TreeMap<>();
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        treeMap2.put(next, jSONObject2.getString(next));
                    }
                }
                return treeMap2;
            } catch (Exception unused) {
                treeMap = treeMap2;
            }
        } catch (Exception unused2) {
        }
        v0.b.c("SmartPhoneTag_GameBoosterCloudManager", "getBoosterDCSCmdInfo fail");
        return treeMap;
    }

    private TreeMap<String, TreeMap<String, String>> K(String str, JSONObject jSONObject) {
        String str2;
        if (str == null || str.isEmpty()) {
            return null;
        }
        TreeMap<String, TreeMap<String, String>> treeMap = new TreeMap<>();
        w0(treeMap, str, J(jSONObject, str));
        Iterator<String> it = this.f234b.iterator();
        while (it.hasNext()) {
            String str3 = str + "#" + it.next();
            for (String str4 : this.f235c) {
                if ("MGAME".equals(str4)) {
                    str2 = str3 + "#" + str4;
                } else if ("TGAME".equals(str4)) {
                    str2 = str3;
                } else {
                    str2 = str3 + "#GameAndWechat";
                }
                w0(treeMap, str2, J(jSONObject, str2));
            }
        }
        return treeMap;
    }

    public static z L(Context context) {
        if (A == null) {
            synchronized (z.class) {
                if (A == null) {
                    A = new z(context);
                }
            }
        }
        return A;
    }

    private Map<String, List<c0.a>> M(String str, JSONObject jSONObject) {
        List<c0.a> listI;
        if (str == null || str.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.contains(str) && (listI = I(jSONObject, next)) != null) {
                v0.b.a("SmartPhoneTag_GameBoosterCloudManager", "updateKey2CmdMap, Key: " + next + ", cmds: " + listI);
                map.put(next, listI);
            }
        }
        P(str, jSONObject, map);
        return map;
    }

    public static z0.a<String, String> N(int i2) {
        if (f232y.containsKey(Integer.valueOf(i2))) {
            return f232y.get(Integer.valueOf(i2));
        }
        return null;
    }

    public static int O(String str) {
        Integer num = f231x.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    private void P(String str, JSONObject jSONObject, Map<String, List<c0.a>> map) {
        if (jSONObject.has("reuse_cmd_config")) {
            try {
                HashSet hashSet = new HashSet();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.contains(str) && !next.startsWith(str)) {
                        hashSet.add(next);
                    }
                }
                JSONArray jSONArray = jSONObject.getJSONArray("reuse_cmd_config");
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    String[] strArrSplit = jSONArray.getString(i2).split(":");
                    if (strArrSplit.length == 2) {
                        String str2 = strArrSplit[0];
                        String str3 = strArrSplit[1];
                        if (str2.contains(str)) {
                            List<c0.a> orDefault = map.getOrDefault(str2, new ArrayList());
                            orDefault.addAll(0, map.getOrDefault(str3, new ArrayList()));
                            map.put(str2, orDefault);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    map.remove((String) it.next());
                }
                v0.b.a("SmartPhoneTag_GameBoosterCloudManager", str + " " + map.size());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private void Q() {
        z(this.f234b, new z0.a() { // from class: c0.g
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f213a.S((String) obj);
            }
        });
        z(this.f235c, new z0.a() { // from class: c0.h
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f214a.T((String) obj);
            }
        });
        z(this.f236d, new z0.a() { // from class: c0.i
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f215a.d0((String) obj);
            }
        });
        z(this.f237e, new z0.a() { // from class: c0.j
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f216a.e0((String) obj);
            }
        });
        z(this.f238f, new z0.a() { // from class: c0.k
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f217a.f0((String) obj);
            }
        });
        z(this.f239g, new z0.a() { // from class: c0.l
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f218a.g0((String) obj);
            }
        });
        z(this.f240h, new z0.a() { // from class: c0.m
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f219a.h0((String) obj);
            }
        });
        z(this.f241i, new z0.a() { // from class: c0.n
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f220a.i0((String) obj);
            }
        });
        z(this.f242j, new z0.a() { // from class: c0.o
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f221a.j0((String) obj);
            }
        });
        z(this.f243k, new z0.a() { // from class: c0.p
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f222a.k0((String) obj);
            }
        });
        z(this.f244l, new z0.a() { // from class: c0.q
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f223a.U((String) obj);
            }
        });
        z(this.f245m, new z0.a() { // from class: c0.r
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f224a.V((String) obj);
            }
        });
        z(this.f247o, new z0.a() { // from class: c0.s
            @Override // z0.a
            public final Object apply(Object obj) {
                return z.W((String) obj);
            }
        });
        z(this.f248p, new z0.a() { // from class: c0.t
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f225a.X((String) obj);
            }
        });
        z(this.f249q, new z0.a() { // from class: c0.u
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f226a.Y((String) obj);
            }
        });
        z(this.f246n, new z0.a() { // from class: c0.v
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f227a.Z((String) obj);
            }
        });
        z(this.f250r, new z0.a() { // from class: c0.w
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f228a.a0((String) obj);
            }
        });
        z(this.f251s, new z0.a() { // from class: c0.x
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f229a.b0((String) obj);
            }
        });
        z(this.f252t, new z0.a() { // from class: c0.y
            @Override // z0.a
            public final Object apply(Object obj) {
                return this.f230a.c0((String) obj);
            }
        });
    }

    private void R() {
        for (g.a aVar : g.a.values()) {
            try {
                Object objNewInstance = ((Class) aVar.a()).getConstructor(Context.class).newInstance(this.f255w);
                if (objNewInstance instanceof g.b) {
                    s0((g.b) objNewInstance);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String S(String str) {
        String str2;
        if (com.xiaomi.joyose.utils.x.j(this.f255w, "CALCULATE_TARGET_FPS_" + str)) {
            str2 = "CALCULATE_TARGET_FPS_" + str;
        } else {
            str2 = "TARGET_FPS_" + str;
        }
        return com.xiaomi.joyose.utils.x.h(this.f255w, str2, "60");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String T(String str) {
        return com.xiaomi.joyose.utils.z.p(this.f255w).q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String U(String str) {
        return "DEN_" + this.f255w.getResources().getDisplayMetrics().densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String V(String str) {
        int iH = com.xiaomi.joyose.smartop.gamebooster.control.u.b(this.f255w).h(str, -1);
        if (iH == -1) {
            return "YS_RE_NONE";
        }
        return "YS_RE_" + iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String W(String str) {
        return t.e.c() == 1 ? "MISR_ON" : "MISR_OFF";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String X(String str) {
        int i2 = Settings.System.getInt(this.f255w.getContentResolver(), "is_kaware_mode", 0);
        if (i2 == 1) {
            return "K_ON";
        }
        if (i2 != 2) {
            return i2 != 3 ? "K_OFF" : "K_ON3";
        }
        return "K_ON2";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String Y(String str) {
        return "YSRS_" + com.xiaomi.joyose.utils.x.h(this.f255w, "G_RenderResolution", "-1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String Z(String str) {
        return com.xiaomi.joyose.utils.x.h(this.f255w, "G_GraphicsAPI", "1").equals("2") ? "VK" : "GL";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String a0(String str) {
        if ((y0.f.d("persist.sys.multi_display_type", 1) & 15) == 4) {
            return Settings.Global.getInt(this.f255w.getContentResolver(), "device_posture", 0) == 1 ? "FOLD" : "UNFOLD";
        }
        return "FOLDNONE";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String b0(String str) {
        return com.xiaomi.joyose.smartop.gamebooster.scenerecognize.e.b(this.f255w).a() == 2 ? "10V10" : "5V5";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String c0(String str) {
        return f0.b.d(this.f255w).e() ? this.f252t.get(1) : this.f252t.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String d0(String str) {
        try {
            return Settings.System.getInt(this.f255w.getContentResolver(), "speed_mode") == 1 ? "SPEEDON" : "SPEEDOFF";
        } catch (Settings.SettingNotFoundException e2) {
            v0.b.a("SmartPhoneTag_GameBoosterCloudManager", "SPEED_mode error" + e2);
            return "SPEEDOFF";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String e0(String str) {
        Context context = this.f255w;
        StringBuilder sb = new StringBuilder();
        sb.append("SPECIAL_EFFECTS_");
        sb.append(str);
        return com.xiaomi.joyose.utils.x.c(context, sb.toString(), -1) == 1 ? "HDR" : "HDROFF";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String f0(String str) {
        return this.f254v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String g0(String str) {
        return com.xiaomi.joyose.utils.x.h(this.f255w, "GPU_TUNER_MODE_" + str, "STANDARD");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String h0(String str) {
        return this.f240h.get(com.xiaomi.joyose.enhance.a.p(this.f255w).k(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String i0(String str) {
        return b0.r2(this.f255w).p4() ? e0.a.j(this.f255w).h() : com.xiaomi.joyose.utils.z.p(this.f255w).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String j0(String str) {
        int iC = com.xiaomi.joyose.utils.x.c(this.f255w, "RAW_PICTURE_QUALITY_" + str, -1);
        int i2 = iC + (-1);
        return (iC < 0 || i2 < 0 || i2 >= this.f242j.size()) ? this.f242j.get(0) : this.f242j.get(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String k0(String str) {
        if (com.xiaomi.joyose.utils.v.a() != 0) {
            return "DDRNONE";
        }
        List listAsList = Arrays.asList(k0.c.n(this.f255w).b("sys/devices/system/cpu/bus_dcvs/DDR/available_frequencies").split(" "));
        int i2 = Integer.parseInt((String) listAsList.get(listAsList.size() - 1));
        v0.b.a("SmartPhoneTag_GameBoosterCloudManager", "ddrMaxFreq: " + i2);
        if (i2 < 2200000) {
            return "QCOMDDR4";
        }
        return i2 > 2200000 ? "QCOMDDR5" : "DDRNONE";
    }

    private void l0(String str, TreeMap<Float, String> treeMap) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split("\\|")) == null) {
            return;
        }
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(":");
            if (strArrSplit2.length == 2) {
                treeMap.put(Float.valueOf(strArrSplit2[0].trim()), strArrSplit2[1].trim());
            }
        }
    }

    private String m0(String str) {
        Map<String, String> mapK1 = b0.r2(this.f255w).k1();
        if (mapK1 != null && mapK1.size() != 0) {
            loop0: while (true) {
                String str2 = str;
                for (String str3 : mapK1.keySet()) {
                    if (str2.contains(str3) && mapK1.get(str3) != null) {
                        str = str2.replaceAll(str3, mapK1.get(str3));
                    }
                }
                break loop0;
            }
        }
        return str;
    }

    private void n0(String str, TreeMap<Float, String> treeMap) {
        if (str == null) {
            return;
        }
        for (String str2 : str.trim().split("\\$")) {
            String[] strArrSplit = str2.trim().split(":");
            if (strArrSplit.length == 2) {
                try {
                    treeMap.put(Float.valueOf(Float.parseFloat(strArrSplit[0].trim())), strArrSplit[1].trim());
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void o0(String str, HashMap<Integer, Float> map) {
        if (str != null) {
            try {
                String[] strArrSplit = str.split(" ");
                if (strArrSplit != null) {
                    for (String str2 : strArrSplit) {
                        String[] strArrSplit2 = str2.split(":");
                        if (strArrSplit2.length == 2) {
                            map.put(Integer.valueOf(strArrSplit2[0]), Float.valueOf(strArrSplit2[1]));
                        }
                    }
                }
            } catch (Exception unused) {
                map.clear();
            }
        }
    }

    public static ArrayList<Integer> p0(JSONObject jSONObject, String str) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        if (jSONObject.has(str)) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(Integer.valueOf(jSONArray.getInt(i2)));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    private void q0(String str, TreeMap<Integer, TreeMap<Float, String>> treeMap) {
        if (str != null) {
            TreeMap treeMap2 = new TreeMap();
            String[] strArrSplit = str.split(";");
            if (strArrSplit != null) {
                for (String str2 : strArrSplit) {
                    String[] strArrSplit2 = str2.split("#");
                    if (strArrSplit2.length == 2) {
                        try {
                            treeMap2.put(Integer.valueOf(strArrSplit2[0].trim()), strArrSplit2[1].trim());
                        } catch (Exception e2) {
                            v0.b.c("SmartPhoneTag_GameBoosterCloudManager", "parse pidFpsMap_T error : " + e2.toString());
                        }
                    }
                }
            }
            for (Integer num : treeMap2.keySet()) {
                String str3 = (String) treeMap2.get(num);
                TreeMap<Float, String> treeMap3 = new TreeMap<>();
                r0(str3, treeMap3);
                treeMap.put(num, treeMap3);
            }
        }
    }

    private void r0(String str, TreeMap<Float, String> treeMap) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(":");
            if (strArrSplit2.length == 2) {
                try {
                    treeMap.put(Float.valueOf(strArrSplit2[0].trim()), strArrSplit2[1].trim());
                } catch (Exception e2) {
                    v0.b.c("SmartPhoneTag_GameBoosterCloudManager", "parse pidOptString error : " + e2.toString());
                }
            }
        }
    }

    private void t0(SharedPreferences.Editor editor) {
        editor.putStringSet("sp_key_vrs_gamelist", null);
        editor.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(ArrayList<String> arrayList) {
        Intent intent = new Intent("com.xiaomi.joyose.HIGH_FPS_LIST");
        intent.putStringArrayListExtra("high_fps_list", arrayList);
        intent.setPackage("com.miui.powerkeeper");
        this.f255w.sendBroadcast(intent);
        Settings.Secure.putInt(this.f255w.getContentResolver(), "support_highfps", 1);
    }

    private int[] v0(String str, String str2) {
        String[] strArrSplit = str.split(str2);
        int length = strArrSplit.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = Integer.parseInt(strArrSplit[i2]);
        }
        return iArr;
    }

    private void w0(Map<String, TreeMap<String, String>> map, String str, TreeMap<String, String> treeMap) {
        if (treeMap != null) {
            map.put(str, treeMap);
        }
    }

    private void x(Map<String, c> map, String str, c cVar) {
        Set<String> set;
        b0 b0VarR2 = b0.r2(this.f255w);
        if (!b0VarR2.f2() || (set = b0VarR2.e2().get(str)) == null || set.size() == 0) {
            return;
        }
        for (String str2 : set) {
            map.put(str2, cVar);
            if (str2 != null && !str2.isEmpty() && !b0VarR2.o0(str2)) {
                b0VarR2.S(str2);
                b0VarR2.S5(str2, true);
            }
        }
        map.remove(str);
    }

    public static void y(String str, int i2) {
        if (f231x.containsValue(Integer.valueOf(i2))) {
            f231x.put(str, Integer.valueOf(i2));
        }
    }

    public void D(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f255w).n(fileDescriptor, printWriter, strArr);
    }

    public void E(String str, TreeMap<Float, Integer> treeMap) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(":");
            if (strArrSplit2.length == 2) {
                treeMap.put(Float.valueOf(strArrSplit2[0].trim()), Integer.valueOf(strArrSplit2[1].trim()));
            }
        }
    }

    @Override // h.c
    public void b(String str, long j2, String str2) throws Throwable {
        v0.b.d("SmartPhoneTag_GameBoosterCloudManager", "onMIUICloudConfigUpdate, configName: " + str + ", version: " + j2);
        if ("booster_config".equals(str)) {
            x0(str2, str, j2, false, -1);
        }
    }

    @Override // h.c
    public void c(String str, String str2, f.b bVar, String str3) {
    }

    @Override // h.c
    public void d(String str, f.b bVar, String str2, boolean z2, int i2) throws Throwable {
        v0.b.a("CloudStrategy", "on config update " + bVar.toString());
        if ("booster_config".equals(str)) {
            if (com.xiaomi.joyose.utils.x.b(this.f255w, "booster_use_miui_cloud", false)) {
                v0.b.d("SmartPhoneTag_GameBoosterCloudManager", "don't use jupiter anymore");
            } else {
                x0(str2, str, bVar.f2943d, z2, i2);
            }
        }
    }

    public void s0(g.b bVar) {
        this.f253u.add(bVar);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 99471. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public boolean x0(java.lang.String r117, java.lang.String r118, long r119, boolean r121, int r122) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 9947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.z.x0(java.lang.String, java.lang.String, long, boolean, int):boolean");
    }

    public void z(List<String> list, z0.a<String, String> aVar) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            f231x.put(it.next(), Integer.valueOf(f233z));
        }
        f232y.put(Integer.valueOf(f233z), aVar);
        f233z++;
    }
}
