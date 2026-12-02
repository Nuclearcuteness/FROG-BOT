package p159S4;

import com.anilili.data.model.Media;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: S4.H */
/* loaded from: classes3.dex */
public final class C4076H implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14934m;

    /* renamed from: n */
    public final /* synthetic */ Media f14935n;

    public /* synthetic */ C4076H(int i8, Media media) {
        this.f14934m = i8;
        this.f14935n = media;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f14934m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4167m0.m7356m(this.f14935n, c5155q, Media.$stable);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4167m0.m7358o(this.f14935n, c5155q2, Media.$stable);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4167m0.m7354k(this.f14935n.getGenres(), c5155q3, 0);
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4167m0.m7344a(this.f14935n.getDescription(), c5155q4, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
