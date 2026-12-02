package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9144Q5;

/* renamed from: l5.a6 */
/* loaded from: classes3.dex */
public final class C9828a6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9144Q5 f41747q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f41748r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9828a6(C9144Q5 c9144q5, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41747q = c9144q5;
        this.f41748r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9828a6 c9828a6 = (C9828a6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9828a6.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9828a6(this.f41747q, this.f41748r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9144Q5 c9144q5;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC5122Z interfaceC5122Z = this.f41748r;
        if (((C9144Q5) interfaceC5122Z.getValue()) == null && (c9144q5 = this.f41747q) != null) {
            interfaceC5122Z.setValue(c9144q5);
        }
        return C0900B.f3255a;
    }
}
