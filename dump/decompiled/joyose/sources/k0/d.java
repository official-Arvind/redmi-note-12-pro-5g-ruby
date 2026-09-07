package k0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import com.miui.misight.mievent.MiSight;
import com.xiaomi.joyose.smartop.gamebooster.control.o;
import com.xiaomi.joyose.utils.h;
import com.xiaomi.joyose.utils.q;
import com.xiaomi.joyose.utils.z;
import java.io.File;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k0.e.a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static d f3145m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f3148b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f3150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3151e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f3143k = "SmartPhoneTag_" + d.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f3144l = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f3146n = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LinkedList<b> f3152f = new LinkedList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinkedList<String> f3153g = new LinkedList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LinkedList<String> f3154h = new LinkedList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3155i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f3156j = new a(y0.a.a().getLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k0.b f3149c = k0.b.c();

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            d.f3144l = true;
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f3158b;

        b() {
        }
    }

    private d(Context context) {
        this.f3147a = context;
        this.f3148b = c.n(this.f3147a);
    }

    private void b(b bVar) {
        this.f3152f.offerFirst(bVar);
        if (this.f3152f.size() > 20) {
            this.f3152f.pollLast();
        }
    }

    private void c(String str) {
        this.f3154h.offerFirst(str);
        if (this.f3154h.size() > 5) {
            this.f3154h.pollLast();
        }
    }

    private void d(String str) {
        this.f3153g.offerFirst(str);
        if (this.f3153g.size() > 2) {
            this.f3153g.pollLast();
        }
    }

    private e.a e(int i2) throws Throwable {
        e.a aVar;
        int iM = this.f3150d.b().m();
        int iD = q.d();
        int iL = com.xiaomi.joyose.enhance.a.p(this.f3147a).l(this.f3150d.c());
        int iMin = iD <= 0 ? iM : Math.min(iM, iD);
        if (iL > 0) {
            iMin = Math.min(iMin, iL);
        }
        int i3 = iMin - i2;
        float f2 = (i3 / iMin) * 100.0f;
        String str = f3143k;
        v0.b.a(str, "targetFPS: " + iM + " limitFPS: " + iD + " frameInsertLimitFPS: " + iL + " realTargetFPS: " + iMin + " curFPS: " + i2 + " jankGap: " + i3 + " jankPercent: " + f2);
        int iD2 = this.f3149c.d();
        int iE = this.f3149c.e();
        int iF = this.f3149c.f();
        boolean zL = this.f3149c.l();
        StringBuilder sb = new StringBuilder();
        sb.append("collectDebugLogByLevel, alwaysOnCondition: ");
        sb.append(zL);
        v0.b.a(str, sb.toString());
        if (!zL && f2 < iD2 && f2 < iE && f2 < iF) {
            return null;
        }
        String strL = this.f3148b.l();
        this.f3151e = System.currentTimeMillis();
        e eVar = this.f3150d;
        Objects.requireNonNull(eVar);
        e.a aVar2 = eVar.new a(this.f3150d.b().b());
        aVar2.U(this.f3150d.b().i());
        aVar2.c0(this.f3150d.b().l());
        aVar2.I(this.f3150d.b().c());
        aVar2.S(this.f3150d.b().g());
        aVar2.q(this.f3150d.b().a());
        aVar2.Y(this.f3150d.b().k());
        aVar2.W(this.f3150d.b().j());
        aVar2.i0(this.f3150d.b().o());
        aVar2.N(this.f3150d.b().e());
        aVar2.M(this.f3150d.b().d());
        aVar2.X(iMin);
        aVar2.e0(iM);
        aVar2.O(iD);
        aVar2.Q(strL);
        aVar2.z(i2);
        aVar2.E(i3);
        aVar2.L(f2);
        aVar2.C(com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3147a).t());
        aVar2.Z(r0.a.c(this.f3147a).a(this.f3150d.b().b()));
        aVar2.p();
        o.g(this.f3147a).b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("current jank percent is ");
        sb2.append(f2);
        sb2.append(" isCPUPause ");
        sb2.append(!o.g(this.f3147a).f1457c);
        sb2.append(" ismMisightEnable ");
        sb2.append(b0.r2(this.f3147a).y4());
        v0.b.c("MiEventController", sb2.toString());
        if (f2 >= 40.0f && !o.g(this.f3147a).f1457c && b0.r2(this.f3147a).y4()) {
            o.k(MiSight.constructEvent(902052160, "packageName", this.f3150d.c(), "targetFPS", Integer.valueOf(iM), "dynamic fps", Integer.valueOf(iD), "currentFPS", Integer.valueOf(i2), "boosterPolicy", this.f3148b.b("/sys/module/migt/parameters/boost_policy"), "governorInfo", this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_governor").toString(), "currentCPUFreq", this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_cur_freq").toString(), "currentGPUFreq", this.f3148b.k(), "cpuOnlineInfo", Arrays.toString(h.d()), "curScalingMax", this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_max_freq").toString(), "curScalingMin", this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_min_freq").toString(), "glkMax", this.f3148b.b("/sys/module/migt/parameters/glk_maxfreq"), "perfMode", z.p(this.f3147a).q(), "virtualSensorTemp", this.f3148b.t(), "displayRefreshRate", Float.valueOf(this.f3148b.m(this.f3147a))));
        }
        if (o.g(this.f3147a).c()) {
            o.k(MiSight.constructEvent(902051001, "packageName", this.f3150d.c(), "targetFPS", Integer.valueOf(iM), "realTargetFPS", Integer.valueOf(iD), "currentFPS", Integer.valueOf(i2), "boosterPolicy", this.f3148b.b("/sys/module/migt/parameters/boost_policy"), "governorInfo", this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_governor").toString(), "currentGPUFreq", this.f3148b.k(), "curScalingMax", this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_max_freq").toString(), "curScalingMin", this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_min_freq").toString(), "perfMode", z.p(this.f3147a).q(), "virtualSensorTemp", this.f3148b.t(), "currentCPUFreq", this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_cur_freq").toString(), "glkMax", this.f3148b.b("/sys/module/migt/parameters/glk_maxfreq"), "displayRefreshRate", Float.valueOf(this.f3148b.m(this.f3147a))));
        }
        if (zL || f2 >= iD2) {
            aVar = aVar2;
            aVar.P(1);
            aVar.y(this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_cur_freq").toString());
            aVar.u(this.f3148b.g("/sys/devices/system/cpu/cpu{0}/dcvsh_freq_limit").toString());
            aVar.w(this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_max_freq").toString());
            aVar.x(this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_min_freq").toString());
            aVar.v(this.f3148b.i().toString());
            aVar.A(this.f3148b.k());
            aVar.k0(this.f3148b.j());
            aVar.K(this.f3148b.o());
            aVar.f0(this.f3148b.q());
            aVar.j0(this.f3148b.t());
            aVar.s(this.f3148b.f());
            aVar.J(y.d.e(this.f3147a));
            aVar.t(this.f3148b.b("/sys/module/migt/parameters/boost_policy"));
            aVar.G(this.f3148b.b("/sys/module/migt/parameters/glk_minfreq"));
            aVar.F(this.f3148b.b("/sys/module/migt/parameters/glk_maxfreq"));
            aVar.a0(this.f3148b.b("/proc/sys/walt/sched_group_downmigrate"));
            aVar.b0(this.f3148b.b("/proc/sys/walt/sched_group_upmigrate"));
            aVar.H(this.f3148b.g("/sys/devices/system/cpu/cpu{0}/cpufreq/scaling_governor").toString());
            aVar.D(this.f3148b.m(this.f3147a));
            aVar.V(z.p(this.f3147a).q());
            aVar.g0(this.f3148b.b("/sys/class/thermal/thermal_message/sconfig"));
            Map<String, String> mapA = this.f3149c.a();
            StringBuilder sb3 = new StringBuilder();
            for (String str2 : mapA.keySet()) {
                String strB = c.n(this.f3147a).b(mapA.get(str2));
                sb3.append(str2);
                sb3.append(":");
                sb3.append(strB);
                sb3.append("\n");
            }
            aVar.B(sb3.toString());
            List<String> listH = this.f3150d.b().h();
            int size = listH.size();
            if (size > 5) {
                listH = listH.subList(size - 5, size);
            }
            if (listH.isEmpty()) {
                aVar.T("none");
            } else {
                aVar.T(listH.toString());
                listH.clear();
            }
        } else {
            aVar = aVar2;
        }
        if (f2 >= iE) {
            aVar.P(2);
            aVar.r(this.f3148b.u(this.f3150d.c()));
            StringBuilder sb4 = new StringBuilder();
            List<Integer> listN = this.f3150d.b().n();
            int i4 = 0;
            while (i4 < listN.size()) {
                String strR = this.f3148b.r(listN.get(i4).intValue(), this.f3150d.b().b());
                i4++;
                sb4.append(i4);
                sb4.append(".");
                sb4.append(strR);
            }
            aVar.h0(sb4.toString().trim());
            aVar.R(this.f3148b.p(this.f3150d.c(), this.f3150d.f()));
        }
        if (this.f3149c.m() && f2 >= iF) {
            aVar.P(3);
            if (this.f3149c.h() > 0) {
                if (g.q(this.f3147a).m("/data/system/whetstone/at/" + this.f3150d.c() + File.separator)) {
                    aVar.d0("dump AT: " + strL);
                } else {
                    aVar.d0("no AT");
                }
            } else {
                aVar.d0("AT disable");
            }
        }
        v0.b.a(f3143k, "log: " + aVar);
        return aVar;
    }

    private int h(int i2) {
        if (i2 > 300) {
            return 3;
        }
        if (i2 > 150) {
            return 2;
        }
        return i2 > 0 ? 1 : -1;
    }

    private void i(e.a aVar) {
        String strF = aVar.f();
        Date dateC = this.f3148b.c(strF);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateC);
        BlockingQueue<e.a> blockingQueueA = this.f3150d.a();
        Iterator<e.a> it = blockingQueueA.iterator();
        while (it.hasNext()) {
            String strF2 = it.next().f();
            Date dateC2 = this.f3148b.c(strF2);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(dateC2);
            calendar2.add(5, this.f3149c.g());
            if (calendar2.compareTo(calendar) >= 0) {
                break;
            }
            blockingQueueA.remove();
            v0.b.a(f3143k, "remove log: " + strF2);
        }
        blockingQueueA.add(aVar);
        v0.b.a(f3143k, "add log: " + strF);
    }

    private void m(JSONObject jSONObject) throws Throwable {
        if (jSONObject.has("sceneId")) {
            int i2 = jSONObject.getInt("sceneId");
            this.f3150d.b().N(i2 + " time:" + this.f3148b.l());
        }
        if (jSONObject.has("11")) {
            int i3 = jSONObject.getInt("11");
            this.f3150d.b().M(i3 + " time:" + this.f3148b.l());
        }
        if (jSONObject.has("12")) {
            int i4 = Integer.parseInt(jSONObject.getString("12"));
            if (i4 < 0) {
                return;
            }
            String strL = this.f3148b.l();
            b bVar = new b();
            bVar.f3157a = i4;
            bVar.f3158b = strL;
            int i5 = this.f3155i;
            if (i5 == -1 || !o(i5, i4)) {
                b(bVar);
            }
            this.f3155i = i4;
            this.f3150d.b().h().add(this.f3148b.l() + ":" + i4);
        }
        if (com.xiaomi.joyose.smartop.gamebooster.control.h.k(this.f3147a).l() || !jSONObject.has("fps")) {
            return;
        }
        double dOptDouble = jSONObject.optDouble("fps", -1.0d);
        p((int) Math.round(dOptDouble));
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3147a).y().d((int) Math.round(dOptDouble), this.f3150d.b().b());
    }

    public static d n(Context context) {
        if (f3145m == null) {
            synchronized (f3146n) {
                if (f3145m == null) {
                    f3145m = new d(context);
                }
            }
        }
        return f3145m;
    }

    private boolean o(int i2, int i3) {
        return h(i2) == h(i3);
    }

    private void r(int i2) {
        if (this.f3150d.d().isEmpty()) {
            this.f3150d.j(true);
            return;
        }
        String str = f3143k;
        v0.b.a(str, "sceneId: " + i2);
        v0.b.a(str, "currentGame.getGamingSceneIds().contains(sceneId): " + this.f3150d.d().contains(Integer.valueOf(i2)));
        e eVar = this.f3150d;
        eVar.j(eVar.d().contains(Integer.valueOf(i2)));
    }

    public void f(String str) throws Throwable {
        if (this.f3150d == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            List<Integer> listN = this.f3150d.b().n();
            if (this.f3150d.g() == 0) {
                listN.clear();
            }
            if (jSONObject.has("tid")) {
                if (listN.size() >= this.f3150d.g()) {
                    listN.clear();
                }
                listN.add(Integer.valueOf(jSONObject.optInt("tid", -1)));
            }
            if (jSONObject.has("7")) {
                this.f3150d.b().e0((int) Float.parseFloat(jSONObject.getString("7")));
            }
            if (jSONObject.has("8")) {
                this.f3150d.b().U(jSONObject.getInt("8"));
            }
            if (jSONObject.has("9")) {
                this.f3150d.b().c0(jSONObject.getInt("9"));
            }
            if (jSONObject.has("10")) {
                this.f3150d.b().I(jSONObject.getInt("10"));
            }
            if (jSONObject.has("43")) {
                this.f3150d.b().S(jSONObject.getInt("43"));
            }
            if (jSONObject.has("54")) {
                this.f3150d.b().q(jSONObject.getInt("54"));
            }
            if (jSONObject.has("52")) {
                this.f3150d.b().Y(jSONObject.getInt("52"));
            }
            if (jSONObject.has("53")) {
                this.f3150d.b().W(jSONObject.getInt("53"));
            }
            if (jSONObject.has("13")) {
                this.f3150d.b().i0(jSONObject.getInt("13"));
            }
            if (jSONObject.has("15")) {
                Matcher matcher = Pattern.compile("(\\d*\\.\\d*\\.\\d*\\.\\d*)\\:(\\d*)").matcher(jSONObject.getString("15"));
                if (matcher.find()) {
                    String strL = this.f3148b.l();
                    String[] strArrSplit = matcher.group().split("\\.");
                    String[] strArrSplit2 = strArrSplit[3].split("\\:");
                    String str2 = strL + " " + this.f3150d.c() + " " + g(strArrSplit[0]) + g(strArrSplit2[0]) + strArrSplit2[1];
                    c(str2);
                    v0.b.a(f3143k, "game server info : " + str2);
                }
            }
            if (jSONObject.has("sceneId")) {
                int i2 = jSONObject.getInt("sceneId");
                if ("com.tencent.tmgp.sgame".equals(this.f3150d.c()) && i2 == 7) {
                    d(this.f3148b.l());
                }
                if (this.f3150d.i(i2)) {
                    f3144l = false;
                    this.f3156j.sendEmptyMessageDelayed(1, 60000L);
                    if (k0.b.c().m() && k0.b.c().h() > 0) {
                        g.q(this.f3147a).t(this.f3147a);
                    }
                }
                if (this.f3150d.h(i2)) {
                    f3144l = false;
                    if (k0.b.c().m() && k0.b.c().h() > 0) {
                        g.q(this.f3147a).u(this.f3147a, this.f3150d.c());
                    }
                }
                r(i2);
            }
            if (this.f3150d.e()) {
                m(jSONObject);
            }
        } catch (JSONException e2) {
            v0.b.c(f3143k, "decode game data error");
            e2.printStackTrace();
        }
    }

    public String g(String str) {
        if (str.length() == 3) {
            return str;
        }
        if (str.length() == 2) {
            return "0" + str;
        }
        if (str.length() != 1) {
            return null;
        }
        return "00" + str;
    }

    public void j(PrintWriter printWriter) {
        printWriter.println("Dumping GameStart");
        Iterator<String> it = this.f3153g.iterator();
        while (it.hasNext()) {
            printWriter.println("Start time: " + it.next());
        }
        printWriter.println("Dumping GameStart done");
    }

    public void k(PrintWriter printWriter) {
        printWriter.println("Dumping netdelay");
        Iterator<String> it = this.f3154h.iterator();
        while (it.hasNext()) {
            printWriter.println(it.next());
        }
        for (b bVar : this.f3152f) {
            printWriter.println("time: " + bVar.f3158b + " delay: " + bVar.f3157a);
        }
        printWriter.println("Dumping netdelay done");
    }

    public void l(String str, String str2) {
        e eVar = this.f3150d;
        if (eVar == null || !eVar.c().equals(str)) {
            return;
        }
        v0.b.a(f3143k, "DLC support game " + str + " go to background");
        if (k0.b.c().m() && k0.b.c().h() > 0) {
            if (this.f3150d.e()) {
                g.q(this.f3147a).u(this.f3147a, this.f3150d.c());
            }
            g.q(this.f3147a).n(this.f3147a);
        }
        this.f3150d.j(false);
    }

    public void p(int i2) throws Throwable {
        e eVar;
        String str = f3143k;
        v0.b.a(str, "onFpsUpdate, fps: " + i2);
        if (System.currentTimeMillis() - this.f3151e < 20000) {
            v0.b.a(str, "don't reach LOG_INTERVAL");
            return;
        }
        if (this.f3149c.b() && (eVar = this.f3150d) != null && eVar.e() && f3144l) {
            int iM = this.f3150d.b().m();
            v0.b.a(str, "targetFPS:" + iM);
            if (iM == -1) {
                v0.b.c(str, "lost targetFPS msg");
                return;
            }
            e.a aVarE = e(i2);
            if (aVarE != null) {
                i(aVarE);
            }
        }
    }

    public void q(e eVar) {
        this.f3150d = eVar;
    }

    public void s(int i2, String str) {
        e eVar = this.f3150d;
        if (eVar == null || !eVar.b().b().equals(str)) {
            return;
        }
        if (y.b.f4261a.contains(str) || y.b.f4262b.contains(str)) {
            v0.b.a(f3143k, "updateTargetFps, targetFPS: " + i2 + ", gamePackageName: " + str);
            this.f3150d.b().e0(i2);
        }
    }
}
