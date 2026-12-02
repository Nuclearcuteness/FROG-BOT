package p300i5;

import p008B.AbstractC0203L;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p141Q4.C3695s;
import p150R4.C3920m2;
import p150R4.C3979y1;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p282g5.AbstractC7502h;
import p282g5.AbstractC7506l;
import p282g5.C7503i;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: i5.m3 */
/* loaded from: classes3.dex */
public abstract class AbstractC8164m3 {

    /* renamed from: b */
    public static final C1522f f34808b;

    /* renamed from: d */
    public static final long f34810d;

    /* renamed from: e */
    public static final long f34811e;

    /* renamed from: f */
    public static final long f34812f;

    /* renamed from: a */
    public static final long f34807a = AbstractC10513V.m16895e(4278979596L);

    /* renamed from: c */
    public static final long f34809c = AbstractC10513V.m16895e(4279703322L);

    static {
        float f8 = 16;
        f34808b = AbstractC1523g.m3267c(f8, 0.0f, f8, 6);
        long j8 = C10548x.f44717e;
        f34810d = C10548x.m17061c(0.2f, j8);
        f34811e = C10548x.m17061c(0.64f, j8);
        f34812f = C10548x.m17061c(0.18f, j8);
    }

    /* renamed from: a */
    public static final void m13775a(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1837987724);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5148m0 abstractC5148m0 = AbstractC7502h.f30947a;
            C7503i c7503i = (C7503i) c5155q.m8530l(abstractC5148m0);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(c7503i);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                long j8 = c7503i.f30958k;
                C4370i0 c4370i0 = c7503i.f30948a;
                long j9 = c7503i.f30955h;
                long j10 = c7503i.f30959l;
                Object c7503i2 = new C7503i(c4370i0, c7503i.f30949b, c7503i.f30950c, c7503i.f30951d, c7503i.f30952e, c7503i.f30953f, c7503i.f30954g, j9, j8, j10, j8, j10);
                c5155q.m8525i0(c7503i2);
                m8497O = c7503i2;
            }
            Object obj2 = (C7503i) m8497O;
            c5155q.m8536q(false);
            C4370i0 c4370i02 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(c4370i02) | c5155q.m8520g(c7503i);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj) {
                m8497O2 = C4370i0.m7486a(c4370i02, c7503i.f30958k, c7503i.f30959l, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -4);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8574b(new C5150n0[]{abstractC5148m0.mo8381a(obj2), AbstractC0203L.m505f(c7503i.f30958k, AbstractC7506l.f30966a)}, AbstractC6929b.m12224b(1652931508, new C3979y1((C4370i0) m8497O2, false, c6928a, 17), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 10);
        }
    }

    /* renamed from: b */
    public static final void m13776b(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(826579291);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4370i0 c4370i0 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
            C7503i c7503i = (C7503i) c5155q.m8530l(AbstractC7502h.f30947a);
            AbstractC5157r.m8572a(AbstractC0203L.m505f(c7503i.f30958k, AbstractC7506l.f30966a), AbstractC6929b.m12224b(-1000473061, new C3920m2(c4370i0, c7503i, c6928a, 15), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 9);
        }
    }
}
