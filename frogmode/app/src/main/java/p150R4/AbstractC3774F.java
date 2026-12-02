package p150R4;

import java.util.List;
import java.util.Map;
import p039E4.C0812O;
import p050F6.AbstractC1148q;
import p133P4.C3518i;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p340m7.C10207e;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: R4.F */
/* loaded from: classes3.dex */
public abstract class AbstractC3774F {

    /* renamed from: a */
    public static final List f13662a = AbstractC1148q.m2345h0(new C3778G("CURRENT", "Watching"), new C3778G("PLANNING", "Plan to Watch"), new C3778G("COMPLETED", "Completed"), new C3778G("PAUSED", "On-Hold"), new C3778G("DROPPED", "Dropped"));

    /* renamed from: a */
    public static final void m6984a(int i8, int i9, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, C5155q c5155q, String str, String str2, String str3) {
        InterfaceC5042c interfaceC5042c2;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(463530428);
        int i10 = i9 | (c5155q.m8516e(i8) ? 4 : 2) | (c5155q.m8520g(str) ? 32 : 16) | (c5155q.m8520g(str2) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024) | (c5155q.m8520g(str3) ? 16384 : 8192) | 196608;
        if ((74899 & i10) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5042c2 = interfaceC5042c;
        } else {
            C5112U c5112u = C5145l.f20694a;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            if (m8497O == c5112u) {
                m8497O = new C3518i(9);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O;
            c5155q.m8536q(false);
            EnumC12436d.f52427n.getClass();
            EnumC12436d m19628b = C12387i.m19628b();
            String str4 = (String) ((Map) AbstractC5157r.m8606z(C0812O.f2926n, c5155q).getValue()).get(Integer.valueOf(i8));
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O2).f20858m;
            c5155q.m8506Y(5004770);
            int i11 = i10 & 14;
            boolean z8 = i11 == 4;
            Object m8497O3 = c5155q.m8497O();
            C5112U c5112u2 = C5112U.f20651r;
            if (z8 || m8497O3 == c5112u) {
                m8497O3 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z9 = i11 == 4;
            Object m8497O4 = c5155q.m8497O();
            if (z9 || m8497O4 == c5112u) {
                m8497O4 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            AbstractC4582z.m7608g(interfaceC5040a, null, ((String) interfaceC5122Z.getValue()) == null, AbstractC6929b.m12224b(765127690, new C3754A(interfaceC5040a, str, str2, str3, interfaceC5122Z), c5155q), AbstractC6929b.m12224b(-542229795, new C3758B(interfaceC5040a, interfaceC5122Z, 0), c5155q), null, AbstractC6929b.m12224b(861639391, new C3766D(m19628b, str4, interfaceC5122Z, interfaceC5122Z2, i8, c10207e, interfaceC5042c3, interfaceC5040a), c5155q), c5155q, ((i10 >> 9) & 14) | 1600512, 34);
            interfaceC5042c2 = interfaceC5042c3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3982z(i8, i9, interfaceC5040a, interfaceC5042c2, str, str2, str3);
        }
    }
}
