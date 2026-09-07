package q0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.FileObserver;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.provider.Settings;
import com.xiaomi.joyose.utils.v;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f3971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f3972c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f3970a = Pattern.compile(".*\\(([a-f[A-F][0-9]].*?)\\s.*\\)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f3973d = System.currentTimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f3974e = e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f3975f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f3976g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f3977h = -1;

    static class a extends FileObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f3978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f3979b;

        /* JADX INFO: renamed from: q0.h$a$a, reason: collision with other inner class name */
        class RunnableC0041a implements Runnable {
            RunnableC0041a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.l();
            }
        }

        public a() {
            super("/sys/class/leds/lcd-backlight/brightness", 2);
            this.f3979b = new RunnableC0041a();
            this.f3978a = new Handler();
        }

        @Override // android.os.FileObserver
        public void onEvent(int i2, String str) {
            if (i2 == 2) {
                this.f3978a.postDelayed(this.f3979b, 1000L);
            }
        }
    }

    public static void b() {
        f3975f = -1;
        f3976g = -1;
        f3977h = -1;
    }

    public static void c() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            IBinder iBinder = (IBinder) y0.d.f(y0.d.e("android.os.ServiceManager", null), "getService", String.class).invoke(null, "SurfaceFlinger");
            if (iBinder != null) {
                parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
                parcelObtain.writeInt(1);
                int iG = g();
                iBinder.transact(iG, parcelObtain, null, 0);
                v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "Enter Game Scene success，sfCode is: " + iG);
            } else {
                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "mSurfaceFlinger is null");
            }
        } catch (IllegalAccessException e2) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "enterGameScene IllegalAccessException: " + e2.toString());
        } catch (Exception e3) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "enterGameScene Exception: " + e3.toString());
        } catch (IllegalArgumentException e4) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "enterGameScene IllegalArgumentException: " + e4.toString());
        } finally {
            parcelObtain.recycle();
        }
    }

    public static float d() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iE = e();
        float f2 = (float) ((jCurrentTimeMillis - f3973d) / 1000.0d);
        if (f2 <= 0.0f || iE <= 0) {
            return -1.0f;
        }
        float f3 = (iE - f3974e) / f2;
        f3974e = iE;
        f3973d = jCurrentTimeMillis;
        return f3;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009c A[Catch: IOException -> 0x0098, TRY_LEAVE, TryCatch #1 {IOException -> 0x0098, blocks: (B:28:0x0094, B:32:0x009c), top: B:46:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2 A[Catch: IOException -> 0x00ae, TRY_LEAVE, TryCatch #7 {IOException -> 0x00ae, blocks: (B:38:0x00aa, B:42:0x00b2), top: B:51:0x00aa }] */
    public static int e() throws Throwable {
        Process processExec;
        StringBuilder sb;
        BufferedReader bufferedReader = null;
        int i2 = -1;
        try {
            try {
                processExec = Runtime.getRuntime().exec("service call SurfaceFlinger 1013");
                try {
                    int iWaitFor = processExec.waitFor();
                    if (iWaitFor != 0) {
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", String.format("// Shell command %s status was %s", "service call SurfaceFlinger 1013", Integer.valueOf(iWaitFor)));
                    }
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                    try {
                        String line = bufferedReader2.readLine();
                        i2 = line != null ? Integer.parseInt(h(line), 16) : -1;
                        try {
                            bufferedReader2.close();
                            processExec.destroy();
                        } catch (IOException e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("IOException : ");
                            sb.append(e.toString());
                            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", sb.toString());
                        }
                    } catch (Exception e3) {
                        bufferedReader = bufferedReader2;
                        e = e3;
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "// Exception from service call SurfaceFlinger 1013 : " + e.getMessage());
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                if (processExec != null) {
                                    processExec.destroy();
                                }
                            } catch (IOException e4) {
                                e = e4;
                                sb = new StringBuilder();
                                sb.append("IOException : ");
                                sb.append(e.toString());
                                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", sb.toString());
                            }
                        } else if (processExec != null) {
                            processExec.destroy();
                        }
                    } catch (Throwable th) {
                        bufferedReader = bufferedReader2;
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                if (processExec != null) {
                                    processExec.destroy();
                                }
                            } catch (IOException e5) {
                                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "IOException : " + e5.toString());
                                throw th;
                            }
                        } else if (processExec != null) {
                            processExec.destroy();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e7) {
            e = e7;
            processExec = null;
        } catch (Throwable th3) {
            th = th3;
            processExec = null;
        }
        return i2;
    }

    private static int f() {
        return Integer.valueOf(Build.VERSION.RELEASE).intValue() > 11 ? 31113 : 5122;
    }

    private static int g() {
        return 31108;
    }

    private static String h(String str) {
        Matcher matcher = f3970a.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    public static int i() throws Throwable {
        StringBuilder sb;
        int iA = v.a();
        BufferedReader bufferedReader = null;
        int i2 = -1;
        try {
            try {
                File file = iA == 0 ? new File("/sys/class/backlight/panel0-backlight/brightness") : new File("/sys/class/leds/lcd-backlight/brightness");
                if (file.exists()) {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                    try {
                        String line = bufferedReader2.readLine();
                        i2 = line != null ? Integer.parseInt(line) : -1;
                        bufferedReader = bufferedReader2;
                    } catch (FileNotFoundException e2) {
                        bufferedReader = bufferedReader2;
                        e = e2;
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "getRealBrightness" + e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e = e3;
                                sb = new StringBuilder();
                                sb.append("getRealBrightness");
                                sb.append(e);
                                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", sb.toString());
                            }
                        }
                    } catch (Exception e4) {
                        bufferedReader = bufferedReader2;
                        e = e4;
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "getRealBrightness" + e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e5) {
                                e = e5;
                                sb = new StringBuilder();
                                sb.append("getRealBrightness");
                                sb.append(e);
                                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", sb.toString());
                            }
                        }
                    } catch (Throwable th) {
                        bufferedReader = bufferedReader2;
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e6) {
                                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "getRealBrightness" + e6);
                            }
                        }
                        throw th;
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("dont support brightness, just return -1,current soc is :");
                    sb2.append(iA == 0 ? "QCOM" : "MTK");
                    v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", sb2.toString());
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e7) {
                        e = e7;
                        sb = new StringBuilder();
                        sb.append("getRealBrightness");
                        sb.append(e);
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", sb.toString());
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e8) {
            e = e8;
        } catch (Exception e9) {
            e = e9;
        }
        return i2;
    }

    public static String j(Context context) {
        String className = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0).topActivity.getClassName();
        v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "getRunningActivityName: " + className);
        return className;
    }

    public static int k(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        try {
            Object objInvoke = Class.forName("android.os.IPowerManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "power"));
            f3976g = ((Integer) objInvoke.getClass().getMethod("getScreenBrightnessReal", new Class[0]).invoke(objInvoke, new Object[0])).intValue();
        } catch (Exception e2) {
            v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "getSurfaceBrightness e : " + e2.getMessage());
        }
    }

    private static void m() {
        try {
            f3977h = Settings.System.getInt(f3971b.getContentResolver(), "screen_brightness_mode");
        } catch (Settings.SettingNotFoundException e2) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "SettingNotFoundException e : " + e2.getMessage());
        }
    }

    public static void n(JSONObject jSONObject) {
        int iD = (int) (((double) d()) + 0.5d);
        f3975f = iD;
        try {
            jSONObject.put("psFps", iD);
            jSONObject.put("psBns", f3976g);
            jSONObject.put("psBmd", f3977h);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "getSurfaceInfoValue JSONException : " + e2.getMessage());
        }
        v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "SurfaceResult mFrameRate : " + f3975f + ", mBrightness : " + f3976g + ", mBrightMode : " + f3977h);
    }

    public static void o() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            IBinder iBinder = (IBinder) y0.d.f(y0.d.e("android.os.ServiceManager", null), "getService", String.class).invoke(null, "SurfaceFlinger");
            if (iBinder != null) {
                parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
                parcelObtain.writeInt(0);
                int iG = g();
                iBinder.transact(iG, parcelObtain, null, 0);
                v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "Quit Game Scene success，sfCode is: " + iG);
            } else {
                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "mSurfaceFlinger is null");
            }
        } catch (IllegalAccessException e2) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "quitGameScene IllegalAccessException: " + e2.toString());
        } catch (Exception e3) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "quitGameScene Exception: " + e3.toString());
        } catch (IllegalArgumentException e4) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "quitGameScene IllegalArgumentException: " + e4.toString());
        } finally {
            parcelObtain.recycle();
        }
    }

    public static void p(String str, float f2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            IBinder iBinder = (IBinder) y0.d.f(y0.d.e("android.os.ServiceManager", null), "getService", String.class).invoke(null, "SurfaceFlinger");
            if (iBinder != null) {
                parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
                parcelObtain.writeString(str);
                parcelObtain.writeFloat(f2);
                iBinder.transact(5132, parcelObtain, null, 0);
                v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "DSAR pkg: " + str + " Co: " + f2);
            } else {
                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "mSurfaceFlinger is null");
            }
        } catch (IllegalAccessException e2) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "enterGameScene IllegalAccessException: " + e2.toString());
        } catch (IllegalArgumentException e3) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "enterGameScene IllegalArgumentException: " + e3.toString());
        } catch (Exception e4) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "enterGameScene Exception: " + e4.toString());
        } finally {
            parcelObtain.recycle();
        }
    }

    public static void q(Context context, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            IBinder iBinder = (IBinder) y0.d.f(y0.d.e("android.os.ServiceManager", null), "getService", String.class).invoke(null, "SurfaceFlinger");
            if (iBinder != null) {
                parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
                String strQ = com.xiaomi.joyose.smartop.gamebooster.control.f.v(context).q();
                if (strQ != null) {
                    parcelObtain.writeString(strQ);
                    if (i2 == 1) {
                        v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "enable VSYNSF");
                        iBinder.transact(5200, parcelObtain, null, 0);
                    } else if (i2 == 0) {
                        v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "disable VSYNSF");
                        iBinder.transact(5201, parcelObtain, null, 0);
                    }
                }
            }
        } catch (IllegalAccessException e2) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "setPeriodVsync IllegalAccessException: " + e2.toString());
        } catch (IllegalArgumentException e3) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "setPeriodVsync IllegalArgumentException: " + e3.toString());
        } catch (Exception e4) {
            v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "setPeriodVsync Exception: " + e4.toString());
        } finally {
            parcelObtain.recycle();
        }
    }

    public static void r(Context context) {
        f3971b = context;
        if (f3972c == null) {
            f3972c = new a();
        }
        l();
        m();
        f3972c.startWatching();
    }

    public static void s(String str, int i2, int i3, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "start fpsStat bad thresh1: " + i3 + " and bad thresh2: " + i4 + "and activity name: " + str);
        try {
            try {
                try {
                    IBinder iBinder = (IBinder) y0.d.f(y0.d.e("android.os.ServiceManager", null), "getService", String.class).invoke(null, "SurfaceFlinger");
                    if (iBinder != null) {
                        parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
                        parcelObtain.writeString(str);
                        parcelObtain.writeInt(1);
                        parcelObtain.writeInt(i2);
                        parcelObtain.writeInt(i3);
                        parcelObtain.writeInt(i4);
                        int iF = f();
                        iBinder.transact(iF, parcelObtain, null, 0);
                        v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "startFps success and thresh1 is: " + i3 + " thresh2 is: " + i4 + " and sfCode is: " + iF);
                    }
                } catch (IllegalAccessException e2) {
                    v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "startFpsStat IllegalAccessException: " + e2.toString());
                }
            } catch (IllegalArgumentException e3) {
                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "startFpsStat IllegalArgumentException: " + e3.toString());
            } catch (Exception e4) {
                v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "startFpsStat Exception: " + e4.toString());
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    public static void t(Context context) {
        a aVar = f3972c;
        if (aVar != null) {
            aVar.stopWatching();
            f3972c = null;
        }
    }

    public static void u(com.xiaomi.joyose.smartop.gamebooster.control.i iVar, String str) {
        v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "stop fpsStat activity name: " + str);
        Parcel parcel = null;
        try {
            try {
                IBinder iBinder = (IBinder) y0.d.f(y0.d.e("android.os.ServiceManager", null), "getService", String.class).invoke(null, "SurfaceFlinger");
                if (iBinder != null) {
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        Parcel parcelObtain2 = Parcel.obtain();
                        parcelObtain2.writeInterfaceToken("android.ui.ISurfaceComposer");
                        parcelObtain2.writeString(str);
                        parcelObtain2.writeInt(0);
                        iBinder.transact(f(), parcelObtain2, parcelObtain, 0);
                        parcelObtain.readInt();
                        PersistableBundle persistableBundle = parcelObtain.readPersistableBundle();
                        iVar.S = persistableBundle.getDouble("avgFps", -1.0d);
                        iVar.X = persistableBundle.getDouble("midFps", -1.0d);
                        iVar.T = persistableBundle.getDouble("lowRate", -1.0d);
                        iVar.Y = persistableBundle.getInt("pauseCounts", -1);
                        iVar.U = persistableBundle.getDouble("jitterRate", -1.0d);
                        iVar.Z = persistableBundle.getDouble("stabilityRate", -1.0d);
                        iVar.f1354a0 = persistableBundle.getDouble("fpsStDev", -1.0d);
                        int i2 = persistableBundle.getInt("isBadFrame", 0);
                        iVar.f1356b0 = i2;
                        if (i2 == 1) {
                            iVar.f1358c0 = persistableBundle.getString("fpsDis", null);
                            v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "performance2.0 isBadFrame is true and fpsDis: " + iVar.f1358c0);
                        } else {
                            v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "performance2.0 isBadFrame is false");
                        }
                        v0.b.a("SmartPhoneTag_SurfaceMonitorHelper", "performance2.0 avgFps: " + iVar.S + " midFps: " + iVar.X + " lowRate: " + iVar.T + " pauseCounts: " + iVar.Y + " jitterRate: " + iVar.U + " stabilityRate: " + iVar.Z + " fpsStDev: " + iVar.f1354a0);
                        parcelObtain2.recycle();
                        parcel = parcelObtain;
                    } catch (RemoteException e2) {
                        e = e2;
                        parcel = parcelObtain;
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "stopFpsStat RemoteException: " + e.toString());
                        if (parcel == null) {
                            return;
                        }
                    } catch (IllegalAccessException e3) {
                        e = e3;
                        parcel = parcelObtain;
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "stopFpsStat IllegalAccessException: " + e.toString());
                        if (parcel == null) {
                            return;
                        }
                    } catch (InvocationTargetException e4) {
                        e = e4;
                        parcel = parcelObtain;
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "stopFpsStat InvocationTargetException: " + e.toString());
                        if (parcel == null) {
                            return;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        parcel = parcelObtain;
                        v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "stopFpsStat Exception: " + e.toString());
                        if (parcel == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcel = parcelObtain;
                        if (parcel != null) {
                            parcel.recycle();
                        }
                        throw th;
                    }
                } else {
                    v0.b.c("SmartPhoneTag_SurfaceMonitorHelper", "mSurfaceFlinger is null");
                }
                if (parcel == null) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (RemoteException e6) {
            e = e6;
        } catch (IllegalAccessException e7) {
            e = e7;
        } catch (InvocationTargetException e8) {
            e = e8;
        } catch (Exception e9) {
            e = e9;
        }
        parcel.recycle();
    }
}
