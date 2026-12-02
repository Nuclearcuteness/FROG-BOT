package p078J;

import androidx.compose.p231ui.input.key.AbstractC6097a;
import p112N.C3117N;
import p112N.C3124V;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: J.D0 */
/* loaded from: classes3.dex */
public final class C1801D0 extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ C1860h0 f6430n;

    /* renamed from: o */
    public final /* synthetic */ C3117N f6431o;

    /* renamed from: p */
    public final /* synthetic */ C5176B f6432p;

    /* renamed from: q */
    public final /* synthetic */ boolean f6433q;

    /* renamed from: r */
    public final /* synthetic */ boolean f6434r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5207u f6435s;

    /* renamed from: t */
    public final /* synthetic */ C1840X0 f6436t;

    /* renamed from: u */
    public final /* synthetic */ C1798C f6437u;

    /* renamed from: v */
    public final /* synthetic */ int f6438v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1801D0(C1860h0 c1860h0, C3117N c3117n, C5176B c5176b, boolean z8, boolean z9, InterfaceC5207u interfaceC5207u, C1840X0 c1840x0, C1798C c1798c, int i8) {
        super(3);
        this.f6430n = c1860h0;
        this.f6431o = c3117n;
        this.f6432p = c5176b;
        this.f6433q = z8;
        this.f6434r = z9;
        this.f6435s = interfaceC5207u;
        this.f6436t = c1840x0;
        this.f6437u = c1798c;
        this.f6438v = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        c5155q.m8506Y(851809892);
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = new C3124V();
            c5155q.m8525i0(m8497O);
        }
        C3124V c3124v = (C3124V) m8497O;
        Object m8497O2 = c5155q.m8497O();
        if (m8497O2 == c5112u) {
            m8497O2 = new C1829S();
            c5155q.m8525i0(m8497O2);
        }
        C1860h0 c1860h0 = this.f6430n;
        C3117N c3117n = this.f6431o;
        C5176B c5176b = this.f6432p;
        InterfaceC5207u interfaceC5207u = this.f6435s;
        C1840X0 c1840x0 = this.f6436t;
        C1797B0 c1797b0 = new C1797B0(c1860h0, c3117n, c5176b, this.f6433q, this.f6434r, c3124v, interfaceC5207u, c1840x0, (C1829S) m8497O2, this.f6437u, this.f6438v);
        C7735n c7735n = C7735n.f31624m;
        boolean m8524i = c5155q.m8524i(c1797b0);
        Object m8497O3 = c5155q.m8497O();
        if (m8524i || m8497O3 == c5112u) {
            C1799C0 c1799c0 = new C1799C0(1, c1797b0, C1797B0.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 0);
            c5155q.m8525i0(c1799c0);
            m8497O3 = c1799c0;
        }
        InterfaceC7738q m10268a = AbstractC6097a.m10268a(c7735n, (InterfaceC5042c) ((AbstractC5442i) m8497O3));
        c5155q.m8536q(false);
        return m10268a;
    }
}
