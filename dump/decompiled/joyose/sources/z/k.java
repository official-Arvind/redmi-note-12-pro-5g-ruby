package z;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.receiver.BoostRequestReceiver;
import com.xiaomi.joyose.utils.v;
import com.xiaomi.joyose.utils.x;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static k f4402d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f4405b = new a(y0.a.a().getLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4401c = "SmartPhoneTag_" + k.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f4403e = Arrays.asList("1", "2", "31", "32", "61", "62", "91", "92");

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                }
                Object obj = message.obj;
                if (obj == null) {
                    v0.b.a(k.f4401c, "handleMessage MSG_PERF_LOCK_RELEASE obj is null, return");
                    return;
                }
                int iIntValue = ((Integer) obj).intValue();
                v0.b.a(k.f4401c, "handleMessage MSG_PERF_LOCK_RELEASE handler:" + iIntValue);
                k.this.g(iIntValue);
                return;
            }
            Object obj2 = message.obj;
            if (obj2 != null) {
                String str = (String) obj2;
                if (TextUtils.isEmpty(str)) {
                    v0.b.a(k.f4401c, "handleMessage MSG_PERF_LOCK_ACQUIRE cmd is empty return");
                    return;
                }
                v0.b.a(k.f4401c, "handleMessage MSG_PERF_LOCK_ACQUIRE cmd:" + str);
                int iE = k.this.e(str);
                BoostRequestReceiver.f1508c = iE;
                if (iE == -1) {
                    v0.b.a(k.f4401c, "handleMessage MSG_PERF_LOCK_ACQUIRE fail");
                }
            }
        }
    }

    private k(Context context) {
        this.f4404a = context;
    }

    private void c(String str) {
        StringBuilder sb = new StringBuilder();
        String strI = x.i(this.f4404a, "perflock", "handle_id", null);
        sb.append(str);
        if (strI != null) {
            sb.append(";");
            sb.append(strI);
        }
        x.u(this.f4404a, "perflock", "handle_id", sb.toString());
    }

    private z.a i() {
        int iA = v.a();
        if (iA == 0) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 26 || i2 == 27) {
                return new b();
            }
            if (i2 >= 28) {
                if (i2 == 31) {
                    return new e();
                }
                return i2 >= 33 ? new f() : new c();
            }
            v0.b.c(f4401c, "do not support android version " + i2);
        } else {
            if (iA == 1) {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 34) {
                    return new h();
                }
                return i3 == 33 ? new g() : new d();
            }
            if (iA == 2) {
                return new i();
            }
            v0.b.c(f4401c, "do not support this platform");
        }
        return null;
    }

    public static k j(Context context) {
        if (f4402d == null) {
            f4402d = new k(context);
        }
        return f4402d;
    }

    public boolean b(String str) {
        z.a aVarI = i();
        return aVarI != null && aVarI.a(str) == 2;
    }

    public int d(String str) {
        z.a aVarI = i();
        if (aVarI == null) {
            return -1;
        }
        String[] strArrSplit = str.split("#");
        if (strArrSplit.length != 3) {
            v0.b.c(f4401c, "illegal cmd");
            return -1;
        }
        if (!strArrSplit[0].equals("perflock")) {
            v0.b.c(f4401c, "illegal cmd");
            return -1;
        }
        String[] strArrSplit2 = strArrSplit[1].split("_");
        int length = strArrSplit2.length;
        int[] iArr = new int[length];
        try {
            if (length % 2 != 0) {
                v0.b.c(f4401c, "illegal cmd");
                return -1;
            }
            if (v.a() == 2 && b0.r2(this.f4404a).v3()) {
                for (int i2 = 0; i2 < length; i2 += 2) {
                    if (f4403e.contains(strArrSplit2[i2])) {
                        s0.b.n(this.f4404a).q(s0.b.EnumC0044b.CpuLimit, "CpuLimit:1");
                        break;
                    }
                }
            }
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = Integer.valueOf(strArrSplit2[i3], 16).intValue();
            }
            int iIntValue = Integer.valueOf(strArrSplit[2]).intValue() * 1000;
            int iD = aVarI.d(iIntValue, iArr);
            v0.b.a(f4401c, "cmd:" + str + " handle:" + iD);
            if (iIntValue == 0) {
                c(String.valueOf(iD));
            }
            return iD;
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return -1;
        } catch (Exception e3) {
            e3.printStackTrace();
            return -1;
        }
    }

    public int e(String str) {
        z.a aVarI = i();
        if (aVarI == null) {
            v0.b.c(f4401c, "illegal cmd perf == null");
            return -1;
        }
        String[] strArrSplit = str.split("#");
        if (strArrSplit.length != 3) {
            v0.b.c(f4401c, "illegal cmd args.length:" + strArrSplit.length);
            return -1;
        }
        if (!strArrSplit[0].equals("perflock")) {
            v0.b.c(f4401c, "illegal cmd");
            return -1;
        }
        String[] strArrSplit2 = strArrSplit[1].split("_");
        int length = strArrSplit2.length;
        int[] iArr = new int[length];
        try {
            if (length % 2 != 0) {
                v0.b.c(f4401c, "illegal cmd");
                return -1;
            }
            for (int i2 = 0; i2 < length; i2++) {
                if (strArrSplit2[i2].startsWith("0x")) {
                    iArr[i2] = Integer.valueOf(strArrSplit2[i2].substring(2), 16).intValue();
                } else {
                    iArr[i2] = Integer.valueOf(strArrSplit2[i2]).intValue();
                }
            }
            return aVarI.d(Integer.valueOf(strArrSplit[2]).intValue() * 1000, iArr);
        } catch (NumberFormatException e2) {
            v0.b.a(f4401c, "boostAcquireByOthers NumberFormatException e:" + e2.getMessage());
            return -1;
        } catch (Exception e3) {
            v0.b.a(f4401c, "boostAcquireByOthers Exception e:" + e3.getMessage());
            return -1;
        }
    }

    public int f(String str) {
        z.a aVarI = i();
        if (aVarI == null) {
            v0.b.c(f4401c, "BoostFrameWork is null");
            return -1;
        }
        String[] strArrSplit = str.split("#");
        if (strArrSplit.length != 3) {
            v0.b.c(f4401c, "illegal cmd");
            return -1;
        }
        if (!strArrSplit[0].equals("perfhint")) {
            v0.b.c(f4401c, "illegal cmd");
            return -1;
        }
        String[] strArrSplit2 = strArrSplit[1].split("_");
        if (strArrSplit2.length % 3 != 0) {
            v0.b.c(f4401c, "illegal cmd");
            return -1;
        }
        try {
            int iIntValue = Integer.valueOf(strArrSplit2[0], 16).intValue();
            String str2 = strArrSplit2[1];
            int iIntValue2 = Integer.valueOf(strArrSplit2[2]).intValue();
            int iIntValue3 = Integer.valueOf(strArrSplit[2]).intValue();
            v0.b.d(f4401c, "hint is " + iIntValue + " userData is" + str2 + " data1 is " + iIntValue2 + " data3 is " + iIntValue3);
            return aVarI.e(iIntValue, str2, iIntValue2, iIntValue3);
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public int g(int i2) {
        z.a aVarI = i();
        if (aVarI == null) {
            return -1;
        }
        v0.b.a(f4401c, "release handle: " + i2);
        return aVarI.b(i2);
    }

    public void h(int i2, int i3) {
        z.a aVarI = i();
        if (aVarI == null) {
            return;
        }
        aVarI.c(i2, i3);
    }

    public void k(int i2, Object obj) {
        Handler handler = this.f4405b;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(i2, 0, 0, obj));
        }
    }
}
