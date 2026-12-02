package p184V4;

import p041E6.C0900B;
import p162T.AbstractC4454z;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p261e0.AbstractC6929b;

/* renamed from: V4.x0 */
/* loaded from: classes.dex */
public final class C5029x0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC5122Z f20416m;

    public C5029x0(InterfaceC5122Z interfaceC5122Z) {
        this.f20416m = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z interfaceC5122Z = this.f20416m;
            AbstractC4454z.m7521b(AbstractC6929b.m12224b(1110393474, new C5026w0(0, interfaceC5122Z), c5155q), null, AbstractC6929b.m12224b(81221636, new C5026w0(1, interfaceC5122Z), c5155q), c5155q, 390);
        }
        return C0900B.f3255a;
    }
}
