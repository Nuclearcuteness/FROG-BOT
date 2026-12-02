package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.C9181U7;

/* renamed from: l5.J7 */
/* loaded from: classes3.dex */
public final class C9677J7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ List f40856q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f40857r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9677J7(List list, C9181U7 c9181u7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40856q = list;
        this.f40857r = c9181u7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9677J7 c9677j7 = (C9677J7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9677j7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9677J7(this.f40856q, this.f40857r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = this.f40856q;
        C9181U7 c9181u7 = this.f40857r;
        if (!AbstractC1147p.m2294F0(list, (String) c9181u7.f38662x.getValue())) {
            c9181u7.m15324u(null);
        }
        return C0900B.f3255a;
    }
}
