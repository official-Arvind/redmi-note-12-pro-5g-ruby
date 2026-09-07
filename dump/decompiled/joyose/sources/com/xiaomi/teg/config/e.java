package com.xiaomi.teg.config;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
final class e extends BroadcastReceiver {
    e() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (com.xiaomi.teg.config.c.a.i()) {
            context.unregisterReceiver(CloudConfig.f2746g);
            CloudConfig.f2744e.sendEmptyMessage(1);
        }
    }
}
