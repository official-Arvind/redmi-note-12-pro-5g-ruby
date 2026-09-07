package s0;

import android.system.Os;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static void a(boolean z2, JSONObject jSONObject) throws Throwable {
        v0.b.a("SmartGamingUtils", "updateSmartGamingXMLConfig smartGamingEnable: " + z2 + ", xmlConfig: " + jSONObject);
        try {
            if (!z2) {
                b("/data/system/mcd/rf");
                c("/data/system/mcd/rf", null);
            } else {
                if (jSONObject.length() == 0) {
                    return;
                }
                String strOptString = jSONObject.optString("content", "");
                b("/data/vendor/gaming_plus/game.config.xml");
                c("/data/vendor/gaming_plus/game.config.xml", strOptString);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void b(String str) {
        File file = new File(str);
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void c(String str, String str2) throws Throwable {
        OutputStreamWriter outputStreamWriter = null;
        try {
            try {
                try {
                    OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(str, false), "UTF-8");
                    try {
                        if (str2 != null) {
                            outputStreamWriter2.write(str2);
                        } else {
                            outputStreamWriter2.write("");
                        }
                        outputStreamWriter2.flush();
                        outputStreamWriter2.close();
                        Os.chmod(str, 438);
                        outputStreamWriter2.close();
                    } catch (Exception e2) {
                        e = e2;
                        outputStreamWriter = outputStreamWriter2;
                        e.printStackTrace();
                        if (outputStreamWriter == null) {
                        } else {
                            outputStreamWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        outputStreamWriter = outputStreamWriter2;
                        if (outputStreamWriter != null) {
                            try {
                                outputStreamWriter.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }
}
