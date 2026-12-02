package p407v;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.C5132e0;
import p188W.C5136g0;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;

/* renamed from: v.s0 */
/* loaded from: classes.dex */
public final class C11396s0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C11400u0 f48347n;

    /* renamed from: o */
    public final /* synthetic */ float f48348o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11396s0(C11400u0 c11400u0, float f8) {
        super(1);
        this.f48347n = c11400u0;
        this.f48348o = f8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long longValue = ((Number) obj).longValue();
        C11400u0 c11400u0 = this.f48347n;
        if (!c11400u0.m18631g()) {
            C5132e0 c5132e0 = c11400u0.f48380g;
            if (c5132e0.m8391f() == Long.MIN_VALUE) {
                c5132e0.m8392g(longValue);
                ((C5136g0) c11400u0.f48374a.f10826a).setValue(Boolean.TRUE);
            }
            long m8391f = longValue - c5132e0.m8391f();
            float f8 = this.f48348o;
            if (f8 != 0.0f) {
                m8391f = AbstractC5779a.m9571N(m8391f / f8);
            }
            c11400u0.m18639o(m8391f);
            c11400u0.m18632h(m8391f, f8 == 0.0f);
        }
        return C0900B.f3255a;
    }
}
