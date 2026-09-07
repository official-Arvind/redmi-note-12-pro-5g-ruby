package e;

import android.content.Context;
import android.database.Cursor;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.ot.pubsub.util.v;
import com.xiaomi.joyose.JoyoseJobScheduleService;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.o;
import com.xiaomi.joyose.utils.x;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class h implements h.b, h.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f2888b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f2889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h.a f2890d;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f2891a;

        a(boolean z2) {
            this.f2891a = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2891a) {
                v0.b.d("CloudStrategy", "job exist, sync local...");
                h.this.K();
                return;
            }
            long jC = com.xiaomi.joyose.smartop.smartp.a.c(h.this.f2887a);
            boolean zBooleanValue = y0.f.c("persist.sys.sc_allow_conn", false).booleanValue();
            v0.b.d("CloudStrategy", "count is " + jC + " allow connect: " + zBooleanValue);
            if (jC > 0 || zBooleanValue) {
                h.this.I();
            } else {
                h.this.J();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JoyoseJobScheduleService.c(h.this.f2887a, v.f901b, 17493101, true);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new i().execute(new Void[0]);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f2895a;

        d(boolean z2) {
            this.f2895a = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            new j().execute(Boolean.valueOf(this.f2895a));
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new l().execute(new Void[0]);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2898a;

        f(String str) {
            this.f2898a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            new k().execute(this.f2898a);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f.b f2901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2902c;

        g(String str, f.b bVar, String str2) {
            this.f2900a = str;
            this.f2901b = bVar;
            this.f2902c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.t(this.f2900a, this.f2901b)) {
                if (com.xiaomi.joyose.smartop.smartp.a.d(h.this.f2887a, this.f2901b, this.f2902c) >= 0) {
                    h hVar = h.this;
                    f.b bVar = this.f2901b;
                    hVar.G(bVar.f2941b, bVar.f2942c, bVar, this.f2902c, true, 1);
                } else {
                    Context context = h.this.f2887a;
                    f.b bVar2 = this.f2901b;
                    com.xiaomi.joyose.utils.b.a(context, "joyose_clouderror1", bVar2.f2941b, -205, bVar2.f2943d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e.h$h, reason: collision with other inner class name */
    class RunnableC0025h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f.b f2906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f2907d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f2908e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f2909f;

        RunnableC0025h(String str, String str2, f.b bVar, String str3, boolean z2, int i2) {
            this.f2904a = str;
            this.f2905b = str2;
            this.f2906c = bVar;
            this.f2907d = str3;
            this.f2908e = z2;
            this.f2909f = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f2890d.b(this.f2904a, this.f2905b, this.f2906c, this.f2907d, this.f2908e, this.f2909f);
        }
    }

    private class i extends AsyncTask<Void, Void, Void> {
        private i() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            Set<String> setKeySet;
            try {
                JsonObject jsonObjectY = h.this.y();
                if (jsonObjectY == null || (setKeySet = jsonObjectY.keySet()) == null || setKeySet.size() <= 0) {
                    return null;
                }
                Iterator<String> it = setKeySet.iterator();
                while (it.hasNext()) {
                    h.this.r(jsonObjectY, it.next());
                }
                return null;
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r1) {
            super.onPostExecute(r1);
            h.this.I();
        }
    }

    private class j extends AsyncTask<Boolean, Void, String> {
        private j() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:100:0x01c7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:102:0x01b6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:103:0x0126 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:40:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:43:0x0104  */
        /* JADX WARN: Code duplicated, block: B:46:0x0111 A[Catch: Exception -> 0x0119, TRY_LEAVE, TryCatch #0 {Exception -> 0x0119, blocks: (B:44:0x010b, B:46:0x0111), top: B:86:0x010b }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0116  */
        /* JADX WARN: Code duplicated, block: B:65:0x0176  */
        /* JADX WARN: Code duplicated, block: B:66:0x017b  */
        /* JADX WARN: Code duplicated, block: B:68:0x017e  */
        /* JADX WARN: Code duplicated, block: B:69:0x0197  */
        /* JADX WARN: Code duplicated, block: B:80:0x01e6  */
        /* JADX WARN: Code duplicated, block: B:82:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:93:0x01f3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x0138 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x0128 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:96:0x0153 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x013e A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:68:0x017e, please report this as an issue */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Boolean... boolArr) {
            JsonObject asJsonObject;
            Set<String> setKeySet;
            JsonObject jsonObjectY;
            boolean z2;
            JsonObject asJsonObject2;
            f.b bVarB;
            int iX;
            JsonElement jsonElement;
            JsonObject asJsonObject3;
            String string;
            Cursor cursorB;
            f.b bVarA;
            JsonElement jsonElement2;
            int[] iArr = {-1};
            String strE = o.e(h.this.f2887a, iArr, "joyose");
            switch (iArr[0]) {
                case -104:
                case -103:
                case -102:
                    strE = null;
                    break;
            }
            if (TextUtils.isEmpty(strE)) {
                com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", "all_config", iArr[0], -1L);
                if (boolArr[0].booleanValue()) {
                    h.this.D();
                } else {
                    v0.b.c("CloudStrategy", "failed to sync from server from job schedule");
                }
                return null;
            }
            JsonParser jsonParser = new JsonParser();
            try {
                JsonObject asJsonObject4 = jsonParser.parse(strE).getAsJsonObject();
                o.i(h.this.f2887a, asJsonObject4.get("upid").getAsString());
                int asInt = asJsonObject4.get("msgCode").getAsInt();
                switch (asInt) {
                    case com.ot.pubsub.i.a.f691a /* 200 */:
                        v0.b.d("CloudStrategy", "hit");
                        break;
                    case 201:
                        v0.b.d("CloudStrategy", "no hit");
                        break;
                    case 202:
                        v0.b.d("CloudStrategy", "miss hit");
                        break;
                    case 203:
                        v0.b.d("CloudStrategy", "no update");
                        break;
                    default:
                        v0.b.d("CloudStrategy", "unknown");
                        break;
                }
                if (asInt != 200) {
                    return null;
                }
                asJsonObject = jsonParser.parse(asJsonObject4.get("profile").getAsString()).getAsJsonObject();
                try {
                    setKeySet = asJsonObject.keySet();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    v0.b.c("CloudStrategy", "error parse cloud");
                    com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", "all_config", -201, -1L);
                    setKeySet = null;
                }
                if (setKeySet == null) {
                    v0.b.d("CloudStrategy", "there maybe some error in cloud config");
                    return null;
                }
                if (setKeySet.isEmpty()) {
                    com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", "all_config", -202, -1L);
                    v0.b.d("CloudStrategy", "config is null");
                    return null;
                }
                jsonObjectY = h.this.y();
                for (String str : setKeySet) {
                    try {
                        jsonElement2 = asJsonObject.get(str);
                        if (jsonElement2 != null) {
                            asJsonObject2 = jsonElement2.getAsJsonObject();
                        } else {
                            asJsonObject2 = null;
                        }
                        z2 = false;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        v0.b.c("CloudStrategy", "error parse cloud content");
                        z2 = true;
                        asJsonObject2 = null;
                    }
                    if (!z2) {
                        com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", str, -201, -1L);
                    } else if (asJsonObject2 == null) {
                        com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", str, -202, -1L);
                    } else {
                        bVarB = f.b.b(asJsonObject2);
                        if (bVarB == null) {
                            v0.b.h("CloudStrategy", "could not generate java object form cloud");
                            com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", str, -203, -1L);
                        } else {
                            iX = h.this.x(jsonObjectY, bVarB.f2941b);
                            if (iX != -1 || iX <= bVarB.f2943d) {
                                jsonElement = asJsonObject2.get("params");
                                if (jsonElement != null) {
                                    asJsonObject3 = jsonElement.getAsJsonObject();
                                } else {
                                    asJsonObject3 = null;
                                }
                                if (asJsonObject3 != null) {
                                    string = asJsonObject3.toString();
                                    v0.b.a("CloudStrategy", "params is " + string);
                                } else {
                                    string = null;
                                }
                                v0.b.a("CloudStrategy", "config name is " + bVarB.f2941b);
                                if (TextUtils.isEmpty(bVarB.f2941b)) {
                                    com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", str, -203, -1L);
                                } else {
                                    cursorB = com.xiaomi.joyose.smartop.smartp.a.b(h.this.f2887a, bVarB.f2941b);
                                    if (cursorB == null && cursorB.getCount() > 0 && cursorB.moveToFirst()) {
                                        bVarA = f.b.a(cursorB);
                                    } else {
                                        bVarA = null;
                                    }
                                    if (cursorB != null) {
                                        cursorB.close();
                                    }
                                    h.this.u(bVarB, bVarA, string);
                                }
                            } else {
                                v0.b.d("CloudStrategy", "default is bigger than cloud");
                                h.this.r(jsonObjectY, bVarB.f2941b);
                            }
                        }
                    }
                }
                return strE;
            } catch (Exception e4) {
                e = e4;
                asJsonObject = null;
            }
            e.printStackTrace();
            v0.b.c("CloudStrategy", "error parse cloud");
            com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", "all_config", -201, -1L);
            setKeySet = null;
            if (setKeySet == null) {
                v0.b.d("CloudStrategy", "there maybe some error in cloud config");
                return null;
            }
            if (setKeySet.isEmpty()) {
                com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", "all_config", -202, -1L);
                v0.b.d("CloudStrategy", "config is null");
                return null;
            }
            jsonObjectY = h.this.y();
            while (r10.hasNext()) {
                jsonElement2 = asJsonObject.get(str);
                if (jsonElement2 != null) {
                    asJsonObject2 = jsonElement2.getAsJsonObject();
                } else {
                    asJsonObject2 = null;
                }
                z2 = false;
                if (!z2) {
                    com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", str, -201, -1L);
                } else if (asJsonObject2 == null) {
                    com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", str, -202, -1L);
                } else {
                    bVarB = f.b.b(asJsonObject2);
                    if (bVarB == null) {
                        v0.b.h("CloudStrategy", "could not generate java object form cloud");
                        com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", str, -203, -1L);
                    } else {
                        iX = h.this.x(jsonObjectY, bVarB.f2941b);
                        if (iX != -1) {
                        }
                        jsonElement = asJsonObject2.get("params");
                        if (jsonElement != null) {
                            asJsonObject3 = jsonElement.getAsJsonObject();
                        } else {
                            asJsonObject3 = null;
                        }
                        if (asJsonObject3 != null) {
                            string = asJsonObject3.toString();
                            v0.b.a("CloudStrategy", "params is " + string);
                        } else {
                            string = null;
                        }
                        v0.b.a("CloudStrategy", "config name is " + bVarB.f2941b);
                        if (TextUtils.isEmpty(bVarB.f2941b)) {
                            com.xiaomi.joyose.utils.b.a(h.this.f2887a, "joyose_clouderror1", str, -203, -1L);
                        } else {
                            cursorB = com.xiaomi.joyose.smartop.smartp.a.b(h.this.f2887a, bVarB.f2941b);
                            if (cursorB == null) {
                                bVarA = null;
                            } else {
                                bVarA = null;
                            }
                            if (cursorB != null) {
                                cursorB.close();
                            }
                            h.this.u(bVarB, bVarA, string);
                        }
                    }
                }
            }
            return strE;
        }
    }

    private class k extends AsyncTask<String, Void, Void> {
        private k() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            h.this.C(strArr[0]);
            return null;
        }
    }

    private class l extends AsyncTask<Void, Void, Void> {
        private l() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            h.this.D();
            return null;
        }
    }

    public h(Context context) {
        this.f2887a = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("bg_thread");
        handlerThread.start();
        this.f2889c = new Handler(handlerThread.getLooper());
        this.f2890d = e.e.f(this.f2887a);
    }

    private static JsonObject A(Context context, int i2) throws Throwable {
        String strN;
        v0.b.a("CloudStrategy", "getDeviceConfig");
        if (i2 != 1) {
            strN = i2 != 2 ? null : Utils.p();
        } else {
            strN = Utils.n();
        }
        JsonObject jsonObjectA = com.xiaomi.joyose.utils.d.a(context, w(strN, strN));
        if (jsonObjectA == null) {
            v0.b.a("CloudStrategy", "no device related config");
        }
        JsonObject jsonObjectA2 = com.xiaomi.joyose.utils.d.a(context, w(strN, Utils.b(strN)));
        if (jsonObjectA2 == null) {
            if (com.xiaomi.joyose.utils.j.g("odm/etc/default_cloud.json")) {
                jsonObjectA2 = H("odm/etc/default_cloud.json");
            } else {
                v0.b.a("CloudStrategy", "no rom related config");
            }
        }
        v0.b.a("CloudStrategy", "specialDeviceObject: " + jsonObjectA2);
        return E(jsonObjectA, jsonObjectA2);
    }

    private static JsonObject B() {
        JsonObject jsonObjectH;
        v0.b.a("CloudStrategy", "getSceneRecognizeConfig");
        if (com.xiaomi.joyose.utils.j.g("/odm/etc/joyose_scene_recognize.json")) {
            jsonObjectH = H("/odm/etc/joyose_scene_recognize.json");
        } else {
            v0.b.d("CloudStrategy", "no rom related scene recognize config");
            jsonObjectH = null;
        }
        v0.b.a("CloudStrategy", "getSceneRecognizeConfig: " + jsonObjectH);
        return jsonObjectH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Cursor cursorB = com.xiaomi.joyose.smartop.smartp.a.b(this.f2887a, str);
        if (cursorB != null && cursorB.getCount() > 0) {
            cursorB.moveToFirst();
            f.b bVarA = f.b.a(cursorB);
            String string = cursorB.getString(7);
            if (bVarA != null) {
                G(bVarA.f2941b, bVarA.f2942c, bVarA, string, false, 2);
            }
        }
        if (cursorB != null) {
            cursorB.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        Cursor cursorA = com.xiaomi.joyose.smartop.smartp.a.a(this.f2887a);
        if (cursorA == null) {
            v0.b.d("CloudStrategy", "local data cursor null");
            return;
        }
        if (cursorA.getCount() <= 0) {
            v0.b.d("CloudStrategy", "no local data");
            cursorA.close();
            return;
        }
        JsonObject jsonObjectY = y();
        v0.b.a("CloudStrategy", "read local data success");
        while (cursorA.moveToNext()) {
            v0.b.a("CloudStrategy", "make cloud bean from local data");
            f.b bVarA = f.b.a(cursorA);
            int iX = x(jsonObjectY, bVarA.f2941b);
            if (iX == -1 || iX <= bVarA.f2943d) {
                G(bVarA.f2941b, bVarA.f2942c, bVarA, cursorA.getString(7), false, 2);
            } else {
                v0.b.d("CloudStrategy", "default is bigger than local");
                r(jsonObjectY, bVarA.f2941b);
            }
        }
        cursorA.close();
    }

    private static JsonObject E(JsonObject jsonObject, JsonObject jsonObject2) {
        Set<String> setKeySet;
        if (jsonObject == null) {
            return jsonObject2;
        }
        if (jsonObject2 != null && (setKeySet = jsonObject2.keySet()) != null && setKeySet.size() > 0) {
            for (String str : setKeySet) {
                jsonObject.add(str, jsonObject2.get(str));
            }
        }
        return jsonObject;
    }

    private boolean F(String str, String str2) {
        File file = new File(str);
        if (file.exists() && v() && !TextUtils.isEmpty(str2)) {
            if (com.xiaomi.joyose.utils.j.f(file, new File("/data/system/whetstone" + File.separator + str2))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(String str, String str2, f.b bVar, String str3, boolean z2, int i2) {
        Handler handler;
        if (this.f2890d == null || (handler = this.f2888b) == null) {
            return;
        }
        handler.post(new RunnableC0025h(str, str2, bVar, str3, z2, i2));
    }

    public static JsonObject H(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return new JsonParser().parse(com.xiaomi.joyose.utils.a.a(str)).getAsJsonObject();
        } catch (JsonSyntaxException e2) {
            e2.printStackTrace();
            v0.b.c("CloudStrategy", "readLocalCloud " + str + "error");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        v0.b.d("CloudStrategy", "set job scheduler");
        this.f2888b.postDelayed(new b(), 30000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        v0.b.d("CloudStrategy", "sync default config");
        this.f2888b.post(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(JsonObject jsonObject, String str) {
        JsonObject asJsonObject;
        JsonObject asJsonObject2 = jsonObject.get(str).getAsJsonObject();
        f.b bVarB = f.b.b(asJsonObject2);
        if (bVarB == null || TextUtils.isEmpty(bVarB.f2941b)) {
            return;
        }
        String string = null;
        JsonElement jsonElement = asJsonObject2.get("params");
        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            string = asJsonObject.toString();
        }
        s(bVarB, string);
    }

    private void s(f.b bVar, String str) {
        v0.b.a("CloudStrategy", "final result bean is " + bVar);
        v0.b.a("CloudStrategy", "final result param is " + str);
        if (bVar == null) {
            return;
        }
        if (!bVar.f2944e) {
            if (com.xiaomi.joyose.smartop.smartp.a.d(this.f2887a, bVar, str) >= 0) {
                G(bVar.f2941b, bVar.f2942c, bVar, str, true, 2);
                return;
            }
            return;
        }
        f.c cVar = bVar.f2945f;
        if (cVar == null || TextUtils.isEmpty(cVar.f2947a) || TextUtils.isEmpty(bVar.f2945f.f2950d) || !v()) {
            return;
        }
        String str2 = "/data/system/whetstone" + File.separator + bVar.f2945f.a();
        File file = new File(str2);
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = this.f2887a.getAssets().open(bVar.f2945f.b());
            if (inputStreamOpen != null && com.xiaomi.joyose.utils.j.b(inputStreamOpen, file)) {
                if (bVar.f2945f.f2950d.equalsIgnoreCase(Utils.d(new File(str2)))) {
                    v0.b.a("CloudStrategy", "md5 equal");
                    if (com.xiaomi.joyose.smartop.smartp.a.d(this.f2887a, bVar, str) >= 0) {
                        G(bVar.f2941b, bVar.f2942c, bVar, str, false, 2);
                    }
                } else {
                    v0.b.a("CloudStrategy", "incomplete file, md5 error");
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        } finally {
            if (0 != 0) {
                try {
                    inputStreamOpen.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t(String str, f.b bVar) {
        f.c cVar;
        if (bVar != null && (cVar = bVar.f2945f) != null && !TextUtils.isEmpty(cVar.f2950d) && !TextUtils.isEmpty(cVar.f2947a)) {
            if (cVar.f2950d.equalsIgnoreCase(Utils.d(new File(str)))) {
                if (F(str, cVar.a())) {
                    return true;
                }
                com.xiaomi.joyose.utils.b.a(this.f2887a, "joyose_clouderror1", bVar.f2941b, -209, bVar.f2943d);
                return false;
            }
            com.xiaomi.joyose.utils.b.a(this.f2887a, "joyose_clouderror1", bVar.f2941b, -208, bVar.f2943d);
            com.xiaomi.joyose.utils.j.c(new File(str));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(f.b bVar, f.b bVar2, String str) {
        String str2;
        f.c cVar;
        int i2;
        int i3;
        if (bVar == null) {
            v0.b.d("CloudStrategy", "cloud bean is null");
            return;
        }
        if (bVar2 != null && (i2 = bVar.f2943d) <= (i3 = bVar2.f2943d)) {
            if (i2 != i3) {
                if (i2 < i3) {
                    v0.b.c("CloudStrategy", "local version is bigger than cloud");
                    com.xiaomi.joyose.utils.b.a(this.f2887a, "joyose_clouderror1", bVar.f2941b, -204, bVar.f2943d);
                    return;
                }
                return;
            }
            v0.b.c("CloudStrategy", "local version equal cloud, still notify");
            G(bVar.f2941b, bVar.f2942c, bVar, str, true, 2);
            String strQ = Utils.q();
            String strH = x.h(this.f2887a, "rom_version", "null");
            if (strH.equals("null") || strQ.equals(strH)) {
                return;
            }
            com.xiaomi.joyose.utils.b.b(this.f2887a, "joyose_cloudupdate1", bVar.f2941b, bVar.f2943d, 1);
            Utils.D(this.f2887a, bVar.f2943d);
            return;
        }
        e.b bVar3 = new e.b();
        if (bVar.f2946g != null) {
            str2 = str;
            JsonElement jsonElement = new JsonParser().parse(str2);
            if (jsonElement != null) {
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                bVar3.a(this.f2887a, bVar, asJsonObject);
                if (asJsonObject != null) {
                    String string = asJsonObject.toString();
                    v0.b.a("CloudStrategy", "final param is " + string);
                    str2 = string;
                }
            }
        } else {
            str2 = str;
        }
        if (!bVar.f2944e) {
            if (com.xiaomi.joyose.smartop.smartp.a.d(this.f2887a, bVar, str2) >= 0) {
                v0.b.a("CloudStrategy", "insert into db success no model");
                G(bVar.f2941b, bVar.f2942c, bVar, str2, true, 1);
                return;
            } else {
                com.xiaomi.joyose.utils.b.a(this.f2887a, "joyose_clouderror1", bVar.f2941b, -205, bVar.f2943d);
                v0.b.c("CloudStrategy", "failed to insert into db no model");
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("model_info", bVar);
        bundle.putString("params", str2);
        f.c cVar2 = bVar.f2945f;
        if (cVar2 == null) {
            v0.b.h("CloudStrategy", "you told me with model, but not give me the model");
            com.xiaomi.joyose.utils.b.a(this.f2887a, "joyose_clouderror1", bVar.f2941b, -206, bVar.f2943d);
            return;
        }
        if (bVar2 == null || (cVar = bVar2.f2945f) == null) {
            v0.b.a("CloudStrategy", "not local bean");
            if (TextUtils.isEmpty(bVar.f2945f.f2950d) || TextUtils.isEmpty(bVar.f2945f.f2949c)) {
                return;
            }
            e.g.d(this.f2887a).a(bVar.f2945f.f2949c, 1, bundle, this);
            return;
        }
        if (cVar2.f2948b > cVar.f2948b) {
            if (TextUtils.isEmpty(cVar2.f2950d) || TextUtils.isEmpty(bVar.f2945f.f2949c)) {
                return;
            }
            e.g.d(this.f2887a).a(bVar.f2945f.f2949c, 1, bundle, this);
            return;
        }
        if (com.xiaomi.joyose.smartop.smartp.a.d(this.f2887a, bVar, str2) >= 0) {
            v0.b.a("CloudStrategy", "insert into db success with model lower");
            G(bVar.f2941b, bVar.f2942c, bVar, str2, true, 2);
        } else {
            v0.b.c("CloudStrategy", "failed to insert into db no model");
            com.xiaomi.joyose.utils.b.a(this.f2887a, "joyose_clouderror1", bVar.f2941b, -205, bVar.f2943d);
        }
    }

    private boolean v() {
        File file = new File("/data/system/whetstone");
        try {
            if (file.exists()) {
                if (file.isDirectory() || (file.delete() && file.mkdirs())) {
                    return true;
                }
            } else if (file.mkdirs()) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            v0.b.c("CloudStrategy", "move file failed");
            return false;
        }
    }

    private static String w(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        String str3 = str + File.separator + "default_cloud_" + str2 + ".json";
        v0.b.a("CloudStrategy", "file name is " + str3);
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int x(JsonObject jsonObject, String str) {
        Set<String> setKeySet;
        JsonElement jsonElement;
        f.b bVarB;
        if (jsonObject == null || (setKeySet = jsonObject.keySet()) == null || setKeySet.size() <= 0 || (jsonElement = jsonObject.get(str)) == null || (bVarB = f.b.b(jsonElement.getAsJsonObject())) == null || TextUtils.isEmpty(bVarB.f2941b)) {
            return -1;
        }
        return bVarB.f2943d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JsonObject y() {
        return z(this.f2887a);
    }

    public static JsonObject z(Context context) throws Throwable {
        JsonObject asJsonObject;
        try {
            JsonObject jsonObjectA = com.xiaomi.joyose.utils.d.a(context, "default_cloud.json");
            if (jsonObjectA != null) {
                v0.b.a("CloudStrategy", "find default config");
                asJsonObject = jsonObjectA.get("data").getAsJsonObject();
            } else {
                v0.b.a("CloudStrategy", "no default cloud config");
                asJsonObject = null;
            }
            JsonObject jsonObjectA2 = A(context, 1);
            if (jsonObjectA2 == null) {
                jsonObjectA2 = A(context, 2);
            }
            return E(E(asJsonObject, jsonObjectA2), B());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void K() {
        v0.b.d("CloudStrategy", "sync local");
        this.f2888b.post(new e());
    }

    @Override // h.b
    public void a(boolean z2) {
        v0.b.d("CloudStrategy", "sync cloud and need local " + z2);
        this.f2888b.post(new d(z2));
    }

    @Override // h.d
    public void b(int i2, long j2, String str, Bundle bundle) {
        f.b bVar = (f.b) bundle.getParcelable("model_info");
        String string = bundle.getString("params");
        if (bVar == null) {
            v0.b.c("CloudStrategy", "could not get common info matching the downloaded model");
        } else if (bVar.f2945f == null) {
            v0.b.c("CloudStrategy", "could not get model info matching the downloaded model");
        } else if (i2 == 1) {
            this.f2889c.post(new g(str, bVar, string));
        }
    }

    @Override // h.b
    public void c(String str) {
        v0.b.d("CloudStrategy", "sync local certain");
        this.f2888b.post(new f(str));
    }

    @Override // h.b
    public void d() {
        this.f2889c.post(new a(JoyoseJobScheduleService.a(this.f2887a, 17493101)));
    }

    @Override // h.d
    public void e(int i2, long j2, Bundle bundle) {
        f.b bVar = (f.b) bundle.getParcelable("model_info");
        if (bVar == null) {
            v0.b.c("CloudStrategy", "could not get common info matching the downloaded model");
        } else if (i2 == 1) {
            com.xiaomi.joyose.utils.b.a(this.f2887a, "joyose_clouderror1", bVar.f2941b, -207, bVar.f2943d);
        }
    }
}
