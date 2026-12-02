package p193W4;

import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: W4.m0 */
/* loaded from: classes3.dex */
public final class C5373m0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f21799q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5373m0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5373m0 c5373m0 = new C5373m0(2, interfaceC2717d);
        c5373m0.f21799q = obj;
        return c5373m0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        try {
            C5364k c5364k = C5364k.f21771a;
            m7903z = C5364k.m8845d("latest");
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C1157z c1157z = C1157z.f3959m;
        if (m7903z instanceof C0913l) {
            m7903z = c1157z;
        }
        return new C0911j("asura-updated", m7903z);
    }
}
