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

/* renamed from: L4.j0 */
/* loaded from: classes3.dex */
public final class C2906j0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f10471q;

    /* renamed from: r */
    public final /* synthetic */ String f10472r;

    /* renamed from: s */
    public final /* synthetic */ String f10473s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2906j0(String str, String str2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10472r = str;
        this.f10473s = str2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2906j0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2906j0(this.f10472r, this.f10473s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f10471q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0307x c0307x = C2880c2.f10222c;
            if (c0307x == null) {
                AbstractC5444k.m9032l("store");
                throw null;
            }
            C2902i0 c2902i0 = new C2902i0(this.f10472r, this.f10473s, null);
            this.f10471q = 1;
            if (AbstractC4759u.m7862D(c0307x, c2902i0, this) == enumC2975a) {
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
