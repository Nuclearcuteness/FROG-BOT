package p170U;

import p041E6.C0900B;
import p137Q0.C3617M;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: U.T */
/* loaded from: classes3.dex */
public final class C4607T extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ long f17871n;

    /* renamed from: o */
    public final /* synthetic */ C3617M f17872o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5044e f17873p;

    /* renamed from: q */
    public final /* synthetic */ int f17874q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4607T(long j8, C3617M c3617m, InterfaceC5044e interfaceC5044e, int i8) {
        super(2);
        this.f17871n = j8;
        this.f17872o = c3617m;
        this.f17873p = interfaceC5044e;
        this.f17874q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f17874q | 1);
        C3617M c3617m = this.f17872o;
        InterfaceC5044e interfaceC5044e = this.f17873p;
        AbstractC4610W.m7672b(this.f17871n, c3617m, interfaceC5044e, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
