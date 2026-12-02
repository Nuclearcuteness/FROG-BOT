package p008B;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import p035E.AbstractC0653J;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p162T.AbstractC4369i;
import p179V.AbstractC4832m;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: B.N */
/* loaded from: classes3.dex */
public final class C0206N extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f718n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f719o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0206N(C6928a c6928a, int i8, byte b8) {
        super(2);
        this.f718n = i8;
        this.f719o = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7735n c7735n = C7735n.f31624m;
        C0900B c0900b = C0900B.f3255a;
        C6928a c6928a = this.f719o;
        switch (this.f718n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c6928a.mo360e(C0217Z.f761a, c5155q, 6);
                }
                return c0900b;
            case 1:
                ((Number) obj2).intValue();
                AbstractC0653J.m1519f(c6928a, (C5155q) obj, AbstractC5157r.m8587h0(7));
                return c0900b;
            case 2:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
                    }
                    InterfaceC7738q mo483j = AbstractC6075a.m10196g(new LayoutWeightElement(1.0f, false), AbstractC4369i.f16744g).mo483j(new HorizontalAlignElement(C7723b.f31611y));
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i8 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    c6928a.mo3i(c5155q2, 0);
                    c5155q2.m8536q(true);
                }
                return c0900b;
            case 3:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(439);
                float f8 = AbstractC4369i.f16738a;
                float f9 = AbstractC4369i.f16738a;
                AbstractC4369i.m7483b(c6928a, (C5155q) obj, m8587h0);
                return c0900b;
            case 4:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
                    int i9 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j2);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q3, i9, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c2);
                    c6928a.mo360e(C0183B.f648a, c5155q3, 6);
                    c5155q3.m8536q(true);
                }
                return c0900b;
            case 5:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    InterfaceC7738q m10211b = AbstractC6079e.m10211b(c7735n, AbstractC4832m.f19315d, 0.0f, 2);
                    InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i10 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, m10211b);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j3);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m587e2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q4, i10, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c3);
                    c6928a.mo3i(c5155q4, 0);
                    c5155q4.m8536q(true);
                }
                return c0900b;
            default:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    InterfaceC7738q m10211b2 = AbstractC6079e.m10211b(c7735n, AbstractC4832m.f19316e, 0.0f, 2);
                    InterfaceC0997J m587e3 = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i11 = c5155q5.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q5.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q5, m10211b2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j4 = C1390k.f4891b;
                    c5155q5.m8513c0();
                    if (c5155q5.f20739O) {
                        c5155q5.m8532m(c1388j4);
                    } else {
                        c5155q5.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m587e3);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n4);
                    C1386i c1386i4 = C1390k.f4896g;
                    if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q5, i11, c1386i4);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c4);
                    c6928a.mo3i(c5155q5, 0);
                    c5155q5.m8536q(true);
                }
                return c0900b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0206N(C6928a c6928a, int i8, int i9) {
        super(2);
        this.f718n = i9;
        switch (i9) {
            case 3:
                float f8 = AbstractC4369i.f16738a;
                float f9 = AbstractC4369i.f16738a;
                this.f719o = c6928a;
                super(2);
                break;
            default:
                this.f719o = c6928a;
                break;
        }
    }
}
