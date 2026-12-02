package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;
import p350o0.C10336f;
import p377r0.InterfaceC10742d;

/* renamed from: T.y0 */
/* loaded from: classes3.dex */
public final class C4450y0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ float f17190n;

    /* renamed from: o */
    public final /* synthetic */ long f17191o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4450y0(float f8, long j8) {
        super(1);
        this.f17190n = f8;
        this.f17191o = j8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        float f8 = this.f17190n;
        float f9 = 2;
        interfaceC10742d.mo2897Q(this.f17191o, AbstractC10102f.m16042I(0.0f, interfaceC10742d.mo627y(f8) / f9), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()), interfaceC10742d.mo627y(f8) / f9), interfaceC10742d.mo627y(f8), (r19 & 16) != 0 ? 0 : 0);
        return C0900B.f3255a;
    }
}
