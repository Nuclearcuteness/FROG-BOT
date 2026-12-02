package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p350o0.C10333c;

/* renamed from: i5.r3 */
/* loaded from: classes3.dex */
public final class C8214r3 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ int f35181q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8214r3(int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(i8, interfaceC2717d);
        this.f35181q = i9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f35181q) {
            case 0:
                long j8 = ((C10333c) obj2).f44133a;
                C8214r3 c8214r3 = new C8214r3(3, (InterfaceC2717d) obj3, 0);
                C0900B c0900b = C0900B.f3255a;
                c8214r3.mo5p(c0900b);
                return c0900b;
            case 1:
                long j9 = ((C10333c) obj2).f44133a;
                C8214r3 c8214r32 = new C8214r3(3, (InterfaceC2717d) obj3, 1);
                C0900B c0900b2 = C0900B.f3255a;
                c8214r32.mo5p(c0900b2);
                return c0900b2;
            case 2:
                ((Number) obj2).floatValue();
                C8214r3 c8214r33 = new C8214r3(3, (InterfaceC2717d) obj3, 2);
                C0900B c0900b3 = C0900B.f3255a;
                c8214r33.mo5p(c0900b3);
                return c0900b3;
            default:
                long j10 = ((C10333c) obj2).f44133a;
                C8214r3 c8214r34 = new C8214r3(3, (InterfaceC2717d) obj3, 3);
                C0900B c0900b4 = C0900B.f3255a;
                c8214r34.mo5p(c0900b4);
                return c0900b4;
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f35181q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                break;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                break;
            case 2:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                break;
            default:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                break;
        }
        return c0900b;
    }
}
