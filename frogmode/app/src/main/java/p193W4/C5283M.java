package p193W4;

import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3488b;
import p162T.AbstractC4237E3;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p180V0.C4873v;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: W4.M */
/* loaded from: classes3.dex */
public final class C5283M implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ long f21344m;

    public C5283M(long j8) {
        this.f21344m = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C4873v c4873v = AbstractC4860i.f19449o;
            AbstractC4237E3.m7395b("PAGE SELECT", null, this.f21344m, AbstractC3488b.m6368I(12), null, c4873v, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 3078, 0, 130994);
            AbstractC4237E3.m7395b("Jump back in.", null, 0L, 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 196614, 0, 131038);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
