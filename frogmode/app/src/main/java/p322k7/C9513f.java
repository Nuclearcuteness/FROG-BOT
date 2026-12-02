package p322k7;

import p004A3.C0110B;
import p093K6.InterfaceC2717d;
import p111M6.AbstractC3097c;

/* renamed from: k7.f */
/* loaded from: classes.dex */
public final class C9513f extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f40109p;

    /* renamed from: q */
    public final /* synthetic */ C0110B f40110q;

    /* renamed from: r */
    public int f40111r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9513f(C0110B c0110b, InterfaceC2717d interfaceC2717d) {
        super(interfaceC2717d);
        this.f40110q = c0110b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f40109p = obj;
        this.f40111r |= Integer.MIN_VALUE;
        return this.f40110q.mo2j(null, this);
    }
}
