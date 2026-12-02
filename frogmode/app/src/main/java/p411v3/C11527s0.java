package p411v3;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import p199X1.AbstractC5617G;
import p199X1.ThreadFactoryC5616F;
import p396t3.C11053Y0;

/* renamed from: v3.s0 */
/* loaded from: classes3.dex */
public final class C11527s0 {

    /* renamed from: a */
    public final long f49091a;

    /* renamed from: b */
    public final C11053Y0 f49092b;

    /* renamed from: c */
    public final ScheduledExecutorService f49093c;

    /* renamed from: d */
    public ScheduledFuture f49094d;

    public C11527s0(long j8, C11053Y0 c11053y0) {
        this.f49091a = j8;
        this.f49092b = c11053y0;
        String str = AbstractC5617G.f22445a;
        this.f49093c = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC5616F("WatchdogTimer", 0));
    }
}
