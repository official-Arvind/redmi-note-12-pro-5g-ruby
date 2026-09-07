package b0;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import v0.b;
import z.j;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f58c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f59d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f60a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Set<Integer>> f61b = new HashMap();

    private a(Context context) {
        this.f60a = context.getApplicationContext();
    }

    public static a b(Context context) {
        if (f58c == null) {
            synchronized (f59d) {
                if (f58c == null) {
                    f58c = new a(context);
                }
            }
        }
        return f58c;
    }

    public void a(int i2, String str) {
        String str2;
        b.a("ChooseClusterController", "chooseClusterForTid, uid: " + i2 + ", config: " + str);
        if (str == null || str.isEmpty()) {
            return;
        }
        Set<Integer> hashSet = this.f61b.get(Integer.valueOf(i2));
        if (hashSet == null) {
            hashSet = new HashSet<>();
        }
        hashSet.clear();
        String[] strArrSplit = str.split(";");
        StringBuilder sb = new StringBuilder();
        for (String str3 : strArrSplit) {
            String[] strArrSplit2 = str3.split(":");
            if (strArrSplit2.length == 2) {
                String str4 = strArrSplit2[0];
                String str5 = strArrSplit2[1];
                if ("ip".equals(str5)) {
                    str2 = "/sys/module/migt/parameters/add_ip_group";
                } else if ("vip".equals(str5)) {
                    str2 = "/sys/module/migt/parameters/add_vip_group";
                }
                for (String str6 : str4.split("#")) {
                    try {
                        int i3 = Integer.parseInt(str6);
                        if (i3 > 0) {
                            sb.append(str2);
                            sb.append("#");
                            sb.append(i3);
                            sb.append(";");
                            hashSet.add(Integer.valueOf(i3));
                        }
                    } catch (NumberFormatException unused) {
                        b.c("ChooseClusterController", "chooseClusterForTid, error tid");
                    }
                }
            }
        }
        this.f61b.put(Integer.valueOf(i2), hashSet);
        if (sb.length() > 0 && sb.lastIndexOf(";") == sb.length() - 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
        b.a("ChooseClusterController", "chooseClusterForTid, exec cmd by GameBoosterRun, cmd: " + ((Object) sb));
        j.h(this.f60a).b(new String[]{sb.toString()}, null);
    }

    public void c(int i2) {
        Set<Integer> set = this.f61b.get(Integer.valueOf(i2));
        b.a("ChooseClusterController", "onGameBackground, uid: " + i2 + ", bindedTidSet: " + set);
        if (set == null || set.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            sb.append("/sys/module/migt/parameters/clean_user_group");
            sb.append("#");
            sb.append(iIntValue);
            sb.append(";");
        }
        if (sb.length() > 0 && sb.lastIndexOf(";") == sb.length() - 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
        b.a("ChooseClusterController", "onGameBackground, exec cmd by GameBoosterRun, uid: " + i2 + ", cmd: " + ((Object) sb));
        j.h(this.f60a).b(new String[]{sb.toString()}, null);
    }
}
