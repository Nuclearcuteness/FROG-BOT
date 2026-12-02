package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;

/* renamed from: T.n3 */
/* loaded from: classes3.dex */
public final class C4398n3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ long f16941n;

    /* renamed from: o */
    public final /* synthetic */ long f16942o;

    /* renamed from: p */
    public final /* synthetic */ boolean f16943p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f16944q;

    /* renamed from: r */
    public final /* synthetic */ int f16945r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4398n3(long j8, long j9, boolean z8, C6928a c6928a, int i8) {
        super(2);
        this.f16941n = j8;
        this.f16942o = j9;
        this.f16943p = z8;
        this.f16944q = c6928a;
        this.f16945r = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f16945r | 1);
        C6928a c6928a = this.f16944q;
        AbstractC4403o3.m7500c(this.f16941n, this.f16942o, this.f16943p, c6928a, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
