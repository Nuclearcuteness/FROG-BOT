package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p377r0.InterfaceC10742d;

/* renamed from: R4.E1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3772E1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13656m;

    /* renamed from: n */
    public final /* synthetic */ long f13657n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5113U0 f13658o;

    public /* synthetic */ C3772E1(long j8, InterfaceC5113U0 interfaceC5113U0) {
        this.f13656m = 0;
        this.f13658o = interfaceC5113U0;
        this.f13657n = j8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f13656m) {
            case 0:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                float floatValue = ((Number) this.f13658o.getValue()).floatValue() * C10336f.m16552b(interfaceC10742d.mo2902c());
                long m16042I = AbstractC10102f.m16042I(0.0f, C10336f.m16552b(interfaceC10742d.mo2902c()) - floatValue);
                long m16043J = AbstractC10102f.m16043J(C10336f.m16555e(interfaceC10742d.mo2902c()), floatValue);
                float mo627y = interfaceC10742d.mo627y((float) 1.5d);
                AbstractC10303E.m16460n(interfaceC10742d, this.f13657n, m16042I, m16043J, AbstractC8970b.m15017b(mo627y, mo627y), null, 240);
                break;
            case 1:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d2, "$this$Canvas");
                AbstractC3980y2.m7132d(interfaceC10742d2, this.f13657n, ((Number) this.f13658o.getValue()).floatValue());
                break;
            default:
                InterfaceC10742d interfaceC10742d3 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d3, "$this$drawBehind");
                AbstractC10303E.m16458l(interfaceC10742d3, this.f13657n, 0L, AbstractC10102f.m16043J(((Number) this.f13658o.getValue()).floatValue() * C10336f.m16555e(interfaceC10742d3.mo2902c()), C10336f.m16552b(interfaceC10742d3.mo2902c())), 0.0f, null, 0, 122);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3772E1(long j8, InterfaceC5113U0 interfaceC5113U0, int i8) {
        this.f13656m = i8;
        this.f13657n = j8;
        this.f13658o = interfaceC5113U0;
    }
}
