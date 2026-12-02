package p078J;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p112N.C3117N;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7631D;

/* renamed from: J.P */
/* loaded from: classes3.dex */
public final class C1824P extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f6538q;

    /* renamed from: r */
    public final /* synthetic */ C0283N f6539r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC1886u0 f6540s;

    /* renamed from: t */
    public final /* synthetic */ C3117N f6541t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1824P(C0283N c0283n, InterfaceC1886u0 interfaceC1886u0, C3117N c3117n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6539r = c0283n;
        this.f6540s = interfaceC1886u0;
        this.f6541t = c3117n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C1824P c1824p = (C1824P) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c1824p.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1824P c1824p = new C1824P(this.f6539r, this.f6540s, this.f6541t, interfaceC2717d);
        c1824p.f6538q = obj;
        return c1824p;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f6538q;
        EnumC7633E enumC7633E = EnumC7633E.f31446p;
        C0283N c0283n = this.f6539r;
        AbstractC7635F.m13243x(interfaceC7631D, null, enumC7633E, new C1820N(c0283n, this.f6540s, null), 1);
        AbstractC7635F.m13243x(interfaceC7631D, null, enumC7633E, new C1822O(c0283n, this.f6541t, null), 1);
        return C0900B.f3255a;
    }
}
