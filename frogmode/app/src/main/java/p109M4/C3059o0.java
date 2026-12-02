package p109M4;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p028D1.RunnableC0544p;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p174U3.AbstractC4759u;

/* renamed from: M4.o0 */
/* loaded from: classes.dex */
public final class C3059o0 {

    /* renamed from: c */
    public static volatile Handler f11025c;

    /* renamed from: d */
    public static volatile long f11026d;

    /* renamed from: e */
    public static volatile long f11027e;

    /* renamed from: g */
    public static volatile Context f11029g;

    /* renamed from: a */
    public static final AtomicBoolean f11023a = new AtomicBoolean(false);

    /* renamed from: b */
    public static final AtomicInteger f11024b = new AtomicInteger(0);

    /* renamed from: f */
    public static final RunnableC0544p f11028f = new RunnableC0544p(1);

    /* renamed from: a */
    public static final void m5421a(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long elapsedCpuTime = Process.getElapsedCpuTime();
        long j8 = elapsedRealtime - f11026d;
        if (j8 < 1) {
            j8 = 1;
        }
        long j9 = elapsedCpuTime - f11027e;
        if (j9 < 0) {
            j9 = 0;
        }
        f11026d = elapsedRealtime;
        f11027e = elapsedCpuTime;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            try {
                activityManager.getMemoryInfo(memoryInfo);
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.totalMemory() - runtime.freeMemory();
        Object systemService2 = context.getSystemService("power");
        PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
        ActivityManager activityManager2 = activityManager;
        long j10 = 1024;
        C3057n0.m5402f(C3057n0.f11008a, "performance", "process.sample", AbstractC1125G.m2226e0(new C0911j("pssKb", Long.valueOf(Debug.getPss())), new C0911j("nativeHeapKb", Long.valueOf(Debug.getNativeHeapAllocatedSize() / j10)), new C0911j("javaHeapUsedKb", Long.valueOf(freeMemory / j10)), new C0911j("javaHeapMaxKb", Long.valueOf(runtime.maxMemory() / j10)), new C0911j("systemAvailableKb", Long.valueOf(memoryInfo.availMem / j10)), new C0911j("systemLowMemory", Boolean.valueOf(memoryInfo.lowMemory)), new C0911j("memoryClassMb", Integer.valueOf(activityManager2 != null ? activityManager2.getMemoryClass() : -1)), new C0911j("lowRamDevice", Boolean.valueOf(activityManager2 != null ? activityManager2.isLowRamDevice() : false)), new C0911j("processCpuPercent", Double.valueOf((j9 * 100.0d) / j8)), new C0911j("activeThreadsApprox", Integer.valueOf(Thread.activeCount())), new C0911j("thermalStatus", Integer.valueOf((Build.VERSION.SDK_INT < 29 || powerManager == null) ? -1 : powerManager.getCurrentThermalStatus()))), 8);
    }
}
