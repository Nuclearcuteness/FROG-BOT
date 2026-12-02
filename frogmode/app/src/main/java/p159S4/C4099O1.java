package p159S4;

import com.anilili.data.model.EpisodeItem;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;

/* renamed from: S4.O1 */
/* loaded from: classes3.dex */
public final class C4099O1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15034m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15035n;

    /* renamed from: o */
    public final /* synthetic */ EpisodeItem f15036o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f15037p;

    public C4099O1(int i8, InterfaceC5042c interfaceC5042c, EpisodeItem episodeItem, C5130d0 c5130d0) {
        this.f15034m = i8;
        this.f15035n = interfaceC5042c;
        this.f15036o = episodeItem;
        this.f15037p = c5130d0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        float f8 = AbstractC4107R1.f15105a;
        this.f15037p.m8390g(this.f15034m);
        this.f15035n.mo350c(this.f15036o);
        return C0900B.f3255a;
    }
}
