package p170U;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;
import p350o0.C10336f;

/* renamed from: U.K */
/* loaded from: classes3.dex */
public final class C4599K extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ float f17834n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f17835o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4599K(float f8, InterfaceC5122Z interfaceC5122Z) {
        super(1);
        this.f17834n = f8;
        this.f17835o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long j8 = ((C10336f) obj).f44147a;
        float m16555e = C10336f.m16555e(j8);
        float f8 = this.f17834n;
        float f9 = m16555e * f8;
        float m16552b = C10336f.m16552b(j8) * f8;
        InterfaceC5122Z interfaceC5122Z = this.f17835o;
        if (C10336f.m16555e(((C10336f) interfaceC5122Z.getValue()).f44147a) != f9 || C10336f.m16552b(((C10336f) interfaceC5122Z.getValue()).f44147a) != m16552b) {
            interfaceC5122Z.setValue(new C10336f(AbstractC10102f.m16043J(f9, m16552b)));
        }
        return C0900B.f3255a;
    }
}
