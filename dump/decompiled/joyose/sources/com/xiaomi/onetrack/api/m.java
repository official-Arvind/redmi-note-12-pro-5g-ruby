package com.xiaomi.onetrack.api;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OnMainThreadException;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.ServiceQualityEvent;
import com.xiaomi.onetrack.util.DeviceUtil;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2100a = "OneTrackImp";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ExecutorService f2101c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f2102b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f2103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f2104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Configuration f2105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OneTrack.ICommonPropertyProvider f2106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private OneTrack.IEventHook f2107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.xiaomi.onetrack.util.w f2108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2109j = false;

    public m(Context context, Configuration configuration) {
        Context applicationContext = context.getApplicationContext();
        this.f2103d = applicationContext;
        this.f2105f = configuration;
        c(applicationContext);
        Log.d(f2100a, "OneTrackImp init : " + configuration.toString());
        Log.d(f2100a, "OneTrackImp sdk ver : 2.2.3");
        com.xiaomi.onetrack.util.q.a(f2100a, "BuildConfig.NoImei:true");
    }

    private boolean j() {
        try {
            int componentEnabledSetting = com.xiaomi.onetrack.f.a.b().getPackageManager().getComponentEnabledSetting(new ComponentName("com.miui.analytics", as.f1969b));
            return componentEnabledSetting == 1 || componentEnabledSetting == 0;
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2100a, "enable error:" + e2.toString());
            return false;
        }
    }

    private static boolean k() {
        try {
            int i2 = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo("com.miui.analytics", 0).versionCode;
            if (i2 >= 2020062900) {
                return true;
            }
            com.xiaomi.onetrack.util.q.a(f2100a, "system analytics version: " + i2);
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.q.b(f2100a, "isSupportEmptyEvent error:" + th.getMessage());
        }
        return false;
    }

    private boolean l() {
        try {
            if (TextUtils.isEmpty(this.f2105f.getAdEventAppId()) || OneTrack.isUseSystemNetTrafficOnly()) {
                return true;
            }
            int i2 = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo("com.miui.analytics", 0).versionCode;
            com.xiaomi.onetrack.util.q.a(f2100a, "system analytics version: " + i2);
            return i2 >= 2022042900;
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.q.b(f2100a, "isSupportAdMonitor error:" + th.getMessage());
            return true;
        }
    }

    private void m() {
        f2101c.execute(new ad(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (com.xiaomi.onetrack.c.i.d()) {
            f2101c.execute(new ae(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        try {
            if (!f() && this.f2105f.getMode() == OneTrack.Mode.APP) {
                long jD = com.xiaomi.onetrack.f.a.d();
                String strA = a(jD, com.xiaomi.onetrack.f.a.c());
                String strA2 = com.xiaomi.onetrack.util.ab.A();
                if (TextUtils.isEmpty(strA2)) {
                    com.xiaomi.onetrack.util.ab.j(strA);
                    return;
                }
                JSONObject jSONObject = new JSONObject(strA2);
                long jOptLong = jSONObject.optLong("last_ver_code");
                String strOptString = jSONObject.optString("last_ver_name");
                if (jOptLong != jD) {
                    com.xiaomi.onetrack.util.ab.j(strA);
                    this.f2102b.a("onetrack_upgrade", h.a(jOptLong, strOptString, jD, com.xiaomi.onetrack.f.a.f(), this.f2105f, this.f2107h, this.f2108i, this.f2109j));
                }
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2100a, "trackUpgradeEvent error: " + e2.toString());
        }
    }

    private void d(Context context) {
        ((Application) context).registerActivityLifecycleCallbacks(new s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z2) {
        f2101c.execute(new w(this, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject f(String str) throws Throwable {
        try {
            OneTrack.ICommonPropertyProvider iCommonPropertyProvider = this.f2106g;
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.s.a(iCommonPropertyProvider != null ? iCommonPropertyProvider.getDynamicProperty(str) : null, false);
            String strA = com.xiaomi.onetrack.util.l.a(com.xiaomi.onetrack.util.s.a(this.f2105f));
            return com.xiaomi.onetrack.util.s.a(jSONObjectA, !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2100a, "getCommonProperty failed, e: " + e2.getMessage());
            return null;
        }
    }

    private boolean g() {
        if (this.f2105f.isOverrideMiuiRegionSetting()) {
            return TextUtils.equals(com.xiaomi.onetrack.util.r.m(), this.f2105f.getRegion());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        f2101c.execute(new t(this));
    }

    private boolean i() {
        if (com.xiaomi.onetrack.util.q.f2657a) {
            com.xiaomi.onetrack.util.q.a(f2100a, "enable:" + j() + " isSupportEmptyEvent: " + k() + "_isSupportAdMonitor():" + l());
        }
        return j() && k() && l();
    }

    private void c(Context context) {
        com.xiaomi.onetrack.util.q.a();
        com.xiaomi.onetrack.util.r.a(this.f2105f.isInternational(), this.f2105f.getRegion(), this.f2105f.getMode());
        if (f2101c == null) {
            f2101c = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        this.f2108i = new com.xiaomi.onetrack.util.w(this.f2105f);
        if (com.xiaomi.onetrack.util.r.b() && i() && g()) {
            com.xiaomi.onetrack.util.p.a().a(Boolean.TRUE);
            this.f2102b = new ap(this.f2105f, this.f2108i);
        } else {
            com.xiaomi.onetrack.util.p.a().a(Boolean.FALSE);
            this.f2102b = new an(context, this.f2105f, this.f2108i);
        }
        if (this.f2105f.getMode() == OneTrack.Mode.APP) {
            com.xiaomi.onetrack.util.r.a(this.f2105f.isOverrideMiuiRegionSetting());
            d(context);
            if (this.f2105f.isExceptionCatcherEnable()) {
                com.xiaomi.onetrack.util.i.a(new n(this, context));
            }
        }
        f2101c.execute(new y(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(String str) {
        boolean zA = com.xiaomi.onetrack.util.s.a(str);
        if (!zA) {
            com.xiaomi.onetrack.util.q.b(f2100a, String.format("Invalid eventname: %s. Eventname can only consist of numbers, letters, underscores ,and can not start with a number or \"onetrack_\" or \"ot_\"", str));
        }
        return !zA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        if ("onetrack_dau".equals(str) || "view".equals(str) || "ot_login".equals(str) || "ot_logout".equals(str)) {
            return false;
        }
        boolean zA = com.xiaomi.onetrack.util.s.a(str);
        if (!zA) {
            com.xiaomi.onetrack.util.q.b(f2100a, String.format("Invalid eventname: %s. Eventname can only consist of numbers, letters, underscores ,and can not start with a number or \"onetrack_\" or \"ot_\"", str));
        }
        return !zA;
    }

    public void b(Map<String, ? extends Number> map) {
        f2101c.execute(new p(this, map));
    }

    public void b(String str) {
        f2101c.execute(new aa(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject d(Map<String, Object> map) throws Throwable {
        try {
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.s.a(map, false);
            String strA = com.xiaomi.onetrack.util.l.a(com.xiaomi.onetrack.util.s.a(this.f2105f));
            return com.xiaomi.onetrack.util.s.a(jSONObjectA, !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f2100a, "getCommonPropertyForException failed, e: " + e2.getMessage());
            return null;
        }
    }

    public OneTrack.ICommonPropertyProvider b() {
        return this.f2106g;
    }

    public String b(Context context) throws OnMainThreadException {
        if (!com.xiaomi.onetrack.util.x.a()) {
            return DeviceUtil.k(context);
        }
        throw new OnMainThreadException("Can't call this method on main thread");
    }

    public boolean e() {
        return DeviceUtil.f();
    }

    public void a(String str, String str2, Map<String, Object> map) {
        f2101c.execute(new ag(this, str2, map, str));
    }

    public void a(String str, Map<String, Object> map) {
        f2101c.execute(new ah(this, str, map));
    }

    public void b(boolean z2) {
        if (this.f2105f.isUseCustomPrivacyPolicy()) {
            f2101c.execute(new af(this, z2));
        }
    }

    public boolean f() {
        if (!OneTrack.isDisable()) {
            return false;
        }
        com.xiaomi.onetrack.util.q.a(f2100a, "isDisable is true,Not allowed Track");
        return true;
    }

    public void a(String str, Map<String, Object> map, List<String> list) {
        f2101c.execute(new ai(this, str, map, list));
    }

    public void a(String str) {
        f2101c.execute(new aj(this, str));
    }

    public void d() {
        DeviceUtil.e();
    }

    public void a(String str, String str2, String str3, String str4, String str5, long j2, Map<String, Object> map) {
        f2101c.execute(new ak(this, map, str, str2, str3, str5, str4, j2));
    }

    public void d(boolean z2) {
        com.xiaomi.onetrack.util.oaid.a.a().a(z2);
    }

    public void a(Map<String, Object> map) {
        f2101c.execute(new al(this, map));
    }

    public void a(String str, Object obj) {
        f2101c.execute(new am(this, obj, str));
    }

    public void a(String str, OneTrack.UserIdType userIdType, Map<String, Object> map, boolean z2) {
        f2101c.execute(new o(this, str, userIdType, z2, map));
    }

    public void a(String str, Number number) {
        f2101c.execute(new q(this, str, number));
    }

    public void a(Map<String, Object> map, boolean z2) {
        f2101c.execute(new r(this, z2, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, boolean z2) {
        f2101c.execute(new u(this, str, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j2) {
        f2101c.execute(new v(this, str, j2));
    }

    public void c(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        f2101c.execute(new x(this, map));
    }

    public void a() {
        f2101c.execute(new z(this));
    }

    public void c(String str) {
        f2101c.execute(new ab(this, str));
    }

    public void a(OneTrack.ICommonPropertyProvider iCommonPropertyProvider) {
        this.f2106g = iCommonPropertyProvider;
    }

    public String c() throws OnMainThreadException {
        if (!com.xiaomi.onetrack.util.x.a()) {
            return com.xiaomi.onetrack.util.p.a().b();
        }
        throw new OnMainThreadException("Can't call this method on main thread");
    }

    public String a(Context context) throws OnMainThreadException {
        if (!com.xiaomi.onetrack.util.x.a()) {
            return DeviceUtil.j(context);
        }
        throw new OnMainThreadException("Can't call this method on main thread");
    }

    public void c(boolean z2) {
        this.f2109j = z2;
    }

    public void a(ServiceQualityEvent serviceQualityEvent) {
        if (serviceQualityEvent == null) {
            return;
        }
        f2101c.execute(new ac(this, serviceQualityEvent));
    }

    public void a(boolean z2) {
        com.xiaomi.onetrack.util.q.f2657a = z2;
    }

    private String a(long j2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("last_ver_name", str);
        jSONObject.put("last_ver_code", j2);
        return jSONObject.toString();
    }

    public void a(OneTrack.IEventHook iEventHook) {
        this.f2107h = iEventHook;
        this.f2108i.a(iEventHook);
    }

    public String a(Intent intent) throws OnMainThreadException {
        if (!com.xiaomi.onetrack.util.x.a()) {
            if (intent != null && a.a().c()) {
                return a.a().a(intent);
            }
            com.xiaomi.onetrack.util.q.b(f2100a, "Not allowed to call,intent is null or Not specify the package name");
            return "";
        }
        throw new OnMainThreadException("Can't call this method on main thread");
    }
}
