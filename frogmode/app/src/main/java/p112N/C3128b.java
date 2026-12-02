package p112N;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0220b;
import p008B.AbstractC0261v0;
import p008B.C0216Y;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6452g;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: N.b */
/* loaded from: classes3.dex */
public final class C3128b extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ long f11203n;

    /* renamed from: o */
    public final /* synthetic */ boolean f11204o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f11205p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC3138l f11206q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3128b(long j8, boolean z8, InterfaceC7738q interfaceC7738q, InterfaceC3138l interfaceC3138l) {
        super(2);
        this.f11203n = j8;
        this.f11204o = z8;
        this.f11205p = interfaceC7738q;
        this.f11206q = interfaceC3138l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C5112U c5112u = C5145l.f20694a;
            InterfaceC3138l interfaceC3138l = this.f11206q;
            boolean z8 = this.f11204o;
            long j8 = this.f11203n;
            if (j8 != 9205357640488583168L) {
                c5155q.m8506Y(-837727128);
                C0216Y c0216y = z8 ? AbstractC0220b.f768b : AbstractC0220b.f767a;
                InterfaceC7738q m10220k = AbstractC6079e.m10220k(this.f11205p, AbstractC6452g.m11071b(j8), AbstractC6452g.m11070a(j8), 0.0f, 0.0f, 12);
                C0265x0 m589b = AbstractC0261v0.m589b(c0216y, C7723b.f31608v, c5155q, 0);
                int i8 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10220k);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                    AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                C7735n c7735n = C7735n.f31624m;
                boolean m8524i = c5155q.m8524i(interfaceC3138l);
                Object m8497O = c5155q.m8497O();
                if (m8524i || m8497O == c5112u) {
                    m8497O = new C3127a(interfaceC3138l, 0);
                    c5155q.m8525i0(m8497O);
                }
                AbstractC4002a.m7161c(6, (InterfaceC5040a) m8497O, c5155q, c7735n, z8);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-836867312);
                boolean m8524i2 = c5155q.m8524i(interfaceC3138l);
                Object m8497O2 = c5155q.m8497O();
                if (m8524i2 || m8497O2 == c5112u) {
                    m8497O2 = new C3127a(interfaceC3138l, 1);
                    c5155q.m8525i0(m8497O2);
                }
                AbstractC4002a.m7161c(0, (InterfaceC5040a) m8497O2, c5155q, this.f11205p, z8);
                c5155q.m8536q(false);
            }
        }
        return C0900B.f3255a;
    }
}
