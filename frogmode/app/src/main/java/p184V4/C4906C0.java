package p184V4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p129P.AbstractC3487a;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3954t1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: V4.C0 */
/* loaded from: classes3.dex */
public final class C4906C0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ float f19652m;

    /* renamed from: n */
    public final /* synthetic */ boolean f19653n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f19654o;

    public C4906C0(float f8, boolean z8, InterfaceC5040a interfaceC5040a) {
        this.f19652m = f8;
        this.f19653n = z8;
        this.f19654o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        C5155q c5155q;
        C5155q c5155q2 = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            C7735n c7735n = C7735n.f31624m;
            float f8 = this.f19652m;
            float f9 = 12;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(AbstractC6079e.m10225p(AbstractC6079e.m10216g(c7735n, 1.4f * f8), f8 * 0.85f), m6858c, AbstractC1523g.m3266b(f9), 0.0f, c5155q2, 0, 4), AbstractC1523g.m3266b(f9));
            AbstractC5148m0 abstractC5148m0 = AbstractC4380k0.f16860a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m6858c.m6859a(C10548x.m17061c(0.5f, ((C4370i0) c5155q2.m8530l(abstractC5148m0)).f16785r)), AbstractC10513V.f44630a);
            boolean z9 = this.f19653n;
            boolean z10 = !z9;
            c5155q2.m8506Y(5004770);
            InterfaceC5040a interfaceC5040a = this.f19654o;
            boolean m8520g = c5155q2.m8520g(interfaceC5040a);
            Object m8497O = c5155q2.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C3954t1(1, interfaceC5040a);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m10176b, z10, null, null, (InterfaceC5040a) m8497O, 6);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i8 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10179e);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(interfaceC5040a2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(interfaceC5040a2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            if (z9) {
                c5155q2.m8506Y(-183951177);
                z8 = z9;
                AbstractC4352e2.m7457b(2, 0, 390, 26, 0L, 0L, c5155q2, AbstractC6079e.m10221l(c7735n, 22));
                c5155q2.m8536q(false);
                c5155q = c5155q2;
            } else {
                z8 = z9;
                c5155q2.m8506Y(-183675680);
                AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), "Load More", null, m6858c.m6864f(((C4370i0) c5155q2.m8530l(abstractC5148m0)).f16768a), c5155q2, 48, 4);
                c5155q = c5155q2;
                c5155q.m8536q(false);
            }
            String str = z8 ? "Loading…" : "Load More";
            C5155q c5155q3 = c5155q;
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 0.0f, 4, 0.0f, 0.0f, 13), m6858c.m6864f(((C4370i0) c5155q.m8530l(abstractC5148m0)).f16768a), 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q3, 196656, 0, 65496);
            c5155q3.m8536q(true);
            c5155q3.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
