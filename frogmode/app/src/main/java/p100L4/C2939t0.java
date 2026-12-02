package p100L4;

import p009B0.C0307x;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: L4.t0 */
/* loaded from: classes3.dex */
public final class C2939t0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f10618q;

    /* renamed from: r */
    public final /* synthetic */ EnumC2941u f10619r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2939t0(EnumC2941u enumC2941u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10619r = enumC2941u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2939t0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2939t0(this.f10619r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f10618q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0307x c0307x = C2880c2.f10222c;
            if (c0307x == null) {
                AbstractC5444k.m9032l("store");
                throw null;
            }
            C2936s0 c2936s0 = new C2936s0(this.f10619r, null);
            this.f10618q = 1;
            if (AbstractC4759u.m7862D(c0307x, c2936s0, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
