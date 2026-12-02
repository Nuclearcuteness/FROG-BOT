package p320k5;

import java.util.List;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p248c5.C6528K;
import p293h7.InterfaceC7631D;

/* renamed from: k5.I */
/* loaded from: classes3.dex */
public final class C9066I extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37968q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9066I) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9066I(2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37968q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9366o0 c9366o0 = C9366o0.f39506a;
            if (!C9366o0.m15587b("models-public")) {
                return C1157z.f3959m;
            }
            C9278f0 c9278f0 = C9278f0.f39110a;
            C6528K c6528k = new C6528K(1, null, 3);
            this.f37968q = 1;
            obj = C9278f0.m15421f(14000L, c6528k, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return (List) obj;
    }
}
