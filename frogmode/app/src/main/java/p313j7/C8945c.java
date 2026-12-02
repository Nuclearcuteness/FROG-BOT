package p313j7;

import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;

/* renamed from: j7.c */
/* loaded from: classes.dex */
public final class C8945c extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f37475p;

    /* renamed from: q */
    public final /* synthetic */ C8947e f37476q;

    /* renamed from: r */
    public int f37477r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8945c(C8947e c8947e, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f37476q = c8947e;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f37475p = obj;
        this.f37477r |= Integer.MIN_VALUE;
        Object m14914C = C8947e.m14914C(this.f37476q, this);
        return m14914C == EnumC2975a.f10724m ? m14914C : new C8954l(m14914C);
    }
}
