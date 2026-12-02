package p329l5;

import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;
import p320k5.EnumC9336k8;
import p399u.C11187j;

/* renamed from: l5.f7 */
/* loaded from: classes3.dex */
public final class C9878f7 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ C9181U7 f42073m;

    /* renamed from: n */
    public final /* synthetic */ boolean f42074n;

    public C9878f7(C9181U7 c9181u7, boolean z8) {
        this.f42073m = c9181u7;
        this.f42074n = z8;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        EnumC9336k8 enumC9336k8 = (EnumC9336k8) obj2;
        C5155q c5155q = (C5155q) obj3;
        ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C11187j) obj, "$this$AnimatedContent");
        AbstractC5444k.m9028h(enumC9336k8, "tab");
        int ordinal = enumC9336k8.ordinal();
        C9181U7 c9181u7 = this.f42073m;
        if (ordinal == 0) {
            c5155q.m8506Y(14106510);
            AbstractC9802X7.m16002o(c9181u7, this.f42074n, c5155q, 0);
            c5155q.m8536q(false);
        } else if (ordinal == 1) {
            c5155q.m8506Y(14108426);
            AbstractC9802X7.m16009v(c9181u7, c5155q, 0);
            c5155q.m8536q(false);
        } else if (ordinal == 2) {
            c5155q.m8506Y(14110317);
            AbstractC9802X7.m15999l(c9181u7, c5155q, 0);
            c5155q.m8536q(false);
        } else if (ordinal == 3) {
            c5155q.m8506Y(14112138);
            AbstractC9802X7.m16004q(c9181u7, c5155q, 0);
            c5155q.m8536q(false);
        } else {
            if (ordinal != 4) {
                throw AbstractC0165m.m411w(14105365, c5155q, false);
            }
            c5155q.m8506Y(14113996);
            AbstractC9761T2.m15929r(c9181u7, c5155q, 0);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
