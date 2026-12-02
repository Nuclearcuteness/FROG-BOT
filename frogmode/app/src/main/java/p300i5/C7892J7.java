package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.J7 */
/* loaded from: classes3.dex */
public final class C7892J7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f32556q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f32557r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7892J7(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32556q = interfaceC5122Z;
        this.f32557r = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7892J7 c7892j7 = (C7892J7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7892j7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7892J7(this.f32556q, this.f32557r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC5122Z interfaceC5122Z = this.f32556q;
        float f8 = AbstractC7985T7.f33415a;
        if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
            this.f32557r.setValue(Boolean.FALSE);
        }
        return C0900B.f3255a;
    }
}
