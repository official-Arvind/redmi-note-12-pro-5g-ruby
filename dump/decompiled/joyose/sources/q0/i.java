package q0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3981a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3982b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f3983c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f3984d = -1;

    class a implements FilenameFilter {
        a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith("thermal_zone");
        }
    }

    public static void a() {
        f3984d = -1;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static int b() throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e2;
        FileNotFoundException e3;
        StringBuilder sb;
        if (f3981a == null) {
            f3981a = e("battery");
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                if (f3981a != null) {
                    File file = new File(f3981a + "/temp");
                    if (file.exists()) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                int i2 = Integer.parseInt(line);
                                f3983c = i2;
                                if (i2 > 1000) {
                                    f3983c = i2 / 1000;
                                }
                            }
                            bufferedReader2 = bufferedReader;
                        } catch (FileNotFoundException e4) {
                            e3 = e4;
                            v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getBatteryThermalTemp" + e3);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e5) {
                                    e = e5;
                                    sb = new StringBuilder();
                                    sb.append("getBatteryThermalTemp");
                                    sb.append(e);
                                    v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                                }
                            }
                        } catch (Exception e6) {
                            e2 = e6;
                            v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getBatteryThermalTemp" + e2);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e7) {
                                    e = e7;
                                    sb = new StringBuilder();
                                    sb.append("getBatteryThermalTemp");
                                    sb.append(e);
                                    v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                                }
                            }
                        }
                    }
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e8) {
                        e = e8;
                        sb = new StringBuilder();
                        sb.append("getBatteryThermalTemp");
                        sb.append(e);
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e9) {
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getBatteryThermalTemp" + e9);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            bufferedReader = null;
            e3 = e10;
        } catch (Exception e11) {
            bufferedReader = null;
            e2 = e11;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                bufferedReader2.close();
            }
            throw th;
        }
        return f3983c;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static int c() throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e2;
        FileNotFoundException e3;
        StringBuilder sb;
        BufferedReader bufferedReader2 = null;
        int iG = 0;
        try {
            try {
                File file = new File("sys/class/thermal/thermal_message/board_sensor_temp");
                if (file.exists()) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null && (iG = Integer.parseInt(line)) > 1000) {
                            iG /= 1000;
                            v0.b.d("SmartPhoneTag_ThermalMonitorHelper", "Enter getThermalBoardTemp 5 temp = " + iG);
                        }
                        bufferedReader2 = bufferedReader;
                    } catch (FileNotFoundException e4) {
                        e3 = e4;
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getThermalBoardTemp" + e3);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e5) {
                                e = e5;
                                sb = new StringBuilder();
                                sb.append("getThermalBoardTemp");
                                sb.append(e);
                                v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                            }
                        }
                    } catch (Exception e6) {
                        e2 = e6;
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getThermalBoardTemp" + e2);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e7) {
                                e = e7;
                                sb = new StringBuilder();
                                sb.append("getThermalBoardTemp");
                                sb.append(e);
                                v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                            }
                        }
                    }
                } else {
                    v0.b.a("SmartPhoneTag_ThermalMonitorHelper", "dont support board temp way, so get thermal xo temp");
                    iG = g();
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e8) {
                        e = e8;
                        sb = new StringBuilder();
                        sb.append("getThermalBoardTemp");
                        sb.append(e);
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e9) {
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getThermalBoardTemp" + e9);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            bufferedReader = null;
            e3 = e10;
        } catch (Exception e11) {
            bufferedReader = null;
            e2 = e11;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                bufferedReader2.close();
            }
            throw th;
        }
        return iG;
    }

    public static void d(JSONObject jSONObject) throws Throwable {
        b();
        g();
        try {
            jSONObject.put("ptBa", f3983c);
            jSONObject.put("ptXo", f3984d);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getThermalInfoValue JSONException : " + e2.getMessage());
        }
        v0.b.a("SmartPhoneTag_ThermalMonitorHelper", "ThermalResult XoThermal : " + f3984d + ", BatteryThermal : " + f3983c);
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00d7: MOVE (r2 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:216), block:B:58:0x00d7 */
    private static String e(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        StringBuilder sb;
        String path;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                File[] fileArrF = f();
                if (fileArrF != null) {
                    int length = fileArrF.length;
                    int i2 = 0;
                    bufferedReader = null;
                    while (true) {
                        if (i2 >= length) {
                            path = null;
                            bufferedReader3 = bufferedReader;
                            break;
                        }
                        try {
                            File file = fileArrF[i2];
                            File file2 = new File(file.getPath() + "/type");
                            if (file2.exists()) {
                                BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                try {
                                    String line = bufferedReader4.readLine();
                                    if (line != null && line.equalsIgnoreCase(str)) {
                                        path = file.getPath();
                                        bufferedReader3 = bufferedReader4;
                                        break;
                                    }
                                    bufferedReader = bufferedReader4;
                                } catch (FileNotFoundException e2) {
                                    e = e2;
                                    bufferedReader = bufferedReader4;
                                    v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getThermalIndex" + e);
                                    if (bufferedReader == null) {
                                        return null;
                                    }
                                    try {
                                        bufferedReader.close();
                                        return null;
                                    } catch (IOException e3) {
                                        e = e3;
                                        sb = new StringBuilder();
                                        sb.append("getThermalIndex");
                                        sb.append(e);
                                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                                        return null;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    bufferedReader = bufferedReader4;
                                    v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getThermalIndex" + e);
                                    if (bufferedReader == null) {
                                        return null;
                                    }
                                    try {
                                        bufferedReader.close();
                                        return null;
                                    } catch (IOException e5) {
                                        e = e5;
                                        sb = new StringBuilder();
                                        sb.append("getThermalIndex");
                                        sb.append(e);
                                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                                        return null;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedReader3 = bufferedReader4;
                                    if (bufferedReader3 != null) {
                                        try {
                                            bufferedReader3.close();
                                        } catch (IOException e6) {
                                            v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getThermalIndex" + e6);
                                        }
                                    }
                                    throw th;
                                }
                            }
                            i2++;
                        } catch (FileNotFoundException e7) {
                            e = e7;
                        } catch (Exception e8) {
                            e = e8;
                        }
                    }
                } else {
                    path = null;
                }
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e9) {
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getThermalIndex" + e9);
                    }
                }
                return path;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader3 = bufferedReader2;
            }
        } catch (FileNotFoundException e10) {
            e = e10;
            bufferedReader = null;
        } catch (Exception e11) {
            e = e11;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static File[] f() {
        File file = new File("/sys/class/thermal/");
        if (file.exists()) {
            return file.listFiles(new a());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static int g() throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e2;
        FileNotFoundException e3;
        StringBuilder sb;
        if (f3982b == null) {
            f3982b = e("xo_therm");
        }
        if (f3982b == null) {
            f3982b = e("xo_therm_buf");
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                if (f3982b != null) {
                    File file = new File(f3982b + "/temp");
                    if (file.exists()) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                int i2 = Integer.parseInt(line);
                                f3984d = i2;
                                if (i2 > 1000) {
                                    f3984d = i2 / 1000;
                                }
                            }
                            bufferedReader2 = bufferedReader;
                        } catch (FileNotFoundException e4) {
                            e3 = e4;
                            v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getXoThermalTemp" + e3);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e5) {
                                    e = e5;
                                    sb = new StringBuilder();
                                    sb.append("getXoThermalTemp");
                                    sb.append(e);
                                    v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                                }
                            }
                        } catch (Exception e6) {
                            e2 = e6;
                            v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getXoThermalTemp" + e2);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e7) {
                                    e = e7;
                                    sb = new StringBuilder();
                                    sb.append("getXoThermalTemp");
                                    sb.append(e);
                                    v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                                }
                            }
                        }
                    }
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e8) {
                        e = e8;
                        sb = new StringBuilder();
                        sb.append("getXoThermalTemp");
                        sb.append(e);
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", sb.toString());
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e9) {
                        v0.b.c("SmartPhoneTag_ThermalMonitorHelper", "getXoThermalTemp" + e9);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            bufferedReader = null;
            e3 = e10;
        } catch (Exception e11) {
            bufferedReader = null;
            e2 = e11;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                bufferedReader2.close();
            }
            throw th;
        }
        return f3984d;
    }
}
