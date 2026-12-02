package p420w4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p141Q4.EnumC3683g;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: w4.P */
/* loaded from: classes.dex */
public final class C11783P extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3679c f49944q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11783P(C3679c c3679c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49944q = c3679c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11783P c11783p = (C11783P) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11783p.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11783P(this.f49944q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        C3679c c3679c = this.f49944q;
        EnumC3683g enumC3683g = c3679c.f13359a;
        int i8 = c3679c.f13360b;
        boolean m6844f = c3679c.m6844f();
        Object obj2 = c3679c.f13364f;
        if (obj2 == null) {
            obj2 = "none";
        }
        c3057n0.m5415e("MiruroRoot composed formFactor=" + enumC3683g + " widthDp=" + i8 + " navRail=" + m6844f + " televisionSignal=" + obj2);
        return C0900B.f3255a;
    }
}
