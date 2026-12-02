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

/* renamed from: i5.f4 */
/* loaded from: classes3.dex */
public final class C8095f4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f34233q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f34234r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f34235s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8095f4(boolean z8, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34233q = z8;
        this.f34234r = c5136g0;
        this.f34235s = c5136g02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8095f4 c8095f4 = (C8095f4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8095f4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8095f4(this.f34233q, this.f34234r, this.f34235s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0900B c0900b = C0900B.f3255a;
        if (!this.f34233q) {
            return c0900b;
        }
        C5136g0 c5136g0 = this.f34234r;
        List list = AbstractC8276x5.f35673a;
        Boolean bool = Boolean.FALSE;
        c5136g0.setValue(bool);
        this.f34235s.setValue(bool);
        return c0900b;
    }
}
