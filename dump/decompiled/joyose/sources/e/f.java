package e;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import c0.b0;
import c0.z;
import com.google.gson.JsonObject;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.teg.config.CloudConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import miui.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f implements h.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile f f2855l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f2858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f2859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConnectivityManager f2860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f2861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f2862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f2863g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, List<h.c>> f2864h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f2865i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Uri f2853j = Uri.parse("content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<String> f2854k = new ArrayList(Arrays.asList("common_config", "booster_config", "scene_recognize_config"));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f2856m = new Object();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f2867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2868c;

        a(String str, long j2, String str2) {
            this.f2866a = str;
            this.f2867b = j2;
            this.f2868c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.q(this.f2866a, this.f2867b, this.f2868c);
        }
    }

    class b extends ContentObserver {
        b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2, Uri uri) {
            super.onChange(z2, uri);
            if (uri == null || !uri.equals(Settings.System.getUriFor("support_common_vrs_app"))) {
                return;
            }
            String string = Settings.System.getString(f.this.f2857a.getContentResolver(), "support_common_vrs_app");
            v0.b.a("JoyoseCloudControlManager3", "update common vrsApps: " + string);
            i.a.b(f.this.f2857a).e(string);
        }
    }

    class c extends ConnectivityManager.NetworkCallback {
        c() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            CloudConfig.init(f.this.f2857a);
            boolean z2 = !networkCapabilities.hasCapability(11);
            boolean zV = Utils.v(f.this.f2857a);
            boolean zBooleanValue = y0.f.c("persist.sys.sc_allow_conn", false).booleanValue();
            StringBuilder sb = new StringBuilder();
            sb.append("network metered changed, network metered: ");
            sb.append(z2);
            sb.append(", deviceProvisioned: ");
            sb.append(zV);
            sb.append(", scAllowConn: ");
            sb.append(zBooleanValue);
            sb.append(", try to setNetworkAccessEnabled: ");
            sb.append(!z2 && zV && zBooleanValue);
            v0.b.d("JoyoseCloudControlManager3", sb.toString());
            f.this.w(!z2 && zV && zBooleanValue);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            CloudConfig.init(f.this.f2857a);
            v0.b.d("JoyoseCloudControlManager3", "network lost, try to setNetworkAccessEnabled: false");
            f.this.w(false);
        }
    }

    class d implements CloudConfig.ConfigObserver {
        d() {
        }

        @Override // com.xiaomi.teg.config.CloudConfig.ConfigObserver
        public void onChanged() {
            v0.b.d("JoyoseCloudControlManager3", "CloudConfigObserver, onChanged");
            v0.b.f("JoyoseCloudControlManager3", "CloudConfigObserver, onChanged");
            f.this.u();
        }
    }

    class e extends ContentObserver {
        public e(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2, Uri uri) {
            super.onChange(z2, uri);
            if (Settings.Secure.getUriFor("device_provisioned").equals(uri)) {
                CloudConfig.init(f.this.f2857a);
                boolean zP = f.p(f.this.f2857a);
                v0.b.d("JoyoseCloudControlManager3", "deviceProvisioned changed, try to setNetworkAccessEnabled: " + zP);
                f.this.w(zP);
                return;
            }
            if (f.f2853j.equals(uri)) {
                v0.b.d("JoyoseCloudControlManager3", "SettingCloudObserver notify");
                v0.b.f("JoyoseCloudControlManager3", "SettingCloudObserver notify");
                f.this.u();
            } else {
                v0.b.h("JoyoseCloudControlManager3", "unknown uri!");
                v0.b.a("JoyoseCloudControlManager3", "unknown uri: " + uri);
            }
        }
    }

    /* JADX INFO: renamed from: e.f$f, reason: collision with other inner class name */
    class C0024f extends BroadcastReceiver {
        C0024f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            v0.b.a("JoyoseCloudControlManager3", "receive broadcast: " + action);
            if (action == null) {
                return;
            }
            boolean z2 = true;
            if ("action_update_sc_network_allow".equals(action)) {
                CloudConfig.init(context);
                boolean booleanExtra = intent.getBooleanExtra("extra_network_status", false);
                v0.b.d("JoyoseCloudControlManager3", "sc_network_allow: " + booleanExtra);
                boolean zV = Utils.v(context);
                boolean zC = Utils.C(context);
                StringBuilder sb = new StringBuilder();
                sb.append("scAllowConn changed, wifiConnected: ");
                sb.append(zC);
                sb.append(", deviceProvisioned: ");
                sb.append(zV);
                sb.append(", scAllowConn: ");
                sb.append(booleanExtra);
                sb.append(", try to setNetworkAccessEnabled: ");
                sb.append(zC && zV && booleanExtra);
                v0.b.d("JoyoseCloudControlManager3", sb.toString());
                f.this.w(zC && zV && booleanExtra);
                return;
            }
            if (!"android.intent.action.PACKAGE_ADDED".equals(action)) {
                if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                    String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                    v0.b.a("JoyoseCloudControlManager3", "ACTION_PACKAGE_REMOVED, removedPackageName: " + schemeSpecificPart);
                    if (b0.r2(f.this.f2857a).o0(schemeSpecificPart)) {
                        v0.b.a("JoyoseCloudControlManager3", "ACTION_PACKAGE_REMOVED, removedGameName: " + schemeSpecificPart);
                        HashSet hashSet = new HashSet(x.g(f.this.f2857a, "INSTALLED_GAMES", new HashSet()));
                        if (hashSet.isEmpty()) {
                            return;
                        }
                        hashSet.remove(schemeSpecificPart);
                        x.s(f.this.f2857a, "INSTALLED_GAMES", hashSet);
                        return;
                    }
                    return;
                }
                return;
            }
            String schemeSpecificPart2 = intent.getData().getSchemeSpecificPart();
            if (!schemeSpecificPart2.equals("com.antutu.ABenchMark") && !schemeSpecificPart2.equals("com.antutu.benchmark.full")) {
                z2 = false;
            }
            if (z2 && TextUtils.isEmpty(b0.r2(f.this.f2857a).j1())) {
                f.this.u();
            }
            v0.b.a("JoyoseCloudControlManager3", "ACTION_PACKAGE_ADDED, addedPackageName: " + schemeSpecificPart2);
            if (b0.r2(f.this.f2857a).o0(schemeSpecificPart2)) {
                v0.b.a("JoyoseCloudControlManager3", "ACTION_PACKAGE_ADDED, addedGameName: " + schemeSpecificPart2);
                HashSet hashSet2 = new HashSet(x.g(f.this.f2857a, "INSTALLED_GAMES", new HashSet()));
                if (hashSet2.isEmpty()) {
                    v0.b.d("JoyoseCloudControlManager3", "ACTION_PACKAGE_ADDED, first game added, load booster_config, game: " + schemeSpecificPart2);
                    f.this.u();
                }
                hashSet2.add(schemeSpecificPart2);
                x.s(f.this.f2857a, "INSTALLED_GAMES", hashSet2);
            }
        }
    }

    private f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f2857a = applicationContext;
        a(c0.e.l(applicationContext), "common_config");
        a(z.L(applicationContext), "booster_config");
        this.f2862f = new Handler(Looper.getMainLooper());
        o(context);
        n(context);
        m();
        v();
        u();
    }

    private boolean h(Map<String, List<h.c>> map, h.c cVar, String str) {
        if (map == null) {
            return false;
        }
        if (!map.containsKey(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVar);
            map.put(str, arrayList);
            return true;
        }
        List<h.c> list = map.get(str);
        if (list == null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(cVar);
            map.put(str, arrayList2);
            return true;
        }
        if (list.contains(cVar)) {
            return false;
        }
        list.add(cVar);
        return true;
    }

    private boolean i(String str, long j2, String str2) {
        v0.b.a("JoyoseCloudControlManager3", "checkConfigValid, configName: " + str + ", version: " + j2 + ", params: " + str2);
        return (str == null || str.isEmpty() || "error".equals(str) || j2 < 0 || str2 == null || str2.isEmpty() || "error".equals(str2)) ? false : true;
    }

    public static f k(Context context) {
        if (f2855l == null) {
            synchronized (f2856m) {
                if (f2855l == null) {
                    f2855l = new f(context);
                }
            }
        }
        return f2855l;
    }

    private List<String> l(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List list = (List) y0.d.d(Class.forName("android.provider.MiuiSettings$SettingsCloudData"), "getCloudDataList", new Class[]{ContentResolver.class, String.class}, this.f2857a.getContentResolver(), str);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toString());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            v0.b.f("JoyoseCloudControlManager3", "getSettingConfigs exception!");
        }
        v0.b.a("JoyoseCloudControlManager3", "getSettingConfigs, moduleName: " + str + ", cloudData count: " + arrayList.size() + ", cloudDataStrList: " + arrayList);
        if ("booster_config".equals(str)) {
            v0.b.f("JoyoseCloudControlManager3", "getSettingConfigs, moduleName: " + str + ", cloudData count: " + arrayList.size());
        }
        return arrayList;
    }

    private void m() {
        v0.b.d("JoyoseCloudControlManager3", "initMIUICloudConfig");
        CloudConfig.init(this.f2857a);
        boolean zB = x.b(this.f2857a, "use_miui_staging_cloud_server", false);
        CloudConfig.setStagingModeEnabled(zB);
        v0.b.d("JoyoseCloudControlManager3", "initMIUICloudConfig, stagingMode: " + zB);
        boolean z2 = Build.IS_INTERNATIONAL_BUILD;
        v0.b.d("JoyoseCloudControlManager3", "initMIUICloudConfig, international: " + z2);
        CloudConfig.setIsInternationalVersion(z2);
        boolean zP = p(this.f2857a);
        v0.b.d("JoyoseCloudControlManager3", "initMIUICloudConfig, setNetworkAccessEnabled: " + zP);
        w(zP);
        CloudConfig.registerObserver(this.f2858b);
        CloudConfig.setUpdateInterval(780);
    }

    private void n(Context context) {
        this.f2860d = (ConnectivityManager) context.getSystemService("connectivity");
        c cVar = new c();
        this.f2861e = cVar;
        this.f2860d.registerDefaultNetworkCallback(cVar);
    }

    private void o(Context context) {
        C0024f c0024f = new C0024f();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_update_sc_network_allow");
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        com.xiaomi.joyose.utils.f.a(context, c0024f, intentFilter);
        this.f2859c = new e(this.f2862f);
        context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("device_provisioned"), false, this.f2859c);
        context.getContentResolver().registerContentObserver(f2853j, false, this.f2859c);
        this.f2858b = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean p(Context context) {
        boolean zV = Utils.v(context);
        boolean zC = Utils.C(context);
        boolean zBooleanValue = y0.f.c("persist.sys.sc_allow_conn", false).booleanValue();
        v0.b.d("JoyoseCloudControlManager3", "initMIUICloudConfig, deviceProvisioned: " + zV + ", wifiConnected: " + zC + ", scAllowConn: " + zBooleanValue);
        return zV && zC && zBooleanValue;
    }

    private void r(String str, long j2, String str2) {
        Handler handler = this.f2862f;
        if (handler == null) {
            return;
        }
        handler.post(new a(str, j2, str2));
    }

    private void s(String str, long j2, String str2) {
        q(str, j2, str2);
    }

    private String t(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        Cursor cursorB = com.xiaomi.joyose.smartop.smartp.a.b(context, str);
        if (cursorB == null || cursorB.getCount() <= 0) {
            v0.b.d("JoyoseCloudControlManager3", "no " + str + " in smart db");
        } else if (cursorB.moveToFirst()) {
            if (cursorB.getInt(3) != 0) {
                String string = cursorB.getString(1);
                int i2 = cursorB.getInt(4);
                String string2 = cursorB.getString(7);
                try {
                    jSONObject.put("config_name", string);
                    jSONObject.put("version", i2);
                    jSONObject.put("params", string2);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        if (cursorB != null) {
            cursorB.close();
        }
        return jSONObject.toString();
    }

    private void v() {
        this.f2857a.getContentResolver().registerContentObserver(Settings.System.getUriFor("support_common_vrs_app"), false, new b(this.f2862f));
        String string = Settings.System.getString(this.f2857a.getContentResolver(), "support_common_vrs_app");
        v0.b.a("JoyoseCloudControlManager3", "init common vrsApps: " + string);
        i.a.b(this.f2857a).e(string);
    }

    @Override // h.a
    public void a(h.c cVar, String str) {
        synchronized (this.f2863g) {
            if (h(this.f2864h, cVar, str)) {
                v0.b.g("JoyoseCloudControlManager3", "add observer success " + str);
            }
        }
    }

    @Override // h.a
    @Deprecated
    public void b(String str, String str2, f.b bVar, String str3, boolean z2, int i2) {
    }

    @Override // h.a
    @Deprecated
    public int c() {
        return 0;
    }

    @Override // h.a
    @Deprecated
    public void d(h.b bVar) {
    }

    public void j() {
        CloudConfig.unregisterObserver(this.f2858b);
        this.f2857a.getContentResolver().unregisterContentObserver(this.f2859c);
        this.f2860d.unregisterNetworkCallback(this.f2861e);
    }

    public void q(String str, long j2, String str2) {
        v0.b.d("JoyoseCloudControlManager3", "notify Observer config_key is " + str + ", version is " + j2);
        synchronized (this.f2863g) {
            List<h.c> list = this.f2864h.get(str);
            if (list != null && !list.isEmpty()) {
                Iterator<h.c> it = list.iterator();
                while (it.hasNext()) {
                    it.next().b(str, j2, str2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:115:0x0301  */
    /* JADX WARN: Code duplicated, block: B:117:0x031f  */
    /* JADX WARN: Code duplicated, block: B:120:0x033f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0343  */
    /* JADX WARN: Code duplicated, block: B:122:0x0347  */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x02b8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:115:0x0301, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x031f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x0347, please report this as an issue */
    public void u() {
        int i2;
        JsonObject jsonObject;
        String str;
        Iterator<String> it;
        int i3;
        int i4;
        int i5;
        String str2;
        String str3;
        long jOptLong;
        String str4;
        String str5;
        String str6;
        String strOptString;
        int i6;
        int i7;
        int i8;
        String str7;
        JsonObject asJsonObject;
        f fVar = this;
        JsonObject jsonObjectZ = h.z(fVar.f2857a);
        String str8 = "JoyoseCloudControlManager3";
        v0.b.a("JoyoseCloudControlManager3", "local profile object: " + jsonObjectZ);
        Iterator<String> it2 = f2854k.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            ArrayList arrayList = new ArrayList();
            CloudConfig.init(fVar.f2857a);
            List<String> dataLists = CloudConfig.getDataLists(next);
            int size = dataLists == null ? 0 : dataLists.size();
            v0.b.d(str8, "moduleName: " + next + ", joyoseDatabaseConfigs count: " + size);
            if (dataLists != null && !dataLists.isEmpty()) {
                arrayList.addAll(dataLists);
            }
            List<String> listL = fVar.l(next);
            int size2 = listL.size();
            v0.b.d(str8, "moduleName: " + next + ", systemDatabaseConfigs count: " + size2);
            if (!listL.isEmpty()) {
                arrayList.addAll(listL);
            }
            String str9 = "common_config";
            String str10 = "booster_config";
            if (!arrayList.isEmpty()) {
                if ("booster_config".equals(next)) {
                    x.n(fVar.f2857a, "booster_use_miui_cloud", true);
                } else if ("common_config".equals(next)) {
                    x.n(fVar.f2857a, "common_use_miui_cloud", true);
                } else if ("scene_recognize_config".equals(next)) {
                    x.n(fVar.f2857a, "scene_recognize_use_miui_cloud", true);
                }
            }
            String strT = fVar.t(fVar.f2857a, next);
            int i9 = strT.length() > 0 ? 1 : 0;
            v0.b.d(str8, "moduleName: " + next + ", smartPDatabaseConfigs count: " + i9);
            v0.b.a(str8, "moduleName: " + next + ", smartPDatabaseConfigs: " + strT);
            if (!strT.isEmpty()) {
                arrayList.add(strT);
            }
            if (jsonObjectZ == null || (asJsonObject = jsonObjectZ.getAsJsonObject(next)) == null) {
                i2 = 0;
            } else {
                String string = asJsonObject.toString();
                v0.b.a(str8, "moduleName: " + next + ", local config: " + string);
                arrayList.add(string);
                i2 = 1;
            }
            StringBuilder sb = new StringBuilder();
            int i10 = i9;
            String strOptString2 = "error";
            if (arrayList.size() > 0) {
                it = it2;
                long j2 = Long.MIN_VALUE;
                int i11 = 0;
                jsonObject = jsonObjectZ;
                int i12 = -1;
                int i13 = Integer.MAX_VALUE;
                while (true) {
                    str2 = str9;
                    if (i11 >= arrayList.size()) {
                        break;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject((String) arrayList.get(i11));
                        i6 = i2;
                        try {
                            String strOptString3 = jSONObject.optString("incremental", null);
                            i8 = size2;
                            if (TextUtils.isEmpty(strOptString3)) {
                                str8 = str8;
                                i7 = size;
                                str7 = str10;
                            } else {
                                try {
                                    String str11 = android.os.Build.VERSION.INCREMENTAL;
                                    i7 = size;
                                    try {
                                        int iIndexOf = strOptString3.indexOf("(");
                                        str7 = str10;
                                        try {
                                            int iIndexOf2 = strOptString3.indexOf(")");
                                            str8 = str8;
                                            try {
                                                boolean z2 = strOptString3.startsWith("~(") && strOptString3.endsWith(")");
                                                if (z2 && iIndexOf2 > iIndexOf) {
                                                    strOptString3 = strOptString3.substring(iIndexOf + 1, iIndexOf2);
                                                }
                                                if (z2 == Arrays.asList(strOptString3.split(",")).contains(str11)) {
                                                }
                                            } catch (JSONException e2) {
                                                e = e2;
                                                e.printStackTrace();
                                            }
                                        } catch (JSONException e3) {
                                            e = e3;
                                            str8 = str8;
                                        }
                                    } catch (JSONException e4) {
                                        e = e4;
                                        str8 = str8;
                                        str7 = str10;
                                        e.printStackTrace();
                                        i11++;
                                        str9 = str2;
                                        i2 = i6;
                                        size2 = i8;
                                        size = i7;
                                        str10 = str7;
                                        str8 = str8;
                                    }
                                } catch (JSONException e5) {
                                    e = e5;
                                    str8 = str8;
                                    i7 = size;
                                }
                                i11++;
                                str9 = str2;
                                i2 = i6;
                                size2 = i8;
                                size = i7;
                                str10 = str7;
                                str8 = str8;
                            }
                            int iOptInt = jSONObject.optInt("priority", 5);
                            long jOptLong2 = jSONObject.optLong("version", -1L);
                            sb.append(" {");
                            sb.append(iOptInt);
                            sb.append(",");
                            sb.append(jOptLong2);
                            sb.append("}");
                            if (iOptInt < i13 || (iOptInt == i13 && jOptLong2 > j2)) {
                                i13 = iOptInt;
                                i12 = i11;
                                j2 = jOptLong2;
                            }
                        } catch (JSONException e6) {
                            e = e6;
                            i7 = size;
                            i8 = size2;
                            str7 = str10;
                            e.printStackTrace();
                            i11++;
                            str9 = str2;
                            i2 = i6;
                            size2 = i8;
                            size = i7;
                            str10 = str7;
                            str8 = str8;
                        }
                    } catch (JSONException e7) {
                        e = e7;
                        i6 = i2;
                    }
                    i11++;
                    str9 = str2;
                    i2 = i6;
                    size2 = i8;
                    size = i7;
                    str10 = str7;
                    str8 = str8;
                }
                str = str8;
                i3 = i2;
                i4 = size;
                i5 = size2;
                str3 = str10;
                if (i12 >= 0 && i12 < arrayList.size()) {
                    try {
                        JSONObject jSONObject2 = new JSONObject((String) arrayList.get(i12));
                        strOptString = jSONObject2.optString("config_name", "error");
                        jOptLong = -1;
                        try {
                            jOptLong = jSONObject2.optLong("version", -1L);
                            strOptString2 = jSONObject2.optString("params", "error");
                        } catch (JSONException e8) {
                            e = e8;
                            e.printStackTrace();
                        }
                    } catch (JSONException e9) {
                        e = e9;
                        jOptLong = -1;
                        strOptString = "error";
                    }
                    str4 = strOptString2;
                    strOptString2 = strOptString;
                }
                str5 = str;
                v0.b.a(str5, "chosen config, moduleName: " + next + ", configName: " + strOptString2 + ", version: " + jOptLong + ", params: " + str4);
                str6 = str3;
                if (str6.equals(next)) {
                    v0.b.f(str5, next + ", C: sdk(" + i4 + ") sys(" + i5 + ") smartP(" + i10 + ") local(" + i3 + "), P&V: " + ((Object) sb));
                }
                if (i(strOptString2, jOptLong, str4)) {
                    v0.b.d(str5, "update " + next + ", version: " + jOptLong);
                    if (str6.equals(next)) {
                        v0.b.f(str5, "update " + next + ", version: " + jOptLong);
                    }
                    if (str2.equals(next)) {
                        s(strOptString2, jOptLong, str4);
                    } else {
                        r(strOptString2, jOptLong, str4);
                    }
                } else {
                    v0.b.c(str5, "update " + next + ", config is invalid!");
                }
                str8 = str5;
                fVar = this;
                jsonObjectZ = jsonObject;
                it2 = it;
            } else {
                jsonObject = jsonObjectZ;
                str = str8;
                it = it2;
                i3 = i2;
                i4 = size;
                i5 = size2;
                str2 = "common_config";
                str3 = "booster_config";
            }
            jOptLong = -1;
            str4 = "error";
            str5 = str;
            v0.b.a(str5, "chosen config, moduleName: " + next + ", configName: " + strOptString2 + ", version: " + jOptLong + ", params: " + str4);
            str6 = str3;
            if (str6.equals(next)) {
                v0.b.f(str5, next + ", C: sdk(" + i4 + ") sys(" + i5 + ") smartP(" + i10 + ") local(" + i3 + "), P&V: " + ((Object) sb));
            }
            if (i(strOptString2, jOptLong, str4)) {
                v0.b.d(str5, "update " + next + ", version: " + jOptLong);
                if (str6.equals(next)) {
                    v0.b.f(str5, "update " + next + ", version: " + jOptLong);
                }
                if (str2.equals(next)) {
                    s(strOptString2, jOptLong, str4);
                } else {
                    r(strOptString2, jOptLong, str4);
                }
            } else {
                v0.b.c(str5, "update " + next + ", config is invalid!");
            }
            str8 = str5;
            fVar = this;
            jsonObjectZ = jsonObject;
            it2 = it;
        }
    }

    public synchronized void w(boolean z2) {
        if (z2 != this.f2865i) {
            CloudConfig.setNetworkAccessEnabled(z2);
            this.f2865i = z2;
            v0.b.d("JoyoseCloudControlManager3", "real setNetworkAccessEnabled: " + z2);
        } else {
            v0.b.a("JoyoseCloudControlManager3", "network access status is already: " + z2);
        }
    }
}
