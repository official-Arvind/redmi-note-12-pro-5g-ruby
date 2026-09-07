package com.xiaomi.onetrack.util;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f2551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ d f2552d;

    g(d dVar, String str, String str2, String str3) {
        this.f2552d = dVar;
        this.f2549a = str;
        this.f2550b = str2;
        this.f2551c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            if (TextUtils.isEmpty(this.f2549a)) {
                return;
            }
            if (this.f2549a.contains("http://") || this.f2549a.contains("https://")) {
                str = this.f2549a + "/api/open/device/writeBack";
            } else {
                str = "https://" + this.f2549a + "/api/open/device/writeBack";
            }
            HashMap map = new HashMap();
            map.put("instanceId", p.a().b());
            map.put("imei", DeviceUtil.b(this.f2552d.f2544j));
            map.put("oaid", com.xiaomi.onetrack.util.oaid.a.a().a(this.f2552d.f2544j));
            map.put("projectId", this.f2550b);
            map.put("user", this.f2551c);
            String strB = com.xiaomi.onetrack.g.b.b(str, map, false);
            if (!TextUtils.isEmpty(strB) && !"".equals(strB)) {
                this.f2552d.b(strB);
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString("hint", "注册信息失败，请检查是网络环境是否在内网");
            messageObtain.setData(bundle);
            this.f2552d.f2545k.sendMessage(messageObtain);
        } catch (Exception e2) {
            q.b(d.f2535a, e2.getMessage());
        }
    }
}
