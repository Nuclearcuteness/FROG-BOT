package p167T4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.C4272L3;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: T4.G */
/* loaded from: classes3.dex */
public final class C4532G implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ float f17531m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5044e f17532n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5044e f17533o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f17534p;

    /* renamed from: q */
    public final /* synthetic */ boolean f17535q;

    /* renamed from: r */
    public final /* synthetic */ String f17536r;

    /* renamed from: s */
    public final /* synthetic */ long f17537s;

    /* renamed from: t */
    public final /* synthetic */ String f17538t;

    /* renamed from: u */
    public final /* synthetic */ long f17539u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f17540v;

    public C4532G(float f8, InterfaceC5044e interfaceC5044e, InterfaceC5044e interfaceC5044e2, C6928a c6928a, boolean z8, String str, long j8, String str2, long j9, InterfaceC5122Z interfaceC5122Z) {
        this.f17531m = f8;
        this.f17532n = interfaceC5044e;
        this.f17533o = interfaceC5044e2;
        this.f17534p = c6928a;
        this.f17535q = z8;
        this.f17536r = str;
        this.f17537s = j8;
        this.f17538t = str2;
        this.f17539u = j9;
        this.f17540v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7735n c7735n;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            float f8 = 16;
            float f9 = 9;
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n2, 1.0f), this.f17531m, 0.0f, 2), f8, f9, f8, f9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10200k);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            c5155q.m8506Y(327787619);
            InterfaceC5044e interfaceC5044e = this.f17532n;
            if (interfaceC5044e != null) {
                interfaceC5044e.mo3i(c5155q, 0);
                AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10225p(c7735n2, 12));
            }
            c5155q.m8536q(false);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, layoutWeightElement);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(this.f17536r, null, this.f17537s, 0L, (this.f17535q || ((Boolean) this.f17540v.getValue()).booleanValue()) ? C4871t.f19470q : C4871t.f19469p, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16150k, c5155q, 0, 3120, 55258);
            C5155q c5155q2 = c5155q;
            c5155q2.m8506Y(-352914378);
            String str = this.f17538t;
            if (str != null) {
                c7735n = c7735n2;
                AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n2, 0.0f, 2, 0.0f, 0.0f, 13), this.f17539u, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, c5155q2, 48, 3120, 55288);
                c5155q2 = c5155q2;
            } else {
                c7735n = c7735n2;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n, 10));
            this.f17533o.mo3i(c5155q2, 0);
            this.f17534p.mo3i(c5155q2, 0);
            c5155q2.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
