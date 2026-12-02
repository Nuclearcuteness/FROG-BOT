package p167T4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.C6457l;

/* renamed from: T4.Y */
/* loaded from: classes3.dex */
public final class C4549Y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ long f17651q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        long j8 = ((C6457l) obj).f25998a;
        C4549Y c4549y = new C4549Y(2, (InterfaceC2717d) obj2);
        c4549y.f17651q = j8;
        return c4549y.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4549Y c4549y = new C4549Y(2, interfaceC2717d);
        c4549y.f17651q = ((C6457l) obj).f25998a;
        return c4549y;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        return Boolean.valueOf(((int) (this.f17651q & 4294967295L)) > 0);
    }
}
