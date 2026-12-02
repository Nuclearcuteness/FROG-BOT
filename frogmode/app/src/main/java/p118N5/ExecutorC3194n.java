package p118N5;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p037E2.RunnableC0732n;
import p220Z5.HandlerC5847e;

/* renamed from: N5.n */
/* loaded from: classes3.dex */
public final /* synthetic */ class ExecutorC3194n implements Executor {

    /* renamed from: m */
    public final /* synthetic */ int f11532m;

    /* renamed from: n */
    public final Object f11533n;

    public /* synthetic */ ExecutorC3194n(int i8, Object obj) {
        this.f11532m = i8;
        this.f11533n = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f11532m) {
            case 0:
                ((HandlerC5847e) this.f11533n).post(runnable);
                break;
            case 1:
                ((HandlerC5847e) this.f11533n).post(runnable);
                break;
            default:
                ((ExecutorService) this.f11533n).execute(new RunnableC0732n(19, runnable));
                break;
        }
    }

    public ExecutorC3194n() {
        this.f11532m = 1;
        HandlerC5847e handlerC5847e = new HandlerC5847e(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f11533n = handlerC5847e;
    }
}
