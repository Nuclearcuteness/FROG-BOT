package p150R4;

import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: R4.h2 */
/* loaded from: classes3.dex */
public final class C3895h2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14216m;

    /* renamed from: n */
    public final /* synthetic */ C3855Z1 f14217n;

    public /* synthetic */ C3895h2(C3855Z1 c3855z1, int i8) {
        this.f14216m = i8;
        this.f14217n = c3855z1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14216m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b(this.f14217n.f14024b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b(this.f14217n.f14024b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 0, 0, 131070);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
