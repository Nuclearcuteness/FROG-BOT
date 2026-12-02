package p070I0;

import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;

/* renamed from: I0.a0 */
/* loaded from: classes3.dex */
public final class C1586a0 extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f5596p;

    /* renamed from: q */
    public final /* synthetic */ C1592c0 f5597q;

    /* renamed from: r */
    public int f5598r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1586a0(C1592c0 c1592c0, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f5597q = c1592c0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f5596p = obj;
        this.f5598r |= Integer.MIN_VALUE;
        this.f5597q.m3531a(null, this);
        return EnumC2975a.f10724m;
    }
}
