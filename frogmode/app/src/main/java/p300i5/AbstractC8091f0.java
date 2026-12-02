package p300i5;

import android.media.MediaCodec;
import android.os.Build;
import android.os.LocaleList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import p339m6.C10169I;
import p339m6.ScheduledExecutorServiceC10172L;

/* renamed from: i5.f0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC8091f0 {
    /* renamed from: b */
    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern m13737b(int i8, int i9) {
        return new MediaCodec.CryptoInfo.Pattern(i8, i9);
    }

    /* renamed from: e */
    public static /* bridge */ /* synthetic */ LocaleList m13740e(Object obj) {
        return (LocaleList) obj;
    }

    /* renamed from: h */
    public static /* synthetic */ void m13743h() {
    }

    /* renamed from: n */
    public static void m13749n(C10169I c10169i) {
        ExecutorService executorService;
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || c10169i != ForkJoinPool.commonPool()) && !(isTerminated = (executorService = c10169i.f43509m).isTerminated())) {
            c10169i.shutdown();
            boolean z8 = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z8) {
                        c10169i.shutdownNow();
                        z8 = true;
                    }
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: o */
    public static void m13750o(ScheduledExecutorServiceC10172L scheduledExecutorServiceC10172L) {
        ExecutorService executorService;
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || scheduledExecutorServiceC10172L != ForkJoinPool.commonPool()) && !(isTerminated = (executorService = scheduledExecutorServiceC10172L.f43509m).isTerminated())) {
            scheduledExecutorServiceC10172L.shutdown();
            boolean z8 = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z8) {
                        scheduledExecutorServiceC10172L.shutdownNow();
                        z8 = true;
                    }
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
