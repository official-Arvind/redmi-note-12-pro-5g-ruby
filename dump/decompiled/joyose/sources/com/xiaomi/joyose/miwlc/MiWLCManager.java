package com.xiaomi.joyose.miwlc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.WindowManager;
import com.xiaomi.joyose.utils.x;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import y0.d;

/* JADX INFO: loaded from: classes.dex */
public class MiWLCManager {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static MiWLCManager f1112i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1113a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1114b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f1115c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HandlerThread f1116d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BroadcastReceiver f1117e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w.a f1118f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PackageManager f1119g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f1120h;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.intent.action.PACKAGE_ADDED")) {
                String encodedSchemeSpecificPart = intent.getData().getEncodedSchemeSpecificPart();
                v0.b.a("MiWLCManager", "onReceive PACKAGE_ADDED packageName:" + encodedSchemeSpecificPart);
                Message messageObtainMessage = MiWLCManager.this.f1115c.obtainMessage(1);
                messageObtainMessage.obj = encodedSchemeSpecificPart;
                MiWLCManager.this.f1115c.sendMessage(messageObtainMessage);
                return;
            }
            if (action.equals("android.intent.action.PACKAGE_REMOVED")) {
                String encodedSchemeSpecificPart2 = intent.getData().getEncodedSchemeSpecificPart();
                v0.b.a("MiWLCManager", "onReceive PACKAGE_REMOVED packageName:" + encodedSchemeSpecificPart2);
                Message messageObtainMessage2 = MiWLCManager.this.f1115c.obtainMessage(2);
                messageObtainMessage2.obj = encodedSchemeSpecificPart2;
                MiWLCManager.this.f1115c.sendMessage(messageObtainMessage2);
            }
        }
    }

    class b implements Comparator<ApplicationInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f1122a;

        b(Map map) {
            this.f1122a = map;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ApplicationInfo applicationInfo, ApplicationInfo applicationInfo2) {
            return Long.compare(((Long) this.f1122a.get(applicationInfo.packageName)).longValue(), ((Long) this.f1122a.get(applicationInfo2.packageName)).longValue());
        }
    }

    private final class c extends Handler {
        public c(Looper looper) {
            super(looper, null);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1) {
                v0.b.a("MiWLCManager", "WorkHandler MSG_PKG_ADD");
                String str = (String) message.obj;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                MiWLCManager.this.n(str, true);
                return;
            }
            if (i2 == 2) {
                v0.b.a("MiWLCManager", "WorkHandler MSG_PKG_REMOVE");
                String str2 = (String) message.obj;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(str2);
                MiWLCManager.this.g(arrayList, 2, false);
                return;
            }
            if (i2 == 3) {
                v0.b.a("MiWLCManager", "WorkHandler MSG_FIRST_BOOT");
                MiWLCManager.this.m();
                x.t(MiWLCManager.this.f1114b, "miwlc_model_version", "miwlc_model_250311.tflite");
            } else if (i2 != 4) {
                v0.b.a("MiWLCManager", "WorkHandler default");
            } else {
                MiWLCManager miWLCManager = MiWLCManager.this;
                miWLCManager.f1120h = miWLCManager.h("miwlc_model_250311.tflite");
            }
        }
    }

    static {
        System.loadLibrary("miwlc_jni_android");
    }

    private MiWLCManager(Context context) {
        k(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(List<String> list, int i2, boolean z2) {
        WindowManager windowManager = (WindowManager) this.f1114b.getSystemService("window");
        if (windowManager != null) {
            try {
                d.a(windowManager, "addPkg2WLC", new Class[]{List.class, Integer.TYPE, Boolean.TYPE}, list, Integer.valueOf(i2), Boolean.valueOf(z2));
                v0.b.a("MiWLCManager", "addPkg2WLC success!");
            } catch (Exception e2) {
                v0.b.a("MiWLCManager", "addPkg2WLC error! " + e2.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String h(String str) {
        File file = new File(this.f1114b.getFilesDir(), str);
        if (file.exists()) {
            v0.b.a("MiWLCManager", " copyModelFromAssetsToInternalStorage already exist");
        } else {
            try {
                InputStream inputStreamOpen = this.f1114b.getAssets().open(str);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i2 = inputStreamOpen.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                }
                fileOutputStream.close();
                inputStreamOpen.close();
                v0.b.d("MiWLCManager", " copyModelFromAssetsToInternalStorage done");
            } catch (Exception e2) {
                v0.b.d("MiWLCManager", " copyModelFromAssetsToInternalStorage Exception e:" + e2.getMessage());
            }
        }
        return file.getAbsolutePath();
    }

    private List<ApplicationInfo> i() {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        List<ResolveInfo> listQueryIntentActivities = this.f1119g.queryIntentActivities(intent, 0);
        ArrayList<ApplicationInfo> arrayList = new ArrayList();
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().activityInfo.applicationInfo);
        }
        HashMap map = new HashMap();
        try {
            for (ApplicationInfo applicationInfo : arrayList) {
                map.put(applicationInfo.packageName, Long.valueOf(this.f1119g.getPackageInfo(applicationInfo.packageName, 0).firstInstallTime));
            }
        } catch (Exception e2) {
            v0.b.h("MiWLCManager", " get App first install time error!" + e2.getMessage());
        }
        Collections.sort(arrayList, new b(map));
        return arrayList;
    }

    public static MiWLCManager j(Context context) {
        if (f1112i == null) {
            f1112i = new MiWLCManager(context);
        }
        return f1112i;
    }

    private void k(Context context) {
        v0.b.a("MiWLCManager", "init use JNI");
        this.f1114b = context;
        if (this.f1116d == null) {
            HandlerThread handlerThread = new HandlerThread("MiWLCJoyoWorkThread");
            this.f1116d = handlerThread;
            handlerThread.start();
            c cVar = new c(this.f1116d.getLooper());
            this.f1115c = cVar;
            this.f1115c.sendMessage(cVar.obtainMessage(4));
        }
        if (this.f1117e == null) {
            this.f1117e = new a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addDataScheme("package");
            context.registerReceiver(this.f1117e, intentFilter);
        }
        if (this.f1118f == null) {
            this.f1118f = new w.a();
        }
        if (this.f1119g == null) {
            this.f1119g = this.f1114b.getPackageManager();
        }
        if (x.h(this.f1114b, "miwlc_model_version", "").equalsIgnoreCase("miwlc_model_250311.tflite")) {
            return;
        }
        this.f1115c.sendMessage(this.f1115c.obtainMessage(3));
    }

    private int l(String str, float[] fArr) {
        float[] fArr2 = {4666.7207f, 3298.0f, 64725.0f, 4508.1377f, 0.99785584f, 492.8596f, 65480.0f, 4666.7207f, 1.0f, 491.80283f, 870.0f, 1206.6871f, 0.9462648f, 14.0f, 3.0f, 1.0f, 2.0f, 1.0E-7f, 1.0f, 1.0f, 1.0f, 1.0f, 1.4411519E17f, 301.0f, 3960.5386f, 161.0f, 2219.603f, 129.0f, 4666.7207f, 2.0f, 4666.7207f};
        try {
            float[] fArr3 = new float[31];
            for (int i2 = 0; i2 < fArr.length; i2++) {
                fArr3[i2] = fArr[i2] / fArr2[i2];
            }
            float fPredictJNI = predictJNI(this.f1120h, fArr3);
            if (fPredictJNI < 0.5d) {
                v0.b.a("MiWLCManager", "predict by JNI *********labelProb= " + fPredictJNI + " is app");
                return 1;
            }
            v0.b.a("MiWLCManager", "predict by JNI *********labelProb= " + fPredictJNI + " is game");
            return 2;
        } catch (Exception e2) {
            v0.b.d("MiWLCManager", " predict Exception e:" + e2.getMessage());
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        v0.b.a("MiWLCManager", " start to scan all apps!");
        List<ApplicationInfo> listI = i();
        ArrayList<String> arrayList = new ArrayList();
        Iterator<ApplicationInfo> it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().packageName);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String str : arrayList) {
            int iN = n(str, false);
            if (iN == 1) {
                arrayList3.add(str);
                if (arrayList3.size() > 100) {
                    g(arrayList3, 1, true);
                    arrayList3.clear();
                }
            } else if (iN == 2) {
                arrayList2.add(str);
                if (arrayList2.size() > 100) {
                    g(arrayList2, 2, true);
                    arrayList2.clear();
                }
            }
        }
        if (arrayList3.size() > 0) {
            g(arrayList3, 1, true);
            arrayList3.clear();
        }
        if (arrayList2.size() > 0) {
            g(arrayList2, 2, true);
            arrayList2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n(String str, boolean z2) {
        ApplicationInfo applicationInfo;
        v0.b.a("MiWLCManager", " start to scan native app: " + str);
        int i2 = 1;
        try {
            PackageInfo packageInfo = this.f1119g.getPackageInfo(str, 20495);
            w.b bVar = new w.b();
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
                return 1;
            }
            this.f1118f.a(applicationInfo, bVar);
            bVar.f4234g = this.f1118f.b(packageInfo);
            bVar.f4235h = this.f1118f.j(packageInfo);
            bVar.f4237j = this.f1118f.h(packageInfo);
            bVar.f4236i = this.f1118f.i(packageInfo);
            bVar.f4238k = this.f1118f.d(packageInfo);
            this.f1118f.c(applicationInfo, bVar);
            this.f1118f.g(packageInfo, bVar);
            this.f1118f.e(packageInfo, bVar);
            float[] fArrK = this.f1118f.k(bVar);
            v0.b.a("MiWLCManager", str + "," + Arrays.toString(fArrK));
            int iL = l(str, fArrK);
            if (z2) {
                try {
                    if (2 == iL) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        g(arrayList, 2, true);
                    } else if (1 == iL) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(str);
                        g(arrayList2, 1, true);
                    }
                } catch (Exception e2) {
                    e = e2;
                    i2 = iL;
                }
            }
            return iL;
        } catch (Exception e3) {
            e = e3;
        }
        v0.b.d("MiWLCManager", " scanApp error! " + e.getMessage());
        return i2;
    }

    public native float predictJNI(String str, float[] fArr);
}
