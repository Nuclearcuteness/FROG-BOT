package p009B0;

import p111M6.AbstractC3095a;
import p111M6.AbstractC3097c;

/* renamed from: B0.K */
/* loaded from: classes3.dex */
public final class C0280K extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f909p;

    /* renamed from: q */
    public final /* synthetic */ C0281L f910q;

    /* renamed from: r */
    public int f911r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280K(C0281L c0281l, AbstractC3095a abstractC3095a) {
        super(abstractC3095a);
        this.f910q = c0281l;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f909p = obj;
        this.f911r |= Integer.MIN_VALUE;
        return this.f910q.m621i(0L, null, this);
    }
}
