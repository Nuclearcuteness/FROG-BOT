package p189W0;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* renamed from: W0.G */
/* loaded from: classes.dex */
public final /* synthetic */ class ExecutorC5181G implements Executor {

    /* renamed from: m */
    public final /* synthetic */ Choreographer f20893m;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f20893m.postFrameCallback(new ChoreographerFrameCallbackC5182H(runnable, 0));
    }
}
