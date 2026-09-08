package o000Oo0;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.android.camera.CameraAppImpl;
import com.android.camera.CameraSettings;
import com.android.camera.CameraSize;
import com.android.camera.SoundSetting;
import com.android.camera.Util;
import com.android.camera.aiaudio.AiAudioParameterManager;
import com.android.camera.data.data.config.ComponentConfigRatio;
import com.android.camera.log.Log;
import com.android.camera.statistic.MistatsConstants;
import com.mi.device.Common;
import com.mi.device.ConfigConstant;
import com.mi.device.SlowMotionEnum;
import com.ot.pubsub.util.t;
import com.xiaomi.camera.util.SystemProperties;
import com.xiaomi.camera.util.TypedValue;
import com.xiaomi.camera.videocast.VideoCastTileService;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.mimoji.common.utils.MimojiDumpUtil;
import com.xiaomi.renderengine.ColorSpace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.PatternSyntaxException;
import miuix.appcompat.app.floatingactivity.multiapp.MethodCodeHelper;
import miuix.miuixbasewidget.widget.AlphabetIndexer;
import miuix.util.HapticFeedbackCompat;

/* JADX INFO: compiled from: DataItemFeature.java */
/* JADX INFO: loaded from: classes3.dex */
public class OooO00o {

    /* JADX INFO: renamed from: OooOO0, reason: collision with root package name */
    public static final String f10352OooOO0 = "DataItemFeature";

    /* JADX INFO: renamed from: OooOO0O, reason: collision with root package name */
    public static final boolean f10353OooOO0O;

    /* JADX INFO: renamed from: OooOO0o, reason: collision with root package name */
    public static final boolean f10354OooOO0o;

    /* JADX INFO: renamed from: OooOOO, reason: collision with root package name */
    public static final boolean f10355OooOOO;

    /* JADX INFO: renamed from: OooOOO0, reason: collision with root package name */
    public static final boolean f10356OooOOO0;

    /* JADX INFO: renamed from: OooOOOO, reason: collision with root package name */
    public static final boolean f10357OooOOOO;

    /* JADX INFO: renamed from: OooOOOo, reason: collision with root package name */
    public static final int f10358OooOOOo = 0;

    /* JADX INFO: renamed from: OooOOo, reason: collision with root package name */
    public static final int f10359OooOOo = 2;

    /* JADX INFO: renamed from: OooOOo0, reason: collision with root package name */
    public static final int f10360OooOOo0 = 1;

    /* JADX INFO: renamed from: OooOOoo, reason: collision with root package name */
    public static final int f10361OooOOoo = 1;

    /* JADX INFO: renamed from: OooOo, reason: collision with root package name */
    public static final String[] f10362OooOo;

    /* JADX INFO: renamed from: OooOo0, reason: collision with root package name */
    public static final int f10363OooOo0 = 8;

    /* JADX INFO: renamed from: OooOo00, reason: collision with root package name */
    public static final int f10364OooOo00 = 4;

    /* JADX INFO: renamed from: OooOo0O, reason: collision with root package name */
    public static Float f10365OooOo0O = null;

    /* JADX INFO: renamed from: OooOo0o, reason: collision with root package name */
    public static final int f10366OooOo0o;

    /* JADX INFO: renamed from: OooOoO0, reason: collision with root package name */
    public static final boolean f10367OooOoO0 = false;

    /* JADX INFO: renamed from: OooO, reason: collision with root package name */
    public final TypedValue<ColorSpace.Description> f10368OooO;

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public String f10369OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public String f10370OooO0O0;

    /* JADX INFO: renamed from: OooO0OO, reason: collision with root package name */
    public String f10371OooO0OO;

    /* JADX INFO: renamed from: OooO0Oo, reason: collision with root package name */
    public String f10372OooO0Oo;

    /* JADX INFO: renamed from: OooO0o, reason: collision with root package name */
    public Boolean f10373OooO0o;

    /* JADX INFO: renamed from: OooO0o0, reason: collision with root package name */
    public Boolean f10374OooO0o0;

    /* JADX INFO: renamed from: OooO0oO, reason: collision with root package name */
    public Boolean f10375OooO0oO;

    /* JADX INFO: renamed from: OooO0oo, reason: collision with root package name */
    public Common f10376OooO0oo;

    /* JADX INFO: renamed from: o000Oo0.OooO00o$OooO00o, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataItemFeature.java */
    public class C0080OooO00o extends TypedValue<ColorSpace.Description> {

        /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
        public static final String f10377OooO0O0 = "persist.vendor.camera.EnableP3ColorSpace";

        public C0080OooO00o() {
        }

        @Override // com.xiaomi.camera.util.TypedValue
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public ColorSpace.Description create() {
            int iO000O = OooO00o.this.f10376OooO0oo.o000O();
            Log.d(OooO00o.f10352OooOO0, "TextureColorSpace: " + iO000O, new Object[0]);
            int iOoooo0o = OooO00o.this.f10376OooO0oo.Ooooo0o();
            Log.d(OooO00o.f10352OooOO0, "DisplayColorSpace: " + iOoooo0o, new Object[0]);
            if (iOoooo0o != ColorSpace.DISPLAY_P3_PASSTHROUGH.ordinal() || SystemProperties.getInt(f10377OooO0O0, 1) != 0) {
                return new ColorSpace.Description(iO000O, iOoooo0o);
            }
            Log.d(OooO00o.f10352OooOO0, "Display P3 disabled by property", new Object[0]);
            return ColorSpace.Description.DEFAULT;
        }
    }

    /* JADX INFO: compiled from: DataItemFeature.java */
    public static class OooO0O0 {

        /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
        public static final OooO00o f10379OooO00o = new OooO00o(null);
    }

    static {
        boolean z = Util.DEBUG;
        f10353OooOO0O = z && SystemProperties.getBoolean("camera.feature.clone", false);
        f10354OooOO0o = z && SystemProperties.getBoolean("camera.feature.saliencychecker", false);
        f10356OooOOO0 = z && SystemProperties.getBoolean("camera.ExternalFrameProcessor.power.test", false);
        f10355OooOOO = SystemProperties.getBoolean("debug.vendor.camera.app.quickshot.enable", false);
        f10357OooOOOO = SystemProperties.getBoolean("camera.lab.options", false);
        f10366OooOo0o = o000o0o0().o000OO0o(o000o0o0().o0O0oo() ? 2 : 1);
        f10362OooOo = new String[]{"KR", "JP"};
    }

    public /* synthetic */ OooO00o(C0080OooO00o c0080OooO00o) {
        this();
    }

    public static int o00000oO() {
        String str = o000Oo0.OooO0O0.f10381OooO00o;
        str.hashCode();
        switch (str) {
            case "thunder":
            case "rock":
            case "snow":
            case "veux":
            case "earth":
            case "frost":
            case "light":
                return Build.PRODUCT.contains("_p") ? 3 : -1;
            case "fog":
                return Build.PRODUCT.contains("_in2") ? 3 : -1;
            case "rubypro":
                return Util.MARKET_NAME.contains("YIBO") ? 3 : -1;
            default:
                return -1;
        }
    }

    public static OooO00o o000o0o0() {
        return OooO0O0.f10379OooO00o;
    }

    public static String o0OoOo0() {
        int i = SystemProperties.getInt("ro.boot.camera.config", 1);
        Log.d(f10352OooOO0, "this is ro.boot.camera.config" + i, new Object[0]);
        if (i != 0) {
            return i != 2 ? "" : "_pre";
        }
        return "_pro";
    }

    public boolean OooO() {
        return this.f10376OooO0oo.OooO();
    }

    public boolean OooO0O0() {
        return !o000Oo0.OooO0O0.f10388OooO0oo && this.f10376OooO0oo.OooO00o();
    }

    public boolean OooO0OO() {
        return this.f10376OooO0oo.OooO0O0();
    }

    public int OooO0Oo() {
        if (SystemProperties.getBoolean("debug.camera.compatsdk.enable", false)) {
            return 0;
        }
        return this.f10376OooO0oo.OooO0OO();
    }

    public boolean OooO0o() {
        return this.f10376OooO0oo.OooO0o();
    }

    public String OooO0o0() {
        return this.f10376OooO0oo.OooO0o0();
    }

    public int[] OooO0oO() {
        return this.f10376OooO0oo.OooO0oO();
    }

    public String OooO0oo() {
        return this.f10376OooO0oo.OooO0oo();
    }

    public boolean OooOO0() {
        return this.f10376OooO0oo.OooOO0();
    }

    public boolean OooOO0O() {
        return this.f10376OooO0oo.OooOO0O();
    }

    public boolean OooOO0o() {
        return this.f10376OooO0oo.OooOO0o();
    }

    public boolean OooOOO() {
        return this.f10376OooO0oo.OooOOO();
    }

    public boolean OooOOO0() {
        return this.f10376OooO0oo.OooOOO0();
    }

    public boolean OooOOOO() {
        return this.f10376OooO0oo.OooOOOO();
    }

    public boolean OooOOOo() {
        return this.f10376OooO0oo.OooOOo0();
    }

    public String OooOOo() {
        return this.f10376OooO0oo.OooOOoo();
    }

    public boolean OooOOo0() {
        return this.f10376OooO0oo.OooOOo();
    }

    public boolean OooOOoo() {
        return this.f10376OooO0oo.OooOo00();
    }

    public int OooOo() {
        return this.f10376OooO0oo.o0OoOo0();
    }

    public boolean OooOo0() {
        return this.f10376OooO0oo.OooOo0O();
    }

    public boolean OooOo00() {
        return this.f10376OooO0oo.OooOo0();
    }

    public String OooOo0O() {
        return this.f10376OooO0oo.OooOo0o();
    }

    public int OooOo0o() {
        return this.f10376OooO0oo.Ooooooo();
    }

    public int OooOoO() {
        return this.f10376OooO0oo.o00O0O();
    }

    public int OooOoO0() {
        return this.f10376OooO0oo.ooOO();
    }

    public boolean OooOoOO() {
        return this.f10376OooO0oo.OooOo();
    }

    public long OooOoo() {
        return this.f10376OooO0oo.OooOoO();
    }

    public boolean OooOoo0() {
        return this.f10376OooO0oo.OooOoO0();
    }

    public long OooOooO() {
        return this.f10376OooO0oo.OooOoOO();
    }

    public int OooOooo() {
        return this.f10376OooO0oo.OooOoo0();
    }

    public boolean Oooo() {
        return this.f10376OooO0oo.Oooo0OO();
    }

    public String[] Oooo0() {
        return this.f10376OooO0oo.Oooo000();
    }

    public int Oooo000() {
        return this.f10376OooO0oo.OooOoo();
    }

    public int Oooo00O() {
        int i = SystemProperties.getInt("aec_lux_height_light", 0);
        return i > 0 ? i : this.f10376OooO0oo.OooOooO();
    }

    public int Oooo00o() {
        int i = SystemProperties.getInt("aec_lux_last_light", 0);
        return i > 0 ? i : this.f10376OooO0oo.OooOooo();
    }

    public boolean Oooo0O0() {
        return this.f10376OooO0oo.Oooo00O();
    }

    public int Oooo0OO() {
        return this.f10376OooO0oo.Oooo00o();
    }

    public int Oooo0o() {
        return this.f10376OooO0oo.Oooo0O0();
    }

