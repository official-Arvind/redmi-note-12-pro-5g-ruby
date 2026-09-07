package com.ot.pubsub.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.google.protobuf.DescriptorProtos;
import com.ot.pubsub.PubSubTrack;
import com.xiaomi.onetrack.api.at;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f814a = "NetworkUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f815b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f816c = 17;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f817d = 18;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f818e = 19;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f819f = 20;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f820g = 20;

    public enum a {
        WIFI,
        MN2G,
        MN3G,
        MN4G,
        NONE
    }

    public enum b {
        NOT_CONNECTED("NONE"),
        MOBILE_2G("2G"),
        MOBILE_3G("3G"),
        MOBILE_4G("4G"),
        MOBILE_5G("5G"),
        WIFI("WIFI"),
        ETHERNET("ETHERNET"),
        UNKNOWN("UNKNOWN");


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f836i;

        b(String str) {
            this.f836i = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f836i;
        }
    }

    public static boolean a() {
        Context contextB = com.ot.pubsub.util.b.b();
        if (contextB == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) contextB.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnectedOrConnecting();
            }
            return false;
        } catch (Exception e2) {
            j.a(f814a, "isNetworkConnected exception: " + e2.getMessage());
            return false;
        }
    }

    public static PubSubTrack.NetType b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return PubSubTrack.NetType.WIFI;
                }
                if (activeNetworkInfo.getType() != 0) {
                    if (activeNetworkInfo.getType() == 9) {
                        return PubSubTrack.NetType.ETHERNET;
                    }
                    return PubSubTrack.NetType.UNKNOWN;
                }
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return PubSubTrack.NetType.MOBILE_2G;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return PubSubTrack.NetType.MOBILE_3G;
                    case 13:
                    case 18:
                    case 19:
                        return PubSubTrack.NetType.MOBILE_4G;
                    case DescriptorProtos.FileOptions.JAVA_GENERATE_EQUALS_AND_HASH_FIELD_NUMBER /* 20 */:
                        return PubSubTrack.NetType.MOBILE_5G;
                    default:
                        return PubSubTrack.NetType.UNKNOWN;
                }
            }
            return PubSubTrack.NetType.NOT_CONNECTED;
        } catch (Exception e2) {
            j.b(f814a, "getNetworkState error", e2);
        }
    }

    public static a a(Context context) {
        try {
            if (p.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                    if (!connectivityManager.isActiveNetworkMetered()) {
                        return a.WIFI;
                    }
                }
                if (activeNetworkInfo == null) {
                    j.a(f814a, "networkInfo == null");
                } else {
                    j.a(f814a, "!networkInfo.isConnectedOrConnecting():" + activeNetworkInfo.getState().toString());
                }
                return a.NONE;
            }
            int networkType = ((TelephonyManager) context.getSystemService(at.f1987d)).getNetworkType();
            j.a(f814a, "getNetState networkType: " + networkType);
            return a(networkType);
        } catch (Exception e2) {
            j.b(f814a, "getNetState", e2);
            return a.NONE;
        }
    }

    private static int a(Context context, TelephonyManager telephonyManager) {
        try {
            return ((Integer) Class.forName("android.telephony.TelephonyManager").getMethod("getNetworkType", Integer.TYPE).invoke(telephonyManager, Integer.valueOf(((Integer) Class.forName("android.telephony.SubscriptionManager").getMethod("getDefaultDataSubId", new Class[0]).invoke(null, new Object[0])).intValue()))).intValue();
        } catch (Exception e2) {
            j.b(f814a, "getNetworkTypeAndroidMandL exception: ", e2);
            return telephonyManager.getNetworkType();
        }
    }

    private static a a(int i2) {
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return a.MN2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
            case DescriptorProtos.FileOptions.JAVA_GENERATE_EQUALS_AND_HASH_FIELD_NUMBER /* 20 */:
                return a.MN3G;
            case 13:
            case 18:
            case 19:
                return a.MN4G;
            default:
                return a.NONE;
        }
    }
}
