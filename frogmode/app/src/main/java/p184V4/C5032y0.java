package p184V4;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p082J4.AbstractC1918l;
import p109M4.C3020P;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.AbstractC3918m0;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.C4224C0;
import p162T.C4370i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p291h5.EnumC7597b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: V4.y0 */
/* loaded from: classes.dex */
public final class C5032y0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC5040a f20425m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f20426n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f20427o;

    /* renamed from: p */
    public final /* synthetic */ boolean f20428p;

    public C5032y0(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, boolean z8) {
        this.f20425m = interfaceC5040a;
        this.f20426n = interfaceC5040a2;
        this.f20427o = interfaceC5040a3;
        this.f20428p = z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TopAppBar");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(AbstractC1918l.f6937b, c5155q);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
            C7735n c7735n = C7735n.f31624m;
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n, m6858c, c1522f, 0.0f, c5155q, 6, 4);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            AbstractC4362g2.m7468c(this.f20425m, AbstractC3918m0.m7097a(m6856a, ((C4370i0) c5155q.m8530l(c5115v0)).f16768a), false, m6866h, AbstractC6929b.m12224b(-1762060790, new C5029x0(m8606z), c5155q), c5155q, 196608, 20);
            InterfaceC7738q m7097a = AbstractC3918m0.m7097a(AbstractC6577C.m11708U(EnumC7597b.f31361p), ((C4370i0) c5155q.m8530l(c5115v0)).f16768a);
            boolean z8 = this.f20428p;
            AbstractC4362g2.m7468c(this.f20426n, m7097a, false, null, AbstractC6929b.m12224b(-1931225869, new C3020P(9, z8), c5155q), c5155q, 196608, 28);
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
            C4224C0 m6866h2 = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q));
            AbstractC4362g2.m7468c(this.f20427o, AbstractC3918m0.m7097a(AbstractC3692p.m6856a(c7735n, m6858c2, c1522f, 0.0f, c5155q, 6, 4), ((C4370i0) c5155q.m8530l(c5115v0)).f16768a), false, m6866h2, AbstractC6929b.m12224b(2122044114, new C3020P(10, z8), c5155q), c5155q, 196608, 20);
        }
        return C0900B.f3255a;
    }
}
