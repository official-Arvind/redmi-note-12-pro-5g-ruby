package i;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import p0.s;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f3003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f3004f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f3006b = new HandlerC0029a(y0.a.a().getLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f3007c = new ArrayList(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap<String, Integer> f3008d = new HashMap<>(0);

    /* JADX INFO: renamed from: i.a$a, reason: collision with other inner class name */
    class HandlerC0029a extends Handler {
        public HandlerC0029a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            a.this.d((String) message.obj, message.arg1);
        }
    }

    private a(Context context) {
        this.f3005a = context;
    }

    public static a b(Context context) {
        if (f3003e == null) {
            synchronized (f3004f) {
                if (f3003e == null) {
                    f3003e = new a(context);
                }
            }
        }
        return f3003e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str, int i2) {
        b.a("CommonVrsController", "send commonvrs broadcast switch: " + i2);
        Intent intent = new Intent("action_force_invalidate");
        intent.setPackage(str);
        intent.putExtra("vrs_switch", i2);
        this.f3005a.sendBroadcast(intent);
    }

    public void c(int i2, String str) {
        if (i2 == 2 && str != null) {
            String[] strArrSplit = str.split("#");
            if (strArrSplit.length >= 2) {
                String str2 = strArrSplit[0];
                int iIntValue = -1;
                try {
                    iIntValue = Integer.valueOf(strArrSplit[1].trim()).intValue();
                } catch (NumberFormatException e2) {
                    b.c("CommonVrsController", "parse vrsSwitch error: " + e2.getMessage());
                    e2.printStackTrace();
                }
                b.a("CommonVrsController", "window changed, app is: " + str2 + " and vrsSwitch is: " + iIntValue);
                if (this.f3007c.contains(str2)) {
                    s.w(this.f3005a).A(str2, iIntValue);
                    int iIntValue2 = this.f3008d.getOrDefault(str2, 0).intValue();
                    this.f3008d.put(str2, Integer.valueOf(iIntValue));
                    if (iIntValue != iIntValue2) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1;
                        messageObtain.obj = str2;
                        messageObtain.arg1 = iIntValue;
                        this.f3006b.sendMessage(messageObtain);
                    }
                }
            }
        }
    }

    public void e(String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f3007c.clear();
            this.f3008d.clear();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.f3007c.add(jSONArray.getString(i2));
            }
            b.a("CommonVrsController", "updateCommonVrsApps: " + this.f3007c.toString());
        } catch (Exception e2) {
            b.c("CommonVrsController", "updateCommonVrsApps error: " + e2.getMessage());
            e2.printStackTrace();
        }
    }
}
