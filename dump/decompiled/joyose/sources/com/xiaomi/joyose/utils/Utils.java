package com.xiaomi.joyose.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1627a = "SmartPhoneTag_" + Utils.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f1628b = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f1629c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f1630d = "/sys/devices/soc0/machine";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f1631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f1632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f1633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f1634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f1635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f1636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f1637k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f1638l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f1639m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f1640n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f1641o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean f1642p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static String f1643q;

    static {
        String str = Build.TYPE;
        f1631e = str.equals("user");
        f1632f = Build.TAGS.equals("release-keys");
        f1633g = Build.TAGS.equals("test-keys");
        f1634h = y0.f.c("ro.vendor.display.iris_x7.support", false).booleanValue();
        f1635i = y0.f.d("ro.vendor.magt.mtk_magt_support", 0) == 1;
        f1636j = false;
        f1637k = y0.f.b("ro.product.mod_device", "").endsWith("_alpha") || y0.f.b("ro.product.mod_device", "").endsWith("_alpha_global");
        boolean z2 = !TextUtils.isEmpty(Build.VERSION.INCREMENTAL) && Build.VERSION.INCREMENTAL.matches("\\d+.\\d+.\\d+(-internal)?");
        f1638l = z2;
        f1639m = "user".equals(str) && !z2;
        f1640n = y0.f.c("persist.sys.joyose.debug", false).booleanValue();
        f1641o = y0.f.c("persist.sys.joyose.clouddebug", false).booleanValue();
        f1642p = y0.f.c("persist.sys.joyose.predownload", false).booleanValue();
    }

    public static boolean A(Context context) {
        return c0.b0.r2(context).o4() && com.xiaomi.joyose.enhance.a.p(context).o() > 0;
    }

    public static boolean B(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "upload_log_pref", 0) > 0;
    }

    public static boolean C(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo == null || !activeNetworkInfo.isConnected() || connectivityManager.isActiveNetworkMetered()) ? false : true;
    }

    @Deprecated
    public static void D(Context context, long j2) {
        x.o(context, "cc_version", (int) j2);
        x.t(context, "rom_version", q());
    }

    public static void E() {
        File file = new File("/data/system/mcd/dr");
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
            Files.setPosixFilePermissions(FileSystems.getDefault().getPath("/data/system/mcd/dr", new String[0]), PosixFilePermissions.fromString("rwxrwxrwx"));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void F() {
        File file = new File("/data/system/mcd/magt_status");
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static final String a(String str) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i2 = 0;
            for (byte b2 : bArrDigest) {
                int i3 = i2 + 1;
                cArr2[i2] = cArr[(b2 >>> 4) & 15];
                i2 = i3 + 1;
                cArr2[i3] = cArr[b2 & 15];
            }
            return new String(cArr2);
        } catch (Exception e2) {
            v0.b.c(f1627a, "Generate md5 value failed." + e2.getMessage());
            return "";
        }
    }

    public static String b(String str) {
        String str2;
        if (miui.os.Build.IS_ALPHA_BUILD) {
            str2 = str + "_alpha";
        } else if (miui.os.Build.IS_STABLE_VERSION) {
            str2 = str + "_stable";
        } else {
            str2 = str + "_dev";
        }
        if (!miui.os.Build.IS_INTERNATIONAL_BUILD) {
            return str2;
        }
        return str2 + "_global";
    }

    public static String c(byte[] bArr) {
        String str = "";
        for (int i2 = 0; i2 < bArr.length; i2++) {
            String hexString = Integer.toHexString(bArr[i2] & 255);
            str = hexString.length() == 1 ? str + "0" + hexString : str + hexString;
            if (i2 < bArr.length - 1) {
                str = str + "";
            }
        }
        return str;
    }

    public static String d(File file) {
        try {
            return e(new FileInputStream(file));
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String e(InputStream inputStream) throws Throwable {
        DigestInputStream digestInputStream;
        String str;
        StringBuilder sb;
        DigestInputStream digestInputStream2 = null;
        strC = null;
        strC = null;
        strC = null;
        strC = null;
        strC = null;
        String strC = null;
        try {
            try {
                digestInputStream = new DigestInputStream(inputStream, MessageDigest.getInstance("MD5"));
                try {
                    while (digestInputStream.read(new byte[262144]) > 0) {
                    }
                    strC = c(digestInputStream.getMessageDigest().digest());
                    try {
                        digestInputStream.close();
                    } catch (Exception e2) {
                        e = e2;
                        str = f1627a;
                        sb = new StringBuilder();
                        sb.append("digestInputStream.close IOException e:");
                        sb.append(e.getMessage());
                        v0.b.c(str, sb.toString());
                    }
                } catch (IOException e3) {
                    e = e3;
                    v0.b.c(f1627a, "fileMD5 IOException e:" + e.getMessage());
                    if (digestInputStream != null) {
                        try {
                            digestInputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            str = f1627a;
                            sb = new StringBuilder();
                            sb.append("digestInputStream.close IOException e:");
                            sb.append(e.getMessage());
                            v0.b.c(str, sb.toString());
                        }
                    }
                } catch (NoSuchAlgorithmException e5) {
                    e = e5;
                    v0.b.c(f1627a, "fileMD5 NoSuchAlgorithmException e:" + e.getMessage());
                    if (digestInputStream != null) {
                        try {
                            digestInputStream.close();
                        } catch (Exception e6) {
                            e = e6;
                            str = f1627a;
                            sb = new StringBuilder();
                            sb.append("digestInputStream.close IOException e:");
                            sb.append(e.getMessage());
                            v0.b.c(str, sb.toString());
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                digestInputStream2 = digestInputStream;
                if (digestInputStream2 != null) {
                    try {
                        digestInputStream2.close();
                    } catch (Exception e7) {
                        v0.b.c(f1627a, "digestInputStream.close IOException e:" + e7.getMessage());
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            digestInputStream = null;
        } catch (NoSuchAlgorithmException e9) {
            e = e9;
            digestInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (digestInputStream2 != null) {
                digestInputStream2.close();
            }
            throw th;
        }
        return strC;
    }

    private static boolean f(Context context) {
        boolean z2;
        if (miui.os.Build.IS_INTERNATIONAL_BUILD) {
            return false;
        }
        long jI = i(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jI == 0 || jI > jCurrentTimeMillis || jI < 1263218065408L) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("config", 0).edit();
            editorEdit.putLong("first_power_on_time", jCurrentTimeMillis);
            editorEdit.apply();
            z2 = true;
        } else {
            z2 = false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (w(context)) {
            if (jElapsedRealtime > 259200000) {
                return true;
            }
        } else if (!z2 && jCurrentTimeMillis - jI > 259200000) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[SYNTHETIC] */
    public static String g() {
        BufferedReader bufferedReader;
        Throwable th;
        FileReader fileReader;
        Exception e2;
        String str = f1643q;
        if (str != null) {
            return str;
        }
        try {
            try {
                fileReader = new FileReader("/proc/mv");
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    try {
                        try {
                            String[] strArrSplit = bufferedReader.readLine().split("[\\t\\s]+");
                            f1643q = strArrSplit[strArrSplit.length - 1] + "G";
                            try {
                                fileReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                            bufferedReader.close();
                        } catch (Exception e4) {
                            e2 = e4;
                            v0.b.c(f1627a, e2.getMessage());
                            f1643q = "null";
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return f1643q;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        if (bufferedReader != null) {
                            throw th;
                        }
                        try {
                            bufferedReader.close();
                            throw th;
                        } catch (IOException e7) {
                            e7.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Exception e8) {
                    bufferedReader = null;
                    e2 = e8;
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                    if (fileReader != null) {
                        fileReader.close();
                    }
                    if (bufferedReader != null) {
                        throw th;
                    }
                    bufferedReader.close();
                    throw th;
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        } catch (Exception e10) {
            bufferedReader = null;
            e2 = e10;
            fileReader = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            fileReader = null;
        }
        return f1643q;
    }

    public static String h() {
        String strB = y0.f.b("persist.sys.miui_resolution", null);
        return (strB == null || "".equals(strB) || Integer.parseInt(strB.split(",")[0]) != 1080) ? "WQHD" : "FHD";
    }

    private static long i(Context context) {
        return context.getSharedPreferences("config", 0).getLong("first_power_on_time", 0L);
    }

    public static String j(Context context, String str) {
        String strH = x.h(context, "GPU_TUNER_MODE_" + str, "STANDARD");
        if ("STANDARD".equals(strH)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(strH);
        if ("CUSTOMIZE".equals(strH)) {
            String strH2 = x.h(context, "CUSTOMIZE_" + str, "");
            sb.append("-");
            sb.append(strH2);
        }
        return sb.toString();
    }

    public static String k() {
        String strB = y0.c.b();
        return TextUtils.isEmpty(strB) ? "-1" : strB;
    }

    public static String l() {
        String strA = y0.c.a();
        return TextUtils.isEmpty(strA) ? "-1" : strA;
    }

    public static String m() {
        return b(n());
    }

    public static String n() {
        String strB = y0.f.b("ro.product.real_model", "");
        if (strB.isEmpty()) {
            strB = Build.MODEL;
        }
        return strB.replaceAll(" ", "");
    }

    public static String o() {
        return y0.f.b("ro.miui.region", "unknown");
    }

    public static String p() {
        return j.h(f1630d);
    }

    public static String q() {
        return Build.VERSION.INCREMENTAL;
    }

    public static boolean r(Context context, String str, int i2) {
        boolean zA = false;
        if (str != null && !str.isEmpty()) {
            if (i2 < 0) {
                zA = x.a(context, "IN_GAME_BOOSTER_CACHE", str, true);
            } else {
                zA = m.b(context, "is_game_booster_app", 1, str, i2) == 1;
                x.m(context, "IN_GAME_BOOSTER_CACHE", str, zA);
            }
        }
        v0.b.d(f1627a, "inGameBooster, pkg: " + str + ", pkgUid: " + i2 + ", ret: " + zA);
        return zA;
    }

    public static boolean s(Context context, c0.b0 b0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet(x.g(context, "INSTALLED_GAMES", new HashSet()));
        HashSet hashSet2 = new HashSet();
        Iterator<ApplicationInfo> it = context.getPackageManager().getInstalledApplications(8192).iterator();
        while (it.hasNext()) {
            hashSet2.add(it.next().packageName);
        }
        f1636j = hashSet2.contains("com.antutu.benchmark.full") || hashSet2.contains("com.antutu.ABenchMark");
        List<String> listA3 = b0Var.A3();
        hashSet.retainAll(hashSet2);
        hashSet2.retainAll(listA3);
        hashSet.addAll(hashSet2);
        x.s(context, "INSTALLED_GAMES", hashSet);
        boolean z2 = !hashSet.isEmpty();
        v0.b.a(f1627a, "isAnyGameAppInstalled: " + z2 + ", consume: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        return z2;
    }

    public static boolean t(Context context, String str) {
        boolean z2 = false;
        if (str != null && !str.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                if (context.getPackageManager().getApplicationInfo(str, 0) != null) {
                    z2 = true;
                }
            } catch (Exception unused) {
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            v0.b.a(f1627a, "isAppInstalled, appPkg: " + str + ", ret: " + z2 + ", duration: " + jCurrentTimeMillis2 + "ms");
        }
        return z2;
    }

    public static boolean u(Context context) {
        if (!miui.os.Build.IS_CTA_BUILD && y(context)) {
            return y0.f.c("persist.sys.sc_allow_conn", false).booleanValue() || f(context);
        }
        return false;
    }

    public static boolean v(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "device_provisioned", 0) == 1;
    }

    private static boolean w(Context context) {
        return context.getSharedPreferences("config", 0).getBoolean("is_first_startup", true);
    }

    public static boolean x() {
        String strO = o();
        if (TextUtils.isEmpty(strO) || TextUtils.equals(strO, "unknown")) {
            return true;
        }
        return y.e.f4282b.contains(strO.toUpperCase());
    }

    @Deprecated
    public static boolean y(Context context) {
        if (context == null) {
            return false;
        }
        int i2 = Settings.Global.getInt(context.getContentResolver(), "device_provisioned", 0);
        int i3 = Settings.Secure.getInt(context.getContentResolver(), "user_setup_complete", 0);
        v0.b.d(f1627a, "device_provisioned:" + i2 + ", user_setup_complete:" + i3);
        return i2 == 1 || i3 == 1;
    }

    public static boolean z() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Exception e2) {
            v0.b.c(f1627a, "isroot Exception e:" + e2.getMessage());
            return false;
        }
    }
}
