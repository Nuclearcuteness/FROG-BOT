package p150R4;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10516Y;
import p359p0.C10548x;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p407v.C11363c;

/* renamed from: R4.e0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3878e0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14124m;

    /* renamed from: n */
    public final /* synthetic */ C11363c f14125n;

    public /* synthetic */ C3878e0(C11363c c11363c, int i8) {
        this.f14124m = i8;
        this.f14125n = c11363c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f14124m) {
            case 0:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                float floatValue = ((Number) this.f14125n.m18567d()).floatValue();
                float m16554d = C10336f.m16554d(interfaceC10742d.mo2902c()) * 0.43f;
                float m16554d2 = C10336f.m16554d(interfaceC10742d.mo2902c()) * 0.055f;
                float m16554d3 = C10336f.m16554d(interfaceC10742d.mo2902c()) * 0.11f;
                long j8 = 4283223415L;
                float f8 = floatValue * 0.38f;
                long m17061c = C10548x.m17061c(f8 + 0.18f, AbstractC10513V.m16895e(4283223415L));
                int i8 = 2;
                float f9 = 2;
                float mo627y = interfaceC10742d.mo627y(f9);
                int i9 = 0;
                while (i9 < i8) {
                    int i10 = 0;
                    while (i10 < i8) {
                        float m16555e = i9 == 0 ? m16554d2 : C10336f.m16555e(interfaceC10742d.mo2902c()) - m16554d2;
                        float m16552b = i10 == 0 ? m16554d2 : C10336f.m16552b(interfaceC10742d.mo2902c()) - m16554d2;
                        float f10 = i9 == 0 ? m16554d3 : -m16554d3;
                        long j9 = j8;
                        float f11 = i10 == 0 ? m16554d3 : -m16554d3;
                        float f12 = f9;
                        float f13 = m16552b;
                        float f14 = m16555e;
                        interfaceC10742d.mo2897Q(m17061c, AbstractC10102f.m16042I(m16555e, m16552b), AbstractC10102f.m16042I(m16555e + f10, m16552b), mo627y, (r19 & 16) != 0 ? 0 : 0);
                        interfaceC10742d.mo2897Q(m17061c, AbstractC10102f.m16042I(f14, f13), AbstractC10102f.m16042I(f14, f13 + f11), mo627y, (r19 & 16) != 0 ? 0 : 0);
                        i10++;
                        f9 = f12;
                        i9 = i9;
                        j8 = j9;
                        m16554d2 = m16554d2;
                        m16554d3 = m16554d3;
                        i8 = 2;
                    }
                    i9++;
                    j8 = j8;
                    i8 = 2;
                }
                float f15 = f9;
                long m16895e = AbstractC10513V.m16895e(j8);
                float f16 = 1.0f - floatValue;
                float f17 = 0.32f * f16;
                if (f17 < 0.0f) {
                    f17 = 0.0f;
                }
                AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c(f17, m16895e), (f8 + 0.72f) * m16554d, 0L, new C10746h(interfaceC10742d.mo627y(f15), 0.0f, 0, 0, 30), 108);
                float f18 = f16 * 0.22f;
                AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c(f18 >= 0.0f ? f18 : 0.0f, AbstractC10513V.m16895e(4287424933L)), AbstractC10303E.m16461o(floatValue, 0.47f, 0.55f, m16554d), 0L, new C10746h(interfaceC10742d.mo627y(1), 0.0f, 0, 0, 30), 108);
                break;
            case 1:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                float floatValue2 = ((Number) this.f14125n.m18567d()).floatValue();
                c10516y.m16921a(AbstractC3487a.m6300D((0.45f * floatValue2) + 0.55f, 0.0f, 1.0f));
                c10516y.m16930l((floatValue2 * 0.18f) + 0.82f);
                c10516y.m16931m(c10516y.f44645n);
                break;
            case 2:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                c10516y2.m16921a(AbstractC3487a.m6300D((((Number) this.f14125n.m18567d()).floatValue() - 0.38f) * 1.7f, 0.0f, 1.0f));
                break;
            case 3:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d2, "$this$Canvas");
                float floatValue3 = ((Number) this.f14125n.m18567d()).floatValue();
                float m16555e2 = C10336f.m16555e(interfaceC10742d2.mo2902c()) / 9.0f;
                for (int i11 = 0; i11 < 9; i11++) {
                    float f19 = i11;
                    long m17061c2 = C10548x.m17061c((AbstractC3487a.m6300D(((11.0f * floatValue3) - f19) * 2.0f, 0.0f, 1.0f) * 0.86f) + 0.14f, AbstractC10513V.m16895e(4283223415L));
                    float f20 = f19 * m16555e2;
                    float f21 = 3;
                    interfaceC10742d2.mo2897Q(m17061c2, AbstractC10102f.m16042I(interfaceC10742d2.mo627y(f21) + f20, C10336f.m16552b(interfaceC10742d2.mo2902c())), AbstractC10102f.m16042I((0.72f * m16555e2) + f20, 0.0f), interfaceC10742d2.mo627y(f21), (r19 & 16) != 0 ? 0 : 0);
                }
                break;
            case 4:
                C10516Y c10516y3 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y3, "$this$graphicsLayer");
                c10516y3.m16929k(((Number) this.f14125n.m18567d()).floatValue());
                break;
            case 5:
                C10516Y c10516y4 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y4, "$this$graphicsLayer");
                C11363c c11363c = this.f14125n;
                c10516y4.m16921a(((Number) c11363c.m18567d()).floatValue());
                c10516y4.m16937u(c10516y4.mo615b() * 30 * (1.0f - ((Number) c11363c.m18567d()).floatValue()));
                break;
            default:
                C10516Y c10516y5 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y5, "$this$graphicsLayer");
                float m6300D = AbstractC3487a.m6300D(((Number) this.f14125n.m18567d()).floatValue(), 0.0f, 1.0f);
                c10516y5.m16930l(m6300D);
                c10516y5.m16931m(m6300D);
                c10516y5.m16921a(m6300D);
                break;
        }
        return C0900B.f3255a;
    }
}
