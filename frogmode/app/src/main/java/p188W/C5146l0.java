package p188W;

import p093K6.InterfaceC2723j;
import p293h7.InterfaceC7631D;

/* renamed from: W.l0 */
/* loaded from: classes.dex */
public final class C5146l0 implements InterfaceC5122Z, InterfaceC7631D {

    /* renamed from: m */
    public final InterfaceC2723j f20695m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f20696n;

    public C5146l0(InterfaceC5122Z interfaceC5122Z, InterfaceC2723j interfaceC2723j) {
        this.f20695m = interfaceC2723j;
        this.f20696n = interfaceC5122Z;
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        return this.f20696n.getValue();
    }

    @Override // p293h7.InterfaceC7631D
    /* renamed from: l */
    public final InterfaceC2723j mo3532l() {
        return this.f20695m;
    }

    @Override // p188W.InterfaceC5122Z
    public final void setValue(Object obj) {
        this.f20696n.setValue(obj);
    }
}
