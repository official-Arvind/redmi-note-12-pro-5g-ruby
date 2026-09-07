package e;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class m implements JsonDeserializer<f.c> {
    @Override // com.google.gson.JsonDeserializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f.c deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String asString;
        String asString2;
        String asString3 = null;
        if (jsonElement == null) {
            return null;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        int asInt = 0;
        try {
            asString = asJsonObject.get("model_name").getAsString();
            try {
                asInt = asJsonObject.get("model_version").getAsInt();
                asString2 = asJsonObject.get("path").getAsString();
                try {
                    asString3 = asJsonObject.get("md5").getAsString();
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
            asString = null;
            asString2 = null;
        }
        f.c cVar = new f.c();
        cVar.f2948b = asInt;
        cVar.f2947a = asString;
        cVar.f2950d = asString3;
        cVar.f2949c = asString2;
        return cVar;
    }
}
