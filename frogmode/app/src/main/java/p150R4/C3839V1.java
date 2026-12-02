package p150R4;

import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p100L4.C2792A;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10535k;
import p359p0.C10548x;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p407v.C11363c;

/* renamed from: R4.V1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3839V1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13945m;

    /* renamed from: n */
    public final /* synthetic */ C11363c f13946n;

    /* renamed from: o */
    public final /* synthetic */ long f13947o;

    public /* synthetic */ C3839V1(C11363c c11363c, long j8, int i8) {
        this.f13945m = i8;
        this.f13946n = c11363c;
        this.f13947o = j8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8;
        float mo627y;
        C0900B c0900b = C0900B.f3255a;
        long j8 = this.f13947o;
        C11363c c11363c = this.f13946n;
        switch (this.f13945m) {
            case 0:
                float f8 = 1.0f;
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                float floatValue = ((Number) c11363c.m18567d()).floatValue();
                if (floatValue < 1.0f) {
                    float f9 = 1.0f - floatValue;
                    AbstractC10303E.m16458l(interfaceC10742d, C10548x.m17061c(0.18f * f9, C10548x.f44714b), 0L, 0L, 0.0f, null, 0, 126);
                    AbstractC10303E.m16458l(interfaceC10742d, C10548x.m17061c(0.07f * f9, j8), 0L, 0L, 0.0f, null, 0, 126);
                    int i9 = 0;
                    while (i9 < 3) {
                        float m6300D = AbstractC3487a.m6300D(((i9 * 0.28f) + (1.35f * floatValue)) % f8, 0.0f, 1.0f);
                        float m16461o = AbstractC10303E.m16461o(m6300D, 0.54f, 0.08f, C10336f.m16555e(interfaceC10742d.mo2902c()));
                        float m16461o2 = AbstractC10303E.m16461o(m6300D, 0.52f, 0.06f, C10336f.m16552b(interfaceC10742d.mo2902c()));
                        f8 = 1.0f;
                        AbstractC10303E.m16458l(interfaceC10742d, C10548x.m17061c(0.42f * f9 * (1.0f - (0.35f * m6300D)), i9 == 1 ? AbstractC10513V.m16895e(4283295727L) : j8), AbstractC10102f.m16042I((C10336f.m16555e(interfaceC10742d.mo2902c()) / 2.0f) - m16461o, (C10336f.m16552b(interfaceC10742d.mo2902c()) / 2.0f) - m16461o2), AbstractC10102f.m16043J(m16461o * 2.0f, m16461o2 * 2.0f), 0.0f, new C10746h(interfaceC10742d.mo627y(2.4f - m6300D), 0.0f, 0, 0, 30), 0, 104);
                        i9++;
                    }
                    float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c()) * ((floatValue * 1.55f) - 0.28f);
                    float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c()) * 0.22f;
                    for (int i10 = 0; i10 < 4; i10 += i8) {
                        float f10 = i10;
                        float mo627y2 = m16555e - (interfaceC10742d.mo627y(14) * f10);
                        long m17061c = C10548x.m17061c((0.68f - (f10 * 0.12f)) * f9, j8);
                        long m16042I = AbstractC10102f.m16042I(mo627y2, 0.0f);
                        long m16042I2 = AbstractC10102f.m16042I(mo627y2 - m16552b, C10336f.m16552b(interfaceC10742d.mo2902c()));
                        if (i10 == 0) {
                            mo627y = interfaceC10742d.mo627y(3);
                            i8 = 1;
                        } else {
                            i8 = 1;
                            mo627y = interfaceC10742d.mo627y(1);
                        }
                        interfaceC10742d.mo2897Q(m17061c, m16042I, m16042I2, mo627y, (r19 & 16) != 0 ? 0 : 0);
                    }
                    break;
                }
                break;
            default:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d2, "$this$Canvas");
                float floatValue2 = ((Number) c11363c.m18567d()).floatValue();
                if (floatValue2 < 1.0f) {
                    long m16042I3 = AbstractC10102f.m16042I(interfaceC10742d2.mo627y(44), interfaceC10742d2.mo627y(76));
                    float m16553c = C10336f.m16553c(interfaceC10742d2.mo2902c()) * 1.25f * floatValue2;
                    long j9 = C10548x.f44720h;
                    float f11 = 1.0f - floatValue2;
                    interfaceC10742d2.mo2894J(C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(j9), new C10548x(C10548x.m17061c(f11 * 0.55f, j8)), new C10548x(j9)), m16042I3, m16553c < 1.0f ? 1.0f : m16553c, 8), m16553c, m16042I3);
                    float m16555e2 = C10336f.m16555e(interfaceC10742d2.mo2902c());
                    float m16552b2 = C10336f.m16552b(interfaceC10742d2.mo2902c());
                    float f12 = m16555e2 * 0.22f;
                    float f13 = m16552b2 * 0.28f;
                    float f14 = 2;
                    float f15 = (((f13 * f14) + m16555e2 + f12) * floatValue2) + ((-f12) - f13);
                    C10535k m16899i = AbstractC10513V.m16899i();
                    float f16 = f13 + f15;
                    m16899i.m17046d(f16, 0.0f);
                    float f17 = f16 + f12;
                    m16899i.m17045c(f17, 0.0f);
                    float f18 = f12 + f15;
                    m16899i.m17045c(f18, m16552b2);
                    m16899i.m17045c(f15, m16552b2);
                    m16899i.m17043a();
                    AbstractC10303E.m16456j(interfaceC10742d2, m16899i, C10548x.m17061c(f11 * 0.22f, j8), null, 60);
                    interfaceC10742d2.mo2897Q(C10548x.m17061c(0.9f * f11, j8), AbstractC10102f.m16042I(f17, 0.0f), AbstractC10102f.m16042I(f18, m16552b2), interfaceC10742d2.mo627y(f14), (r19 & 16) != 0 ? 0 : 0);
                    break;
                }
                break;
        }
        return c0900b;
    }
}
