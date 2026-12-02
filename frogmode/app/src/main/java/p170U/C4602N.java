package p170U;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p078J.AbstractC1853e;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6452g;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: U.N */
/* loaded from: classes3.dex */
public final class C4602N extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f17843n;

    /* renamed from: o */
    public final /* synthetic */ long f17844o;

    /* renamed from: p */
    public final /* synthetic */ Object f17845p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4602N(long j8, Object obj, int i8) {
        super(2);
        this.f17843n = i8;
        this.f17844o = j8;
        this.f17845p = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17843n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4610W.m7673c(this.f17844o, (InterfaceC5044e) this.f17845p, c5155q, 0);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4610W.m7673c(this.f17844o, (InterfaceC5044e) this.f17845p, c5155q2, 0);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    long j8 = this.f17844o;
                    if (j8 != 9205357640488583168L) {
                        c5155q3.m8506Y(1828881000);
                        InterfaceC7738q m10220k = AbstractC6079e.m10220k((InterfaceC7738q) this.f17845p, AbstractC6452g.m11071b(j8), AbstractC6452g.m11070a(j8), 0.0f, 0.0f, 12);
                        InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31600n, false);
                        int i8 = c5155q3.f20740P;
                        InterfaceC5142j0 m8533n = c5155q3.m8533n();
                        InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10220k);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j = C1390k.f4891b;
                        c5155q3.m8513c0();
                        if (c5155q3.f20739O) {
                            c5155q3.m8532m(c1388j);
                        } else {
                            c5155q3.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m587e);
                        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
                        C1386i c1386i = C1390k.f4896g;
                        if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i8))) {
                            AbstractC10303E.m16437A(i8, c5155q3, i8, c1386i);
                        }
                        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
                        AbstractC1853e.m3914b(0, 1, c5155q3, null);
                        c5155q3.m8536q(true);
                        c5155q3.m8536q(false);
                    } else {
                        c5155q3.m8506Y(1829217412);
                        AbstractC1853e.m3914b(0, 0, c5155q3, (InterfaceC7738q) this.f17845p);
                        c5155q3.m8536q(false);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
