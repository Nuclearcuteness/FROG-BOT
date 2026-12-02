package p399u;

import p004A3.C0109A;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p359p0.C10548x;
import p368q0.AbstractC10659c;
import p407v.AbstractC11330D0;
import p407v.AbstractC11371g;
import p407v.C11328C0;
import p407v.InterfaceC11325B;

/* renamed from: u.W */
/* loaded from: classes.dex */
public abstract class AbstractC11168W {
    /* renamed from: a */
    public static final InterfaceC5113U0 m18408a(long j8, InterfaceC11325B interfaceC11325B, String str, C5155q c5155q, int i8, int i9) {
        if ((i9 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean m8520g = c5155q.m8520g(C10548x.m17065g(j8));
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            AbstractC10659c m17065g = C10548x.m17065g(j8);
            C11196s c11196s = C11196s.f47608p;
            C0109A c0109a = new C0109A(29, m17065g);
            C11328C0 c11328c0 = AbstractC11330D0.f48070a;
            C11328C0 c11328c02 = new C11328C0(c11196s, c0109a);
            c5155q.m8525i0(c11328c02);
            m8497O = c11328c02;
        }
        return AbstractC11371g.m18592c(new C10548x(j8), (C11328C0) m8497O, interfaceC11325B, null, str2, c5155q, 384 | ((i8 << 6) & 57344), 8);
    }
}
