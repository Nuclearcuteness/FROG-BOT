package p133P4;

import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: P4.p */
/* loaded from: classes3.dex */
public final class C3525p implements InterfaceC5045f {

    /* renamed from: n */
    public static final C3525p f12811n = new C3525p(0);

    /* renamed from: o */
    public static final C3525p f12812o = new C3525p(1);

    /* renamed from: m */
    public final /* synthetic */ int f12813m;

    public /* synthetic */ C3525p(int i8) {
        this.f12813m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f12813m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Cancel", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Skip this server", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 6, 0, 131070);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
