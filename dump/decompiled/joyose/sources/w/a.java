package w;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static float f4226a = 1048576.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f4227b = {4308.229f, 1892.0f, 57109.0f, 4287.57f, 0.99520475f, 478.77765f, 19764.0f, 88.05f, 0.99349016f, 473.99948f, 872.0f, 564.94495f, 0.96120644f, 3.0f, 3.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};

    private int f(InputStream inputStream) {
        byte[] bArr = new byte[1024];
        int i2 = 0;
        while (true) {
            try {
                int i3 = inputStream.read(bArr, 0, 1024);
                if (i3 < 0) {
                    return i2;
                }
                i2 += i3;
            } catch (Exception e2) {
                v0.b.h("ApkDataExtractor", " getFileSize error!" + e2.getMessage());
                return -1;
            }
        }
    }

    public void a(ApplicationInfo applicationInfo, b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (applicationInfo.category == 0) {
                bVar.f4241n |= 2;
            }
        } else if ((applicationInfo.flags & 33554432) == 33554432) {
            bVar.f4241n |= 2;
        }
        if ((applicationInfo.flags & 1048576) == 1048576) {
            bVar.f4241n |= 4;
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle != null) {
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                if (it.next().contains("com.google.android.gms.games")) {
                    bVar.f4241n |= 1;
                    return;
                }
            }
        }
    }

    public float b(PackageInfo packageInfo) {
        float length = 0.0f;
        try {
            ActivityInfo[] activityInfoArr = packageInfo.activities;
            if (activityInfoArr != null) {
                length = activityInfoArr.length;
            } else {
                v0.b.a("ApkDataExtractor", packageInfo.packageName + " has no activities");
            }
        } catch (Exception e2) {
            v0.b.h("ApkDataExtractor", " getActivityCount error!" + e2.getMessage());
        }
        return length;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01c5  */
    public void c(ApplicationInfo applicationInfo, b bVar) {
        String str;
        ApplicationInfo applicationInfo2 = applicationInfo;
        String str2 = "ApkDataExtractor";
        v0.b.a("ApkDataExtractor", " getAssetAndResInfoNew start");
        try {
            ZipFile zipFile = new ZipFile(applicationInfo2.publicSourceDir);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            long j5 = 0;
            long j6 = 0;
            long j7 = 0;
            long j8 = 0;
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                long size = zipEntryNextElement.getSize();
                StringBuilder sb = new StringBuilder();
                Enumeration<? extends ZipEntry> enumeration = enumerationEntries;
                sb.append(applicationInfo2.publicSourceDir);
                sb.append(File.separator);
                sb.append(zipEntryNextElement.getName());
                String lowerCase = sb.toString().toLowerCase();
                long jF = size <= 0 ? f(zipFile.getInputStream(zipEntryNextElement)) : size;
                long j9 = j6;
                str = str2;
                ZipFile zipFile2 = zipFile;
                long j10 = j9 + jF;
                try {
                    String strSubstring = lowerCase.substring(lowerCase.lastIndexOf(".") + 1);
                    for (Iterator<String> it = bVar.f4244q.keySet().iterator(); it.hasNext(); it = it) {
                        String next = it.next();
                        if (next.equals(strSubstring)) {
                            HashMap<String, Integer> map = bVar.f4244q;
                            map.put(next, Integer.valueOf(map.get(next).intValue() + ((int) jF)));
                        }
                        strSubstring = strSubstring;
                    }
                    String strSubstring2 = lowerCase.substring(lowerCase.lastIndexOf("/") + 1);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(".apk");
                    String str3 = File.separator;
                    sb2.append(str3);
                    long j11 = j2;
                    sb2.append("lib");
                    sb2.append(str3);
                    if (lowerCase.contains(sb2.toString())) {
                        j4++;
                        j5 += jF;
                        switch (strSubstring2) {
                            case "libgdx.so":
                                bVar.f4229b |= 256;
                            case "libcocos2dcpp.so":
                                bVar.f4229b |= 2048;
                            case "libcocos2dlua.so":
                                bVar.f4229b |= 4096;
                            case "libunity.so":
                                bVar.f4229b |= 16;
                            case "libue4.so":
                                bVar.f4229b |= 32;
                            case "libgame.so":
                                bVar.f4229b |= 8;
                            case "game.so":
                                bVar.f4229b |= 4;
                            case "libfmod.so":
                                bVar.f4229b |= 2;
                            case "libcorona.so":
                                bVar.f4229b |= 1024;
                            case "libgodot_android.so":
                                bVar.f4229b |= 128;
                            case "libmono.so":
                                bVar.f4229b |= 64;
                            case "libopenal.so":
                                bVar.f4229b |= 1;
                            case "libnetflixss_jni.so":
                                bVar.f4229b |= 16384;
                            case "libyoyo.so":
                                bVar.f4229b |= 8192;
                            case "libsysoptimizer.so":
                                bVar.f4229b |= 32768;
                            case "liblove.so":
                                bVar.f4229b |= 512;
                            case "libbili_core.so":
                                bVar.f4229b |= 65536;
                                break;
                        }
                    }
                    long j12 = j5;
                    if (lowerCase.contains(".apk" + str3 + "assets" + str3)) {
                        j8++;
                        j7 += jF;
                    }
                    if (!lowerCase.contains(".apk" + str3 + "res" + str3)) {
                        lowerCase.contains(".apk" + str3 + "r" + str3);
                    }
                    j3++;
                    j2 = j11 + jF;
                    applicationInfo2 = applicationInfo;
                    str2 = str;
                    zipFile = zipFile2;
                    enumerationEntries = enumeration;
                    j6 = j10;
                    j5 = j12;
                } catch (Exception e2) {
                    e = e2;
                    v0.b.h(str, " getAssetAndResInfoNew error!" + e.getMessage());
                    return;
                }
            }
            long j13 = j2;
            long j14 = j5;
            long j15 = j7;
            long j16 = j8;
            long j17 = j6;
            str = str2;
            ZipFile zipFile3 = zipFile;
            if (j15 == -1 || j13 == -1) {
                return;
            }
            float f2 = f4226a;
            bVar.f4233f = j17 / f2;
            bVar.f4239l = j16;
            bVar.f4240m = j15 / f2;
            bVar.f4231d = j3;
            bVar.f4232e = j13 / f2;
            bVar.f4228a = j4;
            bVar.f4230c = j14 / f2;
            zipFile3.close();
        } catch (Exception e3) {
            e = e3;
            str = str2;
        }
    }

    public float d(PackageInfo packageInfo) {
        float size = 0.0f;
        try {
            ConfigurationInfo[] configurationInfoArr = packageInfo.configPreferences;
            if (configurationInfoArr != null) {
                size = Arrays.asList(configurationInfoArr).size();
            } else {
                v0.b.a("ApkDataExtractor", packageInfo.packageName + " has no configuration");
            }
        } catch (Exception e2) {
            v0.b.h("ApkDataExtractor", " getConfigurationsCount error!" + e2.getMessage());
        }
        return size;
    }

    public void e(PackageInfo packageInfo, b bVar) {
        FeatureInfo[] featureInfoArr = packageInfo.reqFeatures;
        if (featureInfoArr == null) {
            v0.b.a("ApkDataExtractor", packageInfo.packageName + " has no reqFeatures!");
            return;
        }
        for (FeatureInfo featureInfo : featureInfoArr) {
            String str = featureInfo.name;
            if (str != null) {
                str.hashCode();
                switch (str) {
                    case "android.hardware.sensor.stepcounter":
                        bVar.f4241n |= 1024;
                    case "android.hardware.camera":
                        bVar.f4241n |= 64;
                    case "android.hardware.sensor.stepdetector":
                        bVar.f4241n |= 2048;
                    case "android.hardware.nfc":
                        bVar.f4241n |= 512;
                    case "android.hardware.gamepad":
                        bVar.f4241n |= 256;
                    case "android.hardware.bluetooth":
                        bVar.f4241n |= 128;
                    case "android.hardware.touchscreen.multitouch":
                        bVar.f4241n |= 16;
                    case "android.hardware.sensor.accelerometer":
                        bVar.f4241n |= 32;
                        break;
                }
            } else {
                int i2 = featureInfo.reqGlEsVersion >> 16;
                bVar.f4243p = i2;
                if (i2 == 2) {
                    bVar.f4241n |= 8;
                } else if (i2 == 3) {
                    bVar.f4241n |= 4096;
                }
            }
        }
    }

    public void g(PackageInfo packageInfo, b bVar) {
        if (packageInfo.requestedPermissions == null) {
            v0.b.a("ApkDataExtractor", " targetPackageInfo.requestedPermissions is empty!");
            return;
        }
        for (String str : new ArrayList(Arrays.asList(packageInfo.requestedPermissions))) {
            str.hashCode();
            switch (str) {
                case "android.permission.READ_CALENDAR":
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.READ_CALL_LOG":
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.bbk.launcher2.permission.READ_SETTINGS":
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.ACCESS_NOTIFICATION_POLICY":
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.ANSWER_PHONE_CALLS":
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.xiaomi.sdk.permission.PAYMENT":
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.Manifest.permission.READ_MEDIA_VIDEO":
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.android.permission.GET_INSTALLED_APPS":
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.INSTALL_PACKAGES":
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "miui.permission.USE_INTERNAL_GENERAL_API":
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.huawei.gameassistant.permission.PUBLIC_THIRD_API":
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.BODY_SENSORS":
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.CALL_PRIVILEGED":
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.READ_PHONE_NUMBERS":
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.WRITE_SYNC_SETTINGS":
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.android.launcher3.permission.WRITE_SETTINGS":
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.hihonor.security.permission.ACCESS_THREAT_DETECTION":
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS":
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.android.alarm.permission.SET_ALARM":
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.WRITE_MEDIA_STORAGE":
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.android.voicemail.permission.READ_VOICEMAIL":
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.qihoo360.launcher.permission.WRITE_SETTINGS":
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.AUTHENTICATE_ACCOUNTS":
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.android.browser.permission.READ_HISTORY_BOOKMARKS":
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.GET_PACKAGE_SIZE":
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.ACCOUNT_MANAGER":
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.fede.launcher.permission.WRITE_SETTINGS":
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.INTERACT_ACROSS_USERS_FULL":
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.PACKAGE_USAGE_STATS":
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.GET_ACCOUNTS_PRIVILEGED":
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.WRITE_SECURE_SETTINGS":
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.miui.securitycenter.permission.SYSTEM_PERMISSION_DECLARE":
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.USE_FULL_SCREEN_INTENT":
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.xiaomi.permission.CLOUD_MANAGER":
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.WRITE_CONTACTS":
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "org.adwfreak.launcher.permission.WRITE_SETTINGS":
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.MANAGE_USERS":
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.xiaomi.sdk.permission.APP":
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.INTERACT_ACROSS_USERS":
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.SET_WALLPAPER":
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.WRITE_CALENDAR":
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.webkit.permission.PLUGIN":
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.ACCESS_ADSERVICES_ATTRIBUTION":
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.READ_SYNC_STATS":
                    bVar.f4242o |= 128;
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.haima.cloud.BIND_CLOUD_SERVICE":
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION":
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.PROCESS_OUTGOING_CALLS":
                    bVar.f4242o |= 64;
                    bVar.f4242o |= 128;
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.GLOBAL_SEARCH":
                    bVar.f4242o |= 32;
                    bVar.f4242o |= 64;
                    bVar.f4242o |= 128;
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.SET_WALLPAPER_HINTS":
                    bVar.f4242o |= 16;
                    bVar.f4242o |= 32;
                    bVar.f4242o |= 64;
                    bVar.f4242o |= 128;
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.READ_SYNC_SETTINGS":
                    bVar.f4242o |= 8;
                    bVar.f4242o |= 16;
                    bVar.f4242o |= 32;
                    bVar.f4242o |= 64;
                    bVar.f4242o |= 128;
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.android.browser.permission.WRITE_HISTORY_BOOKMARKS":
                    bVar.f4242o |= 4;
                    bVar.f4242o |= 8;
                    bVar.f4242o |= 16;
                    bVar.f4242o |= 32;
                    bVar.f4242o |= 64;
                    bVar.f4242o |= 128;
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.GET_ACCOUNTS":
                    bVar.f4242o |= 2;
                    bVar.f4242o |= 4;
                    bVar.f4242o |= 8;
                    bVar.f4242o |= 16;
                    bVar.f4242o |= 32;
                    bVar.f4242o |= 64;
                    bVar.f4242o |= 128;
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK":
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.GET_DETAILED_TASKS":
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.ACTIVITY_RECOGNITION":
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "android.permission.MODIFY_PHONE_STATE":
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
                case "com.android.voicemail.permission.ADD_VOICEMAIL":
                    bVar.f4242o |= 1;
                    bVar.f4242o |= 2;
                    bVar.f4242o |= 4;
                    bVar.f4242o |= 8;
                    bVar.f4242o |= 16;
                    bVar.f4242o |= 32;
                    bVar.f4242o |= 64;
                    bVar.f4242o |= 128;
                    bVar.f4242o |= 256;
                    bVar.f4242o |= 512;
                    bVar.f4242o |= 1024;
                    bVar.f4242o |= 2048;
                    bVar.f4242o |= 4096;
                    bVar.f4242o |= 8192;
                    bVar.f4242o |= 16384;
                    bVar.f4242o |= 32768;
                    bVar.f4242o |= 65536;
                    bVar.f4242o |= 131072;
                    bVar.f4242o |= 262144;
                    bVar.f4242o |= 524288;
                    bVar.f4242o |= 1048576;
                    bVar.f4242o |= 2097152;
                    bVar.f4242o |= 4194304;
                    bVar.f4242o |= 8388608;
                    bVar.f4242o |= 16777216;
                    bVar.f4242o |= 33554432;
                    bVar.f4242o |= 67108864;
                    bVar.f4242o |= 134217728;
                    bVar.f4242o |= 268435456;
                    bVar.f4242o |= 536870912;
                    bVar.f4242o |= 1073741824;
                    bVar.f4242o |= 2147483648L;
                    bVar.f4242o |= 4294967296L;
                    bVar.f4242o |= 8589934592L;
                    bVar.f4242o |= 17179869184L;
                    bVar.f4242o |= 34359738368L;
                    bVar.f4242o |= 68719476736L;
                    bVar.f4242o |= 137438953472L;
                    bVar.f4242o |= 274877906944L;
                    bVar.f4242o |= 549755813888L;
                    bVar.f4242o |= 1099511627776L;
                    bVar.f4242o |= 2199023255552L;
                    bVar.f4242o |= 4398046511104L;
                    bVar.f4242o |= 8796093022208L;
                    bVar.f4242o |= 17592186044416L;
                    bVar.f4242o |= 35184372088832L;
                    bVar.f4242o |= 70368744177664L;
                    bVar.f4242o |= 140737488355328L;
                    bVar.f4242o |= 281474976710656L;
                    bVar.f4242o |= 562949953421312L;
                    bVar.f4242o |= 1125899906842624L;
                    bVar.f4242o |= 2251799813685248L;
                    bVar.f4242o |= 4503599627370496L;
                    bVar.f4242o |= 9007199254740992L;
                    bVar.f4242o |= 18014398509481984L;
                    bVar.f4242o |= 36028797018963968L;
                    bVar.f4242o |= 72057594037927936L;
                    break;
            }
        }
    }

    public float h(PackageInfo packageInfo) {
        float length = 0.0f;
        try {
            ProviderInfo[] providerInfoArr = packageInfo.providers;
            if (providerInfoArr != null) {
                length = providerInfoArr.length;
            } else {
                v0.b.a("ApkDataExtractor", packageInfo.packageName + " has no provider");
            }
        } catch (Exception e2) {
            v0.b.h("ApkDataExtractor", " getProviderCount error!" + e2.getMessage());
        }
        return length;
    }

    public float i(PackageInfo packageInfo) {
        float length = 0.0f;
        try {
            ActivityInfo[] activityInfoArr = packageInfo.receivers;
            if (activityInfoArr != null) {
                length = activityInfoArr.length;
            } else {
                v0.b.a("ApkDataExtractor", packageInfo.packageName + " has no receiver");
            }
        } catch (Exception e2) {
            v0.b.h("ApkDataExtractor", " getReceiverCount error!" + e2.getMessage());
        }
        return length;
    }

    public float j(PackageInfo packageInfo) {
        float length = 0.0f;
        try {
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            if (serviceInfoArr != null) {
                length = serviceInfoArr.length;
            } else {
                v0.b.a("ApkDataExtractor", packageInfo.packageName + " has no service");
            }
        } catch (Exception e2) {
            v0.b.h("ApkDataExtractor", " getServiceCount error!" + e2.getMessage());
        }
        return length;
    }

    public float[] k(b bVar) {
        v0.b.a("ApkDataExtractor", " preProcessFeatures start");
        float[] fArr = new float[31];
        float f2 = bVar.f4233f;
        fArr[0] = f2;
        float f3 = bVar.f4234g;
        fArr[1] = f3;
        fArr[2] = bVar.f4239l;
        float f4 = bVar.f4240m;
        fArr[3] = f4;
        fArr[4] = f4 / f2;
        fArr[5] = f2 / (f3 + 1.0f);
        fArr[6] = bVar.f4231d;
        float f5 = bVar.f4232e;
        fArr[7] = f5;
        fArr[8] = f5 / f2;
        fArr[9] = f4 / (f3 + 1.0f);
        fArr[10] = bVar.f4228a;
        float f6 = bVar.f4230c;
        fArr[11] = f6;
        fArr[12] = f6 / f2;
        int i2 = bVar.f4229b;
        float f7 = (i2 & 1) != 0 ? 1.0f : 0.0f;
        if ((i2 & 2) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 4) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 8) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 16) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 32) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 64) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 128) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 256) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 512) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 1024) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 2048) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 4096) != 0) {
            f7 += 1.0f;
        }
        if ((i2 & 8192) != 0) {
            f7 += 1.0f;
        }
        fArr[13] = f7;
        int i3 = bVar.f4241n;
        fArr[14] = ((i3 & 16) != 0 ? 1.0f : 0.0f) + ((i3 & 32) != 0 ? 1.0f : 0.0f) + ((i3 & 256) != 0 ? 1.0f : 0.0f);
        fArr[15] = (i3 & 64) != 0 ? 1.0f : 0.0f;
        fArr[16] = ((i3 & 1024) != 0 ? 1.0f : 0.0f) + ((i3 & 2048) != 0 ? 1.0f : 0.0f);
        fArr[17] = (i3 & 1) != 0 ? 1.0f : 0.0f;
        fArr[18] = (i3 & 8) != 0 ? 1.0f : 0.0f;
        fArr[19] = (i3 & 4096) != 0 ? 1.0f : 0.0f;
        fArr[20] = (i3 & 2) != 0 ? 1.0f : 0.0f;
        fArr[21] = (i3 & 4) != 0 ? 1.0f : 0.0f;
        fArr[22] = bVar.f4242o;
        float f8 = bVar.f4235h;
        fArr[23] = f8;
        fArr[24] = f2 / (f8 + 1.0f);
        float f9 = bVar.f4237j;
        fArr[25] = f9;
        fArr[26] = f2 / (f9 + 1.0f);
        float f10 = bVar.f4236i;
        fArr[27] = f10;
        fArr[28] = f2 / (f10 + 1.0f);
        float f11 = bVar.f4238k;
        fArr[29] = f11;
        fArr[30] = f2 / (f11 + 1.0f);
        v0.b.a("ApkDataExtractor", " preProcessFeatures done!");
        return fArr;
    }
}
