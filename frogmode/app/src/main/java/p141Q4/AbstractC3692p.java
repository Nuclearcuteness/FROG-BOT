package p141Q4;

import androidx.compose.p231ui.focus.AbstractC6093a;
import p069I.AbstractC1517a;
import p069I.AbstractC1523g;
import p091K4.C2679x7;
import p186V6.InterfaceC5042c;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p282g5.AbstractC7502h;
import p282g5.C7503i;
import p295i0.InterfaceC7738q;
import p359p0.C10548x;

/* renamed from: Q4.p */
/* loaded from: classes.dex */
public abstract class AbstractC3692p {

    /* renamed from: a */
    public static final long f13404a = C10548x.m17061c(0.15f, C10548x.f44717e);

    /* renamed from: a */
    public static final InterfaceC7738q m6856a(InterfaceC7738q interfaceC7738q, C3693q c3693q, AbstractC1517a abstractC1517a, float f8, C5155q c5155q, int i8, int i9) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        c5155q.m8506Y(349105672);
        if ((i9 & 2) != 0) {
            abstractC1517a = AbstractC1523g.m3266b(12);
        }
        AbstractC1517a abstractC1517a2 = abstractC1517a;
        if ((i9 & 4) != 0) {
            f8 = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i() ? 1.06f : 1.025f;
        }
        float f9 = f8;
        c5155q.m8506Y(5004770);
        boolean z8 = (((i8 & 112) ^ 48) > 32 && c5155q.m8520g(c3693q)) || (i8 & 48) == 32;
        Object m8497O = c5155q.m8497O();
        if (z8 || m8497O == C5145l.f20694a) {
            m8497O = new C2679x7(5, c3693q);
            c5155q.m8525i0(m8497O);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m10258c = AbstractC6093a.m10258c(interfaceC7738q, (InterfaceC5042c) m8497O);
        int i10 = i8 >> 3;
        InterfaceC7738q m6850c = AbstractC3682f.m6850c(m10258c, abstractC1517a2, f9, c5155q, (i10 & 112) | 3072 | (i10 & 896), 0);
        c5155q.m8536q(false);
        return m6850c;
    }

    /* renamed from: b */
    public static final long m6857b(C5155q c5155q) {
        return ((C7503i) c5155q.m8530l(AbstractC7502h.f30947a)).f30956i;
    }

    /* renamed from: c */
    public static final C3693q m6858c(C5155q c5155q) {
        c5155q.m8506Y(-1698306864);
        C7503i c7503i = (C7503i) c5155q.m8530l(AbstractC7502h.f30947a);
        boolean m6847i = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
        c5155q.m8506Y(1849434622);
        Object m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
            m8497O = new C3693q();
            c5155q.m8525i0(m8497O);
        }
        C3693q c3693q = (C3693q) m8497O;
        c5155q.m8536q(false);
        c3693q.f13406b = c7503i.f30956i;
        c3693q.f13407c = c7503i.f30957j;
        c3693q.f13408d = m6847i;
        c5155q.m8536q(false);
        return c3693q;
    }
}
