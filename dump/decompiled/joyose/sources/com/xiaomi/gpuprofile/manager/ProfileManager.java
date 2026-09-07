package com.xiaomi.gpuprofile.manager;

import android.content.Context;
import android.util.Log;
import c.k;
import com.xiaomi.gpuprofile.manager.ProfileManager;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import miui.util.FeatureParser;

/* JADX INFO: loaded from: classes.dex */
public class ProfileManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f926b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f927c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f928d = false;

    static {
        try {
            if (i()) {
                f925a = true;
            } else {
                System.loadLibrary("profilemanager-jni");
            }
        } catch (Error e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private static List<HashMap<String, String>> b(final Context context, List<HashMap<String, String>> list, boolean z2) {
        f926b.execute(new Runnable() { // from class: c.l
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ProfileManager.j(context);
            }
        });
        if (list == null) {
            list = new ArrayList<>();
            HashMap<String, String> map = new HashMap<>();
            HashMap<String, String> map2 = new HashMap<>();
            map.put("api", "GLES");
            map.put("DisablePrivateProfileData", z2 ? "FALSE" : "TRUE");
            list.add(map);
            map2.put("api", "Vulkan");
            map2.put("ro.vendor.qcom.adreno.qgl.DisablePrivateProfileData", z2 ? "FALSE" : "TRUE");
            list.add(map2);
        } else {
            for (HashMap<String, String> map3 : list) {
                if (map3.containsKey("api")) {
                    String str = map3.get("api");
                    str.hashCode();
                    if (str.equals("Vulkan")) {
                        map3.put("ro.vendor.qcom.adreno.qgl.DisablePrivateProfileData", z2 ? "FALSE" : "TRUE");
                    } else if (str.equals("GLES")) {
                        map3.put("DisablePrivateProfileData", z2 ? "FALSE" : "TRUE");
                    }
                }
            }
        }
        return list;
    }

    public static boolean c(Context context, String str) throws Throwable {
        if (f925a) {
            return k.i().e(str);
        }
        d.c.e(b.j(context, str));
        b.p(context, str);
        return nativeSaveProfile(b.j(context, str)) == 0;
    }

    private static void d(Context context) throws Throwable {
        boolean z2 = true;
        try {
            String strK = b.k(context, null, true);
            String strJ = b.j(context, null);
            FilenameFilter filenameFilter = b.f1005b;
            d.c.f(strJ, filenameFilter);
            boolean zB = b.b(context, strJ, strK, filenameFilter);
            if (zB) {
                if (f928d) {
                    zB = b.b(context, strJ, strK, b.f1004a);
                } else {
                    for (String str : b.c(context, b.c.eProfileTypeGpu)) {
                        Object objE = c.e(c.f(b.f(context, str, true)), g(context, str));
                        if (objE == null) {
                            d.c.e(b.j(context, str));
                        } else {
                            c.h(context, str, objE);
                        }
                    }
                    zB = true;
                }
            }
            if (!zB || nativeSyncProfiles(b.j(context, null)) != 0) {
                z2 = false;
            }
            if (z2) {
                d.a(context);
            }
        } catch (Exception unused) {
        }
    }

    public static Set<String> e(Context context) {
        return new HashSet(b.c(context, b.c.eProfileTypeGpu));
    }

    public static Set<String> f() {
        HashSet hashSet = new HashSet();
        hashSet.add("com.aligames.kuang.kybc");
        hashSet.add("com.miHoYo.enterprise.NGHSoD");
        hashSet.add("com.miHoYo.hkrpg");
        hashSet.add("com.miHoYo.Yuanshen");
        hashSet.add("com.netease.aceracer");
        hashSet.add("com.netease.dwrg");
        hashSet.add("com.netease.hyxd");
        hashSet.add("com.netease.moba");
        hashSet.add("com.netease.pes");
        hashSet.add("com.netease.vlfcn");
        hashSet.add("com.protopop.brightridge");
        hashSet.add("com.pubg.imobile");
        hashSet.add("com.qihoo.camera");
        hashSet.add("com.smile.gifmaker");
        hashSet.add("com.sy.dldlhsdj.gw");
        hashSet.add("com.tencent.fifamobile");
        hashSet.add("com.tencent.ig");
        hashSet.add("com.tencent.tmaoe");
        hashSet.add("com.tencent.tmgp.pubgmhd");
        hashSet.add("com.tencent.tmgp.sgame");
        hashSet.add("com.tencent.tmgp.speedmobile");
        hashSet.add("com.tencent.tmgp.WePop");
        hashSet.add("io.wallpaperengine.weclient");
        return hashSet;
    }

    public static List<HashMap<String, String>> g(Context context, String str) {
        if (f925a) {
            return k.i().j(str);
        }
        Log.d("ProfileManager", "getProfile(" + str + ")");
        InputStream inputStreamF = null;
        try {
            inputStreamF = b.f(context, str, false);
            return c.d(inputStreamF);
        } finally {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public static List<String> h(Context context) {
        if (f925a) {
            return k.i().k();
        }
        ArrayList arrayList = new ArrayList();
        context.getPackageManager();
        try {
            File[] fileArrL = b.l(context);
            if (fileArrL != null) {
                for (File file : fileArrL) {
                    arrayList.add(b.h(file.getName()));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    private static boolean i() {
        return FeatureParser.getString("vendor").equals("mediatek");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(Context context) throws Throwable {
        d(context.getApplicationContext());
    }

    public static boolean k(Context context, String str, List<HashMap<String, String>> list) {
        if (f925a) {
            return k.i().q(context, str, list);
        }
        try {
            c.h(context, str, c.e(c.g(context, str), list));
            return nativeSaveProfile(b.j(context, str)) == 0;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean l(Context context, String str, boolean z2) {
        if (i()) {
            return false;
        }
        v0.b.a("ProfileManager", "setVRS, pack: " + str + ", enable: " + z2);
        if (str == null) {
            return false;
        }
        return k(context, str, b(context, g(context, str), z2));
    }

    private static native int nativeSaveProfile(String str);

    private static native int nativeSyncProfiles(String str);
}
