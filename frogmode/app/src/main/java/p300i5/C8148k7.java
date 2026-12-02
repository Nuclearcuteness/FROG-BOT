package p300i5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.k7 */
/* loaded from: classes3.dex */
public final class C8148k7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ List f34727q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f34728r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8148k7(List list, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34727q = list;
        this.f34728r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8148k7 c8148k7 = (C8148k7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8148k7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8148k7(this.f34727q, this.f34728r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        float f8 = AbstractC7985T7.f33415a;
        InterfaceC5122Z interfaceC5122Z = this.f34728r;
        if (((String) interfaceC5122Z.getValue()) != null && !AbstractC1147p.m2294F0(this.f34727q, (String) interfaceC5122Z.getValue())) {
            interfaceC5122Z.setValue(null);
        }
        return C0900B.f3255a;
    }
}
