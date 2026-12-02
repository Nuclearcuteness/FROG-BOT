package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: v.H */
/* loaded from: classes3.dex */
public final class C11337H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ float f48096q;

    public C11337H() {
        super(2, null);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11337H) mo4m((InterfaceC2717d) obj2, Float.valueOf(((Number) obj).floatValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11337H c11337h = new C11337H(2, interfaceC2717d);
        c11337h.f48096q = ((Number) obj).floatValue();
        return c11337h;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        return Boolean.valueOf(this.f48096q > 0.0f);
    }
}
