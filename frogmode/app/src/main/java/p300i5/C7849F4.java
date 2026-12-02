package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;
import p419w3.C11729D;

/* renamed from: i5.F4 */
/* loaded from: classes3.dex */
public final class C7849F4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f32256q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f32257r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7849F4(boolean z8, C5136g0 c5136g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32256q = z8;
        this.f32257r = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7849F4 c7849f4 = (C7849F4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7849f4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7849F4(this.f32256q, this.f32257r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        C11729D c11729d = (C11729D) this.f32257r.getValue();
        if (c11729d != null) {
            c11729d.setKeepScreenOn(this.f32256q);
        }
        return C0900B.f3255a;
    }
}
