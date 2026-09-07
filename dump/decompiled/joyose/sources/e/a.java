package e;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class a implements JsonDeserializer<f.a> {
    @Override // com.google.gson.JsonDeserializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f.a deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String asString;
        JsonArray asJsonArray;
        JsonArray asJsonArray2;
        String asString2;
        String asString3 = null;
        if (jsonElement == null) {
            return null;
        }
        f.a aVar = new f.a();
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        try {
            asString = asJsonObject.get("anchor").getAsString();
            try {
                asJsonArray = asJsonObject.get("anchor_percents").getAsJsonArray();
                try {
                    asJsonArray2 = asJsonObject.get("anchor_values").getAsJsonArray();
                    try {
                        asString2 = asJsonObject.get("value_type").getAsString();
                        try {
                            JsonElement jsonElement2 = asJsonObject.get("final_value");
                            if (jsonElement2 != null) {
                                asString3 = jsonElement2.getAsString();
                            }
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        asString2 = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    asJsonArray2 = null;
                    asString2 = asJsonArray2;
                    e.printStackTrace();
                    aVar.f2935a = asString;
                    aVar.f2936b = asJsonArray;
                    aVar.f2937c = asJsonArray2;
                    aVar.f2939e = asString2;
                    aVar.f2938d = asString3;
                    return aVar;
                }
            } catch (Exception e5) {
                e = e5;
                asJsonArray = null;
                asJsonArray2 = asJsonArray;
                asString2 = asJsonArray2;
                e.printStackTrace();
                aVar.f2935a = asString;
                aVar.f2936b = asJsonArray;
                aVar.f2937c = asJsonArray2;
                aVar.f2939e = asString2;
                aVar.f2938d = asString3;
                return aVar;
            }
        } catch (Exception e6) {
            e = e6;
            asString = null;
            asJsonArray = null;
        }
        aVar.f2935a = asString;
        aVar.f2936b = asJsonArray;
        aVar.f2937c = asJsonArray2;
        aVar.f2939e = asString2;
        aVar.f2938d = asString3;
        return aVar;
    }
}
