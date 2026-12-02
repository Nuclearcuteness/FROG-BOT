package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import p017C.C0404d;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p320k5.C9180U6;
import p320k5.EnumC9062H4;

/* renamed from: l5.L3 */
/* loaded from: classes3.dex */
public final class C9691L3 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40938m;

    /* renamed from: n */
    public final /* synthetic */ EnumC9062H4 f40939n;

    public /* synthetic */ C9691L3(EnumC9062H4 enumC9062H4, int i8) {
        this.f40938m = i8;
        this.f40939n = enumC9062H4;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40938m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC9778V1.m15955q(this.f40939n.m15198a().concat(" Downloads"), null, c5155q, 0);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    int ordinal = this.f40939n.ordinal();
                    AbstractC4237E3.m7395b(ordinal != 1 ? ordinal != 4 ? "Download from an open player or reader to keep a copy here." : "Open a live channel and choose Record 5 min to keep a broadcast." : "Open a chapter and choose Save Chapter to read it offline.", AbstractC6075a.m10197h(C7735n.f31624m, 20), ((C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a)).f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q2, 48, 1572864, 65528);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
