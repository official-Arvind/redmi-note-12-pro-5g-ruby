package c0;

import android.content.Context;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d0 implements h.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f188d = "SmartPhoneTag_" + d0.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e.f f190c;

    public d0(Context context) {
        this.f189b = context;
        e.f fVarK = e.f.k(context.getApplicationContext());
        this.f190c = fVarK;
        if (fVarK != null) {
            fVarK.a(this, "scene_recognize_config");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b2  */
    private void a(String str, String str2, long j2) {
        String str3;
        String str4;
        JSONArray jSONArray;
        String str5;
        String str6;
        JSONArray jSONArray2;
        String str7 = "scene_info_list";
        String str8 = "";
        v0.b.d(f188d, "update " + str2 + ", new config version: " + j2);
        try {
            b0 b0VarR2 = b0.r2(this.f189b);
            b0VarR2.K4();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("phash_recongnize_config")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("phash_recongnize_config");
                int i2 = 0;
                if (jSONObject2.has("phash_recongnize_enable")) {
                    b0VarR2.x5(jSONObject2.optBoolean("phash_recongnize_enable", false));
                }
                if (jSONObject2.has("phash_recongnize_match_thresh")) {
                    b0VarR2.y5(jSONObject2.optInt("phash_recongnize_match_thresh", -1));
                }
                if (jSONObject2.has("phash_recongnize_resolution")) {
                    JSONArray jSONArray3 = jSONObject2.getJSONArray("phash_recongnize_resolution");
                    int[] iArr = {-1, -1};
                    if (jSONArray3.length() == 2) {
                        iArr[0] = jSONArray3.getInt(0);
                        iArr[1] = jSONArray3.getInt(1);
                    }
                    b0VarR2.z5(iArr);
                }
                if (jSONObject2.has("phash_recongnize_game_list")) {
                    JSONArray jSONArray4 = jSONObject2.getJSONArray("phash_recongnize_game_list");
                    int i3 = 0;
                    while (i3 < jSONArray4.length()) {
                        JSONObject jSONObject3 = jSONArray4.getJSONObject(i3);
                        String strOptString = jSONObject3.optString("package_name", str8);
                        if (strOptString.isEmpty()) {
                            str3 = str7;
                            str4 = str8;
                            jSONArray = jSONArray4;
                        } else {
                            String[] strArrSplit = strOptString.split("#");
                            if (jSONObject3.has(str7)) {
                                JSONArray jSONArray5 = jSONObject3.getJSONArray(str7);
                                ArrayList arrayList = new ArrayList();
                                int i4 = i2;
                                while (i4 < jSONArray5.length()) {
                                    JSONObject jSONObject4 = jSONArray5.getJSONObject(i4);
                                    if (jSONObject4 != null) {
                                        String strOptString2 = jSONObject4.optString("scene_name", str8);
                                        if (strOptString2.isEmpty()) {
                                            str5 = str7;
                                            str6 = str8;
                                            jSONArray2 = jSONArray4;
                                        } else {
                                            ArrayList arrayList2 = new ArrayList();
                                            str5 = str7;
                                            JSONArray jSONArray6 = jSONObject4.getJSONArray("sub_img_pos");
                                            str6 = str8;
                                            jSONArray2 = jSONArray4;
                                            if (jSONArray6.length() == 4) {
                                                for (int i5 = 0; i5 < jSONArray6.length(); i5++) {
                                                    arrayList2.add(Integer.valueOf(jSONArray6.getInt(i5)));
                                                }
                                                if (jSONObject4.has("hash")) {
                                                    arrayList.add(new com.xiaomi.joyose.smartop.gamebooster.scenerecognize.d(strOptString2, arrayList2, Long.valueOf(jSONObject4.getLong("hash"))));
                                                }
                                            }
                                        }
                                    } else {
                                        str5 = str7;
                                        str6 = str8;
                                        jSONArray2 = jSONArray4;
                                    }
                                    i4++;
                                    jSONArray4 = jSONArray2;
                                    str7 = str5;
                                    str8 = str6;
                                }
                                str3 = str7;
                                str4 = str8;
                                jSONArray = jSONArray4;
                                for (String str9 : strArrSplit) {
                                    b0VarR2.D4(str9, arrayList);
                                }
                            } else {
                                str3 = str7;
                                str4 = str8;
                                jSONArray = jSONArray4;
                            }
                        }
                        i3++;
                        jSONArray4 = jSONArray;
                        str7 = str3;
                        str8 = str4;
                        i2 = 0;
                    }
                }
            }
            b0.r2(this.f189b).J5(j2);
            v0.b.a(f188d, "update scene recognize config version: " + j2);
        } catch (Exception e2) {
            v0.b.c(f188d, "fail to parse config: " + e2);
        }
    }

    @Override // h.c
    public void b(String str, long j2, String str2) {
        v0.b.d(f188d, "onMIUICloudConfigUpdate, configName: " + str + ", version: " + j2);
        if ("scene_recognize_config".equals(str)) {
            a(str2, str, j2);
        }
    }

    @Override // h.c
    public void c(String str, String str2, f.b bVar, String str3) {
    }

    @Override // h.c
    public void d(String str, f.b bVar, String str2, boolean z2, int i2) {
        if ("scene_recognize_config".equals(str) && !com.xiaomi.joyose.utils.x.b(this.f189b, "scene_recognize_use_miui_cloud", false)) {
            a(str2, str, bVar.f2943d);
        }
    }
}
