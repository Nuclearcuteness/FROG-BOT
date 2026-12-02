package p078J;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7631D;

/* renamed from: J.n0 */
/* loaded from: classes3.dex */
public final class C1872n0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f6721q;

    /* renamed from: r */
    public final /* synthetic */ C0283N f6722r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC1886u0 f6723s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1872n0(C0283N c0283n, InterfaceC1886u0 interfaceC1886u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6722r = c0283n;
        this.f6723s = interfaceC1886u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1872n0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1872n0 c1872n0 = new C1872n0(this.f6722r, this.f6723s, interfaceC2717d);
        c1872n0.f6721q = obj;
        return c1872n0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f6721q;
        EnumC7633E enumC7633E = EnumC7633E.f31446p;
        C0283N c0283n = this.f6722r;
        InterfaceC1886u0 interfaceC1886u0 = this.f6723s;
        AbstractC7635F.m13243x(interfaceC7631D, null, enumC7633E, new C1868l0(c0283n, interfaceC1886u0, null), 1);
        return AbstractC7635F.m13243x(interfaceC7631D, null, enumC7633E, new C1870m0(c0283n, interfaceC1886u0, null), 1);
    }
}
