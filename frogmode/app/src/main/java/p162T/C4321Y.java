package p162T;

import p008B.C0253r0;
import p041E6.C0900B;
import p137Q0.C3617M;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;

/* renamed from: T.Y */
/* loaded from: classes3.dex */
public final class C4321Y extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C6928a f16420n;

    /* renamed from: o */
    public final /* synthetic */ C3617M f16421o;

    /* renamed from: p */
    public final /* synthetic */ long f16422p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f16423q;

    /* renamed from: r */
    public final /* synthetic */ C6928a f16424r;

    /* renamed from: s */
    public final /* synthetic */ C4290Q f16425s;

    /* renamed from: t */
    public final /* synthetic */ boolean f16426t;

    /* renamed from: u */
    public final /* synthetic */ float f16427u;

    /* renamed from: v */
    public final /* synthetic */ C0253r0 f16428v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4321Y(C6928a c6928a, C3617M c3617m, long j8, C6928a c6928a2, C6928a c6928a3, C4290Q c4290q, boolean z8, float f8, C0253r0 c0253r0) {
        super(2);
        this.f16420n = c6928a;
        this.f16421o = c3617m;
        this.f16422p = j8;
        this.f16423q = c6928a2;
        this.f16424r = c6928a3;
        this.f16425s = c4290q;
        this.f16426t = z8;
        this.f16427u = f8;
        this.f16428v = c0253r0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4290Q c4290q = this.f16425s;
            boolean z8 = this.f16426t;
            AbstractC4365h0.m7480e(this.f16420n, this.f16421o, this.f16422p, this.f16423q, this.f16424r, z8 ? c4290q.f16254c : c4290q.f16258g, z8 ? c4290q.f16255d : c4290q.f16259h, this.f16427u, this.f16428v, c5155q, 24576);
        }
        return C0900B.f3255a;
    }
}
