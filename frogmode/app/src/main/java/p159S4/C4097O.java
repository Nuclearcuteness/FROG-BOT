package p159S4;

import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p329l5.AbstractC9778V1;
import p349o.AbstractC10303E;

/* renamed from: S4.O */
/* loaded from: classes3.dex */
public final class C4097O implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f15026m;

    /* renamed from: n */
    public final /* synthetic */ C4148g f15027n;

    public /* synthetic */ C4097O(C4148g c4148g, int i8) {
        this.f15026m = i8;
        this.f15027n = c4148g;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f15026m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C4148g c4148g = this.f15027n;
                    if (c4148g.f15384e || c4148g.f15386g) {
                        c5155q.m8506Y(-976987142);
                        AbstractC4167m0.m7355l(54, c5155q, "Finding titles to recommend…", true);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-976858244);
                        AbstractC4167m0.m7355l(54, c5155q, "No recommendations found.", false);
                        c5155q.m8536q(false);
                    }
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC9778V1.m15956r(AbstractC10303E.m16467u(this.f15027n.m7334c().size(), "Seasons · "), null, null, c5155q2, 0, 14);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
