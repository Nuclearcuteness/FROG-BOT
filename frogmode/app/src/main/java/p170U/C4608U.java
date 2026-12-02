package p170U;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: U.U */
/* loaded from: classes3.dex */
public final class C4608U extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ long f17875n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5044e f17876o;

    /* renamed from: p */
    public final /* synthetic */ int f17877p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4608U(long j8, InterfaceC5044e interfaceC5044e, int i8) {
        super(2);
        this.f17875n = j8;
        this.f17876o = interfaceC5044e;
        this.f17877p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f17877p | 1);
        AbstractC4610W.m7673c(this.f17875n, this.f17876o, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
