package p263e4;

import android.os.Handler;
import java.util.concurrent.Executor;
import p247c4.C6507p;

/* renamed from: e4.a */
/* loaded from: classes.dex */
public final class ExecutorC6943a implements Executor {

    /* renamed from: m */
    public final /* synthetic */ C6507p f27807m;

    public ExecutorC6943a(C6507p c6507p) {
        this.f27807m = c6507p;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((Handler) this.f27807m.f26251c).post(runnable);
    }
}
