package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p248c5.C6528K;
import p293h7.InterfaceC7631D;

/* renamed from: k5.i1 */
/* loaded from: classes3.dex */
public final class C9309i1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39231q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9309i1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9309i1(2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39231q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9466z1 c9466z1 = C9466z1.f39967a;
        C6528K c6528k = new C6528K(1, null, 10);
        this.f39231q = 1;
        Object m15704b = C9466z1.m15704b(c6528k, this);
        return m15704b == enumC2975a ? enumC2975a : m15704b;
    }
}
