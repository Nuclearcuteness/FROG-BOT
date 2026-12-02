package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p293h7.AbstractC7635F;
import p304j$.time.LocalTime;

/* renamed from: l5.E1 */
/* loaded from: classes3.dex */
public final class C9626E1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40594q;

    /* renamed from: r */
    public /* synthetic */ Object f40595r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C9626E1) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9626E1 c9626e1 = new C9626E1(2, interfaceC2717d);
        c9626e1.f40595r = obj;
        return c9626e1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        long currentTimeMillis;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40594q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c5146l0 = (C5146l0) this.f40595r;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5146l0 = (C5146l0) this.f40595r;
            AbstractC4759u.m7881Y(obj);
        }
        do {
            c5146l0.setValue(LocalTime.now().format(AbstractC9635F1.f40647a));
            currentTimeMillis = System.currentTimeMillis() % 60000;
            this.f40595r = c5146l0;
            this.f40594q = 1;
        } while (AbstractC7635F.m13231l(60000 - (currentTimeMillis + ((((currentTimeMillis ^ 60000) & ((-currentTimeMillis) | currentTimeMillis)) >> 63) & 60000)), this) != enumC2975a);
        return enumC2975a;
    }
}
