package p358p;

import p349o.InterfaceC10301C;

/* renamed from: p.H */
/* loaded from: classes3.dex */
public final class C10393H extends AbstractViewOnTouchListenerC10482u0 {

    /* renamed from: v */
    public final /* synthetic */ C10405N f44327v;

    /* renamed from: w */
    public final /* synthetic */ C10411Q f44328w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10393H(C10411Q c10411q, C10411Q c10411q2, C10405N c10405n) {
        super(c10411q2);
        this.f44328w = c10411q;
        this.f44327v = c10405n;
    }

    @Override // p358p.AbstractViewOnTouchListenerC10482u0
    /* renamed from: b */
    public final InterfaceC10301C mo16484b() {
        return this.f44327v;
    }

    @Override // p358p.AbstractViewOnTouchListenerC10482u0
    /* renamed from: c */
    public final boolean mo16485c() {
        C10411Q c10411q = this.f44328w;
        if (c10411q.getInternalPopup().mo16664a()) {
            return true;
        }
        c10411q.f44375r.mo16672l(c10411q.getTextDirection(), c10411q.getTextAlignment());
        return true;
    }
}
