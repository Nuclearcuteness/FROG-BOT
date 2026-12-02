package p150R4;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p141Q4.C3693q;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: R4.v3 */
/* loaded from: classes3.dex */
public final class C3966v3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f14585m;

    /* renamed from: n */
    public final /* synthetic */ float f14586n;

    /* renamed from: o */
    public final /* synthetic */ C3693q f14587o;

    public C3966v3(boolean z8, float f8, C3693q c3693q) {
        this.f14585m = z8;
        this.f14586n = f8;
        this.f14587o = c3693q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z8 = this.f14585m;
            AbstractC3487a.m6338j(z8, this.f14586n, null, this.f14587o.m6864f(AbstractC3487a.m6347n0(z8, c5155q)), c5155q, 0, 4);
        }
        return C0900B.f3255a;
    }
}
