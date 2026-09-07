package p0;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import c0.b0;
import com.xiaomi.joyose.IGameInfoUpdate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static l f3681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Set<String> f3682h = new LinkedHashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f3683i = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3684a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IGameInfoUpdate f3688e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, IGameInfoUpdate> f3685b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Boolean> f3686c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, Map<Integer, String>> f3687d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IBinder.DeathRecipient f3689f = new a();

    class a implements IBinder.DeathRecipient {
        a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            synchronized (l.this.f3685b) {
                Iterator it = l.this.f3685b.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    IBinder iBinderAsBinder = ((IGameInfoUpdate) entry.getValue()).asBinder();
                    if (!iBinderAsBinder.isBinderAlive()) {
                        iBinderAsBinder.unlinkToDeath(l.this.f3689f, 0);
                        l.this.k(((String) entry.getKey()).split("_")[0]);
                        it.remove();
                        v0.b.a("SmartPhoneTag_GameInfoToMiglManager", "Game process died, unregistered callbacks");
                        if (b0.r2(l.this.f3684a).k2().contains(entry.getKey())) {
                            for (j0.h hVar : j0.h.values()) {
                                hVar.g((String) entry.getKey(), false);
                            }
                        }
                    }
                }
            }
        }
    }

    public l(Context context) {
        this.f3684a = context;
    }

    public static l g(Context context) {
        if (f3681g == null) {
            synchronized (l.class) {
                if (f3681g == null) {
                    f3681g = new l(context);
                }
            }
        }
        return f3681g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map i(String str) {
        return new HashMap();
    }

    private void l(String str, String str2) {
        int i2 = Integer.parseInt(str2.split(" ")[0]);
        synchronized (this.f3687d) {
            this.f3687d.computeIfAbsent(str, new Function() { // from class: p0.k
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return l.i((String) obj);
                }
            }).put(Integer.valueOf(i2), str2);
        }
    }

    public void e(String str) {
        String str2 = str.split("_")[0];
        String str3 = str2 + "_mivk";
        synchronized (this.f3685b) {
            if (this.f3685b.containsKey(str2) && this.f3685b.containsKey(str3)) {
                IGameInfoUpdate iGameInfoUpdate = this.f3685b.get(str);
                this.f3688e = iGameInfoUpdate;
                iGameInfoUpdate.asBinder().unlinkToDeath(this.f3689f, 0);
                this.f3685b.remove(str);
                this.f3686c.put(str, Boolean.TRUE);
                v0.b.a("SmartPhoneTag_GameInfoToMiglManager", "pkgName: " + str + " has removed callback " + this.f3688e.toString().split("@")[1]);
                StringBuilder sb = new StringBuilder();
                sb.append("last callbacks: ");
                sb.append(this.f3685b);
                v0.b.a("SmartPhoneTag_GameInfoToMiglManager", sb.toString());
            } else {
                v0.b.a("SmartPhoneTag_GameInfoToMiglManager", "There is only one callback, removing " + str + " failed");
            }
        }
    }

    public void f() {
        if (f3682h != null) {
            synchronized (f3683i) {
                f3682h.clear();
            }
        }
    }

    public boolean h(String str) {
        return this.f3685b.containsKey(str);
    }

    public void j(String str, IGameInfoUpdate iGameInfoUpdate) {
        if (str == null || iGameInfoUpdate == null) {
            v0.b.a("SmartPhoneTag_GameInfoToMiglManager", "Failed to register GameInfoUpdate: name or callback is null.");
            return;
        }
        synchronized (this.f3685b) {
            if (this.f3685b.containsKey(str)) {
                this.f3685b.get(str).asBinder().unlinkToDeath(this.f3689f, 0);
            }
            this.f3685b.put(str, iGameInfoUpdate);
            iGameInfoUpdate.asBinder().linkToDeath(this.f3689f, 0);
            v0.b.a("SmartPhoneTag_GameInfoToMiglManager", "callback register success for " + str + ", callback: " + iGameInfoUpdate.toString().split("@")[1]);
            synchronized (this.f3687d) {
                Map<Integer, String> map = this.f3687d.get(str);
                if (map != null && !map.isEmpty()) {
                    Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        n(str, it.next().getValue());
                    }
                    this.f3687d.remove(str);
                }
            }
        }
    }

    public void k(String str) {
        String str2 = str + "_mivk";
        if (this.f3686c.containsKey(str)) {
            this.f3686c.remove(str);
        }
        if (this.f3686c.containsKey(str2)) {
            this.f3686c.remove(str2);
        }
    }

    public void m(List<String> list) {
        if (list == null) {
            return;
        }
        synchronized (f3683i) {
            f3682h.addAll(list);
            v0.b.a("SmartPhoneTag_GameInfoToMiglManager", "mSupportVulkanGame: " + f3682h);
        }
    }

    public void n(String str, String str2) {
        IGameInfoUpdate iGameInfoUpdate = this.f3685b.get(str);
        this.f3688e = iGameInfoUpdate;
        if (iGameInfoUpdate == null) {
            if (this.f3686c.getOrDefault(str, Boolean.FALSE).booleanValue()) {
                return;
            }
            l(str, str2);
            v0.b.a("SmartPhoneTag_GameInfoToMiglManager", "Failed to write game info: " + str2 + ", for: " + str + " because callback is null.");
            return;
        }
        try {
            iGameInfoUpdate.sendToMiGL(str2);
            v0.b.a("SmartPhoneTag_GameInfoToMiglManager", "writeGameInfoInMigl: " + str2 + ", for: " + str);
        } catch (RemoteException e2) {
            l(str, str2);
            v0.b.c("SmartPhoneTag_GameInfoToMiglManager", "Failed to write game info: " + str2 + ", for: " + str + " because of binder died.");
            e2.printStackTrace();
        }
    }

    public void o(String str, String str2) {
        String str3 = str + "_mivk";
        if (!f3682h.contains(str)) {
            n(str, str2);
        } else {
            n(str, str2);
            n(str3, str2);
        }
    }
}
