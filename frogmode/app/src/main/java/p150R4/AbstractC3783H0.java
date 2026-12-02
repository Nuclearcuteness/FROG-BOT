package p150R4;

import androidx.compose.p231ui.draw.AbstractC6092a;
import dev.chrisbanes.haze.AbstractC6912a;
import p008B.AbstractC0203L;
import p015B6.C0374l;
import p015B6.C0377o;
import p015B6.C0378p;
import p015B6.C0380r;
import p041E6.C0911j;
import p091K4.C2673x1;
import p100L4.C2792A;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p282g5.AbstractC7501g;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p359p0.C10505M;
import p359p0.C10548x;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;

/* renamed from: R4.H0 */
/* loaded from: classes.dex */
public abstract class AbstractC3783H0 {

    /* renamed from: a */
    public static final C10505M f13691a;

    /* renamed from: b */
    public static final C10505M f13692b;

    static {
        Float valueOf = Float.valueOf(0.0f);
        long j8 = C10548x.f44714b;
        C0911j c0911j = new C0911j(valueOf, new C10548x(C10548x.m17061c(0.86f, j8)));
        C0911j c0911j2 = new C0911j(Float.valueOf(0.62f), new C10548x(C10548x.m17061c(0.48f, j8)));
        Float valueOf2 = Float.valueOf(1.0f);
        long j9 = C10548x.f44720h;
        f13691a = C2792A.m5119z(new C0911j[]{c0911j, c0911j2, new C0911j(valueOf2, new C10548x(j9))}, 0.0f, 0.0f, 14);
        f13692b = C2792A.m5119z(new C0911j[]{new C0911j(valueOf, new C10548x(j8)), new C0911j(Float.valueOf(0.86f), new C10548x(j8)), new C0911j(Float.valueOf(1.0f), new C10548x(j9))}, 0.0f, 0.0f, 14);
    }

    /* renamed from: a */
    public static final InterfaceC7738q m7047a(InterfaceC7738q interfaceC7738q, boolean z8, C0377o c0377o, C5155q c5155q) {
        Object obj;
        int i8;
        InterfaceC7738q interfaceC7738q2;
        int i9 = 1;
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        c5155q.m8506Y(2063253092);
        long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n;
        c5155q.m8506Y(5004770);
        boolean m8518f = c5155q.m8518f(j8);
        Object m8497O = c5155q.m8497O();
        Object obj2 = C5145l.f20694a;
        if (m8518f || m8497O == obj2) {
            m8497O = C2792A.m5119z(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(j8)), new C0911j(Float.valueOf(0.86f), new C10548x(j8)), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.0f, j8)))}, 0.0f, 0.0f, 14);
            c5155q.m8525i0(m8497O);
        }
        c5155q.m8536q(false);
        InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(z8 ? 0.0f : 1.0f, AbstractC11365d.m18587r(200, 0, null, 6), "chromeBacking", c5155q, 3120, 20);
        boolean z9 = c0377o != null && AbstractC3923n0.m7113c();
        c5155q.m8506Y(-1488636938);
        InterfaceC7738q interfaceC7738q3 = C7735n.f31624m;
        if (z9) {
            AbstractC5444k.m9025e(c0377o);
            i8 = 5004770;
            obj = obj2;
            C0378p c0378p = new C0378p(j8, new C0380r(C10548x.m17061c(0.55f, j8)), 24, 0.0f);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(m18591b);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C3775F0(m18591b, 0);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            interfaceC7738q2 = AbstractC6912a.m12214a(interfaceC7738q3, c0377o, c0378p, (InterfaceC5042c) m8497O2);
        } else {
            obj = obj2;
            i8 = 5004770;
            interfaceC7738q2 = interfaceC7738q3;
        }
        c5155q.m8536q(false);
        InterfaceC7738q mo483j = interfaceC7738q.mo483j(interfaceC7738q2);
        c5155q.m8506Y(-1633490746);
        boolean m8522h = c5155q.m8522h(z9) | c5155q.m8520g(m18591b);
        Object m8497O3 = c5155q.m8497O();
        if (m8522h || m8497O3 == obj) {
            m8497O3 = new C2673x1(z9, m18591b, i9);
            c5155q.m8525i0(m8497O3);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m10252a = AbstractC6092a.m10252a(mo483j, (InterfaceC5042c) m8497O3);
        if (!z9) {
            c5155q.m8506Y(i8);
            boolean m8520g2 = c5155q.m8520g(m18591b);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g2 || m8497O4 == obj) {
                m8497O4 = new C0374l(11, m18591b);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O4;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = C3779G0.f13676m;
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            interfaceC7738q3 = AbstractC7501g.m13014c(interfaceC7738q3, interfaceC5040a, (InterfaceC5042c) m507h);
        }
        InterfaceC7738q mo483j2 = m10252a.mo483j(interfaceC7738q3);
        c5155q.m8536q(false);
        return mo483j2;
    }
}
