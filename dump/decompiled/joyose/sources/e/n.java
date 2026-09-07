package e;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class n implements JsonSerializer<f.c> {
    @Override // com.google.gson.JsonSerializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonElement serialize(f.c cVar, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("model_name", cVar.f2947a);
        jsonObject.addProperty("model_version", Integer.valueOf(cVar.f2948b));
        jsonObject.addProperty("path", cVar.f2949c);
        jsonObject.addProperty("md5", cVar.f2950d);
        return jsonObject;
    }
}
