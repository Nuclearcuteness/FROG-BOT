package p399u;

import p004A3.C0110B;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5146l0;
import p188W.InterfaceC5122Z;
import p210Y3.C5755l;
import p407v.C11400u0;

/* renamed from: u.r */
/* loaded from: classes.dex */
public final class C11195r extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f47603q;

    /* renamed from: r */
    public /* synthetic */ Object f47604r;

    /* renamed from: s */
    public final /* synthetic */ C11400u0 f47605s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f47606t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11195r(C11400u0 c11400u0, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f47605s = c11400u0;
        this.f47606t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11195r) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11195r c11195r = new C11195r(this.f47605s, this.f47606t, interfaceC2717d);
        c11195r.f47604r = obj;
        return c11195r;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f47603q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l0 = (C5146l0) this.f47604r;
            C11400u0 c11400u0 = this.f47605s;
            C5755l m8581e0 = AbstractC5157r.m8581e0(new C11194q(c11400u0, 0));
            C0110B c0110b = new C0110B(c5146l0, c11400u0, this.f47606t);
            this.f47603q = 1;
            if (m8581e0.mo5838b(c0110b, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
