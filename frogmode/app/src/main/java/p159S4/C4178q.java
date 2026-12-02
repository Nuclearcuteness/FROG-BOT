package p159S4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: S4.q */
/* loaded from: classes.dex */
public final /* synthetic */ class C4178q implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15615m;

    /* renamed from: n */
    public final /* synthetic */ Media f15616n;

    /* renamed from: o */
    public final /* synthetic */ int f15617o;

    public /* synthetic */ C4178q(Media media, int i8, int i9) {
        this.f15615m = i9;
        this.f15616n = media;
        this.f15617o = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f15615m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).intValue();
        switch (i8) {
            case 0:
                AbstractC4167m0.m7358o(this.f15616n, c5155q, AbstractC5157r.m8587h0(this.f15617o | 1));
                break;
            case 1:
                AbstractC4167m0.m7356m(this.f15616n, c5155q, AbstractC5157r.m8587h0(this.f15617o | 1));
                break;
            default:
                AbstractC4167m0.m7356m(this.f15616n, c5155q, AbstractC5157r.m8587h0(this.f15617o | 1));
                break;
        }
        return C0900B.f3255a;
    }
}
