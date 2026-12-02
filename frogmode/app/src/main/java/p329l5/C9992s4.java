package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5274J;
import p193W4.C5359i2;
import p193W4.C5411w;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9256c8;

/* renamed from: l5.s4 */
/* loaded from: classes3.dex */
public final class C9992s4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ int f42808q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f42809r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f42810s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42811t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42812u;

    /* renamed from: v */
    public final /* synthetic */ C5274J f42813v;

    /* renamed from: w */
    public final /* synthetic */ C9132P2 f42814w;

    /* renamed from: x */
    public final /* synthetic */ C5411w f42815x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9992s4(int i8, C9181U7 c9181u7, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5274J c5274j, C9132P2 c9132p2, C5411w c5411w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42808q = i8;
        this.f42809r = c9181u7;
        this.f42810s = c5130d0;
        this.f42811t = interfaceC5122Z;
        this.f42812u = interfaceC5122Z2;
        this.f42813v = c5274j;
        this.f42814w = c9132p2;
        this.f42815x = c5411w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9992s4 c9992s4 = (C9992s4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9992s4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9992s4(this.f42808q, this.f42809r, this.f42810s, this.f42811t, this.f42812u, this.f42813v, this.f42814w, this.f42815x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f42810s.m8390g(this.f42808q);
        this.f42811t.setValue(null);
        this.f42809r.f38641c.m15204c();
        C5359i2 c5359i2 = (C5359i2) this.f42812u.getValue();
        if (c5359i2 != null) {
            C9256c8 c9256c8 = C9256c8.f39014a;
            this.f42813v.m8795i(C9256c8.m15400j(this.f42814w), c5359i2, this.f42815x);
        }
        return C0900B.f3255a;
    }
}
