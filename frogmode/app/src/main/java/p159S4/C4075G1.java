package p159S4;

import com.anilili.data.model.EpisodeItem;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: S4.G1 */
/* loaded from: classes3.dex */
public final class C4075G1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ EpisodeItem f14931q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f14932r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f14933s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4075G1(EpisodeItem episodeItem, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14931q = episodeItem;
        this.f14932r = interfaceC5040a;
        this.f14933s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C4075G1 c4075g1 = (C4075G1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c4075g1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4075G1(this.f14931q, this.f14932r, this.f14933s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        EpisodeItem episodeItem = this.f14931q;
        if (episodeItem != null) {
            String pipeId = episodeItem.getPipeId();
            float f8 = AbstractC4107R1.f15105a;
            this.f14933s.setValue(pipeId);
            this.f14932r.mo15a();
        }
        return C0900B.f3255a;
    }
}
