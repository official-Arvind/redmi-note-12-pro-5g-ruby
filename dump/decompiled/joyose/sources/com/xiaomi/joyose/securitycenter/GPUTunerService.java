package com.xiaomi.joyose.securitycenter;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import c0.b0;
import com.xiaomi.joyose.utils.r;
import com.xiaomi.joyose.utils.v;
import com.xiaomi.joyose.utils.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import miui.util.FeatureParser;

/* JADX INFO: loaded from: classes.dex */
public class GPUTunerService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f1150a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f1152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Map<String, List<HashMap<String, String>>> f1153d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f1151b = {"com.miui.securityadd", "com.miui.securitycenter"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final IGPUTunerInterface.Stub f1154e = new IGPUTunerInterface.Stub() { // from class: com.xiaomi.joyose.securitycenter.GPUTunerService.1
        private boolean checkCaller() {
            int callingUid = Binder.getCallingUid();
            String nameForUid = GPUTunerService.this.getPackageManager().getNameForUid(callingUid);
            if (nameForUid == null) {
                return false;
            }
            if (callingUid == 1000 || callingUid == 1001000) {
                return true;
            }
            for (String str : GPUTunerService.this.f1151b) {
                if (nameForUid.equals(str)) {
                    v0.b.a("GPUTunerService", "gputuner get Caller. Uid: " + callingUid + " Package: " + str);
                    return true;
                }
            }
            v0.b.c("GPUTunerService", "gputuner get UNKNOWN Caller. Uid: " + callingUid + " Package: " + nameForUid);
            return false;
        }

