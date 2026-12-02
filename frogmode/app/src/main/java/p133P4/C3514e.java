package p133P4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import p005A4.AbstractC0165m;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p091K4.C2461i;
import p129P.AbstractC3487a;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: P4.e */
/* loaded from: classes3.dex */
public final class C3514e implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f12776m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f12777n;

    /* renamed from: o */
    public final /* synthetic */ C2461i f12778o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f12779p;

    public /* synthetic */ C3514e(InterfaceC5040a interfaceC5040a, C2461i c2461i, InterfaceC5042c interfaceC5042c, int i8) {
        this.f12776m = i8;
        this.f12777n = interfaceC5040a;
        this.f12778o = c2461i;
        this.f12779p = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f12776m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.f24408c, 20);
                    c5155q.m8506Y(5004770);
                    InterfaceC5040a interfaceC5040a = this.f12777n;
                    boolean m8520g = c5155q.m8520g(interfaceC5040a);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C3513d(0, interfaceC5040a);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10197h, (InterfaceC5042c) m8497O);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q, 6);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10269b);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    C1386i c1386i = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                    C1386i c1386i2 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i3);
                    }
                    C1386i c1386i4 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                    C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                    AbstractC4237E3.m7395b("MKissa security check", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16145f, c5155q, 6, 0, 65534);
                    AbstractC4237E3.m7395b("Complete the provider's security check once to load this episode. The result is used for this request only and is not saved. Press Back to skip this server.", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16150k, c5155q, 0, 0, 65534);
                    InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC0165m.m388K(AbstractC6079e.m10214e(c7735n, 1.0f)), 260, 0.0f, 2);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                    int i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10218i);
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
                    }
                    AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                    String str = this.f12778o.f8917b;
                    InterfaceC5042c interfaceC5042c = this.f12779p;
                    InterfaceC5040a interfaceC5040a2 = this.f12777n;
                    AbstractC3487a.m6326d(0, interfaceC5040a2, interfaceC5042c, c5155q, str);
                    c5155q.m8536q(true);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    AbstractC4362g2.m7466a(interfaceC5040a2, AbstractC3692p.m6856a(new HorizontalAlignElement(C7723b.f31597A), m6858c, AbstractC1523g.m3266b(24), 0.0f, c5155q, 0, 4), false, null, m6858c.m6860b(AbstractC4233E.m7386a(c5155q)), null, null, null, AbstractC3526q.f12814a, c5155q, 805306368, 492);
                    c5155q.m8536q(true);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4358f3.m7462a(AbstractC6079e.f24408c, null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16781n, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(126287629, new C3514e(this.f12777n, this.f12778o, this.f12779p, 0), c5155q2), c5155q2, 12582918, 122);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
