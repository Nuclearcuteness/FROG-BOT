package p313j7;

import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;

/* renamed from: j7.d */
/* loaded from: classes.dex */
public final class C8946d extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f37478p;

    /* renamed from: q */
    public final /* synthetic */ C8947e f37479q;

    /* renamed from: r */
    public int f37480r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8946d(C8947e c8947e, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f37479q = c8947e;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f37478p = obj;
        this.f37480r |= Integer.MIN_VALUE;
        Object m14921D = this.f37479q.m14921D(null, 0, 0L, this);
        return m14921D == EnumC2975a.f10724m ? m14921D : new C8954l(m14921D);
    }
}
