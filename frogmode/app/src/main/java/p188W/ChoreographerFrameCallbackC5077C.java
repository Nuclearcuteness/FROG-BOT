package p188W;

import android.view.Choreographer;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.C7691l;

/* renamed from: W.C */
/* loaded from: classes3.dex */
public final class ChoreographerFrameCallbackC5077C implements Choreographer.FrameCallback {

    /* renamed from: m */
    public final /* synthetic */ C7691l f20517m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f20518n;

    public ChoreographerFrameCallbackC5077C(InterfaceC5042c interfaceC5042c, C7691l c7691l) {
        this.f20517m = c7691l;
        this.f20518n = interfaceC5042c;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j8) {
        Object m7903z;
        C5079D c5079d = C5079D.f20533m;
        try {
            m7903z = this.f20518n.mo350c(Long.valueOf(j8));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        this.f20517m.mo623k(m7903z);
    }
}
