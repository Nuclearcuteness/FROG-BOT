package p418w2;

import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.media3.exoplayer.scheduler.PlatformScheduler$PlatformSchedulerService;
import com.anilili.playback.EpisodeDownloadService;

/* renamed from: w2.b */
/* loaded from: classes3.dex */
public final class C11722b {

    /* renamed from: d */
    public static final int f49586d;

    /* renamed from: a */
    public final int f49587a;

    /* renamed from: b */
    public final ComponentName f49588b;

    /* renamed from: c */
    public final JobScheduler f49589c;

    static {
        f49586d = (Build.VERSION.SDK_INT >= 26 ? 16 : 0) | 15;
    }

    public C11722b(EpisodeDownloadService episodeDownloadService) {
        Context applicationContext = episodeDownloadService.getApplicationContext();
        this.f49587a = 7202;
        this.f49588b = new ComponentName(applicationContext, (Class<?>) PlatformScheduler$PlatformSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) applicationContext.getSystemService("jobscheduler");
        jobScheduler.getClass();
        this.f49589c = jobScheduler;
    }
}
