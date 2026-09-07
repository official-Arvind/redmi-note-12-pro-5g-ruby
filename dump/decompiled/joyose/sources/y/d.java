package y;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import com.xiaomi.joyose.utils.f;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f4274b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f4273a = Pattern.compile(".*\\(([a-f[A-F][0-9]].*?)\\s.*\\)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f4275c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f4276d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f4277e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f4278f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f4279g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f4280h = 5;

    /* JADX WARN: Code duplicated, block: B:38:0x00bc A[Catch: IOException -> 0x00b8, TRY_LEAVE, TryCatch #1 {IOException -> 0x00b8, blocks: (B:34:0x00b4, B:38:0x00bc), top: B:54:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4 A[Catch: IOException -> 0x00d0, TRY_LEAVE, TryCatch #7 {IOException -> 0x00d0, blocks: (B:46:0x00cc, B:50:0x00d4), top: B:60:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static int a() throws Throwable {
        Process processExec;
        Exception exc;
        BufferedReader bufferedReader;
        StringBuilder sb;
        if (Build.VERSION.SDK_INT <= 33) {
            f4274b = "service call SurfaceFlinger 1013";
        } else {
            f4274b = "service call SurfaceFlinger 31105";
        }
        BufferedReader bufferedReader2 = null;
        bufferedReader2 = null;
        Process process = null;
        int i2 = -1;
        try {
            processExec = Runtime.getRuntime().exec(f4274b);
            try {
                int iWaitFor = processExec.waitFor();
                if (iWaitFor != 0) {
                    v0.b.c("GameBoosterUtils", String.format("// Shell command %s status was %s", f4274b, Integer.valueOf(iWaitFor)));
                }
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                try {
                    String line = bufferedReader.readLine();
                    i2 = line != null ? Integer.parseInt(d(line), 16) : -1;
                    try {
                        bufferedReader.close();
                        processExec.destroy();
                    } catch (IOException e2) {
                        e = e2;
                        sb = new StringBuilder();
                        sb.append("IOException : ");
                        sb.append(e.toString());
                        v0.b.c("GameBoosterUtils", sb.toString());
                    }
                } catch (Exception e3) {
                    exc = e3;
                    process = processExec;
                    try {
                        v0.b.c("GameBoosterUtils", "// Exception from " + f4274b + " : " + exc.getMessage());
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                if (process != null) {
                                    process.destroy();
                                }
                            } catch (IOException e4) {
                                e = e4;
                                sb = new StringBuilder();
                                sb.append("IOException : ");
                                sb.append(e.toString());
                                v0.b.c("GameBoosterUtils", sb.toString());
                            }
                        } else if (process != null) {
                            process.destroy();
                        }
                    } catch (Throwable th) {
                        th = th;
                        processExec = process;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                                if (processExec != null) {
                                    processExec.destroy();
                                }
                            } catch (IOException e5) {
                                v0.b.c("GameBoosterUtils", "IOException : " + e5.toString());
                                throw th;
                            }
                        } else if (processExec != null) {
                            processExec.destroy();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                        if (processExec != null) {
                            processExec.destroy();
                        }
                    } else if (processExec != null) {
                        processExec.destroy();
                    }
                    throw th;
                }
            } catch (Exception e6) {
                bufferedReader = null;
                process = processExec;
                exc = e6;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                    if (processExec != null) {
                        processExec.destroy();
                    }
                } else if (processExec != null) {
                    processExec.destroy();
                }
                throw th;
            }
        } catch (Exception e7) {
            exc = e7;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            processExec = null;
        }
        return i2;
    }

    public static int b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return f4275c;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return f4275c;
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return f4276d;
        }
        return type == 0 ? c(context) : f4275c;
    }

    public static int c(Context context) {
        return f4280h;
    }

    private static String d(String str) {
        Matcher matcher = f4273a.matcher(str.replace("\t", ""));
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    public static boolean e(Context context) {
        return f.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("plugged", -1) != 0;
    }

    public static boolean f(Context context) {
        return ((PowerManager) context.getSystemService("power")).isScreenOn();
    }

    public static synchronized boolean g(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    public static void h(Context context, int i2, String[] strArr) {
        v0.b.d("GameBoosterUtils", "sendGameStatusBroadcastToAndroid, gameStatus: " + i2 + " backgroundFreezeWhitelist: " + Arrays.toString(strArr));
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.joyose.action.GAME_STATUS_UPDATE");
        intent.setPackage("android");
        intent.putExtra("com.xiaomi.joyose.key.GAME_STATUS", i2);
        intent.putExtra("com.xiaomi.joyose.key.BACKGROUND_FREEZE_WHITELIST", strArr);
        context.sendBroadcast(intent);
    }

    public static void i(Context context, boolean z2) {
        Intent intent = new Intent();
        intent.setAction("com.android.phone.intent.action.CHANGE_LEVEL");
        intent.setPackage("com.android.phone");
        intent.putExtra("Level_UL", z2 ? 2L : 1L);
        intent.putExtra("Level_DL", z2 ? 2L : 1L);
        context.sendBroadcast(intent);
        v0.b.d("GameBoosterUtils", "setNetworkLowDelayPolicy, enable: " + z2);
    }
}
