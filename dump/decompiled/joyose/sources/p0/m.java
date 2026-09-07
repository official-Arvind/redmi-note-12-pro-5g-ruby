package p0;

import android.content.Context;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONArray f3692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f3693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3694d;

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3696b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3699e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3700f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f3697c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f3698d = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f3701g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private JSONObject f3702h = new JSONObject();

        public a(int i2, long j2, int i3) {
            this.f3695a = -1;
            this.f3696b = -1L;
            this.f3699e = -1;
            this.f3700f = -1;
            this.f3695a = i2;
            this.f3696b = j2;
            this.f3699e = i3;
            this.f3700f = 0;
        }

        private void b() {
            if (this.f3700f > 0) {
                Iterator<String> itKeys = this.f3702h.keys();
                while (itKeys.hasNext()) {
                    try {
                        JSONObject jSONObject = this.f3702h.getJSONObject(itKeys.next());
                        JSONArray jSONArray = jSONObject.getJSONArray("D");
                        int i2 = jSONObject.getInt("T");
                        int i3 = 0;
                        if (i2 == 0) {
                            Object obj = jSONArray.get(0);
                            jSONObject.put("T", 1);
                            jSONObject.put("D", obj);
                        } else if (i2 < this.f3700f / 3) {
                            JSONArray jSONArray2 = new JSONArray();
                            JSONArray jSONArray3 = new JSONArray();
                            JSONArray jSONArray4 = new JSONArray();
                            Object obj2 = jSONArray.get(0);
                            jSONArray3.put(0);
                            jSONArray4.put(obj2);
                            while (i3 < jSONArray.length()) {
                                Object obj3 = jSONArray.get(i3);
                                if (obj2 instanceof Integer) {
                                    if (((Integer) obj2).intValue() != ((Integer) obj3).intValue()) {
                                        jSONArray3.put(i3);
                                        jSONArray4.put(obj3);
                                    }
                                } else if (obj2 instanceof Long) {
                                    if (((Long) obj2).longValue() != ((Long) obj3).longValue()) {
                                        jSONArray3.put(i3);
                                        jSONArray4.put(obj3);
                                    }
                                } else if (obj2 instanceof Double) {
                                    if (((Double) obj2).doubleValue() != ((Double) obj3).doubleValue()) {
                                        jSONArray3.put(i3);
                                        jSONArray4.put(obj3);
                                    }
                                } else if (obj2 instanceof Float) {
                                    if (((Float) obj2).floatValue() != ((Float) obj3).floatValue()) {
                                        jSONArray3.put(i3);
                                        jSONArray4.put(obj3);
                                    }
                                } else if (obj2 instanceof String) {
                                    if (!obj2.equals(obj3)) {
                                        jSONArray3.put(i3);
                                        jSONArray4.put(obj3);
                                    }
                                } else if ((obj2 instanceof JSONArray) && obj2 != obj3) {
                                    jSONArray3.put(i3);
                                    jSONArray4.put(obj3);
                                }
                                i3++;
                                obj2 = obj3;
                            }
                            jSONArray2.put(jSONArray3).put(jSONArray4);
                            jSONObject.put("T", 3);
                            jSONObject.put("D", jSONArray2);
                        } else {
                            jSONObject.put("T", 2);
                        }
                    } catch (JSONException e2) {
                        v0.b.c("SmartPhoneTag_GameMonitorAnalytics", "compressFrames JSONException : " + e2.getMessage());
                    }
                }
            }
        }

        public void a(JSONObject jSONObject) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if (this.f3702h.has(next)) {
                        JSONObject jSONObject2 = this.f3702h.getJSONObject(next);
                        JSONArray jSONArray = jSONObject2.getJSONArray("D");
                        Object obj = jSONArray.get(jSONArray.length() - 1);
                        jSONArray.put(jSONObject.get(next));
                        if (obj instanceof Integer) {
                            if (((Integer) obj).intValue() != ((Integer) jSONObject.get(next)).intValue()) {
                                jSONObject2.put("T", jSONObject2.getInt("T") + 1);
                            }
                        } else if (obj instanceof Long) {
                            if (((Long) obj).longValue() != ((Long) jSONObject.get(next)).longValue()) {
                                jSONObject2.put("T", jSONObject2.getInt("T") + 1);
                            }
                        } else if (obj instanceof Double) {
                            if (((Double) obj).doubleValue() != ((Double) jSONObject.get(next)).doubleValue()) {
                                jSONObject2.put("T", jSONObject2.getInt("T") + 1);
                            }
                        } else if (obj instanceof Float) {
                            if (((Float) obj).floatValue() != ((Float) jSONObject.get(next)).floatValue()) {
                                jSONObject2.put("T", jSONObject2.getInt("T") + 1);
                            }
                        } else if (obj instanceof String) {
                            if (!obj.equals(jSONObject.get(next))) {
                                jSONObject2.put("T", jSONObject2.getInt("T") + 1);
                            }
                        } else if (!(obj instanceof JSONArray)) {
                            jSONObject2.put("T", jSONObject2.getInt("T") + 1);
                            v0.b.c("SmartPhoneTag_GameMonitorAnalytics", "PRE VALUE Type is not Defined.");
                        } else if (obj != jSONObject.get(next)) {
                            jSONObject2.put("T", jSONObject2.getInt("T") + 1);
                        }
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject.get(next));
                        jSONObject3.put("T", 0);
                        jSONObject3.put("D", jSONArray2);
                        this.f3702h.put(next, jSONObject3);
                    }
                } catch (JSONException e2) {
                    v0.b.c("SmartPhoneTag_GameMonitorAnalytics", "addFrameInfo e : " + e2.getMessage());
                }
            }
            this.f3700f++;
        }

        public void c(long j2, String str, int i2) {
            this.f3697c = j2;
            this.f3701g = str;
            this.f3698d = i2;
            b();
        }

        public JSONObject d() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sid", this.f3695a);
                jSONObject.put("start", this.f3696b);
                jSONObject.put("end", this.f3697c);
                jSONObject.put("et", this.f3698d);
                jSONObject.put("interval", this.f3699e);
                jSONObject.put("len", this.f3700f);
                jSONObject.put("ads", this.f3701g);
                jSONObject.put("frames", this.f3702h);
            } catch (JSONException e2) {
                v0.b.c("SmartPhoneTag_GameMonitorAnalytics", "SceneInfoFrames toJSONObject : " + e2.getMessage());
            }
            return jSONObject;
        }

        public String toString() {
            return d().toString();
        }
    }

    public m(Context context) {
        this.f3691a = context;
    }

    public void a(JSONObject jSONObject, int i2) {
        if (this.f3694d) {
            if (this.f3692b == null) {
                this.f3692b = new JSONArray();
            }
            if (this.f3693c == null) {
                JSONArray jSONArray = this.f3692b;
                if (jSONArray == null || jSONArray.length() <= 0) {
                    this.f3693c = new a(0, System.currentTimeMillis() / 1000, i2);
                } else {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        JSONArray jSONArray2 = this.f3692b;
                        this.f3693c = new a(((JSONObject) jSONArray2.get(jSONArray2.length() - 1)).getInt("sid"), jCurrentTimeMillis, i2);
                        v0.b.a("SmartPhoneTag_GameMonitorAnalytics", "SceneInfo Start : " + this.f3693c.toString());
                    } catch (JSONException e2) {
                        v0.b.c("SmartPhoneTag_GameMonitorAnalytics", "addMonitorDataLocked JSONException e : " + e2.getMessage());
                    }
                }
            }
            this.f3693c.a(jSONObject);
        }
    }

    public void b() {
        this.f3692b = null;
        this.f3693c = null;
    }

    public JSONArray c() {
        return this.f3692b;
    }

    public void d(String str, int i2, int i3) {
        if (this.f3694d) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            a aVar = this.f3693c;
            if (aVar != null && this.f3692b != null) {
                aVar.c(jCurrentTimeMillis, str, 1);
                this.f3692b.put(this.f3693c.d());
                v0.b.a("SmartPhoneTag_GameMonitorAnalytics", "SceneInfo End : " + this.f3693c.toString());
            }
            this.f3693c = new a(i2, jCurrentTimeMillis, i3);
            v0.b.a("SmartPhoneTag_GameMonitorAnalytics", "SceneInfo Start : " + this.f3693c.toString());
        }
    }

    public void e(boolean z2) {
        this.f3694d = z2;
        if (z2) {
            return;
        }
        b();
    }

    public void f(String str, int i2) {
        if (this.f3694d) {
            if (this.f3693c == null || this.f3692b == null) {
                this.f3693c = null;
                return;
            }
            this.f3693c.c(System.currentTimeMillis() / 1000, str, i2);
            this.f3692b.put(this.f3693c.d());
            v0.b.a("SmartPhoneTag_GameMonitorAnalytics", "SceneInfo End : " + this.f3693c.toString());
            this.f3693c = null;
        }
    }
}
