package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p377r0.InterfaceC10742d;

/* renamed from: T.Z1 */
/* loaded from: classes3.dex */
public final class C4327Z1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ long f16459n;

    /* renamed from: o */
    public final /* synthetic */ int f16460o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4327Z1(int i8, long j8) {
        super(1);
        this.f16459n = j8;
        this.f16460o = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        float min = Math.min(interfaceC10742d.mo627y(AbstractC4299S1.f16293e), C10336f.m16552b(interfaceC10742d.mo2902c()));
        float m16552b = (C10336f.m16552b(interfaceC10742d.mo2902c()) - min) / 2;
        long j8 = this.f16459n;
        if (this.f16460o == 1) {
            float f8 = min / 2.0f;
            AbstractC10303E.m16451e(interfaceC10742d, j8, f8, AbstractC10102f.m16042I((C10336f.m16555e(interfaceC10742d.mo2902c()) - f8) - m16552b, C10336f.m16552b(interfaceC10742d.mo2902c()) / 2.0f), null, 120);
        } else {
            AbstractC10303E.m16458l(interfaceC10742d, j8, AbstractC10102f.m16042I((C10336f.m16555e(interfaceC10742d.mo2902c()) - min) - m16552b, (C10336f.m16552b(interfaceC10742d.mo2902c()) - min) / 2.0f), AbstractC10102f.m16043J(min, min), 0.0f, null, 0, 120);
        }
        return C0900B.f3255a;
    }
}
