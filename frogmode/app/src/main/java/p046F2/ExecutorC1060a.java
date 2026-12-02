package p046F2;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p003A2.C0061c;

/* renamed from: F2.a */
/* loaded from: classes3.dex */
public final class ExecutorC1060a implements Executor {

    /* renamed from: m */
    public final /* synthetic */ ExecutorService f3739m;

    /* renamed from: n */
    public final /* synthetic */ C0061c f3740n;

    public ExecutorC1060a(ExecutorService executorService, C0061c c0061c) {
        this.f3739m = executorService;
        this.f3740n = c0061c;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f3739m.execute(runnable);
    }
}
