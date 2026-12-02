package p055G2;

import android.os.Handler;
import java.util.concurrent.Executor;
import p199X1.AbstractC5617G;
import p199X1.C5614D;
import p396t3.C11008B0;
import p396t3.C11096n0;
import p396t3.C11125x;
import p436y3.HandlerC12109u;

/* renamed from: G2.r */
/* loaded from: classes3.dex */
public final /* synthetic */ class ExecutorC1233r implements Executor {

    /* renamed from: m */
    public final /* synthetic */ int f4276m;

    /* renamed from: n */
    public final /* synthetic */ Object f4277n;

    public /* synthetic */ ExecutorC1233r(int i8, Object obj) {
        this.f4276m = i8;
        this.f4277n = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f4276m) {
            case 0:
                ((C5614D) this.f4277n).m9245f(runnable);
                break;
            case 1:
                ((Handler) this.f4277n).post(runnable);
                break;
            case 2:
                AbstractC5617G.m9285b0(((C11125x) this.f4277n).f47369t, runnable);
                break;
            case 3:
                AbstractC5617G.m9285b0(((C11096n0) this.f4277n).f47235p, runnable);
                break;
            case 4:
                AbstractC5617G.m9285b0(((C11008B0) this.f4277n).f46799l, runnable);
                break;
            default:
                ((HandlerC12109u) this.f4277n).post(runnable);
                break;
        }
    }
}
