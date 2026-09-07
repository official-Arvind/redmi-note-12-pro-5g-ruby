package com.xiaomi.joyose.cloud;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.teg.config.CloudConfig;
import e.e;
import e.f;
import e.h;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public class CloudServerReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static h f1013a;

    private static void a(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("config", 0).edit();
        editorEdit.putString("server_name", str);
        editorEdit.apply();
        int iC = e.f(context).c();
        String str2 = "Unknown error";
        if (iC == 0) {
            str2 = "Updated successfully";
        } else if (iC == 1) {
            str2 = "Allow this app to connect to the internet in Security.";
        } else if (iC == 2) {
            str2 = "Not connected to Wi-Fi";
        }
        b.d("CloudServerReceiver", "switchServer result: " + str2);
    }

    private static void b(Context context) {
        if (Utils.z()) {
            if (f1013a == null) {
                f1013a = new h(context);
            }
            f1013a.c("booster_config");
            f1013a.c("common_config");
            f fVarK = f.k(context);
            if (fVarK != null) {
                fVarK.u();
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        b.a("CloudServerReceiver", "onReceive: " + intent.getAction());
        String action = intent.getAction();
        if ("update_profile".equals(action)) {
            b.d("CloudServerReceiver", "receive update profile cmd");
            String stringExtra = intent.getStringExtra("profile_server");
            if (stringExtra == null || stringExtra.isEmpty()) {
                a(context, "official");
                return;
            } else {
                a(context, stringExtra);
                return;
            }
        }
        if ("profile_local".equals(action)) {
            b(context);
            return;
        }
        if ("update_miui_cloud_profile".equals(action)) {
            f fVarK = f.k(context);
            if (fVarK == null) {
                b.c("CloudServerReceiver", "no joyoseCloudControlManager3");
                return;
            }
            CloudConfig.init(context);
            boolean zEquals = "staging".equals(intent.getStringExtra("profile_server"));
            x.n(context, "use_miui_staging_cloud_server", zEquals);
            CloudConfig.setStagingModeEnabled(zEquals);
            boolean zV = Utils.v(context);
            boolean z2 = false;
            boolean zBooleanValue = y0.f.c("persist.sys.sc_allow_conn", false).booleanValue();
            if (zV && zBooleanValue) {
                z2 = true;
            }
            fVarK.w(z2);
            b.d("CloudServerReceiver", "force update miui cloud profile, stagingModeEnabled: " + zEquals + ", deviceProvisioned: " + zV + ", scAllowConn: " + zBooleanValue);
            CloudConfig.updateData();
        }
    }
}
