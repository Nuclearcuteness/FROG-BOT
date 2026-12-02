package p407v;

import p004A3.C0113E;
import p041E6.EnumC0909h;
import p106M1.AbstractC2997b;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p329l5.C9631E6;
import p442z0.AbstractC12295c;

/* renamed from: v.A0 */
/* loaded from: classes.dex */
public abstract class AbstractC11324A0 {

    /* renamed from: a */
    public static final Object f48062a = AbstractC12295c.m19506A(EnumC0909h.f3266o, C11404w0.f48421n);

    /* JADX WARN: Type inference failed for: r2v4, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r4v3, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r5v5, types: [V6.c, W6.l] */
    /* renamed from: a */
    public static final C11388o0 m18537a(C11400u0 c11400u0, C11328C0 c11328c0, String str, C5155q c5155q, int i8, int i9) {
        C11386n0 c11386n0;
        if ((i9 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean m8520g = c5155q.m8520g(c11400u0);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8520g || m8497O == obj) {
            m8497O = new C11388o0(c11400u0, c11328c0, str);
            c5155q.m8525i0(m8497O);
        }
        C11388o0 c11388o0 = (C11388o0) m8497O;
        boolean m8520g2 = c5155q.m8520g(c11400u0) | c5155q.m8524i(c11388o0);
        Object m8497O2 = c5155q.m8497O();
        if (m8520g2 || m8497O2 == obj) {
            m8497O2 = new C0113E(c11400u0, 25, c11388o0);
            c5155q.m8525i0(m8497O2);
        }
        AbstractC5157r.m8576c(c11388o0, (InterfaceC5042c) m8497O2, c5155q);
        if (c11400u0.m18631g() && (c11386n0 = (C11386n0) c11388o0.f48321b.getValue()) != null) {
            ?? r22 = c11386n0.f48316o;
            C11400u0 c11400u02 = c11388o0.f48322c;
            c11386n0.f48314m.m18620h(r22.mo350c(c11400u02.m18630f().mo18412a()), c11386n0.f48316o.mo350c(c11400u02.m18630f().mo18414c()), (InterfaceC11325B) c11386n0.f48315n.mo350c(c11400u02.m18630f()));
        }
        return c11388o0;
    }

    /* renamed from: b */
    public static final C11394r0 m18538b(C11400u0 c11400u0, Object obj, Object obj2, InterfaceC11325B interfaceC11325B, C11328C0 c11328c0, C5155q c5155q, int i8) {
        boolean m8520g = c5155q.m8520g(c11400u0);
        Object m8497O = c5155q.m8497O();
        Object obj3 = C5145l.f20694a;
        if (m8520g || m8497O == obj3) {
            AbstractC11393r abstractC11393r = (AbstractC11393r) c11328c0.f48066a.mo350c(obj2);
            abstractC11393r.mo18611d();
            m8497O = new C11394r0(c11400u0, obj, abstractC11393r, c11328c0);
            c5155q.m8525i0(m8497O);
        }
        C11394r0 c11394r0 = (C11394r0) m8497O;
        if (c11400u0.m18631g()) {
            c11394r0.m18620h(obj, obj2, interfaceC11325B);
        } else {
            c11394r0.m18621i(obj2, interfaceC11325B);
        }
        boolean m8520g2 = c5155q.m8520g(c11400u0) | c5155q.m8520g(c11394r0);
        Object m8497O2 = c5155q.m8497O();
        if (m8520g2 || m8497O2 == obj3) {
            m8497O2 = new C9631E6(c11400u0, 22, c11394r0);
            c5155q.m8525i0(m8497O2);
        }
        AbstractC5157r.m8576c(c11394r0, (InterfaceC5042c) m8497O2, c5155q);
        return c11394r0;
    }

    /* renamed from: c */
    public static final C11400u0 m18539c(AbstractC2997b abstractC2997b, String str, C5155q c5155q, int i8) {
        int i9 = (i8 & 14) ^ 6;
        boolean z8 = true;
        boolean z9 = (i9 > 4 && c5155q.m8520g(abstractC2997b)) || (i8 & 6) == 4;
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (z9 || m8497O == obj) {
            m8497O = new C11400u0(abstractC2997b, null, str);
            c5155q.m8525i0(m8497O);
        }
        C11400u0 c11400u0 = (C11400u0) m8497O;
        if (abstractC2997b instanceof C11362b0) {
            c5155q.m8506Y(1030413636);
            C11362b0 c11362b0 = (C11362b0) abstractC2997b;
            Object value = c11362b0.f48203c.getValue();
            Object value2 = c11362b0.f48202b.getValue();
            if ((i9 <= 4 || !c5155q.m8520g(abstractC2997b)) && (i8 & 6) != 4) {
                z8 = false;
            }
            Object m8497O2 = c5155q.m8497O();
            if (z8 || m8497O2 == obj) {
                m8497O2 = new C11406x0(abstractC2997b, null);
                c5155q.m8525i0(m8497O2);
            }
            AbstractC5157r.m8586h(value, value2, (InterfaceC5044e) m8497O2, c5155q);
            c5155q.m8536q(false);
        } else {
            c5155q.m8506Y(1030875195);
            c11400u0.m18625a(abstractC2997b.mo5285d(), c5155q, 0);
            c5155q.m8536q(false);
        }
        boolean m8520g = c5155q.m8520g(c11400u0);
        Object m8497O3 = c5155q.m8497O();
        if (m8520g || m8497O3 == obj) {
            m8497O3 = new C11410z0(c11400u0, 0);
            c5155q.m8525i0(m8497O3);
        }
        AbstractC5157r.m8576c(c11400u0, (InterfaceC5042c) m8497O3, c5155q);
        return c11400u0;
    }

    /* renamed from: d */
    public static final C11400u0 m18540d(Object obj, String str, C5155q c5155q, int i8, int i9) {
        if ((i9 & 2) != 0) {
            str = null;
        }
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = new C11400u0(new C11347N(obj), null, str);
            c5155q.m8525i0(m8497O);
        }
        C11400u0 c11400u0 = (C11400u0) m8497O;
        c11400u0.m18625a(obj, c5155q, (i8 & 8) | 48 | (i8 & 14));
        Object m8497O2 = c5155q.m8497O();
        if (m8497O2 == c5112u) {
            m8497O2 = new C11410z0(c11400u0, 1);
            c5155q.m8525i0(m8497O2);
        }
        AbstractC5157r.m8576c(c11400u0, (InterfaceC5042c) m8497O2, c5155q);
        return c11400u0;
    }
}
