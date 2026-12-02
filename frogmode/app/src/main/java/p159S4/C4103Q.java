package p159S4;

import com.anilili.data.model.Media;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: S4.Q */
/* loaded from: classes3.dex */
public final class C4103Q implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ long f15087m;

    /* renamed from: n */
    public final /* synthetic */ Media f15088n;

    public C4103Q(long j8, Media media) {
        this.f15087m = j8;
        this.f15088n = media;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4167m0.m7357n(this.f15087m, this.f15088n.getNextAiringEpisode().getEpisode(), c5155q, 0);
        }
        return C0900B.f3255a;
    }
}
