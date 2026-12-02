package p170U;

import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p111M6.AbstractC3097c;

/* renamed from: U.C */
/* loaded from: classes3.dex */
public final class C4591C extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f17819p;

    /* renamed from: q */
    public int f17820q;

    /* renamed from: r */
    public final /* synthetic */ C1862i0 f17821r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4591C(C1862i0 c1862i0, InterfaceC2717d interfaceC2717d) {
        super(interfaceC2717d);
        this.f17821r = c1862i0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f17819p = obj;
        this.f17820q |= Integer.MIN_VALUE;
        return this.f17821r.mo2j(null, this);
    }
}
