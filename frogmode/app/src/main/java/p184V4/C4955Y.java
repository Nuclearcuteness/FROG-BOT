package p184V4;

import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.C4272L3;
import p180V0.C4871t;
import p186V6.InterfaceC5045f;
import p188W.C5115V0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p359p0.C10548x;

/* renamed from: V4.Y */
/* loaded from: classes3.dex */
public final class C4955Y implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f19932m;

    /* renamed from: n */
    public final /* synthetic */ int f19933n;

    public C4955Y(int i8, int i9) {
        this.f19932m = i8;
        this.f19933n = i9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$HeroPill");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String valueOf = String.valueOf(this.f19932m + 1);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(valueOf, null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16153n, c5155q, 196608, 0, 65502);
            AbstractC4237E3.m7395b(" / " + this.f19933n, null, C10548x.m17061c(0.7f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, 384, 0, 65530);
        }
        return C0900B.f3255a;
    }
}
