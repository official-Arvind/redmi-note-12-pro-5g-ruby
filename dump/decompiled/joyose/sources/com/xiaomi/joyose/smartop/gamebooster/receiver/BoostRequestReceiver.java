package com.xiaomi.joyose.smartop.gamebooster.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import v0.b;
import z.k;

/* JADX INFO: loaded from: classes.dex */
public class BoostRequestReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1507b = "SmartPhoneTag_" + BoostRequestReceiver.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f1508c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f1509d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f1510a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str = f1507b;
        b.a(str, "onReceive " + intent.getAction());
        if (this.f1510a == null) {
            this.f1510a = k.j(context);
        }
        String action = intent.getAction();
        if (action.equalsIgnoreCase("joyo_mtk_perfLockAcquire")) {
            b.a(str, "onReceive ACTION_MTK_PERF_LOCK_ACQUIRE");
            if (f1509d) {
                b.a(str, "onReceive mIsPerflocked == true, won't acquire");
            } else {
                String stringExtra = intent.getStringExtra("cmd");
                if (TextUtils.isEmpty(stringExtra)) {
                    b.d(str, "onReceive action acquire cmd is empty, return");
                } else {
                    b.a(str, "onReceive mIsPerflocked == false cmd:" + stringExtra);
                    this.f1510a.k(1, stringExtra);
                    f1509d = true;
                }
            }
        }
        if (action.equalsIgnoreCase("joyo_mtk_perfLockReleaseHandler")) {
            b.a(str, "onReceive ACTION_MTK_PERF_LOCK_RELEASE_HANDLER");
            if (f1509d) {
                this.f1510a.k(2, Integer.valueOf(f1508c));
                f1509d = false;
            } else {
                b.a(str, "onReceive mIsPerflocked == false, won't release");
            }
        }
        b.a(str, "onReceive done mIsPerflocked:" + f1509d);
    }
}
