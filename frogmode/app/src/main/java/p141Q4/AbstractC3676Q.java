package p141Q4;

import p039E4.C0863y;
import p070I0.AbstractC1652w0;
import p100L4.C2880c2;
import p100L4.EnumC2912k2;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p244c1.C6448c;
import p244c1.InterfaceC6447b;
import p261e0.C6928a;

/* renamed from: Q4.Q */
/* loaded from: classes.dex */
public abstract class AbstractC3676Q {

    /* renamed from: a */
    public static final C5115V0 f13356a = new C5115V0(new C0863y(29));

    /* renamed from: a */
    public static final void m6837a(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(1719846309);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float f8 = AbstractC3682f.m6853f(c5155q) ? ((EnumC2912k2) AbstractC5157r.m8606z(C2880c2.f10196X0, c5155q).getValue()).f10504o : 1.0f;
            AbstractC5148m0 abstractC5148m0 = AbstractC1652w0.f5726f;
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(abstractC5148m0);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(interfaceC6447b) | c5155q.m8514d(f8);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C6448c(interfaceC6447b.mo615b() * f8, interfaceC6447b.mo625p());
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8574b(new C5150n0[]{abstractC5148m0.mo8381a((InterfaceC6447b) m8497O), f13356a.mo8381a(Float.valueOf(f8))}, c6928a, c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3675P(c6928a, i8, 0);
        }
    }

    /* renamed from: b */
    public static final void m6838b(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-360376205);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5148m0 abstractC5148m0 = f13356a;
            float floatValue = ((Number) c5155q.m8530l(abstractC5148m0)).floatValue();
            AbstractC5148m0 abstractC5148m02 = AbstractC1652w0.f5726f;
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(abstractC5148m02);
            AbstractC5148m0 abstractC5148m03 = AbstractC3682f.f13371a;
            C3679c c3679c = (C3679c) c5155q.m8530l(abstractC5148m03);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(interfaceC6447b) | c5155q.m8514d(floatValue);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = new C6448c(interfaceC6447b.mo615b() / floatValue, interfaceC6447b.mo625p());
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            C5150n0 mo8381a = abstractC5148m02.mo8381a((InterfaceC6447b) m8497O);
            C5150n0 mo8381a2 = abstractC5148m0.mo8381a(Float.valueOf(1.0f));
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(c3679c);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj) {
                m8497O2 = new C3679c(c3679c.f13359a, c3679c.f13360b, c3679c.f13361c, c3679c.f13362d, 1.0f, c3679c.f13364f);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8574b(new C5150n0[]{mo8381a, mo8381a2, abstractC5148m03.mo8381a((C3679c) m8497O2)}, c6928a, c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 1);
        }
    }
}
