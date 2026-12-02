package p293h7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: h7.o0 */
/* loaded from: classes.dex */
public class C7698o0 extends C7716x0 {

    /* renamed from: o */
    public final boolean f31529o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7698o0(InterfaceC7692l0 interfaceC7692l0) {
        super(true);
        boolean z8 = true;
        m13340Y(interfaceC7692l0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7716x0.f31561n;
        InterfaceC7697o interfaceC7697o = (InterfaceC7697o) atomicReferenceFieldUpdater.get(this);
        C7699p c7699p = interfaceC7697o instanceof C7699p ? (C7699p) interfaceC7697o : null;
        if (c7699p != null) {
            C7716x0 m13317k = c7699p.m13317k();
            while (!m13317k.mo13315R()) {
                InterfaceC7697o interfaceC7697o2 = (InterfaceC7697o) atomicReferenceFieldUpdater.get(m13317k);
                C7699p c7699p2 = interfaceC7697o2 instanceof C7699p ? (C7699p) interfaceC7697o2 : null;
                if (c7699p2 != null) {
                    m13317k = c7699p2.m13317k();
                }
            }
            this.f31529o = z8;
        }
        z8 = false;
        this.f31529o = z8;
    }

    @Override // p293h7.C7716x0
    /* renamed from: R */
    public final boolean mo13315R() {
        return this.f31529o;
    }

    @Override // p293h7.C7716x0
    /* renamed from: T */
    public final boolean mo13316T() {
        return true;
    }
}
