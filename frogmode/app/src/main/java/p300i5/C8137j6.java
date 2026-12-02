package p300i5;

import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p244c1.C6457l;
import p244c1.InterfaceC6447b;
import p320k5.C9180U6;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10535k;
import p359p0.C10548x;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;

/* renamed from: i5.j6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8137j6 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f34661m = 1;

    /* renamed from: n */
    public final /* synthetic */ float f34662n;

    /* renamed from: o */
    public final /* synthetic */ Object f34663o;

    /* renamed from: p */
    public final /* synthetic */ Object f34664p;

    public /* synthetic */ C8137j6(float f8, C9180U6 c9180u6, List list) {
        this.f34662n = f8;
        this.f34663o = c9180u6;
        this.f34664p = list;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f34664p;
        Object obj3 = this.f34663o;
        float f8 = this.f34662n;
        switch (this.f34661m) {
            case 0:
                float mo622i0 = ((InterfaceC6447b) obj2).mo622i0((int) (((C6457l) obj).f25998a & 4294967295L));
                float f9 = AbstractC7998V2.f33537a;
                ((InterfaceC5042c) obj3).mo350c(new C6450e(((C6450e) AbstractC3487a.m6298B(new C6450e(mo622i0 - f8), new C6450e(0))).f25985m));
                break;
            default:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c()) * 0.42f;
                float mo627y = interfaceC10742d.mo627y(5);
                float m6300D = AbstractC3487a.m6300D(f8, 0.0f, 1.0f);
                C9180U6 c9180u6 = (C9180U6) obj3;
                float f10 = 2;
                float f11 = m16552b - (mo627y / f10);
                float f12 = f10;
                AbstractC10303E.m16458l(interfaceC10742d, c9180u6.f38629j, AbstractC10102f.m16042I(0.0f, f11), AbstractC10102f.m16043J(C10336f.m16555e(interfaceC10742d.mo2902c()), mo627y), 0.0f, null, 0, 120);
                long m17061c = C10548x.m17061c(0.3f, c9180u6.f38620a);
                long m16042I = AbstractC10102f.m16042I(0.0f, f11);
                float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c());
                float f13 = 0.14f + m6300D;
                if (f13 > 1.0f) {
                    f13 = 1.0f;
                }
                AbstractC10303E.m16458l(interfaceC10742d, m17061c, m16042I, AbstractC10102f.m16043J(m16555e * f13, mo627y), 0.0f, null, 0, 120);
                AbstractC10303E.m16458l(interfaceC10742d, c9180u6.f38620a, AbstractC10102f.m16042I(0.0f, f11), AbstractC10102f.m16043J(C10336f.m16555e(interfaceC10742d.mo2902c()) * m6300D, mo627y), 0.0f, null, 0, 120);
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    float f14 = f12;
                    AbstractC10303E.m16458l(interfaceC10742d, c9180u6.f38621b, AbstractC10102f.m16042I((AbstractC3487a.m6300D(((Number) it.next()).floatValue(), 0.0f, 1.0f) * C10336f.m16555e(interfaceC10742d.mo2902c())) - interfaceC10742d.mo627y(1), m16552b - mo627y), AbstractC10102f.m16043J(interfaceC10742d.mo627y(f14), mo627y * f14), 0.0f, null, 0, 120);
                    f12 = f14;
                }
                for (int i8 = 0; i8 < 25; i8++) {
                    float mo627y2 = interfaceC10742d.mo627y(1);
                    float m16555e2 = (((C10336f.m16555e(interfaceC10742d.mo2902c()) - mo627y2) * i8) / 24.0f) + (mo627y2 / 2.0f);
                    float f15 = (1.4f * mo627y) + m16552b;
                    interfaceC10742d.mo2897Q(C10548x.m17061c(0.4f, c9180u6.f38631l), AbstractC10102f.m16042I(m16555e2, f15), AbstractC10102f.m16042I(m16555e2, interfaceC10742d.mo627y(i8 % 6 == 0 ? 7 : 3) + f15), mo627y2, (r19 & 16) != 0 ? 0 : 0);
                }
                float mo627y3 = interfaceC10742d.mo627y(9);
                float m16555e3 = C10336f.m16555e(interfaceC10742d.mo2902c()) - (2.0f * mo627y3);
                if (m16555e3 < 0.0f) {
                    m16555e3 = 0.0f;
                }
                float f16 = (m16555e3 * m6300D) + mo627y3;
                C10535k m16899i = AbstractC10513V.m16899i();
                m16899i.m17046d(f16, m16552b - mo627y3);
                float f17 = 0.72f * mo627y3;
                m16899i.m17045c(f16 + f17, m16552b);
                m16899i.m17045c(f16, mo627y3 + m16552b);
                m16899i.m17045c(f16 - f17, m16552b);
                m16899i.m17043a();
                AbstractC10303E.m16456j(interfaceC10742d, m16899i, c9180u6.f38620a, null, 60);
                AbstractC10303E.m16456j(interfaceC10742d, m16899i, C10548x.f44717e, new C10746h(interfaceC10742d.mo627y((float) 1.5d), 0.0f, 0, 0, 30), 52);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C8137j6(InterfaceC5042c interfaceC5042c, InterfaceC6447b interfaceC6447b, float f8) {
        this.f34663o = interfaceC5042c;
        this.f34664p = interfaceC6447b;
        this.f34662n = f8;
    }
}
