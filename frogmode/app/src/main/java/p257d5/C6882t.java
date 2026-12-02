package p257d5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p162T.C4272L3;
import p162T.C4370i0;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.LocalDate;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.C10548x;

/* renamed from: d5.t */
/* loaded from: classes3.dex */
public final class C6882t implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC5042c f27643m;

    /* renamed from: n */
    public final /* synthetic */ LocalDate f27644n;

    /* renamed from: o */
    public final /* synthetic */ boolean f27645o;

    /* renamed from: p */
    public final /* synthetic */ boolean f27646p;

    /* renamed from: q */
    public final /* synthetic */ LocalDate f27647q;

    /* renamed from: r */
    public final /* synthetic */ boolean f27648r;

    /* renamed from: s */
    public final /* synthetic */ C4370i0 f27649s;

    public C6882t(InterfaceC5042c interfaceC5042c, LocalDate localDate, boolean z8, boolean z9, LocalDate localDate2, boolean z10, C4370i0 c4370i0) {
        this.f27643m = interfaceC5042c;
        this.f27644n = localDate;
        this.f27645o = z8;
        this.f27646p = z9;
        this.f27647q = localDate2;
        this.f27648r = z10;
        this.f27649s = c4370i0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6882t c6882t;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), AbstractC6858D.f27444e), 6, 0.0f, 2);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10199j);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n, m6858c, c1522f, 0.0f, c5155q, 6, 4);
            c5155q.m8506Y(-1633490746);
            InterfaceC5042c interfaceC5042c = this.f27643m;
            boolean m8520g = c5155q.m8520g(interfaceC5042c);
            LocalDate localDate = this.f27644n;
            boolean m8524i = m8520g | c5155q.m8524i(localDate);
            Object m8497O = c5155q.m8497O();
            Object obj3 = C5145l.f20694a;
            if (m8524i || m8497O == obj3) {
                m8497O = new C6868f(interfaceC5042c, localDate, 1);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, this.f27645o, m6866h, AbstractC6866d.f27484b, c5155q, 196608, 16);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10199j(AbstractC6079e.m10212c(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), 0.0f, 4, 1), AbstractC1523g.m3266b(20));
            boolean z8 = this.f27646p;
            boolean z9 = !z8;
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(interfaceC5042c);
            LocalDate localDate2 = this.f27647q;
            boolean m8524i2 = m8520g2 | c5155q.m8524i(localDate2);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == obj3) {
                m8497O2 = new C6868f(interfaceC5042c, localDate2, 2);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m16047N, z9, "Go to today", null, (InterfaceC5040a) m8497O2, 4);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q, 54);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10179e);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            String m12179l = AbstractC6858D.m12179l(localDate, localDate2);
            if (m12179l == null) {
                m12179l = localDate.format(AbstractC6858D.f27441b);
            }
            String m8428G = AbstractC5147m.m8428G(m12179l, ", ", localDate.format(AbstractC6858D.f27442c));
            AbstractC5148m0 abstractC5148m0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(m8428G, null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m0)).f16148i, c5155q, 196608, 3120, 55262);
            C5155q c5155q2 = c5155q;
            c5155q2.m8506Y(1207823170);
            if (z8) {
                c6882t = this;
            } else {
                c6882t = this;
                AbstractC4237E3.m7395b("Back to today", null, C10548x.m17061c(0.72f, this.f27649s.f16771d), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(abstractC5148m0)).f16154o, c5155q2, 6, 3072, 57338);
                c5155q2 = c5155q2;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
            C4224C0 m6866h2 = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q2));
            InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(c7735n, m6858c2, c1522f, 0.0f, c5155q2, 6, 4);
            c5155q2.m8506Y(-1633490746);
            boolean m8520g3 = c5155q2.m8520g(interfaceC5042c) | c5155q2.m8524i(localDate);
            Object m8497O3 = c5155q2.m8497O();
            if (m8520g3 || m8497O3 == obj3) {
                m8497O3 = new C6868f(interfaceC5042c, localDate, 3);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            C5155q c5155q3 = c5155q2;
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O3, m6856a2, c6882t.f27648r, m6866h2, AbstractC6866d.f27485c, c5155q3, 196608, 16);
            c5155q3.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