    public int Oooo0o0() {
        return this.f10376OooO0oo.Oooo0();
    }

    public Size Oooo0oO() {
        String strOooOo0O = OooOo0O();
        if (!TextUtils.isEmpty(strOooOo0O)) {
            Locale locale = Locale.ENGLISH;
            if (strOooOo0O.toLowerCase(locale).contains(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)) {
                String[] strArrSplit = strOooOo0O.toLowerCase(locale).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR);
                if (strArrSplit.length > 1) {
                    String[] strArrSplit2 = strArrSplit[1].toLowerCase(locale).split("x");
                    if (strArrSplit2.length == 2) {
                        return new Size(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]));
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048  */
    public Size Oooo0oo() {
        Size size;
        String strOooOo0O = OooOo0O();
        if (TextUtils.isEmpty(strOooOo0O)) {
            size = null;
        } else {
            Locale locale = Locale.ENGLISH;
            if (strOooOo0O.toLowerCase(locale).contains(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)) {
                String[] strArrSplit = strOooOo0O.toLowerCase(locale).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR);
                if (strArrSplit.length == 3) {
                    String[] strArrSplit2 = strArrSplit[2].toLowerCase(locale).split("x");
                    if (strArrSplit2.length == 2) {
                        size = new Size(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]));
                    } else {
                        size = null;
                    }
                } else {
                    size = null;
                }
            } else {
                size = null;
            }
        }
        return size == null ? new Size(1440, 1920) : size;
    }

    public int OoooO() {
        return this.f10376OooO0oo.Oooo0oo();
    }

    public int[] OoooO0() {
        return this.f10376OooO0oo.Oooo0o();
    }

    public String OoooO00() {
        return this.f10376OooO0oo.Oooo0o0();
    }

    public int OoooO0O() {
        return this.f10376OooO0oo.Oooo0oO();
    }

    public int OoooOO0() {
        return this.f10376OooO0oo.Oooo();
    }

    public int OoooOOO() {
        return this.f10376OooO0oo.OoooO00();
    }

    public String OoooOOo() {
        return this.f10376OooO0oo.OoooO0();
    }

    @NonNull
    public ColorSpace.Description OoooOo0() {
        return this.f10368OooO.get();
    }

    public String OoooOoO() {
        String str = Util.sRegion;
        return !TextUtils.isEmpty(str) ? str : Locale.getDefault().getCountry();
    }

    public float OoooOoo() {
        float fOoooO0O = this.f10376OooO0oo.OoooO0O();
        if (f10365OooOo0O == null) {
            f10365OooOo0O = Float.valueOf(SystemProperties.getFloat("camera.debug.cropFrontZoomRatio", 0.0f));
        }
        return (f10365OooOo0O.floatValue() == 0.0f || f10365OooOo0O.floatValue() == fOoooO0O) ? fOoooO0O : f10365OooOo0O.floatValue();
    }

    public String Ooooo00() {
        return this.f10376OooO0oo.OoooO();
    }

    public int Ooooo0o() {
        return this.f10376OooO0oo.OoooOO0();
    }

    @ConfigConstant.CvWatermarkType
    public int OooooO0() {
        return this.f10376OooO0oo.o000oOoO();
    }

    public int[] OooooOO() {
        return this.f10376OooO0oo.OoooOOO();
    }

    public int[] OooooOo() {
        String strOoooOOo = this.f10376OooO0oo.OoooOOo();
        if (TextUtils.isEmpty(strOoooOOo)) {
            return null;
        }
        try {
            String[] strArrSplit = strOoooOOo.split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR);
            int[] iArr = new int[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                iArr[i] = Integer.parseInt(strArrSplit[i].trim());
            }
            return iArr;
        } catch (NumberFormatException | PatternSyntaxException unused) {
            Log.w(f10352OooOO0, "get default favorite modes fails.", new Object[0]);
            return null;
        }
    }

    public int Oooooo() {
        return this.f10376OooO0oo.OoooOoO();
    }

    public String Oooooo0(boolean z) {
        return z ? ComponentConfigRatio.RATIO_4X3 : this.f10376OooO0oo.OoooOo0();
    }

    public String[] OoooooO() {
        return this.f10376OooO0oo.OoooOoo();
    }

    public int Ooooooo() {
        return this.f10376OooO0oo.Ooooo00();
    }

    public boolean o0() {
        return this.f10376OooO0oo.o00000Oo() > 0;
    }

    public boolean o00() {
        if (o000Oo0.OooO0O0.OooO0o() || o000o0o0().o000ooO()) {
            return o00OoOo(OoooOoO());
        }
        return false;
    }

    public int o000() {
        if (CameraSettings.isUltraPixelOn() && o0OOOOo()) {
            return 5;
        }
        if (CameraSettings.isUltraPixelOn() && o000o0o0().o00OoOO0()) {
            return 5;
        }
        if (CameraSettings.isHighQualityPreferred()) {
            return OooO0OO.f10423OooO00o < 6 ? this.f10376OooO0oo.o0000o0O() : this.f10376OooO0oo.o0000o0();
        }
        return o000O000();
    }

    public int o0000() {
        return this.f10376OooO0oo.o00000oO();
    }

    public int[] o00000() {
        return this.f10376OooO0oo.o000000O();
    }

    public int o000000() {
        return this.f10376OooO0oo.o0O00();
    }

    public int o000000O() {
        return this.f10376OooO0oo.o000OOo();
    }

    public int o000000o() {
        return this.f10376OooO0oo.o000000();
    }

    public int o00000O() {
        return this.f10376OooO0oo.o00000O0();
    }

    public float o00000O0() {
        return this.f10376OooO0oo.o000000o();
    }

    public int o00000OO() {
        return this.f10376OooO0oo.o00000O();
    }

    public String o00000Oo() {
        return this.f10376OooO0oo.o00000OO();
    }

    public long o00000o0() {
        return this.f10376OooO0oo.o00000Oo();
    }

    public float o00000oo() {
        return this.f10376OooO0oo.o0000Ooo();
    }

    public int o0000O() {
        if (o00O0o()) {
            return OooO0OO.f10423OooO00o < 6 ? this.f10376OooO0oo.o0OOO0o() : this.f10376OooO0oo.o0ooOoO();
        }
        return OooO0OO.f10423OooO00o < 6 ? this.f10376OooO0oo.o000OO() : this.f10376OooO0oo.o0000O0O();
    }

    public int o0000O0() {
        return this.f10376OooO0oo.o0000oo();
    }

    public int o0000O00() {
        return this.f10376OooO0oo.o00000oo();
    }

    public float o0000O0O() {
        return this.f10376OooO0oo.o0000oO();
    }

    public short o0000OO() {
        return this.f10376OooO0oo.o0000O();
    }

    public int o0000OO0() {
        return o000Oo0.OooO0O0.OooOOoo() ? 8 : 16;
    }

    public Size o0000OOO() {
        return o000Oo(this.f10376OooO0oo.o0000OO0());
    }

    public String o0000OOo() {
        return this.f10376OooO0oo.o0000OO0();
    }

    public Size o0000Oo() {
        return o000Oo(this.f10376OooO0oo.o0000OO());
    }

    public int o0000Oo0() {
        return o000Oo0o(this.f10376OooO0oo.o0000OO0());
    }

    public String o0000OoO() {
        return this.f10376OooO0oo.o0000OO();
    }

    public Size o0000Ooo() {
        return this.f10376OooO0oo.o00000o0();
    }

    public String o0000o() {
        return this.f10376OooO0oo.o0000OOo();
    }

    public int o0000o0() {
        return o000Oo0o(this.f10376OooO0oo.o0000OO());
    }

    public int[] o0000o0O() {
        return this.f10376OooO0oo.o0000OOO();
    }

    public Size o0000o0o() {
        return o000Oo(this.f10376OooO0oo.o0000OOo());
    }

    public Map<Integer, Integer> o0000oO() {
        String strO0000O00 = this.f10376OooO0oo.o0000O00();
        HashMap map = new HashMap();
        map.put(0, 0);
        map.put(1, 0);
        map.put(2, 3);
        if (strO0000O00.length() == 0) {
            return map;
        }
        for (String str : strO0000O00.toLowerCase(Locale.ENGLISH).split(";")) {
            Locale locale = Locale.ENGLISH;
            String[] strArrSplit = str.toLowerCase(locale).split(t.b);
            if (OooO0OO.f10423OooO00o < Long.parseLong(strArrSplit[0])) {
                String[] strArrSplit2 = strArrSplit[1].toLowerCase(locale).split(AlphabetIndexer.STARRED_TITLE);
                map.put(0, Integer.valueOf(Integer.parseInt(strArrSplit2[0])));
                String[] strArrSplit3 = strArrSplit2[1].toLowerCase(locale).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR);
                map.put(1, Integer.valueOf(Integer.parseInt(strArrSplit3[0])));
                map.put(2, Integer.valueOf(Integer.parseInt(strArrSplit3[1])));
                break;
            }
        }
        return map;
    }

    public int o0000oO0() {
        return o000Oo0o(this.f10376OooO0oo.o0000OOo());
    }

    public int o0000oOO() {
        return o000Oo0o(this.f10376OooO0oo.o0000Oo0());
    }

    public Size o0000oOo() {
        return o000Oo(this.f10376OooO0oo.o0000Oo0());
    }

    public int o0000oo() {
        return this.f10376OooO0oo.o0000();
    }

    public String o0000oo0() {
        return this.f10376OooO0oo.o0000Oo0();
    }

    public int o0000ooO() {
        return (OooO0OO.f10423OooO00o >= 6 || this.f10376OooO0oo.o0000o0O() <= 0) ? this.f10376OooO0oo.o0000Oo() : this.f10376OooO0oo.o0000OoO();
    }

    @NonNull
    @Deprecated
    public List<Integer> o000O() {
        return this.f10376OooO0oo.o000O0O0();
    }

    public int o000O0() {
        return this.f10376OooO0oo.o000OoO();
    }

    public int o000O00() {
        return this.f10376OooO0oo.o000();
    }

    public int o000O000() {
        return this.f10376OooO0oo.o0000o0o();
    }

    public int o000O00O() {
        return this.f10376OooO0oo.o000O000();
    }

    public int o000O0O() {
        return this.f10376OooO0oo.o0000oo0();
    }

    public int[] o000O0O0(boolean z) {
        return this.f10376OooO0oo.o000Oo0(z);
    }

    public Range<Float> o000O0Oo(Range<Float> range) {
        Range<Float> rangeO000O0o = this.f10376OooO0oo.o000O0o();
        return rangeO000O0o == null ? range : rangeO000O0o;
    }

    public float[] o000O0o() {
        return this.f10376OooO0oo.o0000oO0();
    }

    public int[][] o000O0o0() {
        return this.f10376OooO0oo.o000O00();
    }

    public int o000O0oO() {
        return this.f10376OooO0oo.o000O00O();
    }

    public String o000O0oo() {
        return this.f10376OooO0oo.o000O0Oo();
    }

    @Deprecated
    public CameraSize o000OO() {
        if (this.f10376OooO0oo.o0000O0() == null) {
            return null;
        }
        return new CameraSize(this.f10376OooO0oo.o0000O0().getWidth(), this.f10376OooO0oo.o0000O0().getHeight());
    }

    public float[] o000OO00(int i) {
        boolean z;
        String str = o0O0oo() ? "1.0:2.0" : "1.0";
        String str2 = MistatsConstants.BaseEvent.CAPTURE;
        if (i != 169) {
            if (i == 175) {
                str2 = "pixel";
                str = "1:2";
            } else if (i == 180 || i == 183) {
                z = true;
            } else if (i != 186) {
                if (i == 188) {
                    str2 = "supermoon";
                    str = "5:60";
                } else if (i == 204 || i == 172) {
                    z = true;
                } else if (i != 173) {
                    switch (i) {
                        case 161:
                        case 162:
                            z = true;
                            break;
                    }
                } else {
                    str2 = "supernight";
                    str = "0.6:1:2";
                }
            }
            z = false;
        } else {
            z = true;
        }
        String strO0OOO0OO = o0OOO0OO(true, str2, str);
        if (z) {
            String strO0OOO0OO2 = o0OOO0OO(true, "video", "");
            if (!strO0OOO0OO2.equals("")) {
                strO0OOO0OO = strO0OOO0OO2;
            }
        }
        List listAsList = Arrays.asList(strO0OOO0OO.split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR));
        float[] fArr = new float[listAsList.size()];
        for (int i2 = 0; i2 < listAsList.size(); i2++) {
            fArr[i2] = Float.parseFloat((String) listAsList.get(i2));
        }
        return fArr;
    }

    @ConfigConstant.SuperMoonSupportType
    public int o000OO0O() {
        return this.f10376OooO0oo.o000Ooo();
    }

    public int o000OO0o(int i) {
        int iO000O0oO = this.f10376OooO0oo.o000O0oO();
        return iO000O0oO < 0 ? i : iO000O0oO;
    }

    public final String o000OOO() {
        return this.f10376OooO0oo.o000O0oo();
    }

    public int o000OOo() {
        return this.f10376OooO0oo.o0O0O00();
    }

    public List<Float> o000OOo0(boolean z, boolean z2, String str) {
        String strO0OOO0OO = o0OOO0OO(false, "capture_inner", str);
        if (z2) {
            strO0OOO0OO = o0OOO0OO(false, "video_inner", strO0OOO0OO);
        }
        if (z) {
            strO0OOO0OO = this.f10376OooO0oo.o000O0O()[0];
        }
        List listAsList = Arrays.asList(strO0OOO0OO.split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listAsList.size(); i++) {
            arrayList.add(Float.valueOf(Float.parseFloat((String) listAsList.get(i))));
        }
        return arrayList;
    }

    public String o000OOoO() {
        return this.f10376OooO0oo.o000OO00();
    }

    public Size o000Oo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strSubstring = str.substring(str.indexOf(58) + 1);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        String[] strArrSplit = strSubstring.replace(" ", "").split("x");
        if (strArrSplit.length >= 2) {
            return new Size(Integer.valueOf(strArrSplit[0]).intValue(), Integer.valueOf(strArrSplit[1]).intValue());
        }
        return null;
    }

    public int o000Oo0() {
        return this.f10376OooO0oo.o0000ooO();
    }

    public long o000Oo00(int i) {
        int i2 = 0;
        long j = SystemProperties.getInt("camera.debug.timeDelayRecord", 0);
        if (j > 0) {
            return j;
        }
        long[] jArrO0OoO0o = this.f10376OooO0oo.o0OoO0o();
        if (jArrO0OoO0o != null && jArrO0OoO0o.length != 0) {
            if (i != 172) {
                i2 = i != 183 ? 2 : 1;
            }
            if (i2 < jArrO0OoO0o.length) {
                return jArrO0OoO0o[i2];
            }
        }
        return 0L;
    }

    public float o000Oo0O() {
        return this.f10376OooO0oo.o000OO0o();
    }

    public int o000Oo0o(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        char cCharAt = str.charAt(0);
        if (Character.isDigit(cCharAt)) {
            return Integer.parseInt(String.valueOf(cCharAt));
        }
        return -1;
    }

    public o000OOO.OooO0OO o000OoO() {
        o000OOO.OooO0OO oooO0OOO0000o = this.f10376OooO0oo.o0000o();
        return oooO0OOO0000o.OooO0o() == 0 ? o000OOO.OooO0OO.OooO0OO(0, 0, o000(), o000()) : oooO0OOO0000o;
    }

    public int o000OoOO() {
        return this.f10376OooO0oo.o000OOO();
    }

    public int o000OoOo() {
        return this.f10376OooO0oo.o000OOo0();
    }

    public float[] o000Ooo() {
        return this.f10376OooO0oo.o0000oOO();
    }

    public String o000Ooo0() {
        return this.f10376OooO0oo.o000OOoO();
    }

    public float[] o000OooO() {
        return this.f10376OooO0oo.o000Oo00();
    }

    public float[] o000Oooo() {
        return this.f10376OooO0oo.o000Oo0O();
    }

    public final String[] o000o00() {
        SparseArray<String[]> sparseArrayOooO0Oo = this.f10376OooO0oo.OooO0Oo();
        int iO00000oO = o00000oO();
        if (iO00000oO != -1 && sparseArrayOooO0Oo.get(iO00000oO) != null) {
            return sparseArrayOooO0Oo.get(iO00000oO);
        }
        if (o000Oo0.OooO0O0.OooO() && sparseArrayOooO0Oo.get(2) != null) {
            return sparseArrayOooO0Oo.get(2);
        }
        if ((o000Oo0.OooO0O0.OooO0o() || o000o0o0().o000ooO()) && sparseArrayOooO0Oo.get(1) != null) {
            return sparseArrayOooO0Oo.get(1);
        }
        return sparseArrayOooO0Oo.get(0) != null ? sparseArrayOooO0Oo.get(0) : new String[2];
    }

    public String o000o000() {
        String strO000Oo0o = this.f10376OooO0oo.o000Oo0o();
        if (TextUtils.isEmpty(strO000Oo0o)) {
            return null;
        }
        return strO000Oo0o;
    }

    @ConfigConstant.Logo
    public String o000o00O() {
        return o000o00()[0];
    }

    public String o000o00o() {
        return o000o00()[1];
    }

    public int o000o0O() {
        return this.f10376OooO0oo.o000Ooo0();
    }

    public int o000o0O0() {
        return this.f10376OooO0oo.o000OoOo();
    }

    public float o000o0OO() {
        return this.f10376OooO0oo.o000OooO();
    }

    public boolean o000o0Oo() {
        return OooooOo() != null;
    }

    public boolean o000o0o() {
        return f10366OooOo0o >= 2;
    }

    public boolean o000o0oO() {
        return f10366OooOo0o == 2;
    }

    public boolean o000o0oo() {
        return f10366OooOo0o >= 3;
    }

    public String o000oOoO() {
        String str = o000Oo0.OooO0O0.f10381OooO00o;
        str.hashCode();
        switch (str) {
            case "sunstone":
                if (o000Oo0.OooO0O0.f10394OooOOOO.endsWith("Pro")) {
                    str = str + "_x";
                    break;
                }
                break;
            case "evergo":
            case "secret":
                if (o000Oo0.OooO0O0.OooO()) {
                    str = str + "in";
                    break;
                }
                break;
            case "camellia":
                if (o000Oo0.OooO0O0.f10394OooOOOO.endsWith("SE")) {
                    str = str + "se";
                }
                if (o000Oo0.OooO0O0.OooO()) {
                    str = str + "in";
                    break;
                }
                break;
            case "rosemary":
                if (Build.PRODUCT.contains("rosemary_p_")) {
                    String str2 = str + "p";
                    if (OooO0OO.f10423OooO00o < 4) {
                        return str2;
                    }
                    return str2 + "_pro";
                }
                break;
            case "lime":
            case "mars":
            case "star":
            case "agate":
                if (o000Oo0.OooO0O0.OooO0o()) {
                    str = str + "gl";
                    break;
                }
                break;
            case "sweet":
                if (Build.PRODUCT.endsWith("2")) {
                    str = str + "2";
                    break;
                }
                break;
        }
        return str + o0OoOo0();
    }

    public boolean o000oOoo() {
        return f10366OooOo0o == 3;
    }

    public boolean o000oo() {
        return this.f10376OooO0oo.o000o00();
    }

    public boolean o000oo0() {
        return f10366OooOo0o >= 4;
    }

    public boolean o000oo00() {
        return this.f10376OooO0oo.o000Oooo();
    }

    public boolean o000oo0O() {
        return f10366OooOo0o == 4;
    }

    public int o000oo0o() {
        return this.f10376OooO0oo.o000o000();
    }

    public boolean o000ooO() {
        return this.f10376OooO0oo.o000o00o();
    }

    public boolean o000ooO0() {
        return this.f10376OooO0oo.o000o00O();
    }

    public boolean o000ooOO() {
        return this.f10376OooO0oo.oooo00o();
    }

    public boolean o000ooo() {
        return this.f10376OooO0oo.o000o0O();
    }

    public boolean o000ooo0() {
        return this.f10376OooO0oo.o000o0O0();
    }

    public boolean o000oooO() {
        return this.f10376OooO0oo.o000o0OO();
    }

    public boolean o000oooo() {
        return this.f10376OooO0oo.o000o0Oo();
    }

    public boolean o00O() {
        return this.f10376OooO0oo.o00O00o0();
    }

    public boolean o00O0() {
        return this.f10376OooO0oo.o000ooO();
    }

    public boolean o00O00() {
        return this.f10376OooO0oo.o000o0oo();
    }

    public boolean o00O000() {
        return this.f10376OooO0oo.o000o0oO();
    }

    public boolean o00O0000() {
        return Arrays.asList(o0OOOo0o().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("CAPTURE_INTENT");
    }

    public boolean o00O000o() {
        return o000OOO.OooO0O0.OooO0OO();
    }

    public boolean o00O00O() {
        return this.f10376OooO0oo.o000oOoo();
    }

    public boolean o00O00OO() {
        return this.f10376OooO0oo.o000oo0();
    }

    public boolean o00O00Oo() {
        return this.f10376OooO0oo.o000oo0O();
    }

    public boolean o00O00o() {
        return this.f10376OooO0oo.o000oo0o();
    }

    public boolean o00O00o0() {
        return SystemProperties.getBoolean("camera.microvideo.p3tosrgb", false);
    }

    public boolean o00O00oO() {
        return this.f10376OooO0oo.o000oo();
    }

    public String o00O0O() {
        return this.f10376OooO0oo.OooooOo();
    }

    public boolean o00O0O0() {
        return this.f10376OooO0oo.o000ooOO() || (f10355OooOOO && !Util.IS_STABLE);
    }

    public boolean o00O0O00() {
        return f10356OooOOO0;
    }

    public boolean o00O0O0O() {
        return OooooO0() == 1;
    }

    public boolean o00O0O0o() {
        return this.f10376OooO0oo.o000ooo0();
    }

    public boolean o00O0OO() {
        return this.f10376OooO0oo.o000oooo();
    }

    public boolean o00O0OO0() {
        return this.f10376OooO0oo.o000ooo();
    }

    public boolean o00O0OOO() {
        return this.f10376OooO0oo.o00();
    }

    public boolean o00O0OOo() {
        return this.f10376OooO0oo.o00O0000();
    }

    public boolean o00O0Oo() {
        return this.f10376OooO0oo.o00O000();
    }

    public boolean o00O0Oo0() {
        return this.f10376OooO0oo.o0O0ooO();
    }

    public boolean o00O0OoO() {
        return this.f10376OooO0oo.o00O000o();
    }

    public boolean o00O0Ooo() {
        return Arrays.asList(o0OOoOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("BACK_BOKEH");
    }

    public boolean o00O0o() {
        return Arrays.asList(o0OOoOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("WIDE");
    }

    public boolean o00O0o0() {
        return Arrays.asList(o0OOoOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("MACRO");
    }

    public boolean o00O0o00() {
        return Arrays.asList(o0OOoOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("FRONT");
    }

    public boolean o00O0o0O() {
        return Arrays.asList(o0OOoOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("TELE");
    }

    public boolean o00O0o0o() {
        return Arrays.asList(o0OOoOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("ULTRA_WIDE");
    }

    public boolean o00O0oO() {
        return this.f10376OooO0oo.o00O00();
    }

    public boolean o00O0oOO() {
        return this.f10376OooO0oo.o00O00O();
    }

    public boolean o00O0oOo() {
        return f10357OooOOOO;
    }

    public boolean o00O0oo() {
        return this.f10376OooO0oo.o00O00OO();
    }

    public boolean o00O0oo0() {
        return this.f10376OooO0oo.oOO00O();
    }

    public boolean o00O0ooo() {
        return this.f10376OooO0oo.o00O00Oo();
    }

    public boolean o00OO() {
        return this.f10376OooO0oo.o00O0O0o();
    }

    public boolean o00OO0() {
        if (o00o0()) {
            return o0OO00oo() || this.f10376OooO0oo.o0O0Oooo() == 1;
        }
        return false;
    }

    public boolean o00OO000() {
        if (this.f10374OooO0o0 == null) {
            this.f10374OooO0o0 = Boolean.valueOf(((ActivityManager) CameraAppImpl.getAndroidContext().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY)).isLowRamDevice() || o00OO0o().booleanValue());
        }
        return this.f10374OooO0o0.booleanValue();
    }

    public boolean o00OO00O() {
        return o000Oo0.OooO0O0.OooOOoo() && this.f10376OooO0oo.o00O00o();
    }

    public boolean o00OO00o() {
        return this.f10376OooO0oo.o00O00oO();
    }

    public boolean o00OO0O() {
        return this.f10376OooO0oo.o00O0();
    }

    public boolean o00OO0O0() {
        return this.f10376OooO0oo.oo00o();
    }

    public boolean o00OO0OO() {
        return this.f10376OooO0oo.o00O0O00();
    }

    public final Boolean o00OO0o() {
        if (this.f10373OooO0o == null) {
            boolean z = false;
            int i = SystemProperties.getInt("ro.config.low_ram.threshold_gb", 0);
            int i2 = OooO0OO.f10426OooO0Oo;
            if (i2 > 0 && i2 <= i) {
                z = true;
            }
            this.f10373OooO0o = Boolean.valueOf(z);
        }
        return this.f10373OooO0o;
    }

    public boolean o00OO0o0() {
        return o000O00O() == 1;
    }

    public boolean o00OO0oO() {
        return o000O00O() == 0;
    }

    public boolean o00OO0oo() {
        return this.f10376OooO0oo.o00O0O0();
    }

    public boolean o00OOO() {
        return Arrays.asList(this.f10376OooO0oo.o00O0OOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("30FPS");
    }

    public boolean o00OOO0() {
        return this.f10376OooO0oo.oo0o0O0();
    }

    public boolean o00OOO00() {
        return this.f10376OooO0oo.o00O0OO0();
    }

    public boolean o00OOO0O() {
        return this.f10376OooO0oo.o00O0OO();
    }

    public boolean o00OOOO() {
        return OooO0oO().length > 0;
    }

    public boolean o00OOOO0() {
        return this.f10376OooO0oo.o00O0OOo();
    }

    public boolean o00OOOOo() {
        return this.f10376OooO0oo.o00O0Oo0();
    }

    public boolean o00OOOo() {
        return this.f10376OooO0oo.o00O0OoO();
    }

    public boolean o00OOOo0() {
        if (SystemProperties.getBoolean("debug.camera.withoutalgo.depthimage.enble", false)) {
            return true;
        }
        return this.f10376OooO0oo.o00O0Oo();
    }

    public boolean o00OOOoO() {
        return Arrays.asList(o0OOOo0o().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("NO_PIXEL");
    }

    public boolean o00OOoo(boolean z) {
        return (z && o0OOo0OO()) || (!z && o0OOOoo0());
    }

    public boolean o00OOooO() {
        return this.f10376OooO0oo.o000O0() == Common.BokehAdjustType.BACK;
    }

    public boolean o00OOooo() {
        return this.f10376OooO0oo.o000O0() == Common.BokehAdjustType.FRONT;
    }

    public boolean o00Oo() {
        return this.f10376OooO0oo.o00oOOo();
    }

    public boolean o00Oo0(int i, int i2) {
        int[] iArrOooooo = this.f10376OooO0oo.Oooooo();
        if (iArrOooooo != null && iArrOooooo.length > 0) {
            int i3 = (i << 20) | (i2 << 8) | 1;
            for (int i4 : iArrOooooo) {
                if (i4 == i3) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean o00Oo00() {
        return Arrays.asList(o0OOOo0o().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("PRO");
    }

    public boolean o00Oo000() {
        return this.f10376OooO0oo.o00O0Ooo() || this.f10376OooO0oo.o000ooo0();
    }

    public boolean o00Oo00o() {
        return this.f10376OooO0oo.o00O0o00();
    }

    public boolean o00Oo0O() {
        return Arrays.asList(o0Oo00o0().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("BACK_BOKEH_INTERVAL");
    }

    public boolean o00Oo0O0() {
        return Arrays.asList(o0Oo00o0().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("BACK_BOKEH");
    }

    public boolean o00Oo0Oo() {
        return Arrays.asList(o0Oo00o0().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("FRONT");
    }

    public boolean o00Oo0o() {
        return Arrays.asList(o0Oo00o0().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("MACRO");
    }

    public boolean o00Oo0o0() {
        return Arrays.asList(o0Oo00o0().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("FRONT_BOKEH");
    }

    public boolean o00Oo0oO() {
        return Arrays.asList(o0Oo00o0().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("TELE");
    }

    public boolean o00Oo0oo() {
        return Arrays.asList(o0Oo00o0().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("ULTRA_WIDE");
    }

    public boolean o00OoO() {
        return this.f10376OooO0oo.o00O0o0O();
    }

    public boolean o00OoO0() {
        try {
            Context androidContext = CameraAppImpl.getAndroidContext();
            Bundle bundle = androidContext.getPackageManager().getServiceInfo(new ComponentName(androidContext, (Class<?>) VideoCastTileService.class), 128).metaData;
            if (bundle == null) {
                return false;
            }
            String string = bundle.getString("com.android.device.restriction");
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            for (String str : string.split(";")) {
                if (str != null && str.trim().equals(o000Oo0.OooO0O0.f10381OooO00o)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.d(f10352OooOO0, "isRemoteOnlineSupported(): service does not exist", new Object[0]);
            return false;
        }
    }

    public boolean o00OoO00() {
        return this.f10376OooO0oo.o0OoOoO();
    }

    public boolean o00OoO0o() {
        return this.f10376OooO0oo.o00O0o0();
    }

    public boolean o00OoOO() {
        return this.f10376OooO0oo.o00O0o();
    }

    public boolean o00OoOO0() {
        return this.f10376OooO0oo.o00O0o0o();
    }

    public boolean o00OoOOO() {
        return this.f10376OooO0oo.o00O0oO();
    }

    public boolean o00OoOOo() {
        return this.f10376OooO0oo.o00O0oOO();
    }

    public final boolean o00OoOo(String str) {
        for (String str2 : f10362OooOo) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean o00OoOo0() {
        return this.f10376OooO0oo.o00O0oOo();
    }

    public boolean o00OoOoO() {
        return this.f10376OooO0oo.o00O0Ooo();
    }

    public boolean o00OoOoo() {
        return this.f10376OooO0oo.o00O0oo0();
    }

    public String o00Ooo() {
        return this.f10376OooO0oo.Oooooo0();
    }

    public boolean o00Ooo0() {
        return this.f10376OooO0oo.o00O0oo();
    }

    public boolean o00Ooo00() {
        return Arrays.asList(o0OOOo0o().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("MACRO");
    }

    public boolean o00Ooo0O() {
        return this.f10376OooO0oo.o00O0ooo();
    }

    public boolean o00Ooo0o() {
        return this.f10376OooO0oo.o00o0O00() && this.f10376OooO0oo.o00O();
    }

    public boolean o00OooO() {
        return this.f10376OooO0oo.o00OO00O();
    }

    public boolean o00OooO0() {
        return this.f10376OooO0oo.o00OO000();
    }

    public boolean o00OooOO() {
        return this.f10376OooO0oo.o00OO00o();
    }

    public boolean o00OooOo() {
        return this.f10376OooO0oo.o00OO0();
    }

    public boolean o00OoooO() {
        return this.f10376OooO0oo.o00OO0O();
    }

    @Deprecated
    public boolean o00Ooooo() {
        return this.f10376OooO0oo.o00OO0OO();
    }

    public boolean o00o() {
        return this.f10376OooO0oo.OooooOO() != null;
    }

    public boolean o00o0() {
        return this.f10376OooO0oo.o0O0Oooo() != -1;
    }

    @Deprecated
    public boolean o00o00() {
        return this.f10376OooO0oo.oo0O();
    }

    public boolean o00o000() {
        return this.f10376OooO0oo.o00OO0o0();
    }

    public boolean o00o0000() {
        return AiAudioParameterManager.isSupportAiAudioNew(CameraAppImpl.getAndroidContext());
    }

    public boolean o00o000O() {
        return this.f10376OooO0oo.o00OO0o();
    }

    public boolean o00o000o() {
        return this.f10376OooO0oo.o00OO0oO();
    }

    public boolean o00o00O0() {
        return this.f10376OooO0oo.o00OO();
    }

    public boolean o00o00Oo() {
        return this.f10376OooO0oo.o00OOO00();
    }

    public boolean o00o00o() {
        return this.f10376OooO0oo.o00OOO0O();
    }

    @Deprecated
    public boolean o00o00o0() {
        return this.f10376OooO0oo.o00OOO0();
    }

    public boolean o00o00oO() {
        return this.f10376OooO0oo.o0o0Oo();
    }

    public boolean o00o00oo() {
        return OooO0OO.f10423OooO00o < 4 ? this.f10376OooO0oo.o00OOOO0() : this.f10376OooO0oo.o00OOO();
    }

    public int o00o0O() {
        if (o000Oo0.OooO0O0.f10403OooOo0o && CameraSettings.isHighQualityPreferred()) {
            return -1;
        }
        return this.f10376OooO0oo.OoooooO();
    }

    public boolean o00o0O0() {
        return this.f10376OooO0oo.o000O0() == Common.BokehAdjustType.ALL;
    }

    public boolean o00o0O00() {
        return this.f10376OooO0oo.o00OOOO();
    }

    public boolean o00o0O0O() {
        return o00o0O0() && this.f10376OooO0oo.o00OOOOo();
    }

    public boolean o00o0OO() {
        return this.f10376OooO0oo.o00OOOo0();
    }

    public boolean o00o0OO0() {
        return this.f10376OooO0oo.oOooo0o();
    }

    public boolean o00o0OOO() {
        return this.f10376OooO0oo.o00OOOo() || f10353OooOO0O;
    }

    public boolean o00o0OOo() {
        return this.f10376OooO0oo.o00OOoo();
    }

    public boolean o00o0Oo() {
        return this.f10376OooO0oo.o00OOooo() && !o0O0oO0O();
    }

    public boolean o00o0Oo0() {
        return this.f10376OooO0oo.o00OOooO();
    }

    public boolean o00o0OoO() {
        return this.f10376OooO0oo.o00OoOoO();
    }

    public boolean o00o0Ooo() {
        return this.f10376OooO0oo.o00Oo000();
    }

    public boolean o00o0o() {
        return this.f10376OooO0oo.o00Oo0O();
    }

    public boolean o00o0o00() {
        return this.f10376OooO0oo.o00Oo00();
    }

    public boolean o00o0o0O() {
        return this.f10376OooO0oo.o00Oo00o();
    }

    public boolean o00o0o0o() {
        return this.f10376OooO0oo.o00Oo0O0();
    }

    public boolean o00o0oO() {
        return this.f10376OooO0oo.OooooO0() == 1;
    }

    public boolean o00o0oO0() {
        return this.f10376OooO0oo.OooooO0() > 0;
    }

    public boolean o00o0oOO() {
        return this.f10376OooO0oo.OooooO0() == 2;
    }

    public boolean o00o0oOo() {
        return this.f10376OooO0oo.o00Oo0Oo();
    }

    public boolean o00o0oo() {
        return this.f10376OooO0oo.o00Oo0o();
    }

    public boolean o00o0oo0() {
        return this.f10376OooO0oo.o00Oo0o0();
    }

    public boolean o00o0ooo() {
        return this.f10376OooO0oo.o00Oo0oO();
    }

    public boolean o00oO0() {
        return this.f10376OooO0oo.o00OoO0o();
    }

    public boolean o00oO000() {
        return this.f10376OooO0oo.o0oOO();
    }

    public boolean o00oO00O() {
        return (OooO0OO.f10423OooO00o >= 4 || !(o000Oo0.OooO0O0.OooO0o() || o000o0o0().o000ooO())) ? this.f10376OooO0oo.o00Oo() : this.f10376OooO0oo.o00OoO00();
    }

    public boolean o00oO00o() {
        return this.f10376OooO0oo.o00OoO0();
    }

    public short o00oO0O() {
        return this.f10376OooO0oo.o00ooo();
    }

    public boolean o00oO0O0() {
        return (!this.f10376OooO0oo.o00OoO0o() || this.f10376OooO0oo.o00OoO() || this.f10376OooO0oo.o00OoOO0()) ? false : true;
    }

    public String o00oO0o() {
        return this.f10376OooO0oo.o00o0O();
    }

    public boolean o00oOO() {
        return this.f10376OooO0oo.o00o0O00() && this.f10376OooO0oo.o00OoOO();
    }

    public boolean o00oOOO0() {
        return this.f10376OooO0oo.o00OoOOO();
    }

    public boolean o00oOOOO() {
        return this.f10376OooO0oo.o000Oo() == 1;
    }

    public boolean o00oOOOo() {
        return this.f10376OooO0oo.o000Oo() > 0;
    }

    public boolean o00oOOo() {
        return Arrays.asList(o0OOoOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("FRONT_BOKEH");
    }

    public boolean o00oOOo0() {
        return this.f10376OooO0oo.o000Oo() == 2;
    }

    public boolean o00oOOoO() {
        return this.f10376OooO0oo.o00o00o0() || this.f10376OooO0oo.o00o0oO0() || this.f10376OooO0oo.o00oo0OO() || this.f10376OooO0oo.o00oOOoO() || this.f10376OooO0oo.o00Oo0Oo() || this.f10376OooO0oo.o00oo0();
    }

    public boolean o00oOo() {
        if (TextUtils.isEmpty(this.f10369OooO00o)) {
            this.f10369OooO00o = ((AudioManager) CameraAppImpl.getAndroidContext().getSystemService("audio")).getParameters(SoundSetting.AUDIO_CAMERA_ENHANCE_SUPPORT);
        }
        return SoundSetting.AUDIO_CAMERA_ENHANCE_TRUE.equals(this.f10369OooO00o);
    }

    public boolean o00oOo00() {
        return this.f10376OooO0oo.o00OoOOo();
    }

    public boolean o00oOo0O() {
        return this.f10376OooO0oo.o00OoOo();
    }

    public boolean o00oOo0o() {
        return this.f10376OooO0oo.o00OoOoo();
    }

    public boolean o00oOoO() {
        return this.f10376OooO0oo.o00Ooo0();
    }

    public boolean o00oOoO0() {
        return this.f10376OooO0oo.o00Ooo00();
    }

    public boolean o00oOoOO() {
        return this.f10376OooO0oo.o00Ooo0O();
    }

    public boolean o00oOoOo() {
        return this.f10376OooO0oo.o00Ooo() != null;
    }

    public boolean o00oOoo() {
        return this.f10376OooO0oo.o000o0o() || SystemProperties.getBoolean("persist.cinemaster.enabled", false);
    }

    public boolean o00oOoo0() {
        return this.f10376OooO0oo.o00Ooo0o();
    }

    public boolean o00oOooO() {
        return this.f10376OooO0oo.o00OoOo0();
    }

    public boolean o00oOooo() {
        return this.f10376OooO0oo.o00OooO0();
    }

    public boolean o00oo() {
        return this.f10376OooO0oo.o00o000O();
    }

    public boolean o00oo0() {
        return this.f10376OooO0oo.o00OooOO();
    }

    public boolean o00oo000() {
        return this.f10376OooO0oo.o00Oo0oo();
    }

    public boolean o00oo00O() {
        return this.f10376OooO0oo.o00OooO();
    }

    public boolean o00oo0O() {
        return this.f10376OooO0oo.o00OoooO();
    }

    public boolean o00oo0O0() {
        return this.f10376OooO0oo.o0O00o0();
    }

    public boolean o00oo0OO() {
        return this.f10376OooO0oo.o00OooOo();
    }

    public boolean o00oo0Oo() {
        return this.f10376OooO0oo.o00Ooooo();
    }

    public boolean o00oo0o() {
        if (TextUtils.isEmpty(this.f10371OooO0OO)) {
            this.f10371OooO0OO = ((AudioManager) CameraAppImpl.getAndroidContext().getSystemService("audio")).getParameters(SoundSetting.AUDIO_CAMERA_GAIN_SUPPORT);
        }
        return this.f10376OooO0oo.o00OO0oO() && SoundSetting.AUDIO_CAMERA_GAIN_TRUE.equals(this.f10371OooO0OO);
    }

    public boolean o00oo0o0() {
        return this.f10376OooO0oo.o000OO0O() == 0;
    }

    public boolean o00oo0oO() {
        return this.f10376OooO0oo.o00o0000();
    }

    @Deprecated
    public boolean o00ooO() {
        return this.f10376OooO0oo.o00o00O0();
    }

    public boolean o00ooO0() {
        return this.f10376OooO0oo.o00o00() || SystemProperties.getBoolean("camera.feature.jacoco", false);
    }

    public boolean o00ooO00() {
        if (o000Oo0.OooO0O0.OooO0o() || o000o0o0().o000ooO()) {
            return false;
        }
        return this.f10376OooO0oo.o00o000o();
    }

    public boolean o00ooO0O() {
        if (TextUtils.isEmpty(this.f10372OooO0Oo)) {
            this.f10372OooO0Oo = ((AudioManager) CameraAppImpl.getAndroidContext().getSystemService("audio")).getParameters(SoundSetting.AUDIO_CAMERA_LOOPBACK_SUPPORT);
        }
        return SoundSetting.AUDIO_CAMERA_LOOPBACK_SUPPORT_TRUE.equals(this.f10372OooO0Oo);
    }

    public boolean o00ooO0o() {
        return this.f10376OooO0oo.o00000OO().equals("kino");
    }

    public boolean o00ooOO() {
        return this.f10376OooO0oo.o00o00o0();
    }

    public boolean o00ooOO0() {
        if (o000Oo0.OooO0O0.OooO0o() || o000o0o0().o000ooO()) {
            return false;
        }
        return this.f10376OooO0oo.o00o00Oo();
    }

    public boolean o00ooOOo() {
        if (OooO0OO.f10423OooO00o < 4) {
            return this.f10376OooO0oo.o00o00o();
        }
        return false;
    }

    public boolean o00ooOo() {
        return SystemProperties.getBoolean("camera.debug.mivi2", this.f10376OooO0oo.o00o00oo()) || SystemProperties.getInt("persist.vendor.camera.mivi.version", 1) == 2;
    }

    public boolean o00ooOo0() {
        return this.f10376OooO0oo.o00o00oO();
    }

    public boolean o00ooOoO() {
        return o000Oo0.OooO0O0.OooOOoo() && this.f10376OooO0oo.o00o0();
    }

    public boolean o00ooOoo() {
        return this.f10376OooO0oo.o00o0O00();
    }

    public int[] o00ooo() {
        return this.f10376OooO0oo.o00Oo0();
    }

    public boolean o00ooo0() {
        return this.f10376OooO0oo.o00o0O0O();
    }

    public boolean o00ooo00() {
        return this.f10376OooO0oo.o00o0O00() && this.f10376OooO0oo.o00o0O0();
    }

    public boolean o00ooo0O() {
        return this.f10376OooO0oo.o000OO0O() == 2;
    }

    public boolean o00ooo0o() {
        return this.f10376OooO0oo.o00o0OO0();
    }

    public boolean o00oooO() {
        return o0Oo00oo() > 1;
    }

    public boolean o00oooOO() {
        return o0Oo00oo() == 2;
    }

    public boolean o00oooOo() {
        return o0Oo00oo() == 3;
    }

    public boolean o00oooo() {
        return o000Oo0.OooO0O0.OooOOoo() && this.f10376OooO0oo.o00o0OO();
    }

    public boolean o00oooo0() {
        return o0Oo00oo() == 4;
    }

    public boolean o00ooooO() {
        return o000Oo0.OooO0O0.OooOOoo() && this.f10376OooO0oo.o0OO() && this.f10376OooO0oo.o00o0OOO();
    }

    public boolean o00ooooo() {
        return this.f10376OooO0oo.o00o0OOo();
    }

    public boolean o0O() {
        return this.f10376OooO0oo.o00ooooO();
    }

    public boolean o0O00() {
        return this.f10376OooO0oo.OooO0O0() && this.f10376OooO0oo.o00o0oOo();
    }

    public boolean o0O000() {
        return this.f10376OooO0oo.o00o0o00();
    }

    public boolean o0O00000() {
        return this.f10376OooO0oo.o00o0Oo0();
    }

    public boolean o0O0000O() {
        return this.f10376OooO0oo.o00o0Oo();
    }

    @Deprecated
    public boolean o0O0000o() {
        return this.f10376OooO0oo.o00o0Ooo();
    }

    @Deprecated
    public boolean o0O000O() {
        if (TextUtils.isEmpty(this.f10370OooO0O0)) {
            this.f10370OooO0O0 = ((AudioManager) CameraAppImpl.getAndroidContext().getSystemService("audio")).getParameters(SoundSetting.AUDIO_CAMERA_NS_SUPPORT);
        }
        return SoundSetting.AUDIO_CAMERA_NS_TRUE.equals(this.f10370OooO0O0);
    }

    public boolean o0O000Oo() {
        return !this.f10376OooO0oo.o00o0OoO();
    }

    public boolean o0O000o() {
        return this.f10376OooO0oo.o00o0oO0();
    }

    public boolean o0O000o0() {
        return this.f10376OooO0oo.o00o0o();
    }

    public boolean o0O000oo() {
        return this.f10376OooO0oo.o00o0oOO();
    }

    public boolean o0O00O() {
        if (SystemProperties.getBoolean("presentation_debug", false)) {
            return true;
        }
        return this.f10376OooO0oo.o00o();
    }

    public boolean o0O00O0() {
        return this.f10376OooO0oo.o00o0oo0();
    }

    @Deprecated
    public boolean o0O00O0o() {
        return this.f10376OooO0oo.o00o0ooo();
    }

    public boolean o0O00OO() {
        return this.f10376OooO0oo.o00oo000();
    }

    public boolean o0O00OOO() {
        return this.f10376OooO0oo.o00oO000();
    }

    public boolean o0O00Oo() {
        return this.f10376OooO0oo.o00oO00O();
    }

    public boolean o0O00OoO() {
        return this.f10376OooO0oo.o00oO00o();
    }

    public boolean o0O00Ooo() {
        return SystemProperties.getBoolean("camera.render.engine.v2", false) || this.f10376OooO0oo.o00oO0();
    }

    public boolean o0O00o() {
        return this.f10376OooO0oo.o0ooOO();
    }

    public boolean o0O00o0() {
        return this.f10376OooO0oo.o00OO0O0() || f10354OooOO0o;
    }

    public boolean o0O00o00() {
        return o0000ooO() > 0;
    }

    @Deprecated
    public boolean o0O00o0O() {
        return this.f10376OooO0oo.o00oO0O0();
    }

    public boolean o0O00o0o() {
        return this.f10376OooO0oo.o0oOOo();
    }

    public boolean o0O00oO0() {
        return this.f10376OooO0oo.o00oOO();
    }

    public int o0O0O00() {
        return this.f10376OooO0oo.oo0o0Oo();
    }

    public boolean o0O0O0O() {
        return this.f10376OooO0oo.o00oOOO0();
    }

    public boolean o0O0O0Oo() {
        return this.f10376OooO0oo.o00oOOOo();
    }

    public boolean o0O0O0o() {
        return this.f10376OooO0oo.o00oOOoO();
    }

    public boolean o0O0O0o0() {
        return this.f10376OooO0oo.o00oOOo0();
    }

    public boolean o0O0O0oO() {
        return this.f10376OooO0oo.o00oOo00();
    }

    public boolean o0O0O0oo() {
        return this.f10376OooO0oo.o00oOooO();
    }

    public boolean o0O0OO() {
        return this.f10376OooO0oo.o00oOoO0() && !this.f10376OooO0oo.o00oOoO();
    }

    public boolean o0O0OO0() {
        if (o000Oo0.OooO0O0.OooO0o() || o000o0o0().o000ooO()) {
            return false;
        }
        return this.f10376OooO0oo.o00oOo0o();
    }

    public boolean o0O0OO0O() {
        return this.f10376OooO0oo.o00oOoO0();
    }

    public boolean o0O0OOO() {
        return this.f10376OooO0oo.o00oOoOO();
    }

    public boolean o0O0OOO0() {
        return this.f10376OooO0oo.o00oOoO0() && this.f10376OooO0oo.o00oOoO();
    }

    public boolean o0O0OOOo() {
        return this.f10376OooO0oo.o00oOoOo();
    }

    public boolean o0O0OOo() {
        return this.f10376OooO0oo.o00oOoo0();
    }

    public boolean o0O0OOoO() {
        return this.f10376OooO0oo.o00oOooo();
    }

    public boolean o0O0OOoo() {
        return this.f10376OooO0oo.o00oo00O();
    }

    public boolean o0O0Oo() {
        return o0000o0() == 1 || o0000oOO() == 1 || o0000Oo0() == 1 || o0000oO0() == 1;
    }

    public boolean o0O0Oo0() {
        return this.f10376OooO0oo.o00oo0OO();
    }

    public boolean o0O0Oo0O() {
        return o0000o0() == 5 || o0000oOO() == 5 || o0000Oo0() == 5 || o0000oO0() == 5;
    }

    public boolean o0O0Oo0o() {
        return o0000o0() == 3 || o0000oOO() == 3 || o0000Oo0() == 3 || o0000oO0() == 3;
    }

    public boolean o0O0OoO() {
        return o0000o0() == 3;
    }

    public boolean o0O0OoO0() {
        return o0000o0() == 2 || o0000oOO() == 2 || o0000Oo0() == 2 || o0000oO0() == 2;
    }

    public boolean o0O0OoOo() {
        return o0000o0() == 1;
    }

    public boolean o0O0Ooo() {
        return o0000o0() == 2;
    }

    public boolean o0O0Ooo0() {
        return o0000o0() == 4;
    }

    public boolean o0O0OooO() {
        return this.f10376OooO0oo.o00oo0O0();
    }

    public boolean o0O0Oooo() {
        return o0000o0() == 4 || o0000oOO() == 4 || o0000Oo0() == 4 || o0000oO0() == 4;
    }

    public boolean o0O0o() {
        return this.f10376OooO0oo.o00o000();
    }

    public boolean o0O0o0() {
        return this.f10376OooO0oo.o00oo0o();
    }

    public boolean o0O0o00() {
        return this.f10376OooO0oo.o000OOO() > 0;
    }

    public boolean o0O0o000() {
        return this.f10376OooO0oo.o00oo0O();
    }

    public boolean o0O0o00O() {
        return this.f10376OooO0oo.o00oo0Oo();
    }

    public boolean o0O0o00o() {
        return this.f10376OooO0oo.o00oo0o0();
    }

    public boolean o0O0o0O() {
        return this.f10376OooO0oo.o000OOo0() > 0;
    }

    public boolean o0O0o0OO() {
        return this.f10376OooO0oo.o00oo0oO();
    }

    public boolean o0O0o0Oo() {
        return this.f10376OooO0oo.o00oOo();
    }

    public boolean o0O0o0o() {
        return this.f10376OooO0oo.o00oo();
    }

    public boolean o0O0o0o0() {
        return this.f10376OooO0oo.o0O0o();
    }

    public boolean o0O0o0oO() {
        return this.f10376OooO0oo.o00ooO0();
    }

    public boolean o0O0o0oo() {
        return this.f10376OooO0oo.o00ooO0O();
    }

    @Deprecated
    public boolean o0O0oO() {
        return this.f10376OooO0oo.o00ooOO();
    }

    public boolean o0O0oO0() {
        return OoooOo0().textureColorSpace == ColorSpace.DISPLAY_P3;
    }

    public boolean o0O0oO0O() {
        return (TextUtils.isEmpty(o000o00O()) || TextUtils.isEmpty(o000o00o())) ? false : true;
    }

    public boolean o0O0oO0o() {
        return this.f10376OooO0oo.o00ooOO0();
    }

    public boolean o0O0oOO() {
        return this.f10376OooO0oo.o00ooOOo() && o000Oo0.OooO0O0.OooO0Oo();
    }

    public boolean o0O0oOO0() {
        return this.f10376OooO0oo.o000Ooo0() > 0;
    }

    public boolean o0O0oOOO() {
        return (o0OOOo() & 13) != 0;
    }

    public boolean o0O0oOo() {
        return this.f10376OooO0oo.o00ooOoO();
    }

    public boolean o0O0oOo0() {
        return (o0OOOo() & 1) != 0;
    }

    public boolean o0O0oOoO() {
        return this.f10376OooO0oo.o00ooOoo();
    }

    public boolean o0O0oOoo() {
        return this.f10376OooO0oo.o00ooo00();
    }

    public boolean o0O0oo() {
        return this.f10376OooO0oo.o00ooo0O();
    }

    public boolean o0O0oo0() {
        return this.f10376OooO0oo.o00ooo0();
    }

    public boolean o0O0oo00() {
        return this.f10376OooO0oo.o00ooOo0();
    }

    public boolean o0O0oo0O() {
        return this.f10376OooO0oo.o00ooO0o();
    }

    public boolean o0O0oo0o() {
        return o0000OO() == SlowMotionEnum.SLOW_3840_FPS.OooO00o();
    }

    public boolean o0O0ooO() {
        return this.f10376OooO0oo.o000o0o0();
    }

    public boolean o0O0ooO0() {
        return this.f10376OooO0oo.o00ooo0o();
    }

    public boolean o0O0ooOO() {
        return this.f10376OooO0oo.o00oooO();
    }

    public boolean o0O0ooo() {
        return this.f10376OooO0oo.o00oooOo();
    }

    @Deprecated
    public boolean o0O0ooo0() {
        return (o000Oo0.OooO0O0.OooO0o() || o000o0o0().o000ooO() || !this.f10376OooO0oo.o00oooOO()) ? false : true;
    }

    public boolean o0O0oooO() {
        if (o000Oo0.OooO0O0.f10407OooOoo) {
            return false;
        }
        return this.f10376OooO0oo.o00oooo0();
    }

    public boolean o0O0oooo() {
        return this.f10376OooO0oo.o00oooo();
    }

    public boolean o0OO() {
        String strO0OoO = o0OoO();
        return TextUtils.isEmpty(strO0OoO) ? !o0OoOOO() : Boolean.parseBoolean(strO0OoO);
    }

    public boolean o0OO0(int i, int i2) {
        return this.f10376OooO0oo.o0O000Oo(i, i2);
    }

    public boolean o0OO000() {
        return this.f10376OooO0oo.o00ooooo();
    }

    public boolean o0OO000o() {
        return this.f10376OooO0oo.o0();
    }

    public int[] o0OO00O() {
        String strO0Oo0oo = this.f10376OooO0oo.o0Oo0oo();
        if (TextUtils.isEmpty(strO0Oo0oo)) {
            return new int[0];
        }
        String[] strArrSplit = strO0Oo0oo.split(t.b);
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            iArr[i] = Integer.parseInt(strArrSplit[i]);
        }
        return iArr;
    }

    public boolean o0OO00OO() {
        return this.f10376OooO0oo.o0O0000o();
    }

    public boolean o0OO00Oo() {
        return this.f10376OooO0oo.o0O000();
    }

    public boolean o0OO00o() {
        return Arrays.asList(o0OOOo0o().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("ULTRA_WIDE");
    }

    public boolean o0OO00o0() {
        return this.f10376OooO0oo.o0O000O();
    }

    public boolean o0OO00oo() {
        return o00o0() && this.f10376OooO0oo.o0O0Oooo() == 2;
    }

    public boolean o0OO0O0() {
        return this.f10376OooO0oo.o0OoOoOO();
    }

    public Boolean o0OO0O0O() {
        return Boolean.valueOf(this.f10376OooO0oo.o0O000o0());
    }

    public boolean o0OO0OoO() {
        return this.f10376OooO0oo.o0O000o();
    }

    public boolean o0OO0Ooo() {
        return this.f10376OooO0oo.o0O000oo();
    }

    public boolean o0OO0o() {
        return this.f10376OooO0oo.o0O00O();
    }

    public int o0OO0o0() {
        return this.f10376OooO0oo.o0O00O0();
    }

    public boolean o0OO0o00() {
        return false;
    }

    public int o0OO0o0O() {
        return this.f10376OooO0oo.o0OoO00O();
    }

    @ConfigConstant.UltraPixel
    public int o0OO0o0o() {
        return this.f10376OooO0oo.o0O00O0o();
    }

    public boolean o0OO0oO() {
        return this.f10376OooO0oo.o00000() == OooO0OO.f10424OooO0O0;
    }

    public boolean o0OO0oO0() {
        return this.f10376OooO0oo.o0O00OO() && OooO0OO.f10423OooO00o < 6;
    }

    public boolean o0OO0oOO() {
        return this.f10376OooO0oo.o0O00OOO();
    }

    public boolean o0OO0oOo() {
        return this.f10376OooO0oo.o0oO0Ooo();
    }

    public boolean o0OO0oo0() {
        return OoooOo0().textureColorSpace == ColorSpace.BT2020_PQ;
    }

    public boolean o0OO0ooO() {
        return (o000Oo0.OooO0O0.OooO() && this.f10376OooO0oo.oo00oO()) || this.f10376OooO0oo.o00OOOoO();
    }

    public boolean o0OO0ooo() {
        return this.f10376OooO0oo.o0O00OoO();
    }

    public int o0OOO0() {
        return this.f10376OooO0oo.o0O00o00();
    }

    public boolean o0OOO00() {
        return this.f10376OooO0oo.o000O0() == Common.BokehAdjustType.NONE;
    }

    public int o0OOO00o() {
        return this.f10376OooO0oo.o0O00Ooo();
    }

    public int o0OOO0O() {
        return this.f10376OooO0oo.o0O00o0o();
    }

    public int o0OOO0O0() {
        return this.f10376OooO0oo.o0O00o0O();
    }

    public final String o0OOO0OO(boolean z, String str, String str2) {
        String strO0OoO0o = z ? o0OoO0o() : o000OOO();
        if (!strO0OoO0o.contains(str)) {
            return str2;
        }
        for (String str3 : Arrays.asList(strO0OoO0o.toLowerCase(Locale.ENGLISH).split(";"))) {
            if (str3.contains(str)) {
                return str3.toLowerCase(Locale.ENGLISH).trim().replace(str + MethodCodeHelper.IDENTITY_INFO_SEPARATOR, "");
            }
        }
        return str2;
    }

    public boolean o0OOO0Oo() {
        return this.f10376OooO0oo.o0O00o();
    }

    public Map<String, Integer> o0OOO0o() {
        return this.f10376OooO0oo.o0ooOO0();
    }

    public int o0OOO0o0() {
        return this.f10376OooO0oo.o0O00oO0();
    }

    public int o0OOO0oO() {
        return this.f10376OooO0oo.o0O0O0O();
    }

    public boolean o0OOO0oo() {
        return this.f10376OooO0oo.o0oO0O0o();
    }

    public int o0OOOO() {
        return this.f10376OooO0oo.o0O0O0oO();
    }

    public boolean o0OOOO0() {
        return this.f10376OooO0oo.o0O0O0o0();
    }

    public boolean o0OOOO00() {
        return this.f10376OooO0oo.o0O0O0Oo();
    }

    public boolean o0OOOO0o() {
        return this.f10376OooO0oo.o0O0O0o();
    }

    public int o0OOOOO() {
        return this.f10376OooO0oo.o0ooO();
    }

    public int o0OOOOO0() {
        return this.f10376OooO0oo.o0O0O0oo();
    }

    public boolean o0OOOOOO() {
        return this.f10376OooO0oo.o0O0OO0();
    }

    public boolean o0OOOOOo() {
        return this.f10376OooO0oo.o0O0OO0O();
    }

    @Deprecated
    public boolean o0OOOOo() {
        return this.f10376OooO0oo.Oooo00o() >= 0;
    }

    public int o0OOOOoO() {
        return this.f10376OooO0oo.o0O0oo0o();
    }

    public boolean o0OOOOoo() {
        return this.f10376OooO0oo.o0O0OO() && (o000Oo0.OooO0O0.OooO0oo() || o000Oo0.OooO0O0.OooO0OO()) && o0OOOo0O();
    }

    public int o0OOOo() {
        return this.f10376OooO0oo.o0O0OOoO();
    }

    public boolean o0OOOo0() {
        return this.f10376OooO0oo.o0O0OOO() && !o00ooOo();
    }

    public boolean o0OOOo00() {
        return this.f10376OooO0oo.o0O0OOO0();
    }

    public boolean o0OOOo0O() {
        return this.f10376OooO0oo.o0O0OOOo();
    }

    public String o0OOOo0o() {
        return this.f10376OooO0oo.o0O0OOo();
    }

    public boolean o0OOOoO() {
        if (Build.VERSION.SDK_INT < 34 || !o00OoOoO()) {
            return this.f10376OooO0oo.o0OooO0();
        }
        return false;
    }

    public boolean o0OOOoO0() {
        return this.f10376OooO0oo.o0O0OOoo();
    }

    public boolean o0OOOoOo() {
        return this.f10376OooO0oo.o0O0Oo0();
    }

    @Deprecated
    public boolean o0OOOoo() {
        return this.f10376OooO0oo.o0O0Oo0o();
    }

    public boolean o0OOOoo0() {
        return this.f10376OooO0oo.o0O0Oo0O();
    }

    public boolean o0OOOooO() {
        return this.f10376OooO0oo.o0O0Oo();
    }

    public boolean o0OOOooo() {
        return this.f10376OooO0oo.o0O0OoO0();
    }

    public boolean o0OOo00() {
        return this.f10376OooO0oo.o0O0OoO();
    }

    public boolean o0OOo000() {
        return this.f10376OooO0oo.oo0OOoo();
    }

    @Deprecated
    public boolean o0OOo00O() {
        return this.f10376OooO0oo.o0O0OoOo();
    }

    public boolean o0OOo00o() {
        return this.f10376OooO0oo.o0O0Ooo0();
    }

    public boolean o0OOo0O() {
        return this.f10376OooO0oo.o0O0OooO();
    }

    public boolean o0OOo0O0() {
        return this.f10376OooO0oo.o0O0Ooo();
    }

    public boolean o0OOo0OO() {
        return this.f10376OooO0oo.o0O0o000();
    }

    public boolean o0OOo0Oo() {
        return this.f10376OooO0oo.o0O0o00() && o0Oo00oo() > 1 && !o000Oo0.OooO0O0.OooOOoo();
    }

    public boolean o0OOo0o() {
        return o000Oo0.OooO0O0.OooOOoo() && this.f10376OooO0oo.o0O0o00o();
    }

    public boolean o0OOo0o0() {
        return this.f10376OooO0oo.o0O0o00O();
    }

    public boolean o0OOo0oO() {
        return this.f10376OooO0oo.o0O0o0();
    }

    public boolean o0OOo0oo() {
        int iO0O0o0Oo = this.f10376OooO0oo.o0O0o0Oo();
        return (iO0O0o0Oo & 2) > 0 && (iO0O0o0Oo & 1) > 0;
    }

    public int o0OOoO() {
        return this.f10376OooO0oo.o0oOo0O0();
    }

    public boolean o0OOoO0() {
        return this.f10376OooO0oo.o0O0o0OO();
    }

    public boolean o0OOoO00() {
        return this.f10376OooO0oo.o0O0o0O();
    }

    public boolean o0OOoO0O() {
        return this.f10376OooO0oo.OooO0O0() && this.f10376OooO0oo.o0O0o0o0();
    }

    public boolean o0OOoO0o() {
        return this.f10376OooO0oo.o0O0o0o();
    }

    public String o0OOoOO() {
        return this.f10376OooO0oo.o0O0o0oO();
    }

    public boolean o0OOoOOO() {
        return this.f10376OooO0oo.o0O0o0oo();
    }

    public boolean o0OOoOo() {
        return (this.f10376OooO0oo.o0O0o0Oo() & 2) > 0;
    }

    public boolean o0OOoOo0() {
        int[] iArrO0OO00O = o0OO00O();
        return iArrO0OO00O != null && iArrO0OO00O.length > 0;
    }

    public boolean o0OOoo() {
        return this.f10376OooO0oo.o0O0oO0O();
    }

    public boolean o0OOoo0() {
        return this.f10376OooO0oo.oooOO0() && o000Oo0.OooO0O0.OooO();
    }

    public boolean o0OOoo0O() {
        return this.f10376OooO0oo.o0O0oO0() && o000Oo0.OooO0O0.OooO();
    }

    public boolean o0OOoo0o() {
        return this.f10376OooO0oo.o0O0oo0O();
    }

    public boolean o0OOooO() {
        if (this.f10375OooO0oO == null) {
            this.f10375OooO0oO = Boolean.valueOf(new HapticFeedbackCompat(CameraAppImpl.getAndroidContext()).supportLinearMotor());
        }
        return this.f10375OooO0oO.booleanValue();
    }

    public boolean o0OOooO0() {
        return this.f10376OooO0oo.o0ooOoOO();
    }

    public boolean o0OOooOO() {
        return this.f10376OooO0oo.o0O0oO0o();
    }

    public boolean o0OOooOo() {
        return this.f10376OooO0oo.o0O0oO();
    }

    public boolean o0OOooo() {
        return this.f10376OooO0oo.o0O0oOO();
    }

    public boolean o0OOooo0() {
        return this.f10376OooO0oo.o0O0oOO0();
    }

    public boolean o0OOoooO() {
        return this.f10376OooO0oo.o0O00Oo();
    }

    public boolean o0Oo() {
        return this.f10376OooO0oo.o0OO0o00();
    }

    public boolean o0Oo0() {
        return this.f10376OooO0oo.oo0oOOo();
    }

    public boolean o0Oo00o() {
        String strOooOOo = OooOOo();
        if (strOooOOo == null) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        if (!strOooOOo.toLowerCase(locale).contains("mfnr")) {
            return false;
        }
        String[] strArrSplit = strOooOOo.toLowerCase(locale).split(";");
        if (strArrSplit.length > 0) {
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.toLowerCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR);
                if (strArrSplit2[0].equals("mfnr")) {
                    return strArrSplit2[1].equals("1");
                }
            }
        }
        return false;
    }

    public String o0Oo00o0() {
        return OooO0OO.f10423OooO00o < 6 ? this.f10376OooO0oo.o0O0oOOO() : this.f10376OooO0oo.o0O0oo00();
    }

    public boolean o0Oo00oO() {
        String strOooOOo = OooOOo();
        if (strOooOOo == null) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        if (!strOooOOo.toLowerCase(locale).contains("notelemfnr")) {
            return false;
        }
        String[] strArrSplit = strOooOOo.toLowerCase(locale).split(";");
        if (strArrSplit.length > 0) {
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.toLowerCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR);
                if (strArrSplit2[0].equals("notelemfnr")) {
                    return strArrSplit2[1].equals("1");
                }
            }
        }
        return false;
    }

    public final int o0Oo00oo() {
        int i = MimojiDumpUtil.SUPPORT_MIMOJI_VERSION_TEST;
        int iO0O0oOo0 = (o000Oo0.OooO0O0.OooO0o() || o000o0o0().o000ooO()) ? 0 : this.f10376OooO0oo.o0O0oOo0();
        if (i <= -1) {
            return iO0O0oOo0;
        }
        if (i > 2) {
            return Math.min(i, 4);
        }
        if (i == 0) {
            return 0;
        }
        return iO0O0oOo0;
    }

    public boolean o0Oo0O() {
        return this.f10376OooO0oo.o0O0oo();
    }

    public boolean o0Oo0O0() {
        return this.f10376OooO0oo.o0O0oOoo();
    }

    public boolean o0Oo0O00() {
        return o000Oo0.OooO0O0.OooOOoo() && this.f10376OooO0oo.o0O0oOoO();
    }

    public boolean o0Oo0O0O() {
        return this.f10376OooO0oo.o0O0oo0();
    }

    public boolean o0Oo0OO() {
        return this.f10376OooO0oo.o0O0ooOO();
    }

    public boolean o0Oo0OO0() {
        return this.f10376OooO0oo.o0O0ooO0();
    }

    public boolean o0Oo0OOO() {
        return this.f10376OooO0oo.o0O0oooo();
    }

    public boolean o0Oo0OOo() {
        return this.f10376OooO0oo.o0OO000o();
    }

    public boolean o0Oo0Oo() {
        return this.f10376OooO0oo.o0OO000o() && this.f10376OooO0oo.oo0ooO();
    }

    public boolean o0Oo0Oo0() {
        return this.f10376OooO0oo.oo0oO0();
    }

    public int o0Oo0OoO() {
        return this.f10376OooO0oo.o0OO00OO();
    }

    public boolean o0Oo0Ooo() {
        return this.f10376OooO0oo.o0OO00Oo();
    }

    public boolean o0Oo0o00() {
        return this.f10376OooO0oo.o0OO00o0();
    }

    public boolean o0Oo0o0O() {
        String strOooOOo = OooOOo();
        if (strOooOOo == null) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        if (!strOooOOo.toLowerCase(locale).contains("telesr")) {
            return false;
        }
        String[] strArrSplit = strOooOOo.toLowerCase(locale).split(";");
        if (strArrSplit.length > 0) {
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.toLowerCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR);
                if (strArrSplit2[0].equals("telesr")) {
                    return strArrSplit2[1].equals("1");
                }
            }
        }
        return false;
    }

    public boolean o0Oo0o0o() {
        return this.f10376OooO0oo.o0OO00o();
    }

    public boolean o0Oo0oO() {
        return this.f10376OooO0oo.o0OO0O0();
    }

    public boolean o0Oo0oO0() {
        return this.f10376OooO0oo.o0OO0();
    }

    public boolean o0Oo0oOo() {
        return o000Oo0.OooO0O0.OooOOoo() && OooO0OO.f10423OooO00o >= 6 && this.f10376OooO0oo.o0OO00oo();
    }

    public float o0Oo0oo() {
        return this.f10376OooO0oo.o0ooOOo();
    }

    public boolean o0Oo0oo0() {
        return this.f10376OooO0oo.o0OO0O0() && this.f10376OooO0oo.o0OO0O0O();
    }

    public boolean o0Oo0ooO() {
        return OooO0OO.f10423OooO00o < 6 ? this.f10376OooO0oo.o0OOooO0() : this.f10376OooO0oo.o0OO0OoO();
    }

    public boolean o0Oo0ooo() {
        return this.f10376OooO0oo.o0OO0Ooo();
    }

    public String o0OoO() {
        return this.f10376OooO0oo.o0OO0ooO();
    }

    public boolean o0OoO0() {
        return this.f10376OooO0oo.o0OO0o0o();
    }

    public boolean o0OoO000() {
        return this.f10376OooO0oo.o0OO0o0O();
    }

    public boolean o0OoO00O() {
        return this.f10376OooO0oo.o00o0oo();
    }

    public boolean o0OoO0OO() {
        return this.f10376OooO0oo.o0OO0oO0();
    }

    public boolean o0OoO0Oo() {
        return this.f10376OooO0oo.o0OO0oOO();
    }

    public final String o0OoO0o() {
        return this.f10376OooO0oo.o000O0o0();
    }

    public boolean o0OoO0o0() {
        return this.f10376OooO0oo.o0OOoooO();
    }

    public boolean o0OoO0oO() {
        return this.f10376OooO0oo.o0OO0oOo();
    }

    public boolean o0OoO0oo() {
        boolean z = SystemProperties.getBoolean("miuicamera.sat.video", false);
        if (!z) {
            return this.f10376OooO0oo.o0OO0oo0();
        }
        Log.d(f10352OooOO0, "sat video debug prop:" + z, new Object[0]);
        return z;
    }

    public boolean o0OoOO() {
        return this.f10376OooO0oo.o0OO();
    }

    public boolean o0OoOO00() {
        String strOooOo0O = OooOo0O();
        if (TextUtils.isEmpty(strOooOo0O)) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        if (!strOooOo0O.toLowerCase(locale).contains(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)) {
            return Boolean.parseBoolean(strOooOo0O);
        }
        String[] strArrSplit = strOooOo0O.toLowerCase(locale).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR);
        if (strArrSplit.length > 0) {
            return Boolean.parseBoolean(strArrSplit[0]);
        }
        return false;
    }

    public boolean o0OoOO0o() {
        return this.f10376OooO0oo.o0OO0ooo();
    }

    public boolean o0OoOOO() {
        return this.f10376OooO0oo.o0OOO0();
    }

    public boolean o0OoOOO0() {
        return this.f10376OooO0oo.o0OOO00o();
    }

    public boolean o0OoOOOO() {
        return o0000OO() > 0 || o00oO0O() > 0;
    }

    public boolean o0OoOOoO() {
        return this.f10376OooO0oo.o0OOO00();
    }

    public boolean o0OoOoO() {
        return this.f10376OooO0oo.o0OoOoOo();
    }

    public boolean o0OoOoOO() {
        return this.f10376OooO0oo.o00o0o0o() && !SystemProperties.getBoolean("ro.vendor.audio.us.proximity", false);
    }

    public boolean o0OoOoOo() {
        return this.f10376OooO0oo.o00o0o0O();
    }

    public boolean o0OooO0() {
        return this.f10376OooO0oo.o00oo0();
    }

    public boolean o0OooOo() {
        return this.f10376OooO0oo.o0O0o000() || this.f10376OooO0oo.o0O0Oo0O();
    }

    public boolean o0OooOoo() {
        return this.f10376OooO0oo.o0OO0o0();
    }

    public boolean o0o0Oo() {
        return Arrays.asList(this.f10376OooO0oo.o00O0OOO().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("24FPS");
    }

    public boolean o0oO0O00() {
        return this.f10376OooO0oo.o0OO0o();
    }

    public boolean o0oO0O0o() {
        return this.f10376OooO0oo.o00oOOOO();
    }

    public boolean o0oO0Ooo() {
        return this.f10376OooO0oo.o0000oOo() == 1;
    }

    public boolean o0oOO() {
        return Arrays.asList(o0Oo00o0().toUpperCase(Locale.ENGLISH).split(MethodCodeHelper.IDENTITY_INFO_SEPARATOR)).contains("WIDE") || this.f10376OooO0oo.o00O0O00();
    }

    public boolean o0oOOo() {
        return this.f10376OooO0oo.o00OoO0o() && this.f10376OooO0oo.o00OoO();
    }

    public boolean o0oOo000() {
        if (OooO0OO.f10423OooO00o >= 6 || !this.f10376OooO0oo.OooOOOo()) {
            return this.f10376OooO0oo.o0O0oooO();
        }
        return false;
    }

    public boolean o0oOo0O0() {
        return this.f10376OooO0oo.o00ooO00() && SystemProperties.getBoolean("miuicamera.video.sky.on", false);
    }

    public boolean o0oOo0o0() {
        return this.f10376OooO0oo.o0O();
    }

    public boolean o0oOoo00() {
        return this.f10376OooO0oo.o0OO000();
    }

    public boolean o0oOooO0() {
        return (o000Oo0.OooO0O0.OooO() || o000Oo0.OooO0O0.OooOO0O()) && this.f10376OooO0oo.o0O0ooo0();
    }

    public boolean o0ooO() {
        return this.f10376OooO0oo.o00oOo0O();
    }

    public boolean o0ooO0O0() {
        return o000Oo0.OooO0O0.OooOOoo() && this.f10376OooO0oo.o0O0oOo();
    }

    public boolean o0ooOO() {
        return this.f10376OooO0oo.o00OoO0o() && this.f10376OooO0oo.o00OoOO0();
    }

    public int o0ooOO0() {
        return this.f10376OooO0oo.oo000o();
    }

    public boolean o0ooOOO0() {
        return this.f10376OooO0oo.o0OO0oO();
    }

    public boolean o0ooOOOO() {
        if (OooO0OO.f10423OooO00o >= 6 || !this.f10376OooO0oo.OooOOOo()) {
            return this.f10376OooO0oo.o0O0ooo();
        }
        return false;
    }

    public int o0ooOOo() {
        return this.f10376OooO0oo.o00oO0o();
    }

    public String o0ooOoO() {
        return this.f10376OooO0oo.o00oO0O();
    }

    public boolean o0ooOoOO() {
        return this.f10376OooO0oo.o00o0oO();
    }

    public boolean oOO00O() {
        return this.f10376OooO0oo.o000oo00();
    }

    public boolean oOooo0o() {
        return this.f10376OooO0oo.oo0oOO0();
    }

    public int[] oo000o() {
        return this.f10376OooO0oo.o00Ooo();
    }

    public boolean oo00o() {
        return this.f10376OooO0oo.o000ooO0();
    }

    public boolean oo00oO() {
        return this.f10376OooO0oo.o00OO0oo();
    }

    public boolean oo0O() {
        return this.f10376OooO0oo.o00O0O0O();
    }

    public boolean oo0OOoo() {
        return o0000o0() == 5;
    }

    public boolean oo0o0O0() {
        return this.f10376OooO0oo.o000oooO();
    }

    public boolean oo0o0Oo() {
        return this.f10376OooO0oo.o0OO00O();
    }

    public boolean oo0oO0() {
        return this.f10376OooO0oo.o0O00000();
    }

    public boolean oo0oOO0() {
        return this.f10376OooO0oo.o00oOoo();
    }

    public boolean oo0oOOo() {
        return this.f10376OooO0oo.o00ooOo();
    }

    public boolean oo0ooO() {
        return this.f10376OooO0oo.o0O0000O();
    }

    public String ooOO() {
        return this.f10376OooO0oo.OooooOO();
    }

    public boolean oooOO0() {
        return this.f10376OooO0oo.o00ooO();
    }

    public int oooo00o() {
        if (o0OOOOoo()) {
            if (o000Oo0.OooO0O0.OooO0OO()) {
                return 1;
            }
            if (o000Oo0.OooO0O0.OooO0oo()) {
                return 2;
            }
        }
        return this.f10376OooO0oo.o000OoOO();
    }

    public OooO00o() {
        this.f10374OooO0o0 = null;
        this.f10373OooO0o = null;
        this.f10375OooO0oO = null;
        this.f10368OooO = new C0080OooO00o();
        this.f10376OooO0oo = o000OOO.OooO0O0.OooO0O0(o000oOoO());
        Log.d(f10352OooOO0, "init proxy = " + this.f10376OooO0oo.getClass(), new Object[0]);
    }
}
