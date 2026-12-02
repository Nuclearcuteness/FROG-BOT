package p150R4;

import java.util.List;
import java.util.Map;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p039E4.C0799B;
import p039E4.C0812O;
import p050F6.AbstractC1148q;
import p058G5.AbstractC1302e;
import p085J7.AbstractC1957d;
import p129P.AbstractC3487a;
import p153R7.AbstractC4002a;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p261e0.AbstractC6929b;
import p340m7.C10207e;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: R4.V0 */
/* loaded from: classes3.dex */
public abstract class AbstractC3838V0 {

    /* renamed from: a */
    public static final List f13944a;

    static {
        char c6;
        C3831T1 c3831t1 = new C3831T1("CURRENT", "Watching", AbstractC3487a.m6312Q(), "Working through it now");
        C3831T1 c3831t12 = new C3831T1("REPEATING", "Rewatching", AbstractC1302e.m2698F(), "Seen it; going again");
        C3831T1 c3831t13 = new C3831T1("PLANNING", "Plan to watch", AbstractC4002a.m7173o(), "Saved for later");
        C11428g c11428g = AbstractC1957d.f7072g;
        if (c11428g != null) {
            c6 = 3;
        } else {
            C11427f c11427f = new C11427f("Filled.PauseCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i8 = AbstractC11418H.f48460a;
            C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
            C5144k0 c5144k0 = new C5144k0(3);
            c5144k0.m8413q(9.0f, 16.0f);
            c5144k0.m8410n(2.0f);
            c5144k0.m8411o(11.0f, 8.0f);
            AbstractC0165m.m380C(c5144k0, 9.0f, 8.0f, 8.0f);
            c5144k0.m8413q(12.0f, 2.0f);
            c6 = 3;
            c5144k0.m8406j(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
            c5144k0.m8415s(4.48f, 10.0f, 10.0f, 10.0f);
            c5144k0.m8415s(10.0f, -4.48f, 10.0f, -10.0f);
            c5144k0.m8414r(17.52f, 2.0f, 12.0f, 2.0f);
            c5144k0.m8405i();
            c5144k0.m8413q(12.0f, 20.0f);
            c5144k0.m8407k(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
            c5144k0.m8415s(3.59f, -8.0f, 8.0f, -8.0f);
            c5144k0.m8415s(8.0f, 3.59f, 8.0f, 8.0f);
            c5144k0.m8415s(-3.59f, 8.0f, -8.0f, 8.0f);
            c5144k0.m8405i();
            c5144k0.m8413q(13.0f, 16.0f);
            c5144k0.m8410n(2.0f);
            c5144k0.m8411o(15.0f, 8.0f);
            c5144k0.m8410n(-2.0f);
            c5144k0.m8421y(8.0f);
            c5144k0.m8405i();
            C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
            c11428g = c11427f.m18651b();
            AbstractC1957d.f7072g = c11428g;
        }
        C3831T1 c3831t14 = new C3831T1("PAUSED", "Paused", c11428g, "On hold for now");
        C3831T1 c3831t15 = new C3831T1("COMPLETED", "Completed", AbstractC1957d.m4080o(), "Finished every episode");
        C3831T1 c3831t16 = new C3831T1("DROPPED", "Dropped", AbstractC5852a.m9643F(), "Given up on");
        C3831T1[] c3831t1Arr = new C3831T1[6];
        c3831t1Arr[0] = c3831t1;
        c3831t1Arr[1] = c3831t12;
        c3831t1Arr[2] = c3831t13;
        c3831t1Arr[c6] = c3831t14;
        c3831t1Arr[4] = c3831t15;
        c3831t1Arr[5] = c3831t16;
        f13944a = AbstractC1148q.m2345h0(c3831t1Arr);
    }

    /* renamed from: a */
    public static final void m7059a(C0799B c0799b, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        int i9;
        AbstractC5444k.m9028h(c0799b, "entry");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        AbstractC5444k.m9028h(interfaceC5040a2, "onOpenDetails");
        c5155q.m8509a0(1946730557);
        if ((i8 & 6) == 0) {
            i9 = ((i8 & 8) == 0 ? c5155q.m8520g(c0799b) : c5155q.m8524i(c0799b) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a2) ? 256 : 128;
        }
        int i10 = i9;
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                EnumC12436d.f52427n.getClass();
                m8497O = C12387i.m19628b();
                c5155q.m8525i0(m8497O);
            }
            EnumC12436d enumC12436d = (EnumC12436d) m8497O;
            c5155q.m8536q(false);
            String str = (String) ((Map) AbstractC5157r.m8606z(C0812O.f2926n, c5155q).getValue()).get(Integer.valueOf(c0799b.f2861a));
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O2).f20858m;
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            C5112U c5112u2 = C5112U.f20651r;
            if (m8497O3 == c5112u) {
                m8497O3 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O3;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            AbstractC4582z.m7608g(interfaceC5040a, null, ((String) interfaceC5122Z.getValue()) == null, AbstractC6929b.m12224b(-1583677941, new C3819Q0(c0799b, interfaceC5040a, interfaceC5122Z, 0), c5155q), AbstractC6929b.m12224b(600434078, new C3758B(interfaceC5040a, interfaceC5122Z, 2), c5155q), null, AbstractC6929b.m12224b(1267815968, new C3830T0(interfaceC5040a2, interfaceC5040a, enumC12436d, c0799b, interfaceC5122Z, str, c10207e, interfaceC5122Z2), c5155q), c5155q, ((i10 >> 3) & 14) | 1600512, 34);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n((Object) c0799b, interfaceC5040a, (Object) interfaceC5040a2, i8, 2);
        }
    }
}
