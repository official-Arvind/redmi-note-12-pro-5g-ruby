package v;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import c0.b0;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ot.pubsub.util.v;
import com.xiaomi.joyose.JoyoseJobScheduleService;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.j;
import com.xiaomi.joyose.utils.u;
import com.xiaomi.joyose.utils.x;
import e.h;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import miui.os.Build;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d implements u0.b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f4192l = "SmartPhoneTag_" + d.class.getSimpleName();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f4193m = {0, 1, 11, 2, 11, 3, 11, 4, 10, 7, 10, 8};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f4194n = {0, 5, 11, 6, 11, 3, 11, 4, 10, 7, 10, 8};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f4195o = {0, 1, 11, 2, 11, 3, 11, 4, 10, 7, 10, 9};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String[] f4196p = {"https://", "adv", "sec", "miui", "com", "gtglobal", "intl", "game", "pkg", "popGames", "/", "."};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static d f4197q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f4201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<String> f4202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Set<String> f4203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, Boolean> f4204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f4205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0047d f4206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Handler f4207j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4198a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4199b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4200c = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f4208k = false;

    class a extends ContentObserver {
        a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2, Uri uri) {
            super.onChange(z2, uri);
            if (Settings.Secure.getUriFor("device_provisioned").equals(uri)) {
                d.this.D();
                d.this.f4201d.getContentResolver().unregisterContentObserver(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b extends BroadcastReceiver {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            d.this.o(str);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !"android.intent.action.PACKAGE_ADDED".equals(intent.getAction())) {
                return;
            }
            v0.b.a(d.f4192l, "ACTION_PACKAGE_ADDED");
            Uri data = intent.getData();
            boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
            if (data == null || booleanExtra) {
                v0.b.d(d.f4192l, "gr nothing to do");
            } else {
                final String schemeSpecificPart = data.getSchemeSpecificPart();
                d.this.f4207j.post(new Runnable() { // from class: v.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4212a.b(schemeSpecificPart);
                    }
                });
            }
        }
    }

    private static class c extends Pair<String, String> {
        public c(String str, String str2) {
            super(str, str2);
            if (str == null) {
                throw new IllegalArgumentException("key may not be null");
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value may not be null");
            }
        }

        public String a() {
            return (String) ((Pair) this).first;
        }

        public String b() {
            return (String) ((Pair) this).second;
        }
    }

    /* JADX INFO: renamed from: v.d$d, reason: collision with other inner class name */
    private class C0047d extends BroadcastReceiver {
        private C0047d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zQ;
            if (intent == null || intent.getAction() == null) {
                return;
            }
            String action = intent.getAction();
            if (("android.net.conn.CONNECTIVITY_CHANGE".equalsIgnoreCase(action) || "action_update_sc_network_allow".equals(action)) && (zQ = d.this.q()) != d.this.f4208k) {
                v0.b.a(d.f4192l, "network access changed, try to updateGames " + zQ);
                d.this.f4208k = zQ;
                long jE = x.e(d.this.f4201d, "game_recognize", "last_update_time", 0L);
                if (!zQ || System.currentTimeMillis() - jE <= v.f901b) {
                    return;
                }
                v0.b.a(d.f4192l, "network access changed, updateGames!!");
                d.this.E();
            }
        }
    }

    private d(Context context) {
        this.f4201d = context;
        HandlerThread handlerThread = new HandlerThread(f4192l);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f4207j = handler;
        this.f4202e = new HashSet();
        this.f4203f = new HashSet();
        this.f4204g = new HashMap();
        c0.e.l(context).e(this);
        if (b0.r2(this.f4201d).Y3() != 0) {
            a();
        }
        s();
        handler.post(new Runnable() { // from class: v.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f4191a.w();
            }
        });
    }

    private Map<String, Boolean> A(List<String> list) throws Throwable {
        JSONArray jSONArrayOptJSONArray;
        HashMap map = new HashMap();
        if (q() && list != null && !list.isEmpty()) {
            String str = Build.IS_INTERNATIONAL_BUILD ? this.f4199b : this.f4198a;
            String strJoin = TextUtils.join(",", list);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new c("pkgs", strJoin));
                arrayList.add(new c("r", Build.getRegion()));
                arrayList.add(new c("from", "joyose"));
                String strB = B(str, arrayList);
                if (TextUtils.isEmpty(strB) || (jSONArrayOptJSONArray = new JSONObject(strB).optJSONArray("result")) == null) {
                    return map;
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    String str2 = list.get(i2);
                    boolean z2 = true;
                    if (jSONArrayOptJSONArray.optInt(i2) != 1) {
                        z2 = false;
                    }
                    map.put(str2, Boolean.valueOf(z2));
                }
            } catch (Exception e2) {
                v0.b.c(f4192l, e2.getMessage());
            }
        }
        return map;
    }

    private String B(String str, List<c> list) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        InputStream inputStream;
        Exception e2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        v0.b.a(f4192l, "request: " + str);
        try {
            HttpURLConnection httpURLConnectionY = y(new URL(str));
            httpURLConnectionY.setRequestMethod("POST");
            l(httpURLConnectionY, list);
            if (httpURLConnectionY.getResponseCode() == 200) {
                inputStream = httpURLConnectionY.getInputStream();
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                if (i2 == -1) {
                                    String string = byteArrayOutputStream.toString();
                                    inputStream.close();
                                    byteArrayOutputStream.close();
                                    return string;
                                }
                                byteArrayOutputStream.write(bArr, 0, i2);
                                th = th;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            v0.b.c(f4192l, e2.getMessage());
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            return "";
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e4) {
                    e2 = e4;
                    byteArrayOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
            }
        } catch (Exception e5) {
            byteArrayOutputStream = null;
            e2 = e5;
            inputStream = null;
        } catch (Throwable th4) {
            byteArrayOutputStream = null;
            th = th4;
            inputStream = null;
        }
        return "";
    }

    private void C() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (Map.Entry<String, Boolean> entry : this.f4204g.entrySet()) {
            if (entry.getValue().booleanValue()) {
                hashSet.add(entry.getKey());
            } else {
                hashSet2.add(entry.getKey());
            }
        }
        x.r(this.f4201d, "game_recognize", "netGames_true", hashSet);
        x.r(this.f4201d, "game_recognize", "netGames_false", hashSet2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if (!JoyoseJobScheduleService.a(this.f4201d, 17493103)) {
            JoyoseJobScheduleService.c(this.f4201d, v.f901b, 17493103, true);
            return;
        }
        this.f4203f = x.f(this.f4201d, "game_recognize", "popGames", new HashSet());
        String str = f4192l;
        v0.b.a(str, "pop game size: " + this.f4203f.size());
        Set<String> setF = x.f(this.f4201d, "game_recognize", "netGames_false", new HashSet());
        m(this.f4204g, setF, Boolean.FALSE);
        Set<String> setF2 = x.f(this.f4201d, "game_recognize", "netGames_true", new HashSet());
        m(this.f4204g, setF2, Boolean.TRUE);
        v0.b.a(str, "net game size: " + setF2.size());
        v0.b.a(str, "net non-game size: " + setF.size());
    }

    private void l(HttpURLConnection httpURLConnection, List<c> list) throws IOException {
        byte[] bytes = (list == null || list.isEmpty()) ? null : r(list).getBytes();
        if (bytes != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.addRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.write(bytes);
            dataOutputStream.close();
        }
    }

    private <K, V> void m(Map<K, V> map, Set<K> set, V v2) {
        if (map == null || set == null) {
            return;
        }
        Iterator<K> it = set.iterator();
        while (it.hasNext()) {
            map.put(it.next(), v2);
        }
    }

    private String n(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 : iArr) {
            sb.append(f4196p[i2]);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str) {
        if (this.f4202e.contains(str)) {
            v0.b.a(f4192l, str + " already in local");
            return;
        }
        if (this.f4203f.contains(str)) {
            v0.b.a(f4192l, str + " already in pop");
            return;
        }
        if (this.f4204g.containsKey(str)) {
            v0.b.a(f4192l, str + " already in net");
            return;
        }
        if (!u.j(this.f4201d, str)) {
            v0.b.a(f4192l, " not a third party app");
            return;
        }
        Map<String, Boolean> mapZ = z(str);
        if (mapZ != null && mapZ.isEmpty()) {
            mapZ.put(str, Boolean.FALSE);
        }
        this.f4204g.putAll(mapZ);
        String str2 = f4192l;
        v0.b.a(str2, "queryGameFromNet " + str + " " + mapZ.get(str));
        v0.b.d(str2, "qg " + str + " " + mapZ.get(str));
        C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q() {
        boolean zV = Utils.v(this.f4201d);
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f4201d.getSystemService("connectivity")).getActiveNetworkInfo();
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1;
        boolean zBooleanValue = y0.f.c("persist.sys.sc_allow_conn", false).booleanValue();
        boolean zV2 = v();
        v0.b.a(f4192l, "deviceProvisioned: " + zV + " ,isConnectWifi: " + z2 + " ,scAllowConn: " + zBooleanValue + " ,isMiuiSettingsPrivacyEnabled: " + zV2);
        return zV && z2 && zBooleanValue && zV2;
    }

    private String r(List<c> list) {
        StringBuilder sb = new StringBuilder();
        boolean z2 = true;
        try {
            for (c cVar : list) {
                if (!z2) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(cVar.a(), "UTF-8"));
                sb.append('=');
                sb.append(URLEncoder.encode(cVar.b(), "UTF-8"));
                z2 = false;
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e2) {
            v0.b.c(f4192l, "Encoding not supported " + e2.getMessage());
            return "";
        }
    }

    private void s() {
        if (Build.IS_INTERNATIONAL_BUILD) {
            this.f4199b = n(f4194n);
        } else {
            this.f4198a = n(f4193m);
            this.f4200c = n(f4195o);
        }
    }

    private void t() {
        JsonArray asJsonArray;
        if (j.g("odm/etc/game_recognize_list.json")) {
            JsonObject jsonObjectH = h.H("odm/etc/game_recognize_list.json");
            if (jsonObjectH != null && (asJsonArray = jsonObjectH.get("packageNames").getAsJsonArray()) != null) {
                for (int i2 = 0; i2 < asJsonArray.size(); i2++) {
                    this.f4202e.add(asJsonArray.get(i2).getAsString());
                }
            }
            v0.b.a(f4192l, "getGameFromLocalJson " + this.f4202e.size());
        }
    }

    public static d u(Context context) {
        if (f4197q == null) {
            synchronized (d.class) {
                if (f4197q == null) {
                    f4197q = new d(context);
                }
            }
        }
        return f4197q;
    }

    private boolean v() {
        if (!Build.IS_INTERNATIONAL_BUILD) {
            return true;
        }
        try {
            return ((Boolean) y0.d.d(Class.forName("android.provider.MiuiSettings$Privacy"), "isEnabled", new Class[]{Context.class, String.class}, this.f4201d, "com.miui.securitycenter")).booleanValue();
        } catch (Exception e2) {
            v0.b.c(f4192l, "isMiuiSettingsPrivacyEnabled error " + e2.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void w() {
        this.f4205h = new b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        com.xiaomi.joyose.utils.f.a(this.f4201d, this.f4205h, intentFilter);
        this.f4206i = new C0047d();
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter2.addAction("action_update_sc_network_allow");
        com.xiaomi.joyose.utils.f.a(this.f4201d, this.f4206i, intentFilter2);
        t();
        if (Utils.v(this.f4201d)) {
            D();
        } else {
            this.f4201d.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("device_provisioned"), false, new a(this.f4207j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() throws Throwable {
        JSONArray jSONArrayOptJSONArray;
        v0.b.a(f4192l, "interval to updateGames");
        if (q()) {
            try {
                x.q(this.f4201d, "game_recognize", "last_update_time", System.currentTimeMillis());
                String strB = B(this.f4200c, null);
                if (!TextUtils.isEmpty(strB) && (jSONArrayOptJSONArray = new JSONObject(strB).optJSONArray("packageNames")) != null) {
                    this.f4203f.clear();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i2, "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            this.f4203f.add(strOptString);
                        }
                    }
                    x.r(this.f4201d, "game_recognize", "popGames", this.f4203f);
                    v0.b.a(f4192l, "updatePopGame success " + this.f4203f.size());
                }
                Set<String> setF = x.f(this.f4201d, "game_recognize", "netGames_false", new HashSet());
                for (ApplicationInfo applicationInfo : u.d(this.f4201d)) {
                    if (!this.f4202e.contains(applicationInfo.packageName) && !this.f4203f.contains(applicationInfo.packageName) && !this.f4204g.containsKey(applicationInfo.packageName)) {
                        setF.add(applicationInfo.packageName);
                    }
                }
                ArrayList arrayList = new ArrayList(setF);
                if (!arrayList.isEmpty()) {
                    this.f4204g.putAll(A(arrayList));
                    C();
                }
                v0.b.a(f4192l, "updateNetGame finish " + arrayList.size());
            } catch (Exception e2) {
                v0.b.c(f4192l, e2.getMessage());
            }
        }
    }

    private HttpURLConnection y(URL url) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    private Map<String, Boolean> z(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return A(arrayList);
    }

    public void E() {
        this.f4207j.post(new Runnable() { // from class: v.b
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f4190a.x();
            }
        });
    }

    @Override // u0.b.a
    public void a() {
        String str = f4192l;
        v0.b.a(str, "before common_config size " + this.f4202e.size());
        this.f4202e.addAll(b0.r2(this.f4201d).A3());
        this.f4202e.addAll(c0.e.n());
        v0.b.a(str, "after common_config size " + this.f4202e.size());
    }

    public boolean p(String str) {
        if (this.f4202e.contains(str)) {
            v0.b.a(f4192l, str + " in local");
            return true;
        }
        if (this.f4203f.contains(str)) {
            v0.b.a(f4192l, str + " in popGame");
            return true;
        }
        if (!this.f4204g.containsKey(str)) {
            v0.b.a(f4192l, "package " + str + " not in any list");
            return false;
        }
        String str2 = f4192l;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" from net recoginize is ");
        Boolean bool = Boolean.TRUE;
        sb.append(bool.equals(this.f4204g.get(str)));
        v0.b.a(str2, sb.toString());
        return bool.equals(this.f4204g.get(str));
    }
}
