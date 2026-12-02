package p150R4;

import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: R4.K0 */
/* loaded from: classes3.dex */
public final class C3795K0 implements InterfaceC5045f {

    /* renamed from: n */
    public static final C3795K0 f13745n = new C3795K0(0);

    /* renamed from: m */
    public final /* synthetic */ int f13746m;

    public /* synthetic */ C3795K0(int i8) {
        this.f13746m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f13746m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Details", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Clear search", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 0, 0, 131070);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
