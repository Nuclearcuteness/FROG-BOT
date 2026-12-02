package p162T;

import p041E6.C0900B;
import p137Q0.C3617M;
import p179V.AbstractC4842w;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;
import p261e0.C6928a;

/* renamed from: T.Y2 */
/* loaded from: classes3.dex */
public final class C4324Y2 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C6928a f16434n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f16435o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f16436p;

    /* renamed from: q */
    public final /* synthetic */ long f16437q;

    /* renamed from: r */
    public final /* synthetic */ long f16438r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4324Y2(C6928a c6928a, C6928a c6928a2, C6928a c6928a3, long j8, long j9) {
        super(2);
        this.f16434n = c6928a;
        this.f16435o = c6928a2;
        this.f16436p = c6928a3;
        this.f16437q = j8;
        this.f16438r = j9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3617M m7418a = AbstractC4277M3.m7418a(AbstractC4842w.f19409d, c5155q);
            C3617M m7418a2 = AbstractC4277M3.m7418a(10, c5155q);
            AbstractC5157r.m8572a(AbstractC4237E3.f15929a.mo8381a(m7418a), AbstractC6929b.m12224b(835891690, new C4320X2(this.f16434n, this.f16435o, this.f16436p, m7418a2, this.f16437q, this.f16438r), c5155q), c5155q, 56);
        }
        return C0900B.f3255a;
    }
}
