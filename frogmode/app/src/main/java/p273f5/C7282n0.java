package p273f5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p100L4.C2880c2;
import p109M4.C3021Q;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3874d1;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5276J1;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p228a5.C6022z;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9761T2;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p349o.AbstractC10303E;
import p408v0.C11428g;

/* renamed from: f5.n0 */
/* loaded from: classes3.dex */
public final class C7282n0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f29681m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f29682n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f29683o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f29684p;

    public /* synthetic */ C7282n0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i8) {
        this.f29681m = i8;
        this.f29682n = interfaceC5122Z;
        this.f29683o = interfaceC5122Z2;
        this.f29684p = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        boolean z8;
        Object c7200f0;
        boolean z9;
        switch (this.f29681m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4);
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5122Z interfaceC5122Z = this.f29682n;
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                    InterfaceC5122Z interfaceC5122Z2 = this.f29683o;
                    boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5122Z2);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g2 || m8497O == C5145l.f20694a) {
                        m8497O = new C6022z(interfaceC5122Z, interfaceC5122Z2, 13);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6866h, AbstractC6929b.m12224b(-239626102, new C3021Q(11, this.f29684p), c5155q), c5155q, 196608, 20);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z3 = this.f29682n;
                    String str = (String) interfaceC5122Z3.getValue();
                    c5155q2.m8506Y(-1633490746);
                    Object m8497O2 = c5155q2.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    InterfaceC5122Z interfaceC5122Z4 = this.f29683o;
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C3874d1(interfaceC5122Z3, interfaceC5122Z4, 18);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9802X7.m16008u(str, "Source name", (InterfaceC5042c) m8497O2, null, null, c5155q2, 432, 24);
                    InterfaceC5122Z interfaceC5122Z5 = this.f29684p;
                    String str2 = (String) interfaceC5122Z5.getValue();
                    c5155q2.m8506Y(-1633490746);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8497O3 == c5112u) {
                        m8497O3 = new C3874d1(interfaceC5122Z5, interfaceC5122Z4, 19);
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9802X7.m16008u(str2, "https://source.example", (InterfaceC5042c) m8497O3, null, null, c5155q2, 432, 24);
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.m10214e(c7735n, 1.0f), 14);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                    int i8 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    C11428g m8933q = AbstractC5427e.m8933q();
                    c5155q2.m8506Y(-1746271574);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8497O4 == c5112u) {
                        m8497O4 = new C5276J1(interfaceC5122Z3, interfaceC5122Z5, interfaceC5122Z4, 1);
                        c5155q2.m8525i0(m8497O4);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15952n("Install source", m8933q, (InterfaceC5040a) m8497O4, AbstractC6079e.m10214e(c7735n, 1.0f), false, false, c5155q2, 3462, 48);
                    c5155q2.m8536q(true);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    boolean booleanValue = ((Boolean) this.f29682n.getValue()).booleanValue();
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    c5155q3.m8506Y(5004770);
                    boolean m8524i = c5155q3.m8524i(c2880c2);
                    Object m8497O5 = c5155q3.m8497O();
                    C5112U c5112u2 = C5145l.f20694a;
                    if (m8524i || m8497O5 == c5112u2) {
                        C7200F0 c7200f02 = new C7200F0(1, c2880c2, C2880c2.class, "setPlayOnOpen", "setPlayOnOpen(Z)V", 0, 26);
                        c5155q3.m8525i0(c7200f02);
                        m8497O5 = c7200f02;
                    }
                    c5155q3.m8536q(false);
                    AbstractC9761T2.m15934w("Play on open", "Start an on-demand video when you open it", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O5), c5155q3, 54);
                    AbstractC9761T2.m15916e(0, c5155q3);
                    boolean booleanValue2 = ((Boolean) this.f29683o.getValue()).booleanValue();
                    c5155q3.m8506Y(5004770);
                    boolean m8524i2 = c5155q3.m8524i(c2880c2);
                    Object m8497O6 = c5155q3.m8497O();
                    if (m8524i2 || m8497O6 == c5112u2) {
                        z8 = false;
                        C7200F0 c7200f03 = new C7200F0(1, c2880c2, C2880c2.class, "setAutoplay", "setAutoplay(Z)V", 0, 27);
                        c5155q3.m8525i0(c7200f03);
                        m8497O6 = c7200f03;
                    } else {
                        z8 = false;
                    }
                    c5155q3.m8536q(z8);
                    AbstractC9761T2.m15934w("Autoplay next episode", "Continue when an episode finishes", booleanValue2, (InterfaceC5042c) ((AbstractC5442i) m8497O6), c5155q3, 54);
                    AbstractC9761T2.m15916e(0, c5155q3);
                    boolean booleanValue3 = ((Boolean) this.f29684p.getValue()).booleanValue();
                    c5155q3.m8506Y(5004770);
                    boolean m8524i3 = c5155q3.m8524i(c2880c2);
                    Object m8497O7 = c5155q3.m8497O();
                    if (m8524i3 || m8497O7 == c5112u2) {
                        z9 = false;
                        c7200f0 = new C7200F0(1, c2880c2, C2880c2.class, "setPlayerSeekGesture", "setPlayerSeekGesture(Z)V", 0, 28);
                        c5155q3.m8525i0(c7200f0);
                    } else {
                        c7200f0 = m8497O7;
                        z9 = false;
                    }
                    c5155q3.m8536q(z9);
                    AbstractC9761T2.m15934w("Drag to seek", "Scrub through an on-demand video", booleanValue3, (InterfaceC5042c) ((AbstractC5442i) c7200f0), c5155q3, 54);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
