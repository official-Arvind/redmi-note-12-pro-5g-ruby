package e;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class c implements JsonDeserializer<f.b> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.JsonDeserializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f.b deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String asString;
        String asString2;
        String str;
        boolean z2;
        int asInt;
        Object obj;
        boolean asBoolean;
        f.c cVar;
        f.c cVar2;
        f.c cVar3;
        f.a aVar = null;
        if (jsonElement == null) {
            return null;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        boolean asBoolean2 = false;
        try {
            asString = asJsonObject.get("config_name").getAsString();
            try {
                asString2 = asJsonObject.get("group_name").getAsString();
                try {
                    asBoolean = asJsonObject.get("enable").getAsBoolean();
                    try {
                        asInt = asJsonObject.get("version").getAsInt();
                        try {
                            asBoolean2 = asJsonObject.get("with_model").getAsBoolean();
                            JsonElement jsonElement2 = asJsonObject.get("model");
                            cVar3 = jsonElement2 == null ? null : (f.c) jsonDeserializationContext.deserialize(jsonElement2, f.c.class);
                            try {
                                JsonElement jsonElement3 = asJsonObject.get("abtest");
                                if (jsonElement3 == null) {
                                    cVar = cVar3;
                                } else {
                                    aVar = (f.a) jsonDeserializationContext.deserialize(jsonElement3, f.a.class);
                                    cVar = cVar3;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z2 = asBoolean2;
                                cVar2 = cVar3;
                                asBoolean2 = asBoolean;
                                obj = cVar2;
                                e.printStackTrace();
                                asBoolean = asBoolean2;
                                asBoolean2 = z2;
                                cVar = obj;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            cVar3 = null;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        cVar2 = null;
                        z2 = false;
                        asInt = 0;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str = null;
                    z2 = false;
                    asInt = 0;
                    obj = str;
                    e.printStackTrace();
                    asBoolean = asBoolean2;
                    asBoolean2 = z2;
                    cVar = obj;
                    f.b bVar = new f.b();
                    bVar.f2943d = asInt;
                    bVar.f2940a = asBoolean;
                    bVar.f2944e = asBoolean2;
                    bVar.f2941b = asString;
                    bVar.f2942c = asString2;
                    bVar.f2945f = cVar;
                    bVar.f2946g = aVar;
                    return bVar;
                }
            } catch (Exception e6) {
                e = e6;
                asString2 = null;
                str = asString2;
                z2 = false;
                asInt = 0;
                obj = str;
                e.printStackTrace();
                asBoolean = asBoolean2;
                asBoolean2 = z2;
                cVar = obj;
                f.b bVar2 = new f.b();
                bVar2.f2943d = asInt;
                bVar2.f2940a = asBoolean;
                bVar2.f2944e = asBoolean2;
                bVar2.f2941b = asString;
                bVar2.f2942c = asString2;
                bVar2.f2945f = cVar;
                bVar2.f2946g = aVar;
                return bVar2;
            }
        } catch (Exception e7) {
            e = e7;
            asString = null;
            asString2 = null;
        }
        f.b bVar3 = new f.b();
        bVar3.f2943d = asInt;
        bVar3.f2940a = asBoolean;
        bVar3.f2944e = asBoolean2;
        bVar3.f2941b = asString;
        bVar3.f2942c = asString2;
        bVar3.f2945f = cVar;
        bVar3.f2946g = aVar;
        return bVar3;
    }
}
