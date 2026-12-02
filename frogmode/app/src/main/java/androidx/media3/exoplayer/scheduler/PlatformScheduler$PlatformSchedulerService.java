package androidx.media3.exoplayer.scheduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import p159S4.AbstractC4069E1;
import p199X1.AbstractC5617G;
import p418w2.C11723c;

/* loaded from: classes3.dex */
public final class PlatformScheduler$PlatformSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        PersistableBundle extras = jobParameters.getExtras();
        int m18937a = new C11723c(extras.getInt("requirements")).m18937a(this);
        if (m18937a != 0) {
            AbstractC4069E1.m7235u("Requirements not met: ", m18937a, "PlatformScheduler");
            jobFinished(jobParameters, true);
            return false;
        }
        String string = extras.getString("service_action");
        string.getClass();
        String string2 = extras.getString("service_package");
        string2.getClass();
        Intent intent = new Intent(string).setPackage(string2);
        String str = AbstractC5617G.f22445a;
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(intent);
            return false;
        }
        startService(intent);
        return false;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
