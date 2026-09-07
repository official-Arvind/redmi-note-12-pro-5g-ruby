package r0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.util.Xml;
import android.view.WindowManager;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.utils.j;
import com.xiaomi.joyose.utils.v;
import com.xiaomi.joyose.utils.x;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import org.xmlpull.v1.XmlSerializer;
import v0.b;
import y0.d;

/* JADX INFO: loaded from: classes.dex */
public class a implements u0.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static a f3989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Object f3990l = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<C0042a> f3994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b0 f3996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3997g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3998h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3999i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4000j = -1;

    /* JADX INFO: renamed from: r0.a$a, reason: collision with other inner class name */
    class C0042a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f4002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<String> f4003c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<String> f4004d = new ArrayList<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4005e = "";

        C0042a() {
        }

        public void c(String str) {
            if (str != null) {
                this.f4004d.add(str);
            }
        }

        public void d(String[] strArr) {
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            this.f4004d.addAll(Arrays.asList(strArr));
        }

        public void e(String str) {
            this.f4003c.add(str);
        }

        public String f() {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = this.f4004d.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(";");
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        }

        public String g() {
            return this.f4001a;
        }

        public float h() {
            return this.f4002b;
        }

        public String i() {
            return this.f4005e;
        }

        public void j(String str) {
            this.f4001a = str;
        }

        public void k(float f2) {
            this.f4002b = f2;
        }

        public void l(String str) {
            this.f4005e = str;
        }

        public String toString() {
            return "App{packageName='" + this.f4001a + "', scale='" + this.f4002b + "', filteredWindows= " + this.f4003c + "', activityWhitelist= " + this.f4004d + "', scalingFlow= " + this.f4005e + "'}";
        }
    }

    private a(Context context) throws Throwable {
        this.f3995e = -1;
        this.f3992b = context.getApplicationContext();
        this.f3995e = v.a();
        this.f3993c = this.f3992b.getResources().getDisplayMetrics().densityDpi;
        this.f3991a = context.getFilesDir().getAbsolutePath() + File.separator + "resolution_tuner_config.xml";
        this.f3996f = b0.r2(this.f3992b);
        e();
    }

    private float b() {
        return this.f3993c;
    }

    public static a c(Context context) {
        if (f3989k == null) {
            synchronized (f3990l) {
                if (f3989k == null) {
                    f3989k = new a(context);
                }
            }
        }
        return f3989k;
    }

    private void e() throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    File file = new File(this.f3991a);
                    if (!file.exists()) {
                        b.h("RT", "Target file doesn't exist: " + this.f3991a);
                        return;
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        this.f3994d = f(fileInputStream2);
                        l();
                        fileInputStream2.close();
                    } catch (Exception unused) {
                        fileInputStream = fileInputStream2;
                        b.h("RT", "initTunerAppCache Exception");
                        if (fileInputStream == null) {
                        } else {
                            fileInputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                                b.h("RT", "initTunerAppCache close inputStream failed...");
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception unused3) {
            }
        } catch (IOException unused4) {
            b.h("RT", "initTunerAppCache close inputStream failed...");
        }
    }

    private ArrayList<C0042a> f(InputStream inputStream) {
        ArrayList<C0042a> arrayList = new ArrayList<>();
        if (inputStream == null) {
            return arrayList;
        }
        try {
            NodeList elementsByTagName = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream).getElementsByTagName("app");
            for (int i2 = 0; i2 < elementsByTagName.getLength(); i2++) {
                NodeList childNodes = elementsByTagName.item(i2).getChildNodes();
                C0042a c0042a = new C0042a();
                for (int i3 = 0; i3 < childNodes.getLength(); i3++) {
                    Node nodeItem = childNodes.item(i3);
                    if (nodeItem.getNodeName().equals("packagename")) {
                        c0042a.j(nodeItem.getTextContent());
                    } else if (nodeItem.getNodeName().equals("scale")) {
                        c0042a.k(Float.parseFloat(nodeItem.getTextContent()));
                    } else if (nodeItem.getNodeName().startsWith("filteredwindow")) {
                        c0042a.e(nodeItem.getTextContent());
                    } else if (nodeItem.getNodeName().startsWith("flow")) {
                        c0042a.l(nodeItem.getTextContent());
                    } else if (nodeItem.getNodeName().startsWith("activity_whitelist")) {
                        c0042a.c(nodeItem.getTextContent());
                    }
                }
                arrayList.add(c0042a);
                b.a("RT", "dom2xml: " + c0042a);
            }
            return arrayList;
        } catch (IOException unused) {
            b.h("RT", "parseAppListFile IOException");
            return arrayList;
        } catch (ParserConfigurationException unused2) {
            b.h("RT", "parseAppListFile dom2xml ParserConfigurationException");
            return arrayList;
        } catch (SAXException unused3) {
            b.h("RT", "parseAppListFile dom2xml SAXException");
            return arrayList;
        } catch (Exception unused4) {
            b.h("RT", "parseAppListFile Exception");
            return arrayList;
        }
    }

    private void h(String str, boolean z2) {
        b.a("RT", "resetAppScale, packageName: " + str + ", protectForceScaleApps: " + z2);
        if (str == null || str.isEmpty()) {
            return;
        }
        if (this.f3995e == 0 && Build.VERSION.SDK_INT <= 29) {
            Settings.Global.putInt(this.f3992b.getContentResolver(), "resolution_tuner_" + str, 0);
            return;
        }
        List<C0042a> list = this.f3994d;
        if (list == null || list.isEmpty()) {
            b.a("RT", "resetAppScale, mTunerAppCache is null or empty");
            return;
        }
        Set<String> setKeySet = this.f3996f.S1().keySet();
        if (z2 && setKeySet.contains(str)) {
            return;
        }
        Iterator<C0042a> it = this.f3994d.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().g())) {
                it.remove();
            }
        }
        n();
        l();
    }

    private void k(String str, float f2, boolean z2) {
        b.a("RT", "setAppScale, packageName: " + str + ", scale: " + f2 + ", protectForceScaleApps: " + z2);
        if (str == null || str.isEmpty()) {
            return;
        }
        List<String> listJ3 = this.f3996f.J3();
        Set<String> setKeySet = this.f3996f.S1().keySet();
        if (z2) {
            listJ3.removeAll(setKeySet);
        } else {
            listJ3.addAll(setKeySet);
        }
        if (!listJ3.contains(str)) {
            b.a("RT", str + " is not in resolution tuner whitelist");
            return;
        }
        b.a("RT", "setAppScaledResolution, packageName: " + str + ", scale: " + f2);
        if (this.f3995e == 0 && Build.VERSION.SDK_INT <= 29) {
            int iB = (int) (b() / f2);
            Settings.Global.putInt(this.f3992b.getContentResolver(), "resolution_tuner_" + str, iB);
            return;
        }
        if (z2 && setKeySet.contains(str)) {
            return;
        }
        if (this.f3994d == null) {
            this.f3994d = new ArrayList();
        }
        boolean z3 = false;
        for (C0042a c0042a : this.f3994d) {
            if (c0042a.g().equals(str)) {
                if (f2 != c0042a.h()) {
                    c0042a.k(f2);
                    z3 = true;
                    break;
                }
                b.a("RT", "package: " + str + " not changed, do nothing and return");
                return;
            }
        }
        if (!z3) {
            C0042a c0042a2 = new C0042a();
            c0042a2.j(str);
            c0042a2.k(f2);
            c0042a2.l("wms");
            if (setKeySet.contains(str)) {
                c0042a2.d(this.f3996f.Y0().get(str));
            } else {
                c0042a2.d(this.f3996f.I3(str));
            }
            this.f3994d.add(c0042a2);
        }
        n();
        l();
    }

    private void l() {
        String strK = j.k(this.f3991a);
        if (this.f3995e == 0 && Build.VERSION.SDK_INT > 29) {
            try {
                this.f3994d = f(new FileInputStream(new File(this.f3991a)));
                JSONArray jSONArray = new JSONArray();
                for (C0042a c0042a : this.f3994d) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("package_name", c0042a.g());
                    jSONObject.put("scale", c0042a.h());
                    jSONObject.put("flow", c0042a.i());
                    jSONObject.put("filtered_windows", c0042a.g().equals("com.tencent.tmgp.pubgmhd") ? "AssistActivity" : "");
                    jSONObject.put("activity_whitelist", c0042a.f());
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("app_rt_config", jSONArray);
                strK = jSONObject2.toString();
            } catch (FileNotFoundException | JSONException e2) {
                e2.printStackTrace();
            }
        }
        b.a("RT", "updateResolutionTunerConfig: " + strK);
        if (strK == null || strK.isEmpty()) {
            return;
        }
        try {
            if (((Boolean) d.a((WindowManager) this.f3992b.getSystemService("window"), "updateResolutionTunerConfig", new Class[]{String.class}, strK)).booleanValue()) {
                b.d("RT", "updateResolutionTunerConfig success");
            } else {
                b.d("RT", "updateResolutionTunerConfig failed or scale app num is 0");
            }
        } catch (Exception e3) {
            b.h("RT", "updateResolutionTunerConfig error! ");
            b.a("RT", "updateResolutionTunerConfig error! " + e3.toString());
        }
    }

    private boolean n() {
        if (this.f3994d == null) {
            return false;
        }
        File file = new File(this.f3991a);
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            xmlSerializerNewSerializer.setOutput(fileOutputStream, "utf-8");
            xmlSerializerNewSerializer.startDocument("utf-8", Boolean.TRUE);
            xmlSerializerNewSerializer.startTag(null, "resolution-tuner");
            for (C0042a c0042a : this.f3994d) {
                xmlSerializerNewSerializer.startTag(null, "app");
                xmlSerializerNewSerializer.startTag(null, "packagename");
                xmlSerializerNewSerializer.text(c0042a.g());
                xmlSerializerNewSerializer.endTag(null, "packagename");
                for (String str : c0042a.f4003c) {
                    xmlSerializerNewSerializer.startTag(null, "filteredwindow");
                    xmlSerializerNewSerializer.text(str);
                    xmlSerializerNewSerializer.endTag(null, "filteredwindow");
                }
                for (String str2 : c0042a.f4004d) {
                    xmlSerializerNewSerializer.startTag(null, "activity_whitelist");
                    xmlSerializerNewSerializer.text(str2);
                    xmlSerializerNewSerializer.endTag(null, "activity_whitelist");
                }
                xmlSerializerNewSerializer.startTag(null, "scale");
                xmlSerializerNewSerializer.text(c0042a.h() + "");
                xmlSerializerNewSerializer.endTag(null, "scale");
                xmlSerializerNewSerializer.startTag(null, "flow");
                xmlSerializerNewSerializer.text(c0042a.i());
                xmlSerializerNewSerializer.endTag(null, "flow");
                xmlSerializerNewSerializer.endTag(null, "app");
            }
            xmlSerializerNewSerializer.endTag(null, "resolution-tuner");
            xmlSerializerNewSerializer.endDocument();
            fileOutputStream.close();
            b.a("RT", "save xml file success");
            return true;
        } catch (Exception unused) {
            b.h("RT", "save xml file failed");
            return false;
        }
    }

    public float a(String str) {
        float fH = -1.0f;
        if (str != null && !str.isEmpty()) {
            if (this.f3995e != 0 || Build.VERSION.SDK_INT > 29) {
                List<C0042a> list = this.f3994d;
                if (list != null) {
                    for (C0042a c0042a : list) {
                        if (c0042a.g().equals(str)) {
                            fH = c0042a.h();
                        }
                    }
                }
            } else {
                try {
                    fH = this.f3993c / Settings.Global.getInt(this.f3992b.getContentResolver(), "resolution_tuner_" + str);
                } catch (Settings.SettingNotFoundException e2) {
                    b.h("RT", "getAppScale error!");
                    b.a("RT", "getAppScale error!" + e2.toString());
                }
            }
            b.a("RT", "getAppScale, packageName: " + str + ", scale: " + fH);
        }
        return fH;
    }

    public void d(String str, String str2) {
        Float f2;
        if (this.f3996f.S1().containsKey(str)) {
            b.a("RT", "gpuTunerUpdate, packageName: " + str + ", GPUTunerMode: " + str2);
            if ("HIGH_QUALITY".equals(str2)) {
                h(str, false);
                return;
            }
            float fFloatValue = 1.0f;
            int iT = f.v(this.f3992b).t();
            Map<Integer, Float> map = this.f3996f.S1().get(str);
            if (map != null && map.containsKey(Integer.valueOf(iT)) && (f2 = map.get(Integer.valueOf(iT))) != null) {
                fFloatValue = f2.floatValue();
            }
            k(str, fFloatValue, false);
        }
    }

    public void g(String str) {
        h(str, true);
    }

    public void i(boolean z2) {
        try {
            d.a((WindowManager) this.f3992b.getSystemService("window"), "setAppResolutionTunerSupport", new Class[]{Boolean.TYPE}, Boolean.valueOf(z2));
            b.a("RT", "setAppResolutionTunerSupport: " + z2 + " success");
        } catch (Exception e2) {
            b.h("RT", "setAppResolutionTunerSupport: " + z2 + " failed");
            b.a("RT", "setAppResolutionTunerSupport: " + z2 + " failed! " + e2.toString());
        }
    }

    public void j(String str, float f2) {
        k(str, f2, true);
    }

    public void m(List<String> list, Map<String, Map<Integer, Float>> map, int i2, Map<String, String[]> map2) {
        C0042a c0042a;
        Float fValueOf;
        HashMap map3 = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            C0042a c0042a2 = new C0042a();
            String[] strArrSplit = next.split(":");
            if (strArrSplit.length >= 1) {
                String str = strArrSplit[0];
                c0042a2.j(str);
                float fA = a(str);
                c0042a2.k(fA != -1.0f ? fA : 1.0f);
                c0042a2.l("wms");
                if (strArrSplit.length == 1) {
                    String[] strArr = {"."};
                    c0042a2.d(strArr);
                    this.f3996f.g0(str, strArr);
                } else if (strArrSplit.length == 2) {
                    String[] strArrSplit2 = strArrSplit[1].split(";");
                    c0042a2.d(strArrSplit2);
                    this.f3996f.g0(str, strArrSplit2);
                }
                arrayList.add(c0042a2);
                map3.put(str, c0042a2);
            }
        }
        for (Map.Entry<String, Map<Integer, Float>> entry : map.entrySet()) {
            C0042a c0042a3 = new C0042a();
            String key = entry.getKey();
            if (key != null) {
                c0042a3.j(key);
                Map<Integer, Float> value = entry.getValue();
                if (value != null && value.containsKey(Integer.valueOf(i2)) && (fValueOf = entry.getValue().get(Integer.valueOf(i2))) != null) {
                    if (x.h(this.f3992b, "GPU_TUNER_MODE_" + key, "STANDARD").equals("HIGH_QUALITY")) {
                        b.a("RT", "GPUTuner High Quality Mode, scale should be 1.0 but not " + fValueOf);
                        fValueOf = Float.valueOf(1.0f);
                    }
                    b.a("RT", "updateForceScaleAppList, appName: " + key + ", dpi: " + i2 + ", scale: " + fValueOf);
                    c0042a3.k(fValueOf.floatValue());
                    c0042a3.l("wms");
                    arrayList.add(c0042a3);
                    map3.put(key, c0042a3);
                }
            }
        }
        if (!map2.isEmpty()) {
            for (Map.Entry<String, String[]> entry2 : map2.entrySet()) {
                String key2 = entry2.getKey();
                if (key2 != null && (c0042a = (C0042a) map3.get(key2)) != null) {
                    c0042a.d(entry2.getValue());
                }
            }
        }
        this.f3994d = arrayList;
        n();
        l();
    }

    @Override // u0.a
    public void sharedPreferencesUpdate(SharedPreferences sharedPreferences, String str) {
        String[] strArrSplit;
        String[] strArrSplit2;
        if (this.f3996f.T1().isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : this.f3996f.T1().entrySet()) {
            String key = entry.getKey();
            if (!str.equals("TARGET_FPS_" + key)) {
                if (!str.equals("PICTURE_QUALITY_" + key)) {
                    if (!str.equals("SPECIAL_EFFECTS_" + key)) {
                        if (!str.equals("RESOLUTION_" + key)) {
                            b.a("RT", "no care");
                        }
                    }
                }
            }
            this.f3997g = Integer.parseInt(x.h(this.f3992b, "TARGET_FPS_" + key, "0"));
            this.f3998h = x.c(this.f3992b, "PICTURE_QUALITY_" + key, -1);
            this.f3999i = x.c(this.f3992b, "SPECIAL_EFFECTS_" + key, -1);
            this.f4000j = x.c(this.f3992b, "RESOLUTION_" + key, -1);
            b.a("RT", "config, tf: " + this.f3997g + ", pq: " + this.f3998h + ", se: " + this.f3999i + ", re: " + this.f4000j);
            Context context = this.f3992b;
            StringBuilder sb = new StringBuilder();
            sb.append("GPU_TUNER_MODE_");
            sb.append(key);
            String strH = x.h(context, sb.toString(), "STANDARD");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("GPUTunerMode: ");
            sb2.append(strH);
            b.a("RT", sb2.toString());
            if (entry.getValue() != null && (strArrSplit = entry.getValue().split(";")) != null && strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    if (str2 != null && (strArrSplit2 = str2.split(" ")) != null) {
                        try {
                            if (strArrSplit2.length == 4) {
                                int i2 = Integer.parseInt(strArrSplit2[0]);
                                int i3 = Integer.parseInt(strArrSplit2[1]);
                                int i4 = Integer.parseInt(strArrSplit2[2]);
                                int i5 = Integer.parseInt(strArrSplit2[3]);
                                Float fValueOf = Float.valueOf(1.0f);
                                if (!strH.equals("HIGH_QUALITY") && i2 == this.f3997g && this.f3998h == i3 && this.f3999i == i4 && this.f4000j == i5) {
                                    k(key, this.f3996f.S1().get(key).get(Integer.valueOf(f.v(this.f3992b).t())).floatValue(), false);
                                    break;
                                }
                                k(key, fValueOf.floatValue(), false);
                            } else {
                                continue;
                            }
                        } catch (NumberFormatException unused) {
                            b.c("RT", "parse game quality config error!");
                        }
                    }
                }
            }
        }
    }
}
