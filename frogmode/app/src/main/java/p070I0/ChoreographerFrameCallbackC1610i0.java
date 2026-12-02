package p070I0;

import android.view.Choreographer;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.C7691l;

/* renamed from: I0.i0 */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC1610i0 implements Choreographer.FrameCallback {

    /* renamed from: m */
    public final /* synthetic */ C7691l f5650m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f5651n;

    public ChoreographerFrameCallbackC1610i0(C7691l c7691l, C1613j0 c1613j0, InterfaceC5042c interfaceC5042c) {
        this.f5650m = c7691l;
        this.f5651n = interfaceC5042c;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j8) {
        Object m7903z;
        try {
            m7903z = this.f5651n.mo350c(Long.valueOf(j8));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        this.f5650m.mo623k(m7903z);
    }
}
