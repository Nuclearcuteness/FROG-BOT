package p432y;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p407v.C11385n;

/* renamed from: y.l1 */
/* loaded from: classes.dex */
public final class C12024l1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C12027m1 f50760n;

    /* renamed from: o */
    public final /* synthetic */ float f50761o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f50762p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12024l1(C12027m1 c12027m1, float f8, InterfaceC5042c interfaceC5042c) {
        super(1);
        this.f50760n = c12027m1;
        this.f50761o = f8;
        this.f50762p = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long m9571N;
        long longValue = ((Number) obj).longValue();
        C12027m1 c12027m1 = this.f50760n;
        if (c12027m1.f50769b == Long.MIN_VALUE) {
            c12027m1.f50769b = longValue;
        }
        float f8 = c12027m1.f50772e;
        C11385n c11385n = new C11385n(f8);
        C11385n c11385n2 = C12027m1.f50767f;
        if (this.f50761o == 0.0f) {
            m9571N = c12027m1.f50768a.mo746y(new C11385n(f8), c11385n2, c12027m1.f50770c);
        } else {
            m9571N = AbstractC5779a.m9571N((longValue - c12027m1.f50769b) / r4);
        }
        long j8 = m9571N;
        float f9 = ((C11385n) c12027m1.f50768a.mo736n(j8, c11385n, c11385n2, c12027m1.f50770c)).f48313a;
        c12027m1.f50770c = (C11385n) c12027m1.f50768a.mo716H(j8, c11385n, c11385n2, c12027m1.f50770c);
        c12027m1.f50769b = longValue;
        float f10 = c12027m1.f50772e - f9;
        c12027m1.f50772e = f9;
        this.f50762p.mo350c(Float.valueOf(f10));
        return C0900B.f3255a;
    }
}
