package p170U;

import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p162T.C4319X1;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.InterfaceC11390p0;

/* renamed from: U.a */
/* loaded from: classes3.dex */
public final class C4614a extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: o */
    public static final C4614a f17893o = new C4614a(3, 0);

    /* renamed from: p */
    public static final C4614a f17894p = new C4614a(3, 1);

    /* renamed from: n */
    public final /* synthetic */ int f17895n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4614a(int i8, int i9) {
        super(i8);
        this.f17895n = i9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f17895n) {
            case 0:
                InterfaceC0999L interfaceC0999L = (InterfaceC0999L) obj;
                long j8 = ((C6446a) obj3).f25979a;
                int mo611N = interfaceC0999L.mo611N(AbstractC4616c.f17897a);
                int i8 = mo611N * 2;
                AbstractC1007U mo2100d = ((InterfaceC0996I) obj2).mo2100d(AbstractC3489c.m6462h0(i8, j8, 0));
                return interfaceC0999L.mo1534l0(mo2100d.f3638m - i8, mo2100d.f3639n, C1119A.f3913m, new C4319X1(mo2100d, mo611N, 1));
            default:
                InterfaceC11390p0 interfaceC11390p0 = (InterfaceC11390p0) obj;
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q.m8506Y(-1154662212);
                EnumC4637x enumC4637x = EnumC4637x.f17984m;
                EnumC4637x enumC4637x2 = EnumC4637x.f17985n;
                Object m18587r = interfaceC11390p0.mo18413b(enumC4637x, enumC4637x2) ? AbstractC11365d.m18587r(67, 0, AbstractC11323A.f48061d, 2) : (interfaceC11390p0.mo18413b(enumC4637x2, enumC4637x) || interfaceC11390p0.mo18413b(EnumC4637x.f17986o, enumC4637x2)) ? new C11326B0(83, 67, AbstractC11323A.f48061d) : AbstractC11365d.m18586q(0.0f, 0.0f, 7, null);
                c5155q.m8536q(false);
                return m18587r;
        }
    }
}
