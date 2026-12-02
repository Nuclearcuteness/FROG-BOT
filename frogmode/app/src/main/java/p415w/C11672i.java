package p415w;

import p000A.C0009j;
import p000A.C0010k;
import p000A.C0013n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: w.i */
/* loaded from: classes3.dex */
public final class C11672i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ AbstractC11676k f49409q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11672i(AbstractC11676k abstractC11676k, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49409q = abstractC11676k;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11672i c11672i = (C11672i) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11672i.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11672i(this.f49409q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        AbstractC11676k abstractC11676k = this.f49409q;
        C0009j c0009j = abstractC11676k.f49437M;
        if (c0009j != null) {
            C0010k c0010k = new C0010k(c0009j);
            C0013n c0013n = abstractC11676k.f49426B;
            if (c0013n != null) {
                AbstractC7635F.m13243x(abstractC11676k.m13357m0(), null, null, new C11660c(c0013n, c0010k, null), 3);
            }
            abstractC11676k.f49437M = null;
        }
        return C0900B.f3255a;
    }
}
