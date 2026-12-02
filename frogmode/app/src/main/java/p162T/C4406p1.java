package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: T.p1 */
/* loaded from: classes3.dex */
public final class C4406p1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ long f16998n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f16999o;

    /* renamed from: p */
    public final /* synthetic */ boolean f17000p;

    /* renamed from: q */
    public final /* synthetic */ int f17001q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4406p1(long j8, InterfaceC5040a interfaceC5040a, boolean z8, int i8) {
        super(2);
        this.f16998n = j8;
        this.f16999o = interfaceC5040a;
        this.f17000p = z8;
        this.f17001q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f17001q | 1);
        InterfaceC5040a interfaceC5040a = this.f16999o;
        boolean z8 = this.f17000p;
        AbstractC4416r1.m7504c(this.f16998n, interfaceC5040a, z8, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
