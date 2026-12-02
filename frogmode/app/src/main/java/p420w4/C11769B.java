package p420w4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: w4.B */
/* loaded from: classes3.dex */
public final class C11769B extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ int f49899q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11769B(int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49899q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11769B c11769b = (C11769B) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11769b.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11769B(this.f49899q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        AbstractC10303E.m16441E(new StringBuilder("Route DETAIL content entered id="), this.f49899q, C3057n0.f11008a);
        return C0900B.f3255a;
    }
}
