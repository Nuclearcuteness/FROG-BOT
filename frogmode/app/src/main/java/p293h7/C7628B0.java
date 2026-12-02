package p293h7;

import java.util.concurrent.CancellationException;
import p093K6.AbstractC2714a;
import p111M6.AbstractC3097c;
import p186V6.InterfaceC5042c;
import p273f5.C7200F0;

/* renamed from: h7.B0 */
/* loaded from: classes3.dex */
public final class C7628B0 extends AbstractC2714a implements InterfaceC7692l0 {

    /* renamed from: n */
    public static final C7628B0 f31440n = new C7628B0(C7625A.f31439n);

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: B */
    public final CancellationException mo13200B() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: F */
    public final Object mo13201F(AbstractC3097c abstractC3097c) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: b */
    public final boolean mo13202b() {
        return true;
    }

    @Override // p293h7.InterfaceC7692l0
    public final InterfaceC7692l0 getParent() {
        return null;
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: i */
    public final InterfaceC7697o mo13204i(C7716x0 c7716x0) {
        return C7630C0.f31442m;
    }

    @Override // p293h7.InterfaceC7692l0
    public final boolean isCancelled() {
        return false;
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: q */
    public final InterfaceC7660S mo13205q(InterfaceC5042c interfaceC5042c) {
        return C7630C0.f31442m;
    }

    @Override // p293h7.InterfaceC7692l0
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: u */
    public final InterfaceC7660S mo13206u(boolean z8, boolean z9, C7200F0 c7200f0) {
        return C7630C0.f31442m;
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: c */
    public final void mo13203c(CancellationException cancellationException) {
    }
}
