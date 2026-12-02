package p189W0;

import android.view.Choreographer;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: W0.H */
/* loaded from: classes3.dex */
public final /* synthetic */ class ChoreographerFrameCallbackC5182H implements Choreographer.FrameCallback {

    /* renamed from: m */
    public final /* synthetic */ int f20894m;

    /* renamed from: n */
    public final /* synthetic */ Runnable f20895n;

    public /* synthetic */ ChoreographerFrameCallbackC5182H(Runnable runnable, int i8) {
        this.f20894m = i8;
        this.f20895n = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j8) {
        Runnable runnable = this.f20895n;
        switch (this.f20894m) {
            case 0:
                runnable.run();
                break;
            default:
                C10363e c10363e = AbstractC7655P.f31475a;
                ((C7691l) runnable).m13301F(AbstractC10217o.f43607a, Long.valueOf(j8));
                break;
        }
    }
}
