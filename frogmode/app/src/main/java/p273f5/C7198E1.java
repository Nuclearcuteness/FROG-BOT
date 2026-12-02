package p273f5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p357o7.C10363e;

/* renamed from: f5.E1 */
/* loaded from: classes3.dex */
public final class C7198E1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f28989q;

    /* renamed from: r */
    public /* synthetic */ Object f28990r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7198E1) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7198E1 c7198e1 = new C7198E1(2, interfaceC2717d);
        c7198e1.f28990r = obj;
        return c7198e1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f28989q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l02 = (C5146l0) this.f28990r;
            C10363e c10363e = AbstractC7655P.f31475a;
            C7195D1 c7195d1 = new C7195D1(2, null);
            this.f28990r = c5146l02;
            this.f28989q = 1;
            Object m13216H = AbstractC7635F.m13216H(c10363e, c7195d1, this);
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
            c5146l0 = c5146l02;
            obj = m13216H;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5146l0 = (C5146l0) this.f28990r;
            AbstractC4759u.m7881Y(obj);
        }
        c5146l0.setValue(obj);
        return C0900B.f3255a;
    }
}
