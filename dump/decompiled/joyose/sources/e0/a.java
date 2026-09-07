package e0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import miui.app.MiuiFreeFormManager;
import s0.c;
import v0.b;
import z.j;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static a f2916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Context f2917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Handler f2918r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b0 f2926g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ConcurrentHashMap<String, Set<String>> f2933n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f2915o = "SmartPhoneTag_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Object f2919s = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2920a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2921b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2922c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2923d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2924e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2925f = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2927h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f2928i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f2929j = "leave";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f2930k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2931l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<String> f2932m = new HashSet(2);

    /* JADX INFO: renamed from: e0.a$a, reason: collision with other inner class name */
    class HandlerC0026a extends Handler {
        public HandlerC0026a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1) {
                b.d(a.f2915o, "MSG_GAME_FOREGROUND");
                a.this.k();
                a.this.u(null);
                return;
            }
            if (i2 == 2) {
                b.d(a.f2915o, "MSG_GAME_BACKGROUND");
                a.this.r();
                return;
            }
            if (i2 == 3) {
                b.d(a.f2915o, "MSG_SMALL_WINDOW_CHANGED");
                a.this.u(null);
                return;
            }
            if (i2 == 4) {
                b.d(a.f2915o, "MSG_UPDATE_BOOSTER_ACTION");
                a.this.t();
            } else {
                if (i2 == 5) {
                    b.d(a.f2915o, "MSG_RESTORE_SMALL_WINDOW_STATUS");
                    a.this.r();
                    return;
                }
                b.h(a.f2915o, "unknown msg: " + message.what);
            }
        }
    }

    private a(Context context) {
        f2917q = context;
        b0 b0VarR2 = b0.r2(context);
        this.f2926g = b0VarR2;
        this.f2933n = b0VarR2.u3();
        HandlerThread handlerThread = new HandlerThread(f2915o);
        handlerThread.start();
        f2918r = new HandlerC0026a(handlerThread.getLooper());
    }

    private String i(String str) {
        synchronized (f2919s) {
            for (Map.Entry<String, Set<String>> entry : this.f2933n.entrySet()) {
                if (entry.getValue().contains(str)) {
                    return entry.getKey();
                }
            }
            return "leave";
        }
    }

    public static synchronized a j(Context context) {
        f2917q = context;
        if (f2916p == null) {
            synchronized (a.class) {
                if (f2916p == null) {
                    f2916p = new a(context);
                }
            }
        }
        return f2916p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (f2918r == null) {
            HandlerThread handlerThread = new HandlerThread(f2915o);
            handlerThread.start();
            f2918r = new HandlerC0026a(handlerThread.getLooper());
        }
        synchronized (f2919s) {
            if (this.f2933n.isEmpty()) {
                this.f2933n = this.f2926g.u3();
            }
        }
    }

    private boolean l() {
        return !this.f2933n.isEmpty();
    }

    private String m(String str) {
        String[] strArrSplit = str.split(";");
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplit) {
            int iIndexOf = str2.indexOf("#");
            if (iIndexOf != -1) {
                sb.append(str2.substring(0, iIndexOf + 1) + "0");
                sb.append(";");
            } else {
                sb.append(str2);
                sb.append(";");
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private void q() {
        b.a(f2915o, "releaseAllResource");
        this.f2933n.clear();
        this.f2927h = false;
        this.f2928i = "";
        this.f2929j = "leave";
        this.f2930k = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (this.f2930k.isEmpty()) {
            return;
        }
        String strG = g();
        String[] strArrSplit = strG.split(";");
        b.a(f2915o, "restoreSmallWindowCmd, run cmd: " + strG);
        j.h(f2917q).b(strArrSplit, null);
        this.f2930k = "";
    }

    private void s(int i2, int i3) {
        Handler handler = f2918r;
        if (handler == null) {
            b.h(f2915o, "mHandler is null");
            return;
        }
        if (handler.hasMessages(i2)) {
            f2918r.removeMessages(i2);
        }
        if (i3 > 0) {
            f2918r.sendEmptyMessageDelayed(i2, i3);
        } else {
            f2918r.sendEmptyMessage(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        int iK;
        if (this.f2926g.l4(this.f2928i)) {
            iK = g.J(f2917q).K(this.f2928i);
            String str = f2915o;
            b.d(str, "doAction, sceneId : " + iK + ", curActionName: " + this.f2929j);
            if (iK == -1) {
                iK = 10001;
                b.h(str, "sceneId error, change to default");
            }
        } else {
            iK = 1004;
        }
        g.J(f2917q).y(iK, this.f2928i);
    }

    public void e(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (b.e()) {
            for (Map.Entry<String, Set<String>> entry : this.f2933n.entrySet()) {
                printWriter.println("SmallWindows: config, action: " + entry.getKey() + " , appList: " + entry.getValue());
            }
        }
        printWriter.println("SmallWindows: ForePkgName: " + this.f2928i + " , IsGameForeground: " + this.f2927h + ", actionName: " + this.f2929j + ", sm: " + this.f2932m);
    }

    public String f(String str) {
        if ((!l() && this.f2927h) || this.f2932m.size() != 1) {
            return null;
        }
        try {
            String next = this.f2932m.iterator().next();
            int packageUid = f2917q.getApplicationContext().getPackageManager().getPackageUid(next, 0);
            String strConcat = str.replaceAll("sw#", "").concat("/sys/module/metis/parameters/freedom_window_app#" + packageUid + ";");
            if (strConcat.contains("cpus")) {
                strConcat = strConcat.replaceAll("cpus", "sys/module/metis/parameters/freedom_cpumask_val");
            }
            this.f2930k = strConcat;
            b.a(f2915o, "generateSmallWindowCmd, smPkg: " + next + ", smAppUid: " + packageUid + ", cmd: " + strConcat);
            return strConcat;
        } catch (PackageManager.NameNotFoundException e2) {
            b.c(f2915o, "NameNotFoundException: " + e2);
            return null;
        }
    }

    public String g() {
        if (!l() || this.f2930k.isEmpty() || this.f2932m.size() > 1) {
            return null;
        }
        String strM = m(this.f2930k);
        b.a(f2915o, "generateSmallWindowEndCmd, cmd: " + strM);
        return strM;
    }

    public String h() {
        return this.f2929j;
    }

    public void n(String str) {
        if (!str.isEmpty() && this.f2928i.equals(str)) {
            this.f2927h = false;
            this.f2928i = "";
        }
        s(2, 100);
    }

    public void o(String str) {
        if (str.isEmpty()) {
            return;
        }
        this.f2928i = str;
        this.f2927h = true;
        s(1, 0);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    public void p(int i2, MiuiFreeFormManager.MiuiFreeFormStackInfo miuiFreeFormStackInfo) {
        String str = miuiFreeFormStackInfo.packageName;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5 && i2 != 16 && i2 != 17) {
                        switch (i2) {
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                                this.f2932m.add(str);
                                break;
                            default:
                                b.h(f2915o, "unknown action: " + i2);
                                break;
                        }
                    } else {
                        this.f2932m.remove(str);
                    }
                } else {
                    this.f2932m.add(str);
                }
            } else {
                this.f2932m.remove(str);
            }
        } else {
            this.f2932m.add(str);
        }
        b.d(f2915o, "onSmallWindowChanged, action: " + i2 + " , actionName: " + MiuiFreeFormManager.actionToString(i2) + ", sm: " + this.f2932m);
        if (l()) {
            s(3, 100);
            if (this.f2932m.size() != 1) {
                s(5, 100);
            }
        }
    }

    public void u(String str) {
        if (this.f2926g.C2()) {
            v(str);
            return;
        }
        if (!l() && this.f2927h) {
            q();
            return;
        }
        if (str == null) {
            HashSet hashSet = new HashSet();
            Iterator<String> it = this.f2932m.iterator();
            while (it.hasNext()) {
                hashSet.add(i(it.next()));
            }
            if (hashSet.size() == 1) {
                str = (String) hashSet.iterator().next();
            } else {
                str = this.f2933n.containsKey("multiWindows") ? "multiWindows" : "leave";
            }
        }
        if (this.f2929j.equals(str)) {
            return;
        }
        this.f2929j = str;
        b.a(f2915o, "updateGameBoosterActionName, PkgName: " + this.f2928i + ", actionName: " + str + ", sm num: " + this.f2932m.size());
        s(4, 100);
        c.c(f2917q).f(str);
    }

    public void v(String str) {
        String strI;
        if (!l() && this.f2927h) {
            q();
            return;
        }
        if (this.f2931l && (str == null || this.f2933n.containsKey(str))) {
            b.a(f2915o, "VideoOrVoiceOrCall priority is higher, ignore " + str);
            return;
        }
        boolean z2 = true;
        if (str == null) {
            Iterator<String> it = this.f2932m.iterator();
            do {
                if (!it.hasNext()) {
                    strI = null;
                    break;
                }
                strI = i(it.next());
            } while ("leave".equals(strI));
            str = this.f2932m.size() > 1 ? null : strI;
            if (str == null) {
                str = (this.f2932m.isEmpty() || !this.f2933n.containsKey("multiWindows")) ? "leave" : "multiWindows";
            }
        } else {
            if (!str.equals("GameAndWechatVideoCall") && !str.equals("GameAndWechatVoiceCall") && !str.equals("GameAndWechat") && !str.equals("GameAndCall")) {
                z2 = false;
            }
            this.f2931l = z2;
            if (!z2 && "leave".equals(str)) {
                if (z.p(f2917q).n()) {
                    b.a(f2915o, "goto leave but float state , check action again");
                    u("GameAndWechat");
                    return;
                } else {
                    b.a(f2915o, "exit VideoOrVoiceOrCall , check small window again");
                    u(null);
                    return;
                }
            }
        }
        if (this.f2929j.equals(str)) {
            return;
        }
        this.f2929j = str;
        b.a(f2915o, "updateGameBoosterActionName, PkgName: " + this.f2928i + ", actionName: " + str + ", sm num: " + this.f2932m.size());
        s(4, 100);
        c.c(f2917q).f(str);
    }
}
