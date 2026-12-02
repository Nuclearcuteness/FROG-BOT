package p264e5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.VerticalAlignElement;
import p008B.C0217Z;
import p008B.C0253r0;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3933p0;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.C4228D;
import p162T.C4272L3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;

/* renamed from: e5.v0 */
/* loaded from: classes3.dex */
public final class C7023v0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C7012q f28319m;

    /* renamed from: n */
    public final /* synthetic */ long f28320n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f28321o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f28322p;

    /* renamed from: q */
    public final /* synthetic */ C3693q f28323q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC7738q f28324r;

    public C7023v0(C7012q c7012q, long j8, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C3693q c3693q, InterfaceC7738q interfaceC7738q) {
        this.f28319m = c7012q;
        this.f28320n = j8;
        this.f28321o = interfaceC5040a;
        this.f28322p = interfaceC5040a2;
        this.f28323q = c3693q;
        this.f28324r = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0217Z c0217z = (C0217Z) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c0217z, "$this$FlowRow");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c0217z) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7012q c7012q = this.f28319m;
            AbstractC4237E3.m7395b(c7012q.f28254c ? "Search instead for" : "Did you mean", new VerticalAlignElement(C7723b.f31609w), this.f28320n, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16151l, c5155q, 0, 0, 65528);
            InterfaceC5040a interfaceC5040a = c7012q.f28254c ? this.f28321o : this.f28322p;
            C4228D m7393h = AbstractC4233E.m7393h(c5155q);
            C3693q c3693q = this.f28323q;
            C4228D m6860b = c3693q.m6860b(m7393h);
            float f8 = 8;
            float f9 = 0;
            AbstractC4362g2.m7470e(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6075a.m10201l(this.f28324r, f8, 0.0f, 0.0f, 0.0f, 14), c3693q, AbstractC1523g.m3266b(20), 0.0f, c5155q, 0, 4), false, null, m6860b, new C0253r0(f8, f9, f8, f9), AbstractC6929b.m12224b(-1631901174, new C3933p0(9, c7012q), c5155q), c5155q, 817889280, 364);
        }
        return C0900B.f3255a;
    }
}
