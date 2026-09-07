package com.xiaomi.joyose.securitycenter;

import android.content.Context;
import android.os.RemoteException;
import c0.b0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import org.json.JSONException;
import org.json.JSONObject;
import vendor.xring.hardware.gamingplus.IGamingPlus;
import vendor.xring.hardware.gamingplus.IGamingStatusChangeCallback;

/* JADX INFO: loaded from: classes.dex */
public class XGamingPlusClient {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1155c = "XGamingPlusClient";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static IGamingPlus f1156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static XGamingPlusClient f1157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f1158f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f1159a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GamingStatusChangeCallback f1160b = new GamingStatusChangeCallback();

    static class GamingStatusChangeCallback extends IGamingStatusChangeCallback.Stub {
        private final Map<String, Boolean> mXFIRealStatus = new HashMap();

        GamingStatusChangeCallback() {
        }

        public boolean getXFIRealStatus(String str) {
            Boolean bool = Boolean.TRUE;
            return bool.equals(this.mXFIRealStatus.getOrDefault(str, bool));
        }

        @Override // vendor.xring.hardware.gamingplus.IGamingStatusChangeCallback
        public void onGamingStatusChangeCallback(String str) {
            v0.b.d(XGamingPlusClient.f1155c, "onGamingStatusChangeCallback, cmd: " + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                if ("xfi_status_update".equals(jSONObject.optString("type", ""))) {
                    String strOptString = jSONObject.optString("package_name", "");
                    boolean z2 = true;
                    int iOptInt = jSONObject.optInt("xfi_status", 1);
                    Map<String, Boolean> map = this.mXFIRealStatus;
                    if (iOptInt != 1) {
                        z2 = false;
                    }
                    map.put(strOptString, Boolean.valueOf(z2));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private XGamingPlusClient() {
    }

    public static XGamingPlusClient d() {
        if (f1157e == null) {
            synchronized (f1158f) {
                if (f1157e == null) {
                    f1157e = new XGamingPlusClient();
                }
            }
        }
        return f1157e;
    }

    public boolean b() {
        String str = f1155c;
        v0.b.a(str, "bindGamingPlusService");
        IGamingPlus iGamingPlusAsInterface = IGamingPlus.Stub.asInterface(y0.e.b(com.xiaomi.joyose.utils.g.a("dmVuZG9yLnhyaW5nLmhhcmR3YXJlLmdhbWluZ3BsdXMuSUdhbWluZ1BsdXMvZGVmYXVsdA==")));
        f1156d = iGamingPlusAsInterface;
        if (iGamingPlusAsInterface == null) {
            v0.b.c(str, "bindGamingPlusService fail, return.");
            return false;
        }
        v0.b.d(str, "bindGamingPlusService successfully");
        try {
            f1156d.registerMsgCallback(this.f1160b, "com.xiaomi.joyose");
            v0.b.d(str, "registerMsgCallback, mGamingStatusChangeCallback: " + this.f1160b);
            return true;
        } catch (RemoteException e2) {
            v0.b.c(f1155c, "registerMsgCallback failed!");
            e2.printStackTrace();
            return true;
        }
    }

    public boolean c(Context context, String str) {
        String str2 = f1155c;
        v0.b.a(str2, "deleteProfile, packageName: " + str);
        IGamingPlus iGamingPlus = f1156d;
        boolean zDeleteProfile = false;
        if (iGamingPlus == null) {
            v0.b.c(str2, "deleteProfile, sGamingPlus is null");
            return false;
        }
        try {
            zDeleteProfile = iGamingPlus.deleteProfile(str);
            v0.b.a(str2, "gamingplus-deleteProfile-" + str + "-" + zDeleteProfile);
            List<vendor.xring.hardware.gamingplus.a> listA = this.f1159a.a(str);
            List<vendor.xring.hardware.gamingplus.a> listA4 = b0.r2(context).a4(str);
            if (listA4 != null && !listA4.isEmpty()) {
                listA = listA4;
            }
            return (listA == null || listA.isEmpty()) ? zDeleteProfile : zDeleteProfile & f1156d.setProfile(str, listA);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return zDeleteProfile;
        }
    }

    public List<HashMap<String, String>> e(Context context, String str) {
        String str2 = f1155c;
        v0.b.a(str2, "getProfile, packageName: " + str);
        ArrayList arrayList = new ArrayList();
        IGamingPlus iGamingPlus = f1156d;
        if (iGamingPlus == null) {
            v0.b.c(str2, "getProfile, sGamingPlus is null");
            return arrayList;
        }
        try {
            List<vendor.xring.hardware.gamingplus.a> profile = iGamingPlus.getProfile(str);
            v0.b.a(str2, "gamingplus-getProfile-" + str + ", gamingFeatures: " + e.b(profile));
            return this.f1159a.d(context, profile, str);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return arrayList;
        }
    }

    public List<String> f() {
        String str = f1155c;
        v0.b.a(str, "getProfiles");
        List<String> arrayList = new ArrayList<>();
        IGamingPlus iGamingPlus = f1156d;
        if (iGamingPlus == null) {
            v0.b.c(str, "getProfiles, sGamingPlus is null");
            return arrayList;
        }
        try {
            arrayList = iGamingPlus.getProfiles();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
        String str2 = f1155c;
        v0.b.a(str2, "gamingplus-getProfiles, origin profiles: " + arrayList);
        if (arrayList != null) {
            arrayList.removeIf(new Predicate() { // from class: com.xiaomi.joyose.securitycenter.i
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Objects.isNull((String) obj);
                }
            });
            v0.b.a(str2, "gamingplus-getProfiles, processed profiles: " + arrayList);
        }
        return arrayList;
    }

    public boolean g(String str) {
        return this.f1160b.getXFIRealStatus(str);
    }

    public void h(String str, String str2) {
        if (f1156d == null) {
            v0.b.c(f1155c, "notifyGamingPlusMsg, sGamingPlus is null");
        }
        try {
            f1156d.notifyGamingPlusMsg(str, str2);
            String str3 = f1155c;
            v0.b.d(str3, "gamingplus-notifyGamingPlusMsg-" + str + "-" + str2);
            v0.b.f(str3, "gamingplus-notifyGamingPlusMsg-" + str + "-" + str2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public boolean i(String str, List<HashMap<String, String>> list) {
        String str2 = f1155c;
        v0.b.a(str2, "saveProfile, packageName: " + str + ", profiles: " + list);
        boolean profile = false;
        if (f1156d == null) {
            v0.b.c(str2, "saveProfile, sGamingPlus is null");
            return false;
        }
        List<vendor.xring.hardware.gamingplus.a> listC = this.f1159a.c(list);
        if (listC == null) {
            return false;
        }
        try {
            profile = f1156d.setProfile(str, listC);
            v0.b.a(str2, "gamingplus-saveProfile-" + str + "-" + profile + ", gamingFeatures: " + e.b(listC));
            return profile;
        } catch (RemoteException e2) {
            v0.b.c(f1155c, "setProfile, RemoteException " + e2.getMessage());
            e2.printStackTrace();
            return profile;
        }
    }

    public boolean j(String str, int i2) {
        IGamingPlus iGamingPlus = f1156d;
        if (iGamingPlus == null) {
            v0.b.c(f1155c, "setFIStatus, sGamingPlus is null");
            return false;
        }
        try {
            List<vendor.xring.hardware.gamingplus.a> profile = iGamingPlus.getProfile(str);
            v0.b.a(f1155c, "gamingplus-getProfile-" + str + ", gamingFeatures: " + e.b(profile));
            boolean z2 = false;
            for (vendor.xring.hardware.gamingplus.a aVar : profile) {
                if (aVar.f4219a.equals("xfi")) {
                    aVar.f4220b = i2;
                    z2 = true;
                }
            }
            if (!z2) {
                vendor.xring.hardware.gamingplus.a aVar2 = new vendor.xring.hardware.gamingplus.a();
                aVar2.f4219a = "xfi";
                aVar2.f4220b = i2;
                profile.add(aVar2);
            }
            return f1156d.setProfile(str, profile);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public boolean k(String str, List<vendor.xring.hardware.gamingplus.a> list) {
        IGamingPlus iGamingPlus = f1156d;
        boolean profile = false;
        if (iGamingPlus == null) {
            v0.b.c(f1155c, "saveProfile, sGamingPlus is null");
            return false;
        }
        try {
            profile = iGamingPlus.setProfile(str, list);
            v0.b.a(f1155c, "gamingplus-setProfile-" + str + "- ret is " + profile + ", gamingFeatures: " + e.b(list));
            return profile;
        } catch (RemoteException e2) {
            v0.b.c(f1155c, "setProfile, RemoteException " + e2.getMessage());
            e2.printStackTrace();
            return profile;
        }
    }

    public boolean l(String str, int i2) {
        IGamingPlus iGamingPlus = f1156d;
        if (iGamingPlus == null) {
            v0.b.c(f1155c, "setSRStatus, sGamingPlus is null");
            return false;
        }
        try {
            List<vendor.xring.hardware.gamingplus.a> profile = iGamingPlus.getProfile(str);
            v0.b.a(f1155c, "gamingplus-getProfile-" + str + ", gamingFeatures: " + e.b(profile));
            boolean z2 = false;
            for (vendor.xring.hardware.gamingplus.a aVar : profile) {
                if (aVar.f4219a.equals("aisr")) {
                    aVar.f4220b = i2;
                    z2 = true;
                }
            }
            if (!z2) {
                vendor.xring.hardware.gamingplus.a aVar2 = new vendor.xring.hardware.gamingplus.a();
                aVar2.f4219a = "aisr";
                aVar2.f4220b = i2;
                profile.add(aVar2);
            }
            return f1156d.setProfile(str, profile);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
