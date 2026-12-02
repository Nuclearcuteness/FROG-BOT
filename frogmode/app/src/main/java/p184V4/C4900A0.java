package p184V4;

import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.Locale;
import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.C4272L3;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;

/* renamed from: V4.A0 */
/* loaded from: classes3.dex */
public final class C4900A0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f19612m = 1;

    /* renamed from: n */
    public final /* synthetic */ String f19613n;

    /* renamed from: o */
    public final /* synthetic */ boolean f19614o;

    public C4900A0(String str, boolean z8) {
        this.f19613n = str;
        this.f19614o = z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str;
        C3617M c3617m;
        switch (this.f19612m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$OutlinedButton");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(1610400334);
                    boolean z8 = this.f19614o;
                    if (z8) {
                        C7735n c7735n = C7735n.f31624m;
                        AbstractC4352e2.m7457b(2, 0, 390, 26, 0L, 0L, c5155q, AbstractC6079e.m10221l(c7735n, 16));
                        AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10225p(c7735n, 8));
                    }
                    c5155q.m8536q(false);
                    if (z8) {
                        str = "Loading…";
                    } else {
                        str = "Load More " + this.f19613n;
                    }
                    AbstractC4237E3.m7395b(str, null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 196608, 0, 131038);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$OutlinedButton");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String upperCase = this.f19613n.toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    if (this.f19614o) {
                        c5155q2.m8506Y(654253755);
                        c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
                    } else {
                        c5155q2.m8506Y(654255098);
                        c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16152m;
                    }
                    c5155q2.m8536q(false);
                    AbstractC4237E3.m7395b(upperCase, null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q2, 196608, 0, 65502);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C4900A0(boolean z8, String str) {
        this.f19614o = z8;
        this.f19613n = str;
    }
}
