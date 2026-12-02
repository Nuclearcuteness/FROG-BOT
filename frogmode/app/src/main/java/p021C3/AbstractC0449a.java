package p021C3;

import android.app.job.JobInfo;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.os.storage.StorageVolume;
import android.text.style.LocaleSpan;
import com.google.android.gms.internal.cast.C6635Q1;
import com.google.android.gms.internal.cast.ScheduledExecutorServiceC6650U1;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* renamed from: C3.a */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0449a {
    /* renamed from: B */
    public static void m1099B(C6635Q1 c6635q1) {
        ExecutorService executorService;
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || c6635q1 != ForkJoinPool.commonPool()) && !(isTerminated = (executorService = c6635q1.f26874m).isTerminated())) {
            c6635q1.shutdown();
            boolean z8 = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z8) {
                        c6635q1.shutdownNow();
                        z8 = true;
                    }
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: C */
    public static void m1100C(ScheduledExecutorServiceC6650U1 scheduledExecutorServiceC6650U1) {
        ExecutorService executorService;
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || scheduledExecutorServiceC6650U1 != ForkJoinPool.commonPool()) && !(isTerminated = (executorService = scheduledExecutorServiceC6650U1.f26874m).isTerminated())) {
            scheduledExecutorServiceC6650U1.shutdown();
            boolean z8 = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z8) {
                        scheduledExecutorServiceC6650U1.shutdownNow();
                        z8 = true;
                    }
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ JobInfo.TriggerContentUri m1103b(Uri uri, int i8) {
        return new JobInfo.TriggerContentUri(uri, i8);
    }

    /* renamed from: e */
    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern m1106e() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    /* renamed from: f */
    public static /* synthetic */ LocaleList m1107f(Locale[] localeArr) {
        return new LocaleList(localeArr);
    }

    /* renamed from: h */
    public static /* bridge */ /* synthetic */ StorageVolume m1109h(Object obj) {
        return (StorageVolume) obj;
    }

    /* renamed from: i */
    public static /* synthetic */ LocaleSpan m1110i(LocaleList localeList) {
        return new LocaleSpan(localeList);
    }

    /* renamed from: r */
    public static /* synthetic */ void m1119r() {
    }
}
