package p282g5;

import p041E6.C0900B;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2892f2;
import p150R4.C3979y1;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p239b5.C6365P;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p422w6.C11835b;

/* renamed from: g5.n */
/* loaded from: classes3.dex */
public abstract class AbstractC7508n {

    /* renamed from: a */
    public static final C5115V0 f30970a = new C5115V0(new C6365P(6));

    /* renamed from: a */
    public static final void m13030a(final String str, final C6928a c6928a, C5155q c5155q, final int i8) {
        final int i9 = 1;
        final int i10 = 0;
        c5155q.m8509a0(-2012767402);
        int i11 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        if ((i11 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10290n1, c5155q);
            c5155q.m8506Y(5004770);
            boolean z8 = (i11 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (z8 || m8497O == obj) {
                m8497O = m13032c(str);
                c5155q.m8525i0(m8497O);
            }
            Integer num = (Integer) m8497O;
            if (!((Boolean) AbstractC10303E.m16465s(c5155q, false, -1534183428, m8606z)).booleanValue() || num == null) {
                c6928a.mo3i(c5155q, 6);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e(str, c6928a, i8, i10) { // from class: g5.m

                        /* renamed from: m */
                        public final /* synthetic */ int f30967m;

                        /* renamed from: n */
                        public final /* synthetic */ String f30968n;

                        /* renamed from: o */
                        public final /* synthetic */ C6928a f30969o;

                        {
                            this.f30967m = i10;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj2, Object obj3) {
                            int i12 = this.f30967m;
                            C5155q c5155q2 = (C5155q) obj2;
                            ((Integer) obj3).getClass();
                            switch (i12) {
                                case 0:
                                    int m8587h0 = AbstractC5157r.m8587h0(49);
                                    AbstractC7508n.m13030a(this.f30968n, this.f30969o, c5155q2, m8587h0);
                                    break;
                                default:
                                    int m8587h02 = AbstractC5157r.m8587h0(49);
                                    AbstractC7508n.m13030a(this.f30968n, this.f30969o, c5155q2, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            AbstractC5148m0 abstractC5148m0 = f30970a;
            C7511q c7511q = (C7511q) c5155q.m8530l(abstractC5148m0);
            C2792A c2792a = EnumC2892f2.f10394p;
            C7511q m13034a = C7511q.m13034a(c7511q, num.intValue());
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(m13034a);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = AbstractC7502h.m13019a(m13034a, null);
                c5155q.m8525i0(m8497O2);
            }
            C7503i c7503i = (C7503i) m8497O2;
            c5155q.m8536q(false);
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC7502h.f30947a.mo8381a(c7503i), abstractC5148m0.mo8381a(m13034a), AbstractC7506l.f30966a.mo8381a(new C10548x(c7503i.f30948a.f16768a))}, AbstractC6929b.m12224b(-389075306, new C3979y1(c7503i, 13, c6928a), c5155q), c5155q, 56);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new InterfaceC5044e(str, c6928a, i8, i9) { // from class: g5.m

                /* renamed from: m */
                public final /* synthetic */ int f30967m;

                /* renamed from: n */
                public final /* synthetic */ String f30968n;

                /* renamed from: o */
                public final /* synthetic */ C6928a f30969o;

                {
                    this.f30967m = i9;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    int i12 = this.f30967m;
                    C5155q c5155q2 = (C5155q) obj2;
                    ((Integer) obj3).getClass();
                    switch (i12) {
                        case 0:
                            int m8587h0 = AbstractC5157r.m8587h0(49);
                            AbstractC7508n.m13030a(this.f30968n, this.f30969o, c5155q2, m8587h0);
                            break;
                        default:
                            int m8587h02 = AbstractC5157r.m8587h0(49);
                            AbstractC7508n.m13030a(this.f30968n, this.f30969o, c5155q2, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final C5115V0 m13031b() {
        return f30970a;
    }

    /* renamed from: c */
    public static final Integer m13032c(String str) {
        String obj;
        Integer m12393K0;
        if (str != null && (obj = AbstractC7049p.m12333E1(str).toString()) != null) {
            String m12363l1 = AbstractC7049p.m12363l1(obj, "#");
            if (m12363l1.length() != 6) {
                m12363l1 = null;
            }
            if (m12363l1 != null && (m12393K0 = AbstractC7056w.m12393K0(16, m12363l1)) != null) {
                int intValue = m12393K0.intValue() | (-16777216);
                Integer valueOf = Integer.valueOf(intValue);
                if (new C11835b(intValue).f50117c >= 16.0d) {
                    return valueOf;
                }
            }
        }
        return null;
    }
}
