package p035E;

import androidx.compose.p231ui.graphics.AbstractC6096a;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p170U.C4603O;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6564c;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p407v.AbstractC11324A0;
import p407v.AbstractC11330D0;
import p407v.C11326B0;
import p407v.C11328C0;
import p407v.C11394r0;
import p407v.C11400u0;

/* renamed from: E.T */
/* loaded from: classes3.dex */
public final class C0662T extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f2345n = 0;

    /* renamed from: o */
    public final /* synthetic */ Object f2346o;

    /* renamed from: p */
    public final /* synthetic */ Object f2347p;

    /* renamed from: q */
    public final /* synthetic */ Object f2348q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5044e f2349r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0662T(InterfaceC6564c interfaceC6564c, InterfaceC7738q interfaceC7738q, C0676d0 c0676d0, InterfaceC5044e interfaceC5044e, int i8) {
        super(2);
        this.f2346o = interfaceC6564c;
        this.f2347p = interfaceC7738q;
        this.f2348q = c0676d0;
        this.f2349r = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f2345n) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC0653J.m1517d((InterfaceC6564c) this.f2346o, (InterfaceC7738q) this.f2347p, (C0676d0) this.f2348q, this.f2349r, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            default:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C11328C0 c11328c0 = AbstractC11330D0.f48070a;
                    C11400u0 c11400u0 = (C11400u0) this.f2346o;
                    Object mo5284c = c11400u0.f48374a.mo5284c();
                    c5155q.m8506Y(-438678252);
                    Object obj3 = this.f2348q;
                    float f8 = AbstractC5444k.m9023c(mo5284c, obj3) ? 1.0f : 0.0f;
                    c5155q.m8536q(false);
                    Float valueOf = Float.valueOf(f8);
                    Object value = c11400u0.f48377d.getValue();
                    c5155q.m8506Y(-438678252);
                    float f9 = AbstractC5444k.m9023c(value, obj3) ? 1.0f : 0.0f;
                    c5155q.m8536q(false);
                    Float valueOf2 = Float.valueOf(f9);
                    c11400u0.m18630f();
                    c5155q.m8506Y(438406499);
                    c5155q.m8536q(false);
                    C11394r0 m18538b = AbstractC11324A0.m18538b(c11400u0, valueOf, valueOf2, (C11326B0) this.f2347p, c11328c0, c5155q, 0);
                    C7735n c7735n = C7735n.f31624m;
                    boolean m8520g = c5155q.m8520g(m18538b);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C4603O(m18538b, 1);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC7738q m10266a = AbstractC6096a.m10266a(c7735n, (InterfaceC5042c) m8497O);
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
                    ((C6928a) this.f2349r).mo360e(obj3, c5155q, 0);
                    c5155q.m8536q(true);
                }
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0662T(C11400u0 c11400u0, C11326B0 c11326b0, Object obj, C6928a c6928a) {
        super(2);
        this.f2346o = c11400u0;
        this.f2347p = c11326b0;
        this.f2348q = obj;
        this.f2349r = c6928a;
    }
}
