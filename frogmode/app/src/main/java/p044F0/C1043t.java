package p044F0;

import androidx.compose.foundation.layout.AbstractC6078d;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.layout.AbstractC6100a;
import p004A3.C0137k;
import p008B.C0233h0;
import p009B0.C0305v;
import p041E6.C0900B;
import p050F6.C1119A;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p078J.AbstractC1896z0;
import p078J.C1811I0;
import p078J.C1823O0;
import p112N.AbstractC3109F;
import p112N.C3117N;
import p112N.C3123U;
import p129P.AbstractC3487a;
import p137Q0.C3608D;
import p137Q0.C3617M;
import p162T.AbstractC4403o3;
import p162T.AbstractC4448x3;
import p162T.C4408p3;
import p162T.C4441w1;
import p180V0.AbstractC4860i;
import p180V0.C4861j;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5076B0;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p244c1.C6450e;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p407v.AbstractC11371g;
import p407v.C11326B0;
import p407v.C11387o;

/* renamed from: F0.t */
/* loaded from: classes3.dex */
public final class C1043t extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ int f3698n;

    /* renamed from: o */
    public final /* synthetic */ Object f3699o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1043t(int i8, Object obj) {
        super(3);
        this.f3698n = i8;
        this.f3699o = obj;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        long m3932a;
        long m3932a2;
        C5112U c5112u = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        int i8 = 1;
        Object obj4 = this.f3699o;
        switch (this.f3698n) {
            case 0:
                C5155q c5155q = ((C5076B0) obj).f20516a;
                C5155q c5155q2 = (C5155q) obj2;
                ((Number) obj3).intValue();
                int i9 = c5155q2.f20740P;
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, (InterfaceC7738q) obj4);
                c5155q.m8507Z(509942095);
                InterfaceC1392l.f4899d.getClass();
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                    AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                }
                c5155q.m8536q(false);
                return c0900b;
            case 1:
                long j8 = ((C6446a) obj3).f25979a;
                long j9 = ((C1823O0) obj4).f6537f;
                AbstractC1007U mo2100d = ((InterfaceC0996I) obj2).mo2100d(C6446a.m11054a(j8, AbstractC3487a.m6301E((int) (j9 >> 32), C6446a.m11063j(j8), C6446a.m11061h(j8)), 0, AbstractC3487a.m6301E((int) (j9 & 4294967295L), C6446a.m11062i(j8), C6446a.m11060g(j8)), 0, 10));
                return ((InterfaceC0999L) obj).mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0233h0(mo2100d, i8));
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q3.m8506Y(1582736677);
                InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q3.m8530l(AbstractC1652w0.f5726f);
                InterfaceC4859h interfaceC4859h = (InterfaceC4859h) c5155q3.m8530l(AbstractC1652w0.f5729i);
                EnumC6458m enumC6458m = (EnumC6458m) c5155q3.m8530l(AbstractC1652w0.f5732l);
                C3617M c3617m = (C3617M) obj4;
                boolean m8520g = c5155q3.m8520g(c3617m) | c5155q3.m8520g(enumC6458m);
                Object m8497O = c5155q3.m8497O();
                if (m8520g || m8497O == c5112u) {
                    m8497O = AbstractC3487a.m6323b0(c3617m, enumC6458m);
                    c5155q3.m8525i0(m8497O);
                }
                C3617M c3617m2 = (C3617M) m8497O;
                boolean m8520g2 = c5155q3.m8520g(interfaceC4859h) | c5155q3.m8520g(c3617m2);
                Object m8497O2 = c5155q3.m8497O();
                if (m8520g2 || m8497O2 == c5112u) {
                    C3608D c3608d = c3617m2.f13123a;
                    AbstractC4860i abstractC4860i = c3608d.f13077f;
                    C4871t c4871t = c3608d.f13074c;
                    if (c4871t == null) {
                        c4871t = C4871t.f19472s;
                    }
                    C4867p c4867p = c3608d.f13075d;
                    int i10 = c4867p != null ? c4867p.f19464a : 0;
                    C4868q c4868q = c3608d.f13076e;
                    m8497O2 = ((C4861j) interfaceC4859h).m8030b(abstractC4860i, c4871t, i10, c4868q != null ? c4868q.f19465a : 1);
                    c5155q3.m8525i0(m8497O2);
                }
                InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) m8497O2;
                Object m8497O3 = c5155q3.m8497O();
                Object obj5 = m8497O3;
                if (m8497O3 == c5112u) {
                    Object value = interfaceC5113U0.getValue();
                    C1823O0 c1823o0 = new C1823O0();
                    c1823o0.f6532a = enumC6458m;
                    c1823o0.f6533b = interfaceC6447b;
                    c1823o0.f6534c = interfaceC4859h;
                    c1823o0.f6535d = c3617m;
                    c1823o0.f6536e = value;
                    m3932a2 = AbstractC1896z0.m3932a(c3617m, interfaceC6447b, interfaceC4859h, AbstractC1896z0.f6849a, 1);
                    c1823o0.f6537f = m3932a2;
                    c5155q3.m8525i0(c1823o0);
                    obj5 = c1823o0;
                }
                C1823O0 c1823o02 = (C1823O0) obj5;
                Object value2 = interfaceC5113U0.getValue();
                if (enumC6458m != c1823o02.f6532a || !AbstractC5444k.m9023c(interfaceC6447b, c1823o02.f6533b) || !AbstractC5444k.m9023c(interfaceC4859h, c1823o02.f6534c) || !AbstractC5444k.m9023c(c3617m2, c1823o02.f6535d) || !AbstractC5444k.m9023c(value2, c1823o02.f6536e)) {
                    c1823o02.f6532a = enumC6458m;
                    c1823o02.f6533b = interfaceC6447b;
                    c1823o02.f6534c = interfaceC4859h;
                    c1823o02.f6535d = c3617m2;
                    c1823o02.f6536e = value2;
                    m3932a = AbstractC1896z0.m3932a(c3617m2, interfaceC6447b, interfaceC4859h, AbstractC1896z0.f6849a, 1);
                    c1823o02.f6537f = m3932a;
                }
                C7735n c7735n = C7735n.f31624m;
                boolean m8524i = c5155q3.m8524i(c1823o02);
                Object m8497O4 = c5155q3.m8497O();
                if (m8524i || m8497O4 == c5112u) {
                    m8497O4 = new C1043t(i8, c1823o02);
                    c5155q3.m8525i0(m8497O4);
                }
                InterfaceC7738q m10273b = AbstractC6100a.m10273b(c7735n, (InterfaceC5045f) m8497O4);
                c5155q3.m8536q(false);
                return m10273b;
            case 3:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q4 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q4.m8506Y(1980580247);
                InterfaceC6447b interfaceC6447b2 = (InterfaceC6447b) c5155q4.m8530l(AbstractC1652w0.f5726f);
                Object m8497O5 = c5155q4.m8497O();
                if (m8497O5 == c5112u) {
                    m8497O5 = AbstractC5157r.m8564S(new C6457l(0L), C5112U.f20651r);
                    c5155q4.m8525i0(m8497O5);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O5;
                C3117N c3117n = (C3117N) obj4;
                boolean m8524i2 = c5155q4.m8524i(c3117n);
                Object m8497O6 = c5155q4.m8497O();
                if (m8524i2 || m8497O6 == c5112u) {
                    m8497O6 = new C0137k(c3117n, 10, interfaceC5122Z);
                    c5155q4.m8525i0(m8497O6);
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O6;
                boolean m8520g3 = c5155q4.m8520g(interfaceC6447b2);
                Object m8497O7 = c5155q4.m8497O();
                if (m8520g3 || m8497O7 == c5112u) {
                    m8497O7 = new C3123U(interfaceC6447b2, interfaceC5122Z, i8);
                    c5155q4.m8525i0(m8497O7);
                }
                C11387o c11387o = AbstractC3109F.f11134a;
                InterfaceC7738q m13358a = AbstractC7739r.m13358a(interfaceC7738q, new C1811I0(interfaceC5040a, (InterfaceC5042c) m8497O7));
                c5155q4.m8536q(false);
                return m13358a;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4403o3.m7501d((C6928a) obj4, c5155q5, 0);
                }
                return c0900b;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q6.m8506Y(-1541271084);
                C4408p3 c4408p3 = (C4408p3) obj4;
                float f8 = c4408p3.f17006b;
                C11326B0 c11326b0 = AbstractC4448x3.f17185c;
                InterfaceC5113U0 m18590a = AbstractC11371g.m18590a(f8, c11326b0, null, c5155q6, 0, 12);
                InterfaceC5113U0 m18590a2 = AbstractC11371g.m18590a(c4408p3.f17005a, c11326b0, null, c5155q6, 0, 12);
                InterfaceC7738q m10229t = AbstractC6079e.m10229t(AbstractC6079e.m10214e((InterfaceC7738q) obj, 1.0f), C7723b.f31605s);
                boolean m8520g4 = c5155q6.m8520g(m18590a2);
                Object m8497O8 = c5155q6.m8497O();
                if (m8520g4 || m8497O8 == c5112u) {
                    m8497O8 = new C4441w1(m18590a2, i8);
                    c5155q6.m8525i0(m8497O8);
                }
                InterfaceC7738q m10225p = AbstractC6079e.m10225p(AbstractC6078d.m10207c(m10229t, (InterfaceC5042c) m8497O8), ((C6450e) m18590a.getValue()).f25985m);
                c5155q6.m8536q(false);
                return m10225p;
            default:
                long j10 = ((C10333c) obj3).f44133a;
                ((InterfaceC5042c) obj4).mo350c(new C10333c(((C0305v) obj2).f975c));
                return c0900b;
        }
    }
}
