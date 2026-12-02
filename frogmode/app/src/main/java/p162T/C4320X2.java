package p162T;

import p041E6.C0900B;
import p137Q0.C3617M;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;

/* renamed from: T.X2 */
/* loaded from: classes3.dex */
public final class C4320X2 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C6928a f16414n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f16415o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f16416p;

    /* renamed from: q */
    public final /* synthetic */ C3617M f16417q;

    /* renamed from: r */
    public final /* synthetic */ long f16418r;

    /* renamed from: s */
    public final /* synthetic */ long f16419s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4320X2(C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C3617M c3617m, long j8, long j9) {
        super(2);
        this.f16414n = c6928a;
        this.f16415o = c6928a2;
        this.f16416p = c6928a3;
        this.f16417q = c3617m;
        this.f16418r = j8;
        this.f16419s = j9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-810701708);
            AbstractC4333a3.m7454b(this.f16415o, this.f16414n, this.f16416p, this.f16417q, this.f16418r, this.f16419s, c5155q, 0);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
