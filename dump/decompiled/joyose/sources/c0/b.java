package c0;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f85a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SparseIntArray f86b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f87c = {"migt_freq", "migt_ms", "boost_policy", "fps_variance_ratio", "super_task_max_num", "migt_ceiling_freq"};

    public b(String str, String str2, String str3) {
        this.f85a = new String[]{str, str2, "-1", "-1", "-1", "-1"};
        e(str3);
    }

    private void a(String str, String[] strArr) throws Throwable {
        com.xiaomi.joyose.utils.j.l(str, strArr, false);
    }

    private void e(String str) {
        String str2;
        this.f86b = new SparseIntArray();
        for (String str3 : str.split(" ")) {
            String[] strArrSplit = str3.split(":");
            if (strArrSplit.length == 2 && (str2 = strArrSplit[0]) != null && strArrSplit[1] != null) {
                this.f86b.put(Integer.parseInt(str2), Integer.parseInt(strArrSplit[1]));
            }
        }
    }

    public void b() throws Throwable {
        for (int i2 = 0; i2 < 6; i2++) {
            if (!this.f85a[i2].equals("-1")) {
                a("/sys/module/migt/parameters/" + this.f87c[i2], new String[]{this.f85a[i2]});
            }
        }
    }

    public void c() throws Throwable {
        if (this.f85a[2].equals("-1")) {
            return;
        }
        a("/sys/module/migt/parameters/" + this.f87c[2], new String[]{"0"});
    }

    public int d(int i2) {
        if (i2 < 0) {
            return -1;
        }
        return this.f86b.get(i2, -1);
    }

    public b(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        String[] strArr = new String[6];
        this.f85a = strArr;
        strArr[0] = str;
        strArr[1] = str2;
        e(str3);
        String[] strArr2 = this.f85a;
        strArr2[2] = str4;
        strArr2[3] = str5;
        strArr2[4] = str6;
        strArr2[5] = str7;
    }
}
