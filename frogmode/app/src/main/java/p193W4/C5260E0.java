package p193W4;

import java.util.Collection;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p259d7.AbstractC6904o;
import p266e7.C7047n;
import p293h7.InterfaceC7631D;

/* renamed from: W4.E0 */
/* loaded from: classes3.dex */
public final class C5260E0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f21214q;

    /* renamed from: r */
    public final /* synthetic */ String f21215r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5260E0(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21215r = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5260E0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5260E0 c5260e0 = new C5260E0(this.f21215r, interfaceC2717d);
        c5260e0.f21214q = obj;
        return c5260e0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String str = this.f21215r;
        try {
            m7903z = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC5275J0.f21306c, C5269H0.m8784a(650000L, str)), new C5325a0(12)), new C5325a0(13)));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (((Collection) m7903z).isEmpty()) {
            throw new IllegalStateException("Publisher directory format changed");
        }
        return new C0911j(str, new C0914m(m7903z));
    }
}
