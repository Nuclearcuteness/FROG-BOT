package p150R4;

import com.anilili.data.model.EpisodeItem;
import p041E6.C0900B;
import p125O4.C3419n0;
import p159S4.AbstractC4107R1;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p257d5.AbstractC6870h;
import p295i0.InterfaceC7738q;
import p304j$.time.YearMonth;

/* renamed from: R4.j1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3904j1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14256m;

    /* renamed from: n */
    public final /* synthetic */ boolean f14257n;

    /* renamed from: o */
    public final /* synthetic */ Object f14258o;

    /* renamed from: p */
    public final /* synthetic */ int f14259p;

    /* renamed from: q */
    public final /* synthetic */ Object f14260q;

    public /* synthetic */ C3904j1(C3419n0 c3419n0, InterfaceC7738q interfaceC7738q, boolean z8, int i8) {
        this.f14256m = 0;
        this.f14260q = c3419n0;
        this.f14258o = interfaceC7738q;
        this.f14257n = z8;
        this.f14259p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        Integer num = (Integer) obj2;
        switch (this.f14256m) {
            case 0:
                num.getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14259p | 1);
                AbstractC3780G1.m7040t((C3419n0) this.f14260q, (InterfaceC7738q) this.f14258o, this.f14257n, c5155q, m8587h0);
                break;
            case 1:
                num.getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14259p | 1);
                AbstractC4107R1.m7283l((EpisodeItem) this.f14260q, this.f14257n, (InterfaceC7738q) this.f14258o, c5155q, m8587h02);
                break;
            default:
                num.intValue();
                AbstractC6870h.m12186c((YearMonth) this.f14260q, this.f14257n, (InterfaceC5042c) this.f14258o, c5155q, AbstractC5157r.m8587h0(this.f14259p | 1));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3904j1(Object obj, boolean z8, Object obj2, int i8, int i9) {
        this.f14256m = i9;
        this.f14260q = obj;
        this.f14257n = z8;
        this.f14258o = obj2;
        this.f14259p = i8;
    }
}
