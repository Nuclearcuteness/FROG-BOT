package p035E;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;

/* renamed from: E.Z */
/* loaded from: classes.dex */
public final class C0668Z extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ Object f2364n;

    /* renamed from: o */
    public final /* synthetic */ int f2365o;

    /* renamed from: p */
    public final /* synthetic */ C0670a0 f2366p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f2367q;

    /* renamed from: r */
    public final /* synthetic */ int f2368r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0668Z(Object obj, int i8, C0670a0 c0670a0, C6928a c6928a, int i9) {
        super(2);
        this.f2364n = obj;
        this.f2365o = i8;
        this.f2366p = c0670a0;
        this.f2367q = c6928a;
        this.f2368r = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f2368r | 1);
        C6928a c6928a = this.f2367q;
        AbstractC0653J.m1518e(this.f2364n, this.f2365o, this.f2366p, c6928a, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
