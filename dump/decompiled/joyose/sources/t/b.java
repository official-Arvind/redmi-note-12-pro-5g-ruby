package t;

import android.content.Context;
import android.content.res.Configuration;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.xiaomi.joyose.enhance.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b f4108e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f4112d;

    private b(Context context) {
        v0.b.d("SmartPhoneTag_SR_MIFI", "XiaomiSRAndMIFIEnhanceContext");
        this.f4109a = context;
        this.f4112d = z.p(context).q();
        e.d();
    }

    private int a(String str) {
        return x.c(this.f4109a, "SR_MIFI_STATUE_" + str, 0);
    }

    public static b b(Context context) {
        if (f4108e == null) {
            synchronized (b.class) {
                if (f4108e == null) {
                    f4108e = new b(context);
                }
            }
        }
        return f4108e;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean checkIfSupportFrameInsert(String str) {
        v0.b.a("SmartPhoneTag_SR_MIFI", "checkIfSupportFrameInsert, packageName: " + str);
        return a.c(this.f4109a, str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceActionKeyIndex(String str) {
        int iA = a(str);
        v0.b.a("SmartPhoneTag_SR_MIFI", "getEnhanceActionKeyIndex, pkg: " + str + ", return " + iA);
        return iA;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceDynamicFps(String str) {
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceStatus(String str) {
        int iA = a(str);
        v0.b.a("SmartPhoneTag_SR_MIFI", "getEnhanceStatus, pkg: " + str + " status: " + iA);
        return iA;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int[] getPictureEnhanceSupportType(String str) {
        int[] iArr = new int[2];
        if (a.c(this.f4109a, str)) {
            iArr[0] = 1;
        }
        if (e.f(this.f4109a, str)) {
            iArr[1] = 2;
        }
        v0.b.a("SmartPhoneTag_SR_MIFI", "getPictureEnhanceSupportType, supportTye: " + Arrays.toString(iArr));
        return iArr;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isContainsFrameInsert(String str) {
        return a.c(this.f4109a, str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isEnhanceOn(String str) {
        int iA = a(str);
        v0.b.a("SmartPhoneTag_SR_MIFI", "isEnhanceOn: pkg: " + str + iA);
        return iA != 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isFrameInsertWorking(String str) {
        v0.b.a("SmartPhoneTag_SR_MIFI", "isFrameInsertWorking, pkg: " + str);
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int isSupportEnhance(String str) {
        v0.b.a("SmartPhoneTag_SR_MIFI", "isSupportEnhance, pkg: " + str);
        return 60;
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
        v0.b.a("SmartPhoneTag_SR_MIFI", "notifyPackageChange: current: " + str + ", prePkg: " + str2);
        this.f4110b = str;
        this.f4111c = str2;
        if (isEnhanceOn(str2)) {
            int iA = a(str2);
            if (iA == 1) {
                a.a(this.f4109a, str2, false);
            }
            if (iA == 2) {
                e.a(this.f4109a, str2);
            }
        }
        if (isEnhanceOn(str)) {
            int iA2 = a(str);
            if (iA2 == 1) {
                a.a(this.f4109a, str, true);
            }
            if (iA2 == 2) {
                e.b(this.f4109a, str, this.f4112d);
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onGameInSmallWindow(String str, int i2) {
        v0.b.a("SmartPhoneTag_SR_MIFI", "onGameInSmallWindow, pkgName: " + str + ", status: " + i2);
        a.a(this.f4109a, str, false);
        e.a(this.f4109a, str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onTGPAParamsUpdate(String str, Object obj) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOff(String str) {
        v0.b.a("SmartPhoneTag_SR_MIFI", "screen off, disable");
        e.a(this.f4109a, str);
        a.a(this.f4109a, str, false);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOn(String str) {
        int iA = a(str);
        v0.b.a("SmartPhoneTag_SR_MIFI", "screen on, enable: " + iA);
        if (iA == 1) {
            a.a(this.f4109a, str, true);
        } else if (iA == 2) {
            e.b(this.f4109a, str, this.f4112d);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceOn(String str, boolean z2) {
        v0.b.a("SmartPhoneTag_SR_MIFI", "setEnhanceOn, pkg: " + str + ", status: " + z2);
        if (z2) {
            return;
        }
        a.a(this.f4109a, str, false);
        e.a(this.f4109a, str);
        g.J(this.f4109a).y(1004, f.v(this.f4109a).q());
        v0.b.a("SmartPhoneTag_SR_MIFI", "setEnhanceOn,  disable SR and FI");
        if (str.equals(this.f4111c)) {
            return;
        }
        x.o(this.f4109a, "SR_MIFI_STATUE_" + str, 0);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceStatus(String str, int i2) {
        v0.b.a("SmartPhoneTag_SR_MIFI", "setEnhanceStatus, pkg: " + str + ", status: " + i2);
        if (i2 == 1) {
            a.a(this.f4109a, str, true);
            e.a(this.f4109a, str);
        }
        if (i2 == 2) {
            a.a(this.f4109a, str, false);
            if ("TGAME".equals(z.p(this.f4109a).q())) {
                e.b(this.f4109a, str, this.f4112d);
            }
        }
        x.o(this.f4109a, "SR_MIFI_STATUE_" + str, i2);
        g.J(this.f4109a).y(1004, f.v(this.f4109a).q());
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setPerformancePolicy(String str, int i2) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void updateThermalConfig(String str) throws Throwable {
        this.f4112d = str;
        int iA = a(this.f4110b);
        if ("MGAME".equals(str)) {
            if (iA == 2) {
                h.f(this.f4109a).g();
                e.a(this.f4109a, this.f4110b);
                v0.b.a("SmartPhoneTag_SR_MIFI", "thermalConfig: " + str + "change SR file: " + this.f4110b + 0);
            }
            if (iA == 1) {
                a.a(this.f4109a, this.f4110b, false);
                v0.b.a("SmartPhoneTag_SR_MIFI", "thermalConfig: " + str + ", change FI file: " + this.f4110b + 0);
            }
        }
        if ("TGAME".equals(str)) {
            if (iA == 2) {
                h.f(this.f4109a).g();
                e.b(this.f4109a, this.f4110b, this.f4112d);
                v0.b.a("SmartPhoneTag_SR_MIFI", "thermalConfig: " + str + "change SR file: " + this.f4110b + 1);
            }
            if (iA == 1) {
                a.a(this.f4109a, this.f4110b, true);
                v0.b.a("SmartPhoneTag_SR_MIFI", "thermalConfig: " + str + ", change FI file: " + this.f4110b + 1);
            }
        }
    }
}
