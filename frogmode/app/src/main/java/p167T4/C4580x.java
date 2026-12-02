package p167T4;

import p008B.C0183B;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p415w.C11633D0;

/* renamed from: T4.x */
/* loaded from: classes3.dex */
public final class C4580x implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f17782m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5046g f17783n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5045f f17784o;

    /* renamed from: p */
    public final /* synthetic */ C11633D0 f17785p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f17786q;

    public /* synthetic */ C4580x(InterfaceC5046g interfaceC5046g, InterfaceC5045f interfaceC5045f, C11633D0 c11633d0, C6928a c6928a, int i8) {
        this.f17782m = i8;
        this.f17783n = interfaceC5046g;
        this.f17784o = interfaceC5045f;
        this.f17785p = c11633d0;
        this.f17786q = c6928a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f17782m) {
            case 0:
                C0183B c0183b = (C0183B) obj;
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c0183b, "$this$MidnightTvCard");
                if ((intValue & 6) == 0) {
                    intValue |= c5155q.m8520g(c0183b) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4582z.m7607f(c0183b, false, this.f17783n, this.f17784o, this.f17785p, this.f17786q, c5155q, (intValue & 14) | 48);
                }
                break;
            default:
                C0183B c0183b2 = (C0183B) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c0183b2, "$this$MidnightSheet");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c5155q2.m8520g(c0183b2) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4582z.m7607f(c0183b2, true, this.f17783n, this.f17784o, this.f17785p, this.f17786q, c5155q2, (intValue2 & 14) | 48);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
