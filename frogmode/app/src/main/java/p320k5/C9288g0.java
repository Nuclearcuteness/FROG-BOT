package p320k5;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.C7643J;

/* renamed from: k5.g0 */
/* loaded from: classes3.dex */
public final class C9288g0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f39155q;

    /* renamed from: r */
    public final /* synthetic */ C7643J f39156r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9288g0(C7643J c7643j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39156r = c7643j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9288g0) mo4m((InterfaceC2717d) obj2, (List) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9288g0 c9288g0 = new C9288g0(this.f39156r, interfaceC2717d);
        c9288g0.f39155q = obj;
        return c9288g0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        return new C0911j((List) this.f39155q, this.f39156r);
    }
}
