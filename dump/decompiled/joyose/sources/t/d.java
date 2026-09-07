package t;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public class d implements u0.a, com.xiaomi.joyose.enhance.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static d f4118e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4120b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4121c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f4122d;

    public d(Context context) {
        this.f4119a = context;
        e.g();
        e.h(null, 0);
    }

    public static d a(Context context) {
        if (f4118e == null) {
            synchronized (d.class) {
                if (f4118e == null) {
                    f4118e = new d(context);
                }
            }
        }
        return f4118e;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean checkIfSupportFrameInsert(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceActionKeyIndex(String str) {
        return x.c(this.f4119a, "config_super_resolution_" + str, 0);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceDynamicFps(String str) {
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceStatus(String str) {
        if (e.f(this.f4119a, str)) {
            return x.c(this.f4119a, "config_super_resolution_" + str, 0);
        }
        v0.b.h("SmartPhoneTag_XiaomiSR", str + " is not support xiaomiSR");
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int[] getPictureEnhanceSupportType(String str) {
        return e.f(this.f4119a, str) ? new int[]{2} : new int[2];
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isContainsFrameInsert(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isEnhanceOn(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isFrameInsertWorking(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int isSupportEnhance(String str) {
        return !e.f(this.f4119a, str) ? 0 : 1;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isSupportSuperResolutionWithFrameInsert(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyCGame(boolean z2) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyPackageChange(String str, String str2) {
        this.f4122d = str;
        if (e.f(this.f4119a, str)) {
            v0.b.a("SmartPhoneTag_XiaomiSR", "notifyPackageChange: " + this.f4122d + " is onGameForeground");
            e.h(this.f4122d, 0);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onGameInSmallWindow(String str, int i2) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onTGPAParamsUpdate(String str, Object obj) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOff(String str) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOn(String str) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceOn(String str, boolean z2) {
        this.f4121c = z2;
        int i2 = (z2 && "TGAME".equals(z.p(this.f4119a).q())) ? 1 : 0;
        this.f4120b = i2;
        e.h(str, i2);
        v0.b.a("SmartPhoneTag_XiaomiSR", "setEnhanceOn, switchSR change update SR file: " + str + this.f4120b);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceStatus(String str, int i2) {
        v0.b.a("SmartPhoneTag_XiaomiSR", "setEnhanceStatus " + i2);
        if (e.f(this.f4119a, str)) {
            if (i2 != 2) {
                i2 = 0;
            }
            x.o(this.f4119a, "config_super_resolution_" + str, i2);
            g.J(this.f4119a).y(1004, f.v(this.f4119a).q());
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setPerformancePolicy(String str, int i2) {
    }

    @Override // u0.a
    public void sharedPreferencesUpdate(SharedPreferences sharedPreferences, String str) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void updateThermalConfig(String str) throws Throwable {
        if (this.f4121c && "MGAME".equals(str)) {
            h.f(this.f4119a).g();
            e.h(this.f4122d, 0);
            v0.b.a("SmartPhoneTag_XiaomiSR", "thermalConfig: " + str + "change SR file: " + this.f4122d + 0);
            Context context = this.f4119a;
            StringBuilder sb = new StringBuilder();
            sb.append("config_super_resolution_");
            sb.append(this.f4122d);
            x.o(context, sb.toString(), 0);
        }
        if ("TGAME".equals(str) && this.f4121c) {
            h.f(this.f4119a).g();
            e.h(this.f4122d, 1);
            v0.b.a("SmartPhoneTag_XiaomiSR", "thermalConfig: " + str + "change SR file: " + this.f4122d + 1);
            Context context2 = this.f4119a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("config_super_resolution_");
            sb2.append(this.f4122d);
            x.o(context2, sb2.toString(), 2);
        }
    }
}
