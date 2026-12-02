package p150R4;

import java.util.Locale;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.C4272L3;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: R4.o3 */
/* loaded from: classes3.dex */
public final class C3931o3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ char f14377m;

    public C3931o3(char c6) {
        this.f14377m = c6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String valueOf = String.valueOf(this.f14377m);
            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            AbstractC4237E3.m7395b(upperCase, null, 0L, 0L, C4871t.f19474u, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16147h, c5155q, 196608, 0, 65502);
        }
        return C0900B.f3255a;
    }
}
