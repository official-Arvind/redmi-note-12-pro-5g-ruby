package o;

import android.content.Context;
import c0.b0;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f3462c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f3464b;

    private g(Context context) {
        this.f3463a = context;
        this.f3464b = b0.r2(context);
    }

    public static g a(Context context) {
        if (f3462c == null) {
            synchronized (r.a.class) {
                if (f3462c == null) {
                    f3462c = new g(context);
                }
            }
        }
        return f3462c;
    }

    public void b(JSONObject jSONObject) {
        String str = "strategy";
        String str2 = "feature";
        String str3 = "enhance_policy_config";
        String str4 = "game_list";
        String str5 = "composite_scene_force_disable";
        try {
            if (jSONObject.has("fisr_config")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("fisr_config");
                this.f3464b.M0();
                if (jSONObject2.has("enhance_config")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("enhance_config");
                    int i2 = 0;
                    while (i2 < jSONArray.length()) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                        JSONArray jSONArray2 = jSONArray;
                        b bVar = new b();
                        if (jSONObject3.has(str4)) {
                            JSONArray jSONArray3 = jSONObject3.getJSONArray(str4);
                            for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                                bVar.b(f.a(jSONArray3.get(i3).toString()));
                            }
                        }
                        if (jSONObject3.has("switch_default_status")) {
                            bVar.p(jSONObject3.getString("switch_default_status"));
                        }
                        if (jSONObject3.has("support_vk")) {
                            bVar.m(jSONObject3.getBoolean("support_vk"));
                        }
                        if (jSONObject3.has("joint_action_cmd")) {
                            JSONArray jSONArray4 = jSONObject3.getJSONArray("joint_action_cmd");
                            for (int i4 = 0; i4 < jSONArray4.length(); i4++) {
                                bVar.c(jSONArray4.optInt(i4, -1));
                            }
                        }
                        if (jSONObject3.has("sr_with_fi")) {
                            bVar.o(jSONObject3.optBoolean("sr_with_fi", false));
                        }
                        if (jSONObject3.has(str3)) {
                            JSONArray jSONArray5 = jSONObject3.getJSONArray(str3);
                            int i5 = 0;
                            while (i5 < jSONArray5.length()) {
                                JSONObject jSONObject4 = jSONArray5.getJSONObject(i5);
                                if (jSONObject4.has(str2) && jSONObject4.has(str)) {
                                    String string = jSONObject4.getString(str2);
                                    b.a.C0035a c0035aH = new b.a.C0035a().g(string).h(jSONObject4.getString(str));
                                    if (jSONObject4.has("support_max_refresh") && !jSONObject4.isNull("support_max_refresh")) {
                                        c0035aH.i(jSONObject4.getString("support_max_refresh"));
                                    }
                                    if (jSONObject4.has("disable_scene_list") && !jSONObject4.isNull("disable_scene_list")) {
                                        JSONArray jSONArray6 = jSONObject4.getJSONArray("disable_scene_list");
                                        ArrayList arrayList = new ArrayList();
                                        for (int i6 = 0; i6 < jSONArray6.length(); i6++) {
                                            arrayList.add(Integer.valueOf(jSONArray6.getInt(i6)));
                                        }
                                        c0035aH.f(arrayList);
                                    }
                                    bVar.a(c0035aH.e());
                                } else {
                                    str3 = str3;
                                }
                                i5++;
                                jSONArray5 = jSONArray5;
                                str2 = str2;
                                str = str;
                                str3 = str3;
                            }
                        }
                        bVar.n(jSONObject3.optInt("special_ui_message_type", 0));
                        this.f3464b.q(bVar);
                        i2++;
                        jSONArray = jSONArray2;
                        jSONObject2 = jSONObject2;
                        str4 = str4;
                        str5 = str5;
                        str2 = str2;
                        str = str;
                        str3 = str3;
                    }
                }
                JSONObject jSONObject5 = jSONObject2;
                String str6 = str5;
                if (jSONObject5.has(str6)) {
                    this.f3464b.V4(jSONObject5.getBoolean(str6));
                }
                this.f3464b.w5(jSONObject5.optBoolean("orientation_change_temp_shutdown_frc", true));
            }
        } catch (Exception e2) {
            v0.b.c("EnhanceUtil", "parse enhance config error");
            e2.printStackTrace();
        }
    }
}
