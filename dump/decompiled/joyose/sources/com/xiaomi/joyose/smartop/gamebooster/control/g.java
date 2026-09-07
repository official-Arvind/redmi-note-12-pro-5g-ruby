package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import c0.b0;
import c0.e0;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static final String C = "SmartPhoneTag_" + g.class.getSimpleName();
    public static g D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f1304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z.j f1305b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f1308e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f1311h;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c f1324u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList<c> f1306c = new LinkedList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f1307d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HandlerThread f1309f = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f1312i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1313j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1314k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1315l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1316m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1317n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1318o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1319p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1320q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1321r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1322s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1323t = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private HashMap<String, StringBuilder> f1325v = new HashMap<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HashMap<String, StringBuilder> f1326w = new HashMap<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Map<String, Integer> f1327x = new HashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Map<String, Integer> f1328y = new HashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Set<Integer> f1329z = new HashSet(Arrays.asList(-1, 10004, 3, 5, 1004, 1051, 1052));
    private final Object A = new Object();
    public String B = "SPEEDOFF";

    class a extends ArrayList<String> {
        a() {
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            Iterator<String> it = iterator();
            if (!it.hasNext()) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            while (true) {
                sb.append(it.next());
                if (!it.hasNext()) {
                    return sb.toString();
                }
                sb.append('#');
            }
        }
    }

    class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    synchronized (g.this.f1307d) {
                        int i2 = data.getInt("SceneId");
                        int i3 = data.getInt("Handle");
                        String string = data.getString("ForPkgName");
                        if (i3 != -1) {
                            g.this.f1305b.i(i3);
                        }
                        g.this.S(string, i2);
                        g.this.f1306c.pollLast();
                        break;
                    }
                    return;
                case 2:
                    synchronized (g.this.f1307d) {
                        int i4 = data.getInt("SceneId");
                        g.this.f1310g = data.getString("ForPkgName");
                        c cVar = g.this.new c();
                        cVar.f1332a = i4;
                        g.this.f1324u = cVar;
                        ArrayList arrayList = new ArrayList();
                        if (g.this.f1306c.size() > 0) {
                            c cVar2 = (c) g.this.f1306c.getLast();
                            if (g.this.f1304a.A0(g.this.f1310g, cVar2.f1332a)) {
                                if (cVar2.f1333b != -1) {
                                    g.this.f1305b.i(cVar2.f1333b);
                                }
                                g gVar = g.this;
                                String[] strArrG = gVar.G(gVar.f1310g, cVar2.f1332a);
                                if (strArrG != null) {
                                    arrayList.addAll(Arrays.asList(strArrG));
                                }
                                g.this.f1306c.pollLast();
                                cVar2 = g.this.f1306c.size() > 0 ? (c) g.this.f1306c.getLast() : null;
                            }
                            int iY3 = g.this.f1304a.y3(g.this.f1310g, i4);
                            if (iY3 != -1) {
                                Iterator it = g.this.f1306c.iterator();
                                while (it.hasNext()) {
                                    c cVar3 = (c) it.next();
                                    if (cVar3.f1332a == iY3) {
                                        if (cVar3.f1333b != -1) {
                                            g.this.f1305b.i(cVar3.f1333b);
                                        }
                                        g gVar2 = g.this;
                                        String[] strArrG2 = gVar2.G(gVar2.f1310g, cVar3.f1332a);
                                        if (strArrG2 != null) {
                                            arrayList.addAll(Arrays.asList(strArrG2));
                                        }
                                        it.remove();
                                    }
                                }
                            }
                            if (cVar2 != null && cVar2.f1332a == i4 && g.this.f1308e.hasMessages(1)) {
                                g.this.f1308e.removeMessages(1);
                                g gVar3 = g.this;
                                gVar3.W(gVar3.f1310g, cVar2.f1333b, i4, g.this.f1304a.i3(g.this.f1310g, i4).e());
                                return;
                            }
                        }
                        if (g.this.f1304a.q3() && "com.tencent.tmgp.sgame".equals(g.this.f1310g)) {
                            if (g.this.f1316m && i4 != 8) {
                                return;
                            }
                            if (i4 == 8) {
                                g.this.f1316m = true;
                            }
                        }
                        g.this.V(cVar, (String[]) arrayList.toArray(new String[0]), data.getString("ExtraObj"));
                        return;
                    }
                case 3:
                default:
                    return;
                case 4:
                    x.m(g.this.f1311h, "game_monitor_record", "is_boosting", true);
                    return;
                case 5:
                    x.m(g.this.f1311h, "game_monitor_record", "is_boosting", false);
                    return;
                case 6:
                    try {
                        if (x.a(g.this.f1311h, "game_monitor_record", "is_boosting", false)) {
                            for (int i5 = 0; i5 < 60; i5++) {
                                if (g.this.f1304a.u1()) {
                                    g.this.Q();
                                } else {
                                    TimeUnit.SECONDS.sleep(1L);
                                }
                            }
                        }
                        if (x.b(g.this.f1311h, "trace_status", false)) {
                            k0.g.q(g.this.f1311h).n(g.this.f1311h);
                        }
                        break;
                    } catch (Exception unused) {
                        v0.b.c(g.C, "MSG_RESTORE_DEFAULT_FLAG");
                    }
                    g.this.O();
                    return;
                case 7:
                    synchronized (g.this.A) {
                        boolean z2 = data.getBoolean("Lite");
                        String string2 = data.getString("ForPkgName");
                        g.this.A((StringBuilder) (z2 ? g.this.f1326w.get(string2) : g.this.f1325v.get(string2)), z2);
                        g.this.f1314k = true;
                        break;
                    }
                    return;
                case 8:
                    if (g.this.f1315l) {
                        g.this.A((StringBuilder) g.this.f1325v.get(data.getString("ForPkgName")), false);
                        g.this.f1314k = true;
                        return;
                    }
                    return;
            }
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1334c;

        c() {
        }

        public String toString() {
            return this.f1332a + "";
        }
    }

    public g(Context context) {
        this.f1311h = context;
        this.f1304a = b0.r2(context);
        this.f1305b = z.j.h(context);
        a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(StringBuilder sb, boolean z2) {
        String[] strArrSplit = sb.toString().split(" ");
        String[] strArr = new String[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z2 ? "/dev/cpuset/gamelite/tasks" : "/dev/cpuset/game/tasks");
            sb2.append("#");
            sb2.append(strArrSplit[i2]);
            strArr[i2] = sb2.toString();
        }
        this.f1305b.b(strArr, null);
    }

    private String[] B(int i2) {
        e0 e0VarI3 = this.f1304a.i3(this.f1310g, i2);
        if (e0VarI3 == null) {
            return null;
        }
        Map<String, List<c0.a>> mapA = e0VarI3.a();
        int iC = e0VarI3.c();
        this.f1324u.f1334c = iC;
        List<c0.a> listC = C(i2, "booster", mapA, iC);
        c0(listC);
        v0.b.d(C, "BL: getBoost: block: " + this.f1321r + " blockNew: " + this.f1322s);
        return w(listC);
    }

    private List<c0.a> C(int i2, String str, Map<String, List<c0.a>> map, int i3) {
        if (this.f1304a.d4()) {
            v0.b.a(C, "getCmdsFromMapV2");
            return E(i2, str, map, i3);
        }
        v0.b.a(C, "getCmdsFromMapV1");
        return D(i2, str, map);
    }

    private List<c0.a> D(int i2, String str, Map<String, List<c0.a>> map) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (x.j(this.f1311h, "CALCULATE_TARGET_FPS_" + this.f1310g)) {
            str2 = "CALCULATE_TARGET_FPS_" + this.f1310g;
        } else {
            str2 = "TARGET_FPS_" + this.f1310g;
        }
        String strH = x.h(this.f1311h, str2, "60");
        String strQ = z.p(this.f1311h).q();
        this.B = "SPEEDOFF";
        try {
            if (Settings.System.getInt(this.f1311h.getContentResolver(), "speed_mode") == 1) {
                this.B = "SPEEDON";
            }
        } catch (Settings.SettingNotFoundException e2) {
            v0.b.a(C, "SPEED_mode error" + e2);
        }
        Context context = this.f1311h;
        StringBuilder sb = new StringBuilder();
        sb.append("SPECIAL_EFFECTS_");
        sb.append(this.f1310g);
        String str8 = x.c(context, sb.toString(), -1) == 1 ? "HDR" : "HDROFF";
        String strG = Utils.g();
        String strH2 = x.h(this.f1311h, "GPU_TUNER_MODE_" + this.f1310g, "STANDARD");
        String str9 = str + "#" + strH;
        if ("TGAME".equals(strQ)) {
            str3 = str9;
        } else {
            str3 = str9 + "#" + strQ;
        }
        if ("SPEEDOFF".equals(this.B)) {
            str4 = str3;
        } else {
            str4 = str3 + "#SPEEDON";
        }
        if ("HDR".equals(str8)) {
            str5 = str4 + "#HDR";
        } else {
            str5 = str4;
        }
        if (TextUtils.equals(strG, "null")) {
            str6 = str5;
        } else {
            str6 = str5 + "#" + strG;
        }
        if ("STANDARD".equals(strH2)) {
            str7 = str6;
        } else {
            str7 = str6 + "#" + strH2;
        }
        if (map == null) {
            v0.b.c(C, "key2CmdMap == null return null, sceneId: " + i2 + ", actionKey: " + str3);
            return null;
        }
        List<c0.a> list = map.get(str7);
        if (list == null) {
            list = map.get(str6);
        } else {
            str6 = str7;
        }
        if (list == null) {
            list = map.get(str5);
        } else {
            str5 = str6;
        }
        if (list == null) {
            list = map.get(str4);
        } else {
            str4 = str5;
        }
        if (list == null) {
            list = map.get(str3);
        } else {
            str3 = str4;
        }
        if (list == null) {
            list = map.get(str9);
        } else {
            str9 = str3;
        }
        if (list == null) {
            list = map.get(str);
            str9 = str;
        }
        v0.b.a(C, "sceneid: " + i2 + ", action_type: " + str + ", current_config: " + strH + "#" + strQ + "#" + this.B + "#" + str8 + "#" + strG + "#" + strH2 + ", trueKey: " + str9 + ", action: " + list);
        return list;
    }

    private List<c0.a> E(int i2, String str, Map<String, List<c0.a>> map, int i3) {
        if (map == null) {
            v0.b.c(C, "key2CmdMap == null return null");
            return null;
        }
        z0.a<String, String> aVarN = c0.z.N(c0.z.O(this.B));
        if (aVarN != null) {
            this.B = aVarN.apply(this.f1310g);
        }
        a aVar = new a();
        aVar.add("");
        for (int i4 = 1; i4 < c0.z.H(); i4++) {
            z0.a<String, String> aVarN2 = c0.z.N(i4);
            if (aVarN2 != null) {
                aVar.add(aVarN2.apply(this.f1310g));
            }
        }
        String str2 = str;
        int i5 = 0;
        for (String str3 : map.keySet()) {
            String[] strArrSplit = str3.split("#");
            int i6 = 0;
            for (int i7 = 1; i7 < strArrSplit.length; i7++) {
                String str4 = strArrSplit[i7];
                int iO = c0.z.O(str4);
                if (iO == -1 || !str4.equals(aVar.get(iO))) {
                    i6 = 0;
                    break;
                }
                i6++;
            }
            if (i6 > i5) {
                str2 = str3;
                i5 = i6;
            }
        }
        List<c0.a> list = map.get(str2);
        if (!this.f1329z.contains(Integer.valueOf(i3))) {
            this.f1327x.put(this.f1310g, Integer.valueOf(i3));
            Map<String, Integer> map2 = this.f1328y;
            String str5 = this.f1310g;
            map2.put(str5, Integer.valueOf(com.xiaomi.joyose.utils.c.b(this.f1311h, str5)));
        }
        x(i3, str2);
        v0.b.a(C, "sceneid: " + i2 + ", matchedSceneId: " + (i3 == -1 ? "ignore" : i3 + "") + ", action_type: " + str + aVar + ", trueKey: " + str2 + ", action: " + list);
        return list;
    }

    private String[] F() {
        return w(this.f1304a.t1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] G(String str, int i2) {
        List<c0.a> listC = C(i2, "end", this.f1304a.P1(str, i2), -1);
        c0(listC);
        v0.b.d(C, "BL: getEND block: " + this.f1321r + " blockNew: " + this.f1322s);
        return w(listC);
    }

    public static g J(Context context) {
        if (D == null) {
            D = new g(context);
        }
        return D;
    }

    private void N(String str, int i2, boolean z2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2));
        if (z2) {
            this.f1326w.put(str, sb);
        } else {
            this.f1325v.put(str, sb);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        String strI = x.i(this.f1311h, "perflock", "handle_id", null);
        if (strI != null) {
            for (String str : strI.split(";")) {
                this.f1305b.i(Integer.valueOf(str).intValue());
            }
            x.u(this.f1311h, "perflock", "handle_id", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (this.f1312i == null) {
            this.f1312i = F();
        }
        this.f1305b.b(this.f1312i, null);
    }

    private int R(String[] strArr, String str) {
        int iB;
        int i2;
        int i3 = this.f1322s;
        if (i3 == this.f1320q || i3 == (i2 = this.f1319p) || !(this.f1321r || i3 == i2)) {
            v0.b.d(C, "BL: Running action");
            iB = this.f1305b.b(strArr, str);
        } else {
            v0.b.d(C, "BL: donnot run action");
            iB = -1;
        }
        if (this.f1322s != this.f1320q) {
            d0();
        } else {
            this.f1322s = this.f1317n;
        }
        return iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(String str, int i2) {
        R(G(str, i2), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(c cVar, String[] strArr, String str) {
        ArrayList arrayList = new ArrayList();
        String[] strArrB = B(cVar.f1332a);
        if (strArr != null) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        if (strArrB != null) {
            arrayList.addAll(Arrays.asList(strArrB));
        }
        int iR = R((String[]) arrayList.toArray(new String[0]), str);
        if (strArrB == null) {
            return;
        }
        cVar.f1333b = iR;
        this.f1306c.addLast(cVar);
        e0 e0VarI3 = this.f1304a.i3(this.f1310g, cVar.f1332a);
        if (e0VarI3 == null) {
            v0.b.c(C, "runSceneActionLocked, sceneRecord is null");
            return;
        }
        int iE = e0VarI3.e();
        if (iE > 0) {
            W(this.f1310g, iR, cVar.f1332a, iE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(String str, int i2, int i3, int i4) {
        Message messageObtainMessage = this.f1308e.obtainMessage(1);
        Bundle bundle = new Bundle();
        bundle.putInt("Handle", i2);
        bundle.putInt("SceneId", i3);
        bundle.putString("ForPkgName", str);
        messageObtainMessage.setData(bundle);
        this.f1308e.sendMessageDelayed(messageObtainMessage, i4 * 1000);
    }

    private void a0() {
        HandlerThread handlerThread = this.f1309f;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a(C, "startWorking WorkingThread is alive, return");
            return;
        }
        HandlerThread handlerThread2 = new HandlerThread("game_booster_detector_thread");
        this.f1309f = handlerThread2;
        handlerThread2.start();
        b bVar = new b(this.f1309f.getLooper());
        this.f1308e = bVar;
        bVar.sendEmptyMessage(6);
    }

    private void c0(List<c0.a> list) {
        if (list == null) {
            return;
        }
        for (c0.a aVar : list) {
            if (aVar.a()) {
                this.f1322s = this.f1318o;
                return;
            } else if (aVar.b()) {
                this.f1322s = this.f1319p;
                return;
            } else {
                if (aVar.c()) {
                    this.f1322s = this.f1320q;
                    return;
                }
                this.f1322s = this.f1317n;
            }
        }
    }

    private void d0() {
        int i2 = this.f1322s;
        if (i2 == this.f1318o) {
            this.f1321r = true;
        } else if (i2 == this.f1319p) {
            this.f1321r = false;
        }
    }

    private String[] w(List<c0.a> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        String[] strArr = new String[list.size()];
        int i2 = 0;
        Iterator<c0.a> it = list.iterator();
        while (it.hasNext()) {
            strArr[i2] = it.next().f77b;
            i2++;
        }
        return strArr;
    }

    private void x(int i2, String str) {
        if (str.startsWith("booster") && this.f1304a.i3(this.f1310g, i2).g()) {
            for (c cVar : this.f1306c) {
                if (cVar.f1332a == i2 || cVar.f1334c == i2) {
                    if (cVar.f1333b != -1) {
                        v0.b.a(C, "release handle for sceneId: " + cVar.f1332a + ", handle: " + cVar.f1333b);
                        this.f1305b.i(cVar.f1333b);
                        cVar.f1333b = -1;
                    }
                }
            }
        }
    }

    public String[] H() {
        return w(this.f1304a.l2());
    }

    public String[] I() {
        return w(this.f1304a.m2());
    }

    public int K(String str) {
        Integer orDefault;
        int iIntValue = -1;
        Integer orDefault2 = this.f1328y.getOrDefault(str, -1);
        if (orDefault2 != null && orDefault2.intValue() == com.xiaomi.joyose.utils.c.b(this.f1311h, str) && str != null && !str.isEmpty() && (orDefault = this.f1327x.getOrDefault(str, -1)) != null) {
            iIntValue = orDefault.intValue();
        }
        v0.b.a(C, "getLastActionSceneIdByPackage, packageName: " + str + ", lastSceneId: " + iIntValue);
        return iIntValue;
    }

    public boolean L() {
        return this.f1316m;
    }

    public boolean M() {
        return this.f1313j;
    }

    public void P(String str) {
        this.f1315l = true;
        if (this.f1325v.containsKey(str) || this.f1326w.containsKey(str)) {
            Message messageObtainMessage = this.f1308e.obtainMessage(8);
            Bundle bundle = new Bundle();
            bundle.putString("ForPkgName", str);
            messageObtainMessage.setData(bundle);
            this.f1308e.sendMessageDelayed(messageObtainMessage, 5000L);
        }
    }

    public void T() {
        if (this.f1323t != -1) {
            z.k.j(this.f1311h).g(this.f1323t);
            this.f1323t = -1;
        }
        this.f1305b.b(H(), null);
    }

    public void U() {
        this.f1323t = this.f1305b.b(I(), null);
    }

    public void X(String str, int i2, boolean z2) {
        synchronized (this.A) {
            try {
                if (i2 < 0) {
                    return;
                }
                StringBuilder sb = z2 ? this.f1326w.get(str) : this.f1325v.get(str);
                if (sb == null) {
                    N(str, i2, z2);
                } else if (this.f1314k) {
                    N(str, i2, z2);
                    this.f1314k = false;
                    this.f1315l = false;
                } else {
                    sb.append(" ");
                    sb.append(String.valueOf(i2));
                }
                if (this.f1308e.hasMessages(7)) {
                    this.f1308e.removeMessages(7);
                }
                Message messageObtainMessage = this.f1308e.obtainMessage(7);
                Bundle bundle = new Bundle();
                bundle.putString("ForPkgName", str);
                bundle.putBoolean("Lite", z2);
                messageObtainMessage.setData(bundle);
                this.f1308e.sendMessageDelayed(messageObtainMessage, 3000L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Y(boolean z2) {
        this.f1316m = z2;
    }

    public void Z() {
        this.f1308e.sendEmptyMessage(4);
    }

    public void b0(String str) {
        ArrayList arrayList = new ArrayList();
        if (this.f1308e.hasMessages(1)) {
            this.f1308e.removeMessages(1);
        }
        synchronized (this.f1307d) {
            for (int size = this.f1306c.size() - 1; size >= 0; size--) {
                c cVar = this.f1306c.get(size);
                int i2 = cVar.f1333b;
                if (i2 != -1) {
                    this.f1305b.i(i2);
                }
                String[] strArrG = G(str, cVar.f1332a);
                if (strArrG != null) {
                    arrayList.addAll(Arrays.asList(strArrG));
                }
            }
            this.f1305b.b((String[]) arrayList.toArray(new String[0]), null);
            this.f1306c.clear();
        }
    }

    public void y(int i2, String str) {
        if (this.f1304a.c2()) {
            Message messageObtainMessage = this.f1308e.obtainMessage(2);
            Bundle bundle = new Bundle();
            bundle.putInt("SceneId", i2);
            bundle.putString("ForPkgName", str);
            messageObtainMessage.setData(bundle);
            this.f1308e.sendMessage(messageObtainMessage);
        }
    }

    public void z(int i2, String str, String str2) {
        if (this.f1304a.c2()) {
            Message messageObtainMessage = this.f1308e.obtainMessage(2);
            Bundle bundle = new Bundle();
            bundle.putInt("SceneId", i2);
            bundle.putString("ForPkgName", str);
            if (str2 != null) {
                bundle.putString("ExtraObj", str2);
            }
            messageObtainMessage.setData(bundle);
            this.f1308e.sendMessage(messageObtainMessage);
        }
    }
}
