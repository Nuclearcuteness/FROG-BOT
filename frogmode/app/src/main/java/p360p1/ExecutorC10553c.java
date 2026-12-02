package p360p1;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: p1.c */
/* loaded from: classes3.dex */
public final class ExecutorC10553c implements Executor {

    /* renamed from: m */
    public final /* synthetic */ int f44726m;

    /* renamed from: n */
    public final Handler f44727n;

    public /* synthetic */ ExecutorC10553c(Handler handler, int i8) {
        this.f44726m = i8;
        this.f44727n = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f44726m) {
            case 0:
                runnable.getClass();
                Handler handler = this.f44727n;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                runnable.getClass();
                Handler handler2 = this.f44727n;
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
        }
    }
}
