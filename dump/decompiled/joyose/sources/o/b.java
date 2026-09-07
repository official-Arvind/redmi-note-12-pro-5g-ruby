package o;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3430b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<Integer> f3434f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f3429a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3431c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<a> f3432d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3433e = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3435g = false;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<Integer> f3439d;

        /* JADX INFO: renamed from: o.b$a$a, reason: collision with other inner class name */
        public static class C0035a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f3440a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f3441b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f3442c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private List<Integer> f3443d;

            public a e() {
                return new a(this);
            }

            public C0035a f(List<Integer> list) {
                this.f3443d = list;
                return this;
            }

            public C0035a g(String str) {
                this.f3440a = str;
                return this;
            }

            public C0035a h(String str) {
                this.f3441b = str;
                return this;
            }

            public C0035a i(String str) {
                this.f3442c = str;
                return this;
            }
        }

        private a(C0035a c0035a) {
            this.f3436a = c0035a.f3440a;
            this.f3437b = c0035a.f3441b;
            this.f3438c = c0035a.f3442c;
            this.f3439d = c0035a.f3443d;
        }

        public List<Integer> a() {
            return this.f3439d;
        }

        public String b() {
            return this.f3436a;
        }

        public String c() {
            return this.f3437b;
        }

        public String d() {
            return this.f3438c;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder("EnhanceFeatureConfig{");
            sb.append("feature='");
            sb.append(this.f3436a);
            sb.append('\'');
            sb.append(", strategy='");
            sb.append(this.f3437b);
            sb.append('\'');
            String str2 = "";
            if (this.f3438c == null) {
                str = "";
            } else {
                str = ", supportMaxFps='" + this.f3438c;
            }
            sb.append(str);
            sb.append('\'');
            if (this.f3439d != null) {
                str2 = ", disableSceneList=" + this.f3439d;
            }
            sb.append(str2);
            sb.append('}');
            return sb.toString();
        }
    }

    public void a(a aVar) {
        this.f3432d.add(aVar);
    }

    public void b(String str) {
        this.f3429a.add(str);
    }

    public void c(int i2) {
        if (this.f3434f == null) {
            this.f3434f = new ArrayList();
        }
        this.f3434f.add(Integer.valueOf(i2));
    }

    public List<Integer> d(String str) {
        for (a aVar : this.f3432d) {
            if (aVar.b().equals(str)) {
                return aVar.a();
            }
        }
        return null;
    }

    public List<String> e() {
        return this.f3429a;
    }

    public int f() {
        return this.f3433e;
    }

    public boolean g() {
        return this.f3435g;
    }

    public String h(String str) {
        String strC = "NA";
        for (a aVar : this.f3432d) {
            if (aVar.b().equals(str)) {
                strC = aVar.c();
            }
        }
        return strC;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public List<String> i() {
        ArrayList arrayList = new ArrayList();
        Iterator<a> it = this.f3432d.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        return arrayList;
    }

    public String j(String str, String str2) {
        String str3 = "60";
        if (!e().contains(str)) {
            return "60";
        }
        for (a aVar : this.f3432d) {
            if (aVar.d() != null && (aVar.c().equals("AFME") || aVar.c().equals("XFI"))) {
                String[] strArrSplit = aVar.d().split("#");
                str3 = "MGAME".equals(str2) ? strArrSplit[0] : strArrSplit[1];
            }
        }
        return str3;
    }

    public boolean k(int i2) {
        List<Integer> list = this.f3434f;
        return list != null && list.contains(Integer.valueOf(i2));
    }

    public boolean l() {
        return this.f3431c;
    }

    public void m(boolean z2) {
        this.f3431c = z2;
    }

    public void n(int i2) {
        this.f3433e = i2;
    }

    public void o(boolean z2) {
        this.f3435g = z2;
    }

    public void p(String str) {
        this.f3430b = str;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("EnhanceConfig{");
        sb.append("gameList=");
        sb.append(Arrays.toString(this.f3429a.toArray()));
        if (this.f3430b == null) {
            str = "";
        } else {
            str = ", switchDefaultStatus='" + this.f3430b;
        }
        sb.append(str);
        sb.append('\'');
        sb.append(", specialUIMessageType='");
        sb.append(this.f3433e);
        sb.append('\'');
        sb.append(", supportVk='");
        sb.append(this.f3431c);
        sb.append('\'');
        sb.append(", enhanceFeatureConfigList=");
        sb.append(Arrays.toString(this.f3432d.toArray()));
        sb.append('}');
        return sb.toString();
    }
}
