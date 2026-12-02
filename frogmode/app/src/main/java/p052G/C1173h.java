package p052G;

import p017C.C0417q;
import p041E6.C0900B;
import p062H0.AbstractC1383g0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: G.h */
/* loaded from: classes.dex */
public final class C1173h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f3999q;

    /* renamed from: r */
    public final /* synthetic */ C1174i f4000r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC1383g0 f4001s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC5445l f4002t;

    /* renamed from: u */
    public final /* synthetic */ C0417q f4003u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1173h(C1174i c1174i, AbstractC1383g0 abstractC1383g0, InterfaceC5040a interfaceC5040a, C0417q c0417q, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f4000r = c1174i;
        this.f4001s = abstractC1383g0;
        this.f4002t = (AbstractC5445l) interfaceC5040a;
        this.f4003u = c0417q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1173h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [V6.a, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        ?? r3 = this.f4002t;
        C0417q c0417q = this.f4003u;
        C1173h c1173h = new C1173h(this.f4000r, this.f4001s, r3, c0417q, interfaceC2717d);
        c1173h.f3999q = obj;
        return c1173h;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [V6.a, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f3999q;
        AbstractC1383g0 abstractC1383g0 = this.f4001s;
        ?? r22 = this.f4002t;
        C1174i c1174i = this.f4000r;
        AbstractC7635F.m13243x(interfaceC7631D, null, null, new C1171f(c1174i, abstractC1383g0, r22, null), 3);
        return AbstractC7635F.m13243x(interfaceC7631D, null, null, new C1172g(c1174i, this.f4003u, null), 3);
    }
}
