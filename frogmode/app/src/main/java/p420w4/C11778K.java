package p420w4;

import java.util.List;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p100L4.EnumC2950x;
import p129P.AbstractC3489c;
import p141Q4.C3693q;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p194W5.AbstractC5427e;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: w4.K */
/* loaded from: classes3.dex */
public final class C11778K implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f49923m;

    /* renamed from: n */
    public final /* synthetic */ Object f49924n;

    /* renamed from: o */
    public final /* synthetic */ Object f49925o;

    public /* synthetic */ C11778K(Object obj, int i8, Object obj2) {
        this.f49923m = i8;
        this.f49924n = obj;
        this.f49925o = obj2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f49924n;
        Object obj4 = this.f49925o;
        switch (this.f49923m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AbstractC4239F0.m7398b(((EnumC11818m0) obj3).f50066p, (String) obj4, null, 0L, c5155q, 0, 12);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC5427e.m8934r(), EnumC2950x.m5230b((EnumC2950x) obj3) ? "Anime al azar" : "Random anime", null, ((C3693q) obj4).m6864f(C10548x.m17061c(0.78f, C10548x.f44717e)), c5155q2, 0, 4);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    C11428g m6446Z = AbstractC3489c.m6446Z();
                    List list = AbstractC11802e0.f50029a;
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj4;
                    AbstractC4239F0.m7398b(m6446Z, ((Number) interfaceC5122Z.getValue()).intValue() > 0 ? AbstractC0203L.m513n("Notifications, ", ((Number) interfaceC5122Z.getValue()).intValue(), " unread") : "Notifications", null, ((C3693q) obj3).m6864f(C10548x.m17061c(0.78f, C10548x.f44717e)), c5155q3, 0, 4);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
