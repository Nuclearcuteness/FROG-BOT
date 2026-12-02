package p193W4;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: W4.o0 */
/* loaded from: classes3.dex */
public final class C5381o0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21882q;

    /* renamed from: r */
    public /* synthetic */ Object f21883r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5381o0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5381o0 c5381o0 = new C5381o0(2, interfaceC2717d);
        c5381o0.f21883r = obj;
        return c5381o0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21882q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f21883r;
            List m2345h0 = AbstractC1148q.m2345h0(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5361j0(2, null), 3), AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5365k0(2, null), 3), AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5369l0(2, null), 3), AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5373m0(2, null), 3), AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5377n0(2, null), 3));
            this.f21882q = 1;
            obj = AbstractC7635F.m13225f(m2345h0, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return AbstractC1125G.m2232k0((Iterable) obj);
    }
}
