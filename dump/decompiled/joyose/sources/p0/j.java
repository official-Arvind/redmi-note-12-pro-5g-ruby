package p0;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.utils.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static j f3663g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3664a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b0 f3667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.xiaomi.joyose.smartop.gamebooster.control.g f3668e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SimpleDateFormat f3665b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f3666c = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List<a> f3669f = new ArrayList();

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<Integer> f3670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<Long> f3671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<Float> f3672c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<String> f3673d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<Long> f3674e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f3675f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f3676g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f3677h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Boolean f3678i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private TreeMap<Long, String> f3679j;

        private a(String str) {
            this.f3679j = new TreeMap<>();
            this.f3670a = new ArrayList();
            this.f3671b = new ArrayList();
            this.f3672c = new ArrayList();
            this.f3673d = new ArrayList();
            this.f3674e = new ArrayList();
            this.f3677h = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(int i2, float f2) {
            this.f3670a.add(Integer.valueOf(i2));
            this.f3672c.add(Float.valueOf(f2));
            this.f3671b.add(Long.valueOf(System.currentTimeMillis()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(String str) {
            this.f3673d.add(str);
            this.f3674e.add(Long.valueOf(System.currentTimeMillis()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n() {
            for (int i2 = 0; i2 < this.f3670a.size(); i2++) {
                this.f3679j.put(this.f3671b.get(i2), this.f3670a.get(i2).toString() + " " + this.f3672c.get(i2).toString());
            }
            for (int i3 = 0; i3 < this.f3673d.size(); i3++) {
                this.f3679j.put(this.f3674e.get(i3), this.f3673d.get(i3));
            }
        }
    }

    private j(Context context) {
        this.f3664a = context;
        this.f3667d = b0.r2(context);
        this.f3668e = com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3664a);
    }

    public static j e(Context context) {
        if (f3663g == null) {
            f3663g = new j(context);
        }
        return f3663g;
    }

    private Boolean f(String str) {
        return Boolean.valueOf(this.f3667d.x3() && this.f3667d.L3().contains(str) && this.f3668e.B.equals("SPEEDON"));
    }

    public void a(int i2, float f2) {
        a aVar = this.f3666c;
        if (aVar != null) {
            aVar.l(i2, f2);
        }
    }

    public void b(String str) {
        a aVar = this.f3666c;
        if (aVar != null) {
            aVar.m(str);
        }
    }

    public void c(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("============dump GameDynamicFPSInfo begin============");
        for (int i2 = 0; i2 < this.f3669f.size(); i2++) {
            printWriter.println("game is " + this.f3669f.get(i2).f3677h + "(" + this.f3665b.format(Long.valueOf(this.f3669f.get(i2).f3675f)) + " to " + this.f3665b.format(Long.valueOf(this.f3669f.get(i2).f3676g)) + ")");
            StringBuilder sb = new StringBuilder();
            sb.append("speed mode status is ");
            sb.append(this.f3669f.get(i2).f3678i);
            printWriter.println(sb.toString());
            for (Map.Entry entry : this.f3669f.get(i2).f3679j.entrySet()) {
                printWriter.println(this.f3665b.format(entry.getKey()) + " " + ((String) entry.getValue()));
            }
        }
        printWriter.println("============dump GameDynamicFPSInfo end============");
    }

    public void d() {
        a aVar = this.f3666c;
        if (aVar != null) {
            aVar.f3678i = f(aVar.f3677h);
            this.f3666c.f3676g = System.currentTimeMillis();
            this.f3666c.n();
            if (this.f3666c.f3676g - this.f3666c.f3675f > 60000) {
                if (this.f3669f.size() >= 3) {
                    this.f3669f.remove(0);
                }
                this.f3669f.add(this.f3666c);
            }
            v0.b.a("SmartPhoneTag_GameDynamicFPSMonitor", "game end time is " + this.f3665b.format(Long.valueOf(this.f3666c.f3676g)));
            this.f3666c = null;
        }
    }

    public void g(String str) {
        a aVar = new a(str);
        this.f3666c = aVar;
        aVar.f3675f = System.currentTimeMillis();
        this.f3666c.m(z.p(this.f3664a).q());
        v0.b.a("SmartPhoneTag_GameDynamicFPSMonitor", "game begin time is " + this.f3665b.format(Long.valueOf(this.f3666c.f3675f)));
    }
}
