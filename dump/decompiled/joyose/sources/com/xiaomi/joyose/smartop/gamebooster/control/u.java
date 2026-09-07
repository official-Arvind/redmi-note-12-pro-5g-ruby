package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.xiaomi.joyose.utils.Utils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile u f1499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f1500g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1502b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Integer> f1503c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, Integer> f1504d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, String> f1505e = new HashMap();

    class a extends ContentObserver {
        public a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2, Uri uri) {
            super.onChange(z2, uri);
            v0.b.a("YSREUIController", "onChange, selfChange: " + z2 + ", uri: " + uri);
            u.this.f1503c.clear();
        }
    }

    private u(Context context) {
        this.f1501a = context.getApplicationContext();
    }

    public static u b(Context context) {
        if (f1499f == null) {
            synchronized (f1500g) {
                if (f1499f == null) {
                    f1499f = new u(context);
                }
            }
        }
        return f1499f;
    }

    private String c(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 2);
        bundle.putString("key", str);
        bundle.putString("default", str2);
        Bundle bundleCall = this.f1501a.getContentResolver().call(Uri.parse("content://com.miui.securitycenter.remoteprovider"), "callPreference", "GET", bundle);
        if (bundleCall != null) {
            v0.b.a("YSREUIController", "getPreferenceString, extras: " + bundleCall + ", extras.getString(key): " + bundleCall.getString(str));
        }
        return bundleCall == null ? str2 : bundleCall.getString(str, str2);
    }

    public int d(String str) {
        str.hashCode();
        switch (str) {
            case "1":
                return 1;
            case "2":
                return 2;
            case "3":
                return 3;
            case "4":
                return 4;
            case "5":
                return 5;
            default:
                return -1;
        }
    }

    public String e(String str) {
        String orDefault = this.f1505e.getOrDefault(str, "STANDARD");
        v0.b.a("YSREUIController", "getRealGPUTunerMode, " + str + ": " + orDefault);
        return orDefault;
    }

    public int f(String str) {
        Integer num = this.f1504d.get(str);
        if (num == null) {
            return -1;
        }
        v0.b.a("YSREUIController", "getRealReMode, " + str + ": " + num);
        return num.intValue();
    }

    public int g(String str, int i2, boolean z2) {
        return z2 ? h(str, i2) : f(str);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public int h(String str, int i2) {
        int iIntValue;
        byte b2;
        String string;
        int i3 = -1;
        if (!y.b.f4261a.contains(str) && !y.b.f4262b.contains(str)) {
            return -1;
        }
        if (!Utils.r(this.f1501a, str, i2)) {
            v0.b.a("YSREUIController", "getResolutionEnhanceMode, " + str + "[" + i2 + "] not in gameboost list");
            return -1;
        }
        Integer num = this.f1503c.get(str);
        if (num != null) {
            v0.b.d("YSREUIController", "getResolutionEnhanceMode, reMode local, " + str + " : " + num);
            iIntValue = num.intValue();
        } else {
            String strC = c("pref_gpu_up_config", "");
            v0.b.a("YSREUIController", "getResolutionEnhanceMode, " + str + " : " + strC);
            if (strC != null && !strC.isEmpty()) {
                try {
                    String strOptString = new JSONObject(strC).optString(str, "");
                    switch (strOptString.hashCode()) {
                        case 49:
                            if (!strOptString.equals("1")) {
                                b2 = -1;
                            } else {
                                b2 = 0;
                            }
                            break;
                        case 50:
                            if (!strOptString.equals("2")) {
                                b2 = -1;
                            } else {
                                b2 = 1;
                            }
                            break;
                        case 51:
                            if (!strOptString.equals("3")) {
                                b2 = -1;
                            } else {
                                b2 = 2;
                            }
                            break;
                        case 52:
                            if (!strOptString.equals("4")) {
                                b2 = -1;
                            } else {
                                b2 = 3;
                            }
                            break;
                        case 53:
                            if (!strOptString.equals("5")) {
                                b2 = -1;
                            } else {
                                b2 = 4;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    if (b2 == 0) {
                        i3 = 1;
                    } else if (b2 == 1) {
                        i3 = 2;
                    } else if (b2 == 2) {
                        i3 = 3;
                    } else if (b2 == 3) {
                        i3 = 4;
                    } else if (b2 == 4) {
                        i3 = 5;
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            this.f1503c.put(str, Integer.valueOf(i3));
            v0.b.d("YSREUIController", "getResolutionEnhanceMode, reMode remote, " + str + " : " + i3);
            iIntValue = i3;
        }
        if (iIntValue != 4 || (string = Settings.Global.getString(this.f1501a.getContentResolver(), "MI_COOLER_BT_STATUS")) == null || !string.equals("1")) {
            return iIntValue;
        }
        v0.b.d("YSREUIController", "getResolutionEnhanceMode, cooler connected, " + str + " : 5");
        return 5;
    }

    public void i(String str, String str2) {
        this.f1505e.put(str, str2);
    }

    public void j(String str, int i2) {
        this.f1504d.put(str, Integer.valueOf(i2));
    }

    public void k() {
        if (this.f1502b) {
            return;
        }
        v0.b.a("YSREUIController", "registerObserver");
        this.f1501a.getContentResolver().registerContentObserver(Uri.withAppendedPath(Uri.parse("content://com.miui.securitycenter.remoteprovider"), "pref_gpu_up_config"), false, new a(new Handler(Looper.getMainLooper())));
        this.f1502b = true;
    }
}
