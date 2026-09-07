package com.xiaomi.onetrack.api;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.xiaomi.onetrack.util.DeviceUtil;

/* JADX INFO: loaded from: classes.dex */
class s implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f2125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2126b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2130f;

    s(m mVar) {
        this.f2125a = mVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f2125a.a(activity.getClass().getName(), this.f2127c == System.identityHashCode(activity) ? SystemClock.elapsedRealtime() - this.f2128d : 0L);
        if (com.xiaomi.onetrack.util.q.f2657a) {
            com.xiaomi.onetrack.util.q.a("OneTrackImp", "onActivityPaused:" + activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f2125a.e(this.f2130f);
        this.f2127c = System.identityHashCode(activity);
        this.f2128d = SystemClock.elapsedRealtime();
        this.f2125a.a(activity.getClass().getName(), this.f2129e);
        if (com.xiaomi.onetrack.util.q.f2657a) {
            com.xiaomi.onetrack.util.q.a("OneTrackImp", "onActivityResumed:" + activity.getLocalClassName() + " isAppStart:" + this.f2129e);
        }
        this.f2129e = false;
        this.f2125a.h();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.f2126b == 0) {
            this.f2125a.f2102b.a(1);
            this.f2129e = true;
            this.f2130f = false;
            DeviceUtil.a();
        } else {
            this.f2129e = false;
        }
        this.f2126b++;
        com.xiaomi.onetrack.util.q.a("OneTrackImp", "onActivityStarted: " + activity.getLocalClassName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i2 = this.f2126b - 1;
        this.f2126b = i2;
        if (i2 == 0) {
            this.f2125a.f2102b.a(2);
            this.f2125a.n();
            this.f2130f = true;
            this.f2129e = false;
        } else {
            this.f2130f = false;
        }
        this.f2125a.e(this.f2130f);
        com.xiaomi.onetrack.util.q.a("OneTrackImp", "onActivityStopped: " + activity.getLocalClassName());
    }
}
