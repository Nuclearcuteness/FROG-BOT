package p162T;

import p008B.C0253r0;
import p041E6.C0900B;
import p137Q0.C3617M;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;

/* renamed from: T.d0 */
/* loaded from: classes3.dex */
public final class C4345d0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C6928a f16548n;

    /* renamed from: o */
    public final /* synthetic */ C3617M f16549o;

    /* renamed from: p */
    public final /* synthetic */ long f16550p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f16551q;

    /* renamed from: r */
    public final /* synthetic */ C6928a f16552r;

    /* renamed from: s */
    public final /* synthetic */ long f16553s;

    /* renamed from: t */
    public final /* synthetic */ long f16554t;

    /* renamed from: u */
    public final /* synthetic */ float f16555u;

    /* renamed from: v */
    public final /* synthetic */ C0253r0 f16556v;

    /* renamed from: w */
    public final /* synthetic */ int f16557w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4345d0(C6928a c6928a, C3617M c3617m, long j8, C6928a c6928a2, C6928a c6928a3, long j9, long j10, float f8, C0253r0 c0253r0, int i8) {
        super(2);
        this.f16548n = c6928a;
        this.f16549o = c3617m;
        this.f16550p = j8;
        this.f16551q = c6928a2;
        this.f16552r = c6928a3;
        this.f16553s = j9;
        this.f16554t = j10;
        this.f16555u = f8;
        this.f16556v = c0253r0;
        this.f16557w = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f16557w | 1);
        C6928a c6928a = this.f16548n;
        long j8 = this.f16553s;
        long j9 = this.f16554t;
        AbstractC4365h0.m7480e(c6928a, this.f16549o, this.f16550p, this.f16551q, this.f16552r, j8, j9, this.f16555u, this.f16556v, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
