package p150R4;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;

/* renamed from: R4.J1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3792J1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13737m;

    /* renamed from: n */
    public final /* synthetic */ long f13738n;

    /* renamed from: o */
    public final /* synthetic */ Object f13739o;

    public /* synthetic */ C3792J1(long j8, Integer num) {
        this.f13737m = 1;
        this.f13738n = j8;
        this.f13739o = num;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f13737m) {
            case 0:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                float floatValue = ((Number) ((InterfaceC5040a) this.f13739o).mo15a()).floatValue();
                long j8 = this.f13738n;
                AbstractC10303E.m16458l(interfaceC10742d, C10548x.m17061c(C10548x.m17063e(j8) * floatValue, j8), 0L, 0L, 0.0f, null, 0, 126);
                if (floatValue > 0.0f) {
                    long m7101e = AbstractC3918m0.m7101e(j8);
                    float mo627y = interfaceC10742d.mo627y(5);
                    float f8 = 2;
                    float mo627y2 = interfaceC10742d.mo627y(f8);
                    interfaceC10742d.mo2897Q(C10548x.m17061c(floatValue, m7101e), AbstractC10102f.m16042I(mo627y, mo627y2), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) * 0.45f, mo627y2), interfaceC10742d.mo627y(f8), (r19 & 16) != 0 ? 0 : 0);
                    interfaceC10742d.mo2897Q(C10548x.m17061c(0.7f * floatValue, C10548x.f44717e), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) * 0.57f, mo627y2), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) - mo627y, mo627y2), interfaceC10742d.mo627y(1), (r19 & 16) != 0 ? 0 : 0);
                    float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c()) - interfaceC10742d.mo627y(f8);
                    interfaceC10742d.mo2897Q(C10548x.m17061c(floatValue * 0.8f, m7101e), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) * 0.38f, m16552b), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) - mo627y, m16552b), interfaceC10742d.mo627y(f8), (r19 & 16) != 0 ? 0 : 0);
                }
                break;
            case 1:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$clearAndSetSemantics");
                AbstractC3234v.m5636g(c3223k);
                AbstractC3234v.m5635f(c3223k, AbstractC3780G1.m7026h0(this.f13738n, (Integer) this.f13739o));
                break;
            default:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d2, "$this$drawBehind");
                float mo627y3 = interfaceC10742d2.mo627y(8) + interfaceC10742d2.mo627y(((C3679c) this.f13739o).m6840b());
                interfaceC10742d2.mo2897Q(this.f13738n, AbstractC10102f.m16042I(mo627y3, 0.0f), AbstractC10102f.m16042I(mo627y3, C10336f.m16552b(interfaceC10742d2.mo2902c())), interfaceC10742d2.mo627y(1), (r19 & 16) != 0 ? 0 : 0);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3792J1(Object obj, long j8, int i8) {
        this.f13737m = i8;
        this.f13739o = obj;
        this.f13738n = j8;
    }
}
