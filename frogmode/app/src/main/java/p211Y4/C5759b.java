package p211Y4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p235b1.C6307i;
import p295i0.C7735n;

/* renamed from: Y4.b */
/* loaded from: classes3.dex */
public final class C5759b implements InterfaceC5045f {

    /* renamed from: n */
    public static final C5759b f22788n = new C5759b(0);

    /* renamed from: o */
    public static final C5759b f22789o = new C5759b(1);

    /* renamed from: p */
    public static final C5759b f22790p = new C5759b(2);

    /* renamed from: m */
    public final /* synthetic */ int f22791m;

    public /* synthetic */ C5759b(int i8) {
        this.f22791m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f22791m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Mark all read", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Nothing here yet.", AbstractC6079e.m10214e(AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 32, 0.0f, 0.0f, 13), 1.0f), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q2, 54, 0, 65016);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Nothing here yet.", AbstractC6079e.m10214e(AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 32, 0.0f, 0.0f, 13), 1.0f), ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q3, 54, 0, 65016);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
