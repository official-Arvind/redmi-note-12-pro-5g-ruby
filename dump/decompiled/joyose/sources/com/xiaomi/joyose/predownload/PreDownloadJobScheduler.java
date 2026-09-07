package com.xiaomi.joyose.predownload;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import com.xiaomi.joyose.utils.Utils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PreDownloadJobScheduler extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1125a = PreDownloadJobScheduler.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f1126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HandlerThread f1127c;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                PreDownloadManager.x(PreDownloadJobScheduler.this.getApplicationContext()).N();
            }
        }
    }

    public static void a(Context context, int i2) {
        v0.b.d(f1125a, "cancelSchedule jobID: " + i2);
        ((JobScheduler) context.getSystemService("jobscheduler")).cancel(i2);
    }

    public static void b(Context context) {
        a(context, 17493102);
    }

    public static boolean c(Context context, int i2) {
        List<JobInfo> allPendingJobs = ((JobScheduler) context.getSystemService("jobscheduler")).getAllPendingJobs();
        if (allPendingJobs == null) {
            return false;
        }
        Iterator<JobInfo> it = allPendingJobs.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == i2) {
                v0.b.d(f1125a, "exist Job, jobID: " + i2);
                return true;
            }
        }
        v0.b.d(f1125a, "no exist Job, jobID: " + i2);
        return false;
    }

    public static boolean d(Context context) {
        return c(context, 17493102);
    }

    public static void e(Context context, long j2) {
        f(context, j2, 17493102);
    }

    public static void f(Context context, long j2, int i2) {
        if (Utils.f1642p) {
            j2 = 14400000;
        }
        String str = f1125a;
        v0.b.d(str, "set preDownload intervalAtMills：" + j2 + ",jobID：" + i2);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        JobInfo.Builder builder = new JobInfo.Builder(i2, new ComponentName(context.getPackageName(), PreDownloadJobScheduler.class.getName()));
        builder.setRequiredNetworkType(2);
        builder.setRequiresDeviceIdle(true);
        builder.setRequiresCharging(true);
        builder.setPeriodic(j2);
        builder.setPersisted(true);
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setRequiresBatteryNotLow(true);
            builder.setRequiresStorageNotLow(true);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putLong("startTime", System.currentTimeMillis());
        builder.setExtras(persistableBundle);
        if (jobScheduler == null || jobScheduler.schedule(builder.build()) == 1) {
            return;
        }
        v0.b.c(str, "set preDownload job failed,jobId: " + i2 + ", intervalAtMills: " + j2);
        v0.b.f(str, "set preDownload job failed,jobId: " + i2 + ", intervalAtMills: " + j2);
    }

    private void g() {
        String str = f1125a;
        v0.b.a(str, "startPreDownloadJobThread");
        HandlerThread handlerThread = f1127c;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.d(str, "PreDownload job is alive");
            return;
        }
        if (f1127c == null) {
            HandlerThread handlerThread2 = new HandlerThread("PreDownloadJobThread");
            f1127c = handlerThread2;
            handlerThread2.start();
        }
        if (f1126b == null) {
            f1126b = new a(f1127c.getLooper());
        }
        f1126b.sendEmptyMessage(1);
    }

    public static void h() {
        v0.b.a(f1125a, "stopPreDownloadJobThread");
        if (f1127c != null) {
            if (f1126b.hasMessages(1)) {
                f1126b.removeMessages(1);
            }
            f1126b = null;
            HandlerThread handlerThread = f1127c;
            if (handlerThread == null || !handlerThread.isAlive()) {
                return;
            }
            f1127c.quit();
            f1127c = null;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        v0.b.d(f1125a, "start preDownload job");
        if (!PreDownloadManager.x(getApplicationContext()).u().booleanValue()) {
            return false;
        }
        g();
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        v0.b.a(f1125a, "stop preDownload, JobID: " + jobParameters.getJobId());
        return true;
    }
}