        private boolean isMTK() {
            return FeatureParser.getString("vendor").equals("mediatek");
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean checkSupportGpuTuner() {
            if (!checkCaller()) {
                return false;
            }
            if (GPUTunerService.this.f1150a == null) {
                GPUTunerService gPUTunerService = GPUTunerService.this;
                gPUTunerService.f1150a = b0.r2(gPUTunerService.getApplicationContext());
            }
            v0.b.a("GPUTunerService", "checkSupportGpuTuner: " + GPUTunerService.this.f1150a.Y1());
            return GPUTunerService.this.f1150a.Y1();
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean checkSupportUgd() {
            if (!checkCaller()) {
                return false;
            }
            if (GPUTunerService.this.f1150a == null) {
                GPUTunerService gPUTunerService = GPUTunerService.this;
                gPUTunerService.f1150a = b0.r2(gPUTunerService.getApplicationContext());
            }
            v0.b.d("GPUTunerService", "checkSupportUGD: " + GPUTunerService.this.f1150a.q4());
            return GPUTunerService.this.f1150a.q4();
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean deleteProfile(String str) {
            if (!checkCaller()) {
                return false;
            }
            v0.b.a("GPUTunerService", "deleteProfile get package: " + str);
            if (str == null) {
                return false;
            }
            if (x.h(GPUTunerService.this.getApplicationContext(), "SELF_MODE" + str, null) != null) {
                x.l(GPUTunerService.this.getApplicationContext(), "SELF_MODE" + str);
            }
            GPUTunerService gPUTunerService = GPUTunerService.this;
            if (gPUTunerService.f1153d == null) {
                gPUTunerService.f1153d = new HashMap();
            }
            GPUTunerService.this.f1153d.clear();
            r.p(GPUTunerService.this, str, "STANDARD", "GPUTUNER_DEFAULT_VALUE");
            p0.d.g(GPUTunerService.this, str, "STANDARD", "GPUTUNER_DEFAULT_VALUE");
            r0.a.c(GPUTunerService.this).d(str, "STANDARD");
            x.t(GPUTunerService.this, "GPU_TUNER_MODE_" + str, "STANDARD");
            v0.b.a("GPUTunerService", "GPUTuner mode: " + str + "-STANDARD");
            boolean zA = GPUTunerService.this.f1152c.a(GPUTunerService.this.getApplicationContext(), str);
            if ((GPUTunerService.this.f1152c instanceof g) && !isMTK()) {
                ((g) GPUTunerService.this.f1152c).i(GPUTunerService.this.getApplicationContext(), str);
            }
            return zA;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean enableSuperResolutionWithFrameInsert(String str) {
            if (!checkCaller()) {
                return false;
            }
            if (GPUTunerService.this.f1150a == null) {
                GPUTunerService gPUTunerService = GPUTunerService.this;
                gPUTunerService.f1150a = b0.r2(gPUTunerService.getApplicationContext());
            }
            if (GPUTunerService.this.f1150a.E2(str) == null) {
                return false;
            }
            boolean zI = GPUTunerService.this.f1150a.E2(str).i();
            v0.b.a("GPUTunerService", "enableSuperResolutionWithFrameInsert: " + zI);
            return zI;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean getAlrState(String str) {
            return p0.a.e(GPUTunerService.this.getApplicationContext()).f(str);
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public float getAppScale(String str) {
            if (checkCaller()) {
                return r0.a.c(GPUTunerService.this).a(str);
            }
            return -1.0f;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public int getFrameInsertingOrSuperResolution(String str) {
            if (!checkCaller()) {
                return 0;
            }
            int iM = com.xiaomi.joyose.enhance.a.p(GPUTunerService.this).m(str);
            v0.b.d("GPUTunerService", "current game: " + str + ", function: " + iM);
            return iM;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public int[] getPictureEnhanceSupportType(String str) {
            if (!checkCaller()) {
                return new int[2];
            }
            int[] iArrQ = com.xiaomi.joyose.enhance.a.p(GPUTunerService.this).q(str);
            v0.b.a("GPUTunerService", "current game: " + str + ", getPictureEnhanceSupportType: " + Arrays.toString(iArrQ));
            return iArrQ;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean getPictureEnhancement(String str) {
            if (!checkCaller()) {
                return false;
            }
            boolean zS = com.xiaomi.joyose.enhance.a.p(GPUTunerService.this).s(str);
            v0.b.d("GPUTunerService", "current game: " + str + ", PictureEnhance: " + zS);
            return zS;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public List<b> getProfile(String str) {
            if (!checkCaller()) {
                return null;
            }
            List<HashMap<String, String>> listC = GPUTunerService.this.f1152c.c(GPUTunerService.this.getApplicationContext(), str);
            v0.b.a("GPUTunerService", "getProfile-(" + str + "): " + listC);
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append("getting profile, package: ");
            sb.append(str);
            v0.b.a("GPUTunerService", sb.toString());
            if (listC == null) {
                return null;
            }
            for (HashMap<String, String> map : listC) {
                b bVar = new b();
                bVar.f1161a = map;
                v0.b.a("GPUTunerService", "getProfile() get profile: " + map.toString());
                arrayList.add(bVar);
            }
            String strH = x.h(GPUTunerService.this.getApplicationContext(), "SELF_MODE" + str, null);
            v0.b.a("GPUTunerService", "getProfile SelfConfig : " + strH);
            if (strH != null) {
                try {
                    if (!strH.trim().isEmpty() && strH.length() > 2) {
                        ArrayList arrayList2 = new ArrayList();
                        for (String str2 : strH.substring(2, strH.length() - 2).split("\\}, \\{")) {
                            b bVar2 = new b();
                            String[] strArrSplit = str2.split(", ");
                            HashMap<String, String> map2 = new HashMap<>();
                            for (String str3 : strArrSplit) {
                                String[] strArrSplit2 = str3.split("=");
                                if (strArrSplit2.length == 2) {
                                    map2.put(strArrSplit2[0].trim(), strArrSplit2[1]);
                                }
                            }
                            bVar2.f1161a = map2;
                            arrayList2.add(bVar2);
                        }
                        return arrayList2;
                    }
                } catch (Exception e2) {
                    v0.b.c("GPUTunerService", "getProfile() get Self-profile error: " + e2.toString());
                }
            }
            return arrayList;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public List<String> getProfiles() {
            if (!checkCaller()) {
                return null;
            }
            List<String> listB = GPUTunerService.this.f1152c.b(GPUTunerService.this.getApplicationContext());
            for (String str : GPUTunerService.this.f1150a.g3()) {
                if (x.h(GPUTunerService.this.getApplicationContext(), "GPU_TUNER_MODE_" + str, "STANDARD").equals("HIGH_QUALITY")) {
                    listB.add(str);
                }
            }
            v0.b.a("GPUTunerService", "getProfiles: " + listB);
            return listB;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public int getSpecialUIMessageType(String str) {
            int iF = -1;
            for (o.b bVar : GPUTunerService.this.f1150a.d2()) {
                if (bVar.e().contains(str)) {
                    iF = bVar.f();
                }
            }
            v0.b.d("GPUTunerService", "getSpecialUIMessageType: " + iF);
            return iF;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public String getSupportUPQModeAppList() {
            if (!checkCaller()) {
                return "";
            }
            if (GPUTunerService.this.f1150a == null) {
                GPUTunerService gPUTunerService = GPUTunerService.this;
                gPUTunerService.f1150a = b0.r2(gPUTunerService.getApplicationContext());
            }
            v0.b.a("GPUTunerService", "getSupportUPQModeAppList: " + GPUTunerService.this.f1150a.h3());
            return GPUTunerService.this.f1150a.h3();
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public String getSupportVRSAppStatus() {
            if (!checkCaller()) {
                return "";
            }
            if (GPUTunerService.this.f1150a == null) {
                GPUTunerService gPUTunerService = GPUTunerService.this;
                gPUTunerService.f1150a = b0.r2(gPUTunerService.getApplicationContext());
            }
            v0.b.a("GPUTunerService", "getSupportVRSAppStatus: " + GPUTunerService.this.f1150a.M3());
            return GPUTunerService.this.f1150a.M3();
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean isSupportAlr(String str) {
            return p0.a.e(GPUTunerService.this.getApplicationContext()).g(str);
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public int isSupportGameEnhancePkg(String str) {
            if (!checkCaller()) {
                return 0;
            }
            int iU = com.xiaomi.joyose.enhance.a.p(GPUTunerService.this).u(str);
            v0.b.d("GPUTunerService", "current game: " + str + ", isSupportGameEnhancePkg: " + iU);
            return iU;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean isSupportSuperResolutionWithFrameInsert(String str) {
            if (!checkCaller()) {
                return false;
            }
            boolean zW = com.xiaomi.joyose.enhance.a.p(GPUTunerService.this).w(str);
            v0.b.a("GPUTunerService", "current game: " + str + ", isSupportSuperResolutionWithFrameInsert: " + zW);
            return zW;
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void removeGraphicMode(String str) {
            if (checkCaller()) {
                v0.b.a("GPUTunerService", "removeGraphicMode: " + str);
                if (GPUTunerService.this.f1150a == null) {
                    GPUTunerService gPUTunerService = GPUTunerService.this;
                    gPUTunerService.f1150a = b0.r2(gPUTunerService.getApplicationContext());
                }
                GPUTunerService.this.f1150a.V0(str);
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void resetAppScale(String str) {
            if (checkCaller()) {
                r0.a.c(GPUTunerService.this).g(str);
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public boolean saveProfile(String str, List<b> list) {
            String str2;
            ArrayList arrayList;
            Iterator<b> it;
            Object obj;
            String str3;
            StringBuilder sb = new StringBuilder();
            String str4 = "saveProfile package name is ";
            sb.append("saveProfile package name is ");
            sb.append(str);
            sb.append(" listOfEntries is ");
            sb.append(list);
            String str5 = "GPUTunerService";
            v0.b.a("GPUTunerService", sb.toString());
            if (!checkCaller()) {
                return false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (GPUTunerService.this.f1150a == null) {
                GPUTunerService gPUTunerService = GPUTunerService.this;
                gPUTunerService.f1150a = b0.r2(gPUTunerService.getApplicationContext());
            }
            GPUTunerService.this.f1153d = new HashMap();
            v0.b.a("GPUTunerService", "saveProfile get package: " + str);
            Iterator<b> it2 = list.iterator();
            while (it2.hasNext()) {
                HashMap<String, String> map = it2.next().f1161a;
                String orDefault = map.getOrDefault("api", "GPUTUNER_DEFAULT_VALUE");
                String str6 = "TunerMode";
                String orDefault2 = map.getOrDefault("TunerMode", "GPUTUNER_DEFAULT_VALUE");
                String orDefault3 = map.getOrDefault("EsxParamValidationEnabled", "GPUTUNER_DEFAULT_VALUE");
                if ("GLES".equals(orDefault)) {
                    r.p(GPUTunerService.this, str, orDefault2, orDefault3);
                    p0.d.g(GPUTunerService.this, str, orDefault2, orDefault3);
                    if (map.containsKey("DisablePrivateProfileData")) {
                        it = it2;
                        String orDefault4 = map.getOrDefault("DisablePrivateProfileData", "TRUE");
                        str2 = str4;
                        StringBuilder sb2 = new StringBuilder();
                        arrayList = arrayList2;
                        sb2.append("AdaptiveVRS saveProfile >> KEY_VRS_OPENGL: DisablePrivateProfileData=");
                        obj = "EsxParamValidationEnabled";
                        sb2.append("FALSE".equals(orDefault4));
                        v0.b.a(str5, sb2.toString());
                        if (GPUTunerService.this.f1150a.N3(str) == 2) {
                            r.n(GPUTunerService.this, str, "FALSE".equals(orDefault4));
                        }
                    } else {
                        str2 = str4;
                        arrayList = arrayList2;
                        it = it2;
                        obj = "EsxParamValidationEnabled";
                    }
                    r0.a.c(GPUTunerService.this).d(str, orDefault2);
                    String orDefault5 = map.getOrDefault("TextureFilteringQuality", " ");
                    x.t(GPUTunerService.this, "TF_MODE" + str, orDefault5);
                    x.t(GPUTunerService.this, "GPU_TUNER_MODE_" + str, orDefault2);
                    v0.b.a(str5, "GPUTuner mode: " + str + "-" + orDefault2);
                    if ("CUSTOMIZE".equals(orDefault2)) {
                        StringBuilder sb3 = new StringBuilder();
                        String orDefault6 = map.getOrDefault("FPSCap", "null");
                        String orDefault7 = map.getOrDefault("TextureMaxAniso", "null");
                        String orDefault8 = map.getOrDefault("DisablePrivateProfileData", "null");
                        String orDefault9 = map.getOrDefault("MipmapLOD", "null");
                        String orDefault10 = map.getOrDefault("GLT", "null");
                        sb3.append(orDefault5);
                        sb3.append(",");
                        sb3.append(orDefault6);
                        sb3.append(",");
                        sb3.append(orDefault7);
                        sb3.append(",");
                        sb3.append(orDefault8);
                        sb3.append(",");
                        sb3.append(orDefault9);
                        sb3.append(",");
                        sb3.append(orDefault10);
                        x.t(GPUTunerService.this, "CUSTOMIZE_" + str, sb3.toString());
                    }
                    v0.b.f("game mode", str + "-" + orDefault2);
                } else {
                    orDefault3 = orDefault3;
                    str2 = str4;
                    str5 = str5;
                    arrayList = arrayList2;
                    it = it2;
                    str6 = "TunerMode";
                    obj = "EsxParamValidationEnabled";
                }
                if ("Vulkan".equals(orDefault)) {
                    orDefault2 = x.h(GPUTunerService.this.getApplicationContext(), "GPU_TUNER_MODE_" + str, "GPUTUNER_DEFAULT_VALUE");
                    str3 = str5;
                    v0.b.a(str3, "GPUTuner VK mode is " + str + "-" + orDefault2);
                } else {
                    str3 = str5;
                }
                String str7 = orDefault2;
                if (GPUTunerService.this.f1152c instanceof g) {
                    ((g) GPUTunerService.this.f1152c).h(GPUTunerService.this.getApplicationContext(), map, str, str7, orDefault3);
                }
                map.remove(str6);
                Object obj2 = obj;
                if (map.containsKey(obj2) && !GPUTunerService.this.f1150a.F0(str)) {
                    map.remove(obj2);
                }
                if (GPUTunerService.this.f1150a.u0(str) && "HIGH_QUALITY".equals(str7)) {
                    v0.b.a(str3, "deleteProfile get package: " + str + ", now status: " + str7);
                    return GPUTunerService.this.f1152c.a(GPUTunerService.this.getApplicationContext(), str);
                }
                GPUTunerService.this.f(str, str7, map, orDefault);
                v0.b.a(str3, "saveProfile get profile: " + map.toString());
                ArrayList arrayList3 = arrayList;
                arrayList3.add(map);
                it2 = it;
                arrayList2 = arrayList3;
                str5 = str3;
                str4 = str2;
            }
            ArrayList arrayList4 = arrayList2;
            v0.b.a(str5, str4 + str + " realProfile is " + arrayList4);
            return GPUTunerService.this.f1152c.d(GPUTunerService.this.getApplicationContext(), str, arrayList4);
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setAlrState(String str, boolean z2) {
            p0.a.e(GPUTunerService.this.getApplicationContext()).i(str, z2);
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setAppScale(String str, float f2) {
            if (checkCaller()) {
                if (f2 != 1.0f) {
                    r0.a.c(GPUTunerService.this).j(str, f2);
                } else {
                    v0.b.c("GPUTunerService", "Please use resetAppScale() interface to reset resolution!!!");
                    r0.a.c(GPUTunerService.this).g(str);
                }
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setFrameInsertingOrSuperResolution(String str, int i2) {
            if (checkCaller()) {
                com.xiaomi.joyose.enhance.a.p(GPUTunerService.this).L(str, i2);
                v0.b.d("GPUTunerService", "current game: " + str + ", set function: " + i2);
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setGraphicMode(String str) {
            if (checkCaller()) {
                v0.b.a("GPUTunerService", "setGraphicMode: " + str);
                if (GPUTunerService.this.f1150a == null) {
                    GPUTunerService gPUTunerService = GPUTunerService.this;
                    gPUTunerService.f1150a = b0.r2(gPUTunerService.getApplicationContext());
                }
                GPUTunerService.this.f1150a.X0(str);
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setPerformancePolicy(String str, int i2) {
            if (checkCaller()) {
                v0.b.a("GPUTunerService", "setPerformancePolicy " + str + " " + i2);
                com.xiaomi.joyose.enhance.a.p(GPUTunerService.this).M(str, i2);
            }
        }

        @Override // com.xiaomi.joyose.securitycenter.IGPUTunerInterface
        public void setPictureEnhancement(String str, boolean z2) {
            if (checkCaller()) {
                com.xiaomi.joyose.enhance.a.p(GPUTunerService.this).K(str, z2);
                v0.b.d("GPUTunerService", "current game: " + str + ", set PictureEnhance: " + z2);
            }
        }
    };

    public GPUTunerService() {
        this.f1150a = null;
        this.f1152c = null;
        this.f1150a = b0.r2(this);
        if (this.f1152c == null) {
            String strB = v.b();
            v0.b.a("GPUTunerService", "vendor: " + strB);
            strB.hashCode();
            switch (strB) {
                case "cWNvbQ==":
                case "bWVkaWF0ZWs=":
                    this.f1152c = new g();
                    break;
                case "eHJpbmc=":
                    this.f1152c = h.e();
                    break;
                default:
                    this.f1152c = new a();
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str, String str2, HashMap<String, String> map, String str3) {
        Map<String, Set<d>> mapN2 = this.f1150a.n2();
        List<HashMap<String, String>> arrayList = new ArrayList<>();
        if (mapN2.containsKey(str2)) {
            d dVar = null;
            Set<d> set = mapN2.get(str2);
            if (set != null) {
                for (d dVar2 : set) {
                    if (dVar2.g().equals(str)) {
                        dVar = dVar2;
                        break;
                    }
                }
            }
            if (dVar != null) {
                v0.b.a("GPUTunerService", "unmodified profile is: " + map.toString());
                if (this.f1153d.containsKey(str)) {
                    arrayList = this.f1153d.get(str);
                }
                try {
                    arrayList.add((HashMap) map.clone());
                } catch (Exception unused) {
                    v0.b.c("GPUTunerService", "selfMap error");
                }
                if ("GLES".equals(str3)) {
                    if (map.containsKey("FPSCap")) {
                        map.put("FPSCap", "".equals(dVar.c()) ? map.get("FPSCap") : dVar.c());
                    }
                    if (map.containsKey("DisablePrivateProfileData")) {
                        map.put("DisablePrivateProfileData", "".equals(dVar.a()) ? map.get("DisablePrivateProfileData") : dVar.a());
                    }
                    if (map.containsKey("TextureMaxAniso")) {
                        map.put("TextureMaxAniso", "".equals(dVar.j()) ? map.get("TextureMaxAniso") : dVar.j());
                    }
                    if (map.containsKey("TextureFilteringQuality")) {
                        map.put("TextureFilteringQuality", "".equals(dVar.h()) ? map.get("TextureFilteringQuality") : dVar.h());
                    }
                    if (map.containsKey("MipmapLOD")) {
                        map.put("MipmapLOD", "".equals(dVar.f()) ? map.get("MipmapLOD") : dVar.f());
                    }
                    if (map.containsKey("GLT")) {
                        map.put("GLT", "".equals(dVar.e()) ? map.get("GLT") : dVar.e());
                    }
                }
                if ("Vulkan".equals(str3)) {
                    if (map.containsKey("ro.vendor.qcom.adreno.qgl.FPSCap")) {
                        map.put("ro.vendor.qcom.adreno.qgl.FPSCap", "".equals(dVar.d()) ? map.get("ro.vendor.qcom.adreno.qgl.FPSCap") : dVar.d());
                    }
                    if (map.containsKey("ro.vendor.qcom.adreno.qgl.DisablePrivateProfileData")) {
                        map.put("ro.vendor.qcom.adreno.qgl.DisablePrivateProfileData", "".equals(dVar.b()) ? map.get("ro.vendor.qcom.adreno.qgl.DisablePrivateProfileData") : dVar.b());
                    }
                    if (map.containsKey("ro.vendor.qcom.adreno.qgl.MaxTextureAnisotropy")) {
                        map.put("ro.vendor.qcom.adreno.qgl.MaxTextureAnisotropy", "".equals(dVar.k()) ? map.get("ro.vendor.qcom.adreno.qgl.MaxTextureAnisotropy") : dVar.k());
                    }
                    if (map.containsKey("ro.vendor.qcom.adreno.qgl.TextureFilteringQuality")) {
                        map.put("ro.vendor.qcom.adreno.qgl.TextureFilteringQuality", "".equals(dVar.i()) ? map.get("ro.vendor.qcom.adreno.qgl.TextureFilteringQuality") : dVar.i());
                    }
                }
            }
            this.f1153d.put(str, arrayList);
            x.t(this, "SELF_MODE" + str, arrayList.toString());
            v0.b.a("GPUTunerService", "self profile add " + this.f1153d.toString());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f1154e;
    }
}
