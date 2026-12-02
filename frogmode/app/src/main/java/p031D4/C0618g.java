package p031D4;

import p041E6.C0914m;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;

/* renamed from: D4.g */
/* loaded from: classes3.dex */
public final class C0618g extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f2196p;

    /* renamed from: q */
    public final /* synthetic */ C0624m f2197q;

    /* renamed from: r */
    public int f2198r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0618g(C0624m c0624m, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f2197q = c0624m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f2196p = obj;
        this.f2198r |= Integer.MIN_VALUE;
        Object m1480d = this.f2197q.m1480d(null, this);
        return m1480d == EnumC2975a.f10724m ? m1480d : new C0914m(m1480d);
    }
}
