package p170U;

import androidx.compose.p231ui.graphics.AbstractC6096a;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p137Q0.C3617M;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p407v.C11394r0;

/* renamed from: U.P */
/* loaded from: classes3.dex */
public final class C4604P extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ C11394r0 f17848n;

    /* renamed from: o */
    public final /* synthetic */ long f17849o;

    /* renamed from: p */
    public final /* synthetic */ C3617M f17850p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5044e f17851q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4604P(C11394r0 c11394r0, long j8, C3617M c3617m, InterfaceC5044e interfaceC5044e) {
        super(3);
        this.f17848n = c11394r0;
        this.f17849o = j8;
        this.f17850p = c3617m;
        this.f17851q = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(interfaceC7738q) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C11394r0 c11394r0 = this.f17848n;
            boolean m8520g = c5155q.m8520g(c11394r0);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C4603O(c11394r0, 0);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC7738q m10266a = AbstractC6096a.m10266a(interfaceC7738q, (InterfaceC5042c) m8497O);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10266a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC4610W.m7672b(this.f17849o, this.f17850p, this.f17851q, c5155q, 0);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
