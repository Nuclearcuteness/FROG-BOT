package p078J;

import p041E6.C0900B;
import p112N.C3117N;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: J.L */
/* loaded from: classes3.dex */
public final class C1816L extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C3117N f6511n;

    /* renamed from: o */
    public final /* synthetic */ boolean f6512o;

    /* renamed from: p */
    public final /* synthetic */ int f6513p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1816L(C3117N c3117n, boolean z8, int i8) {
        super(2);
        this.f6511n = c3117n;
        this.f6512o = z8;
        this.f6513p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f6513p | 1);
        AbstractC1852d0.m3902e(this.f6511n, this.f6512o, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
