package e;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private JsonElement b(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        String[] strArrSplit;
        String[] strArrSplit2;
        v0.b.a("abtest", "recursion to find anchor " + str + "  source is " + jsonElement);
        if (TextUtils.isEmpty(str) || jsonElement == null || (strArrSplit = str.split("#", 2)) == null) {
            return jsonElement;
        }
        if (strArrSplit.length == 2) {
            String[] strArrSplit3 = strArrSplit[0].split("@");
            if (strArrSplit3 != null && strArrSplit3.length == 2) {
                String str2 = strArrSplit3[0];
                str2.hashCode();
                if (str2.equals("JA")) {
                    Integer num = new Integer(strArrSplit3[1]);
                    JsonArray asJsonArray = jsonElement.getAsJsonArray();
                    asJsonArray.set(num.intValue(), b(strArrSplit[1], asJsonArray.get(num.intValue()), jsonElement2));
                    return jsonElement;
                }
                if (!str2.equals("JO")) {
                    return jsonElement;
                }
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                asJsonObject.add(strArrSplit3[1], b(strArrSplit[1], asJsonObject.get(strArrSplit3[1]), jsonElement2));
                return jsonElement;
            }
        } else if (strArrSplit.length == 1 && (strArrSplit2 = strArrSplit[0].split("@")) != null && strArrSplit2.length == 2) {
            String str3 = strArrSplit2[0];
            str3.hashCode();
            if (!str3.equals("JA")) {
                if (!str3.equals("JO")) {
                    return jsonElement;
                }
                jsonElement.getAsJsonObject().add(strArrSplit2[1], jsonElement2);
                return jsonElement;
            }
            jsonElement.getAsJsonArray().set(new Integer(strArrSplit2[1]).intValue(), jsonElement2);
        }
        return jsonElement;
    }

    public static JsonElement c(JsonArray jsonArray, JsonArray jsonArray2) {
        if (jsonArray.size() != jsonArray2.size()) {
            return null;
        }
        int asInt = 0;
        for (int i2 = 0; i2 < jsonArray.size(); i2++) {
            asInt += jsonArray.get(i2).getAsInt();
        }
        if (asInt != 100) {
            v0.b.h("abtest", "total weight must be 100");
            return null;
        }
        Integer numValueOf = Integer.valueOf(new Random().nextInt(asInt));
        int asInt2 = 0;
        for (int i3 = 0; i3 < jsonArray.size(); i3++) {
            if (asInt2 <= numValueOf.intValue() && numValueOf.intValue() < jsonArray.get(i3).getAsInt() + asInt2) {
                return jsonArray2.get(i3);
            }
            asInt2 += jsonArray.get(i3).getAsInt();
        }
        return null;
    }

    public JsonElement a(Context context, f.b bVar, JsonObject jsonObject) {
        f.a aVar;
        JsonArray jsonArray;
        JsonArray jsonArray2;
        if (bVar == null || (aVar = bVar.f2946g) == null || aVar.f2935a == null || (jsonArray = aVar.f2936b) == null || (jsonArray2 = aVar.f2937c) == null) {
            return jsonObject;
        }
        JsonElement jsonElementC = c(jsonArray, jsonArray2);
        v0.b.a("abtest", "getABValue is " + jsonElementC.toString());
        bVar.f2946g.f2938d = jsonElementC.toString();
        return b(bVar.f2946g.f2935a, jsonObject, jsonElementC);
    }
}
