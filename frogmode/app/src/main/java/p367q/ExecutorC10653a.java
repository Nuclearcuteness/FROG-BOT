package p367q;

import java.util.concurrent.Executor;

/* renamed from: q.a */
/* loaded from: classes.dex */
public final /* synthetic */ class ExecutorC10653a implements Executor {

    /* renamed from: m */
    public final /* synthetic */ int f45399m;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f45399m) {
            case 0:
                C10654b.m17147y0().f45402a.f45405b.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
