package p167T4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: T4.a0 */
/* loaded from: classes3.dex */
public final class C4552a0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f17664m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5044e f17665n;

    public /* synthetic */ C4552a0(InterfaceC5044e interfaceC5044e, int i8) {
        this.f17664m = i8;
        this.f17665n = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17664m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    this.f17665n.mo3i(c5155q, 0);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    this.f17665n.mo3i(c5155q2, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
