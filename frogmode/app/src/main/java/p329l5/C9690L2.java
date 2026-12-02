package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: l5.L2 */
/* loaded from: classes3.dex */
public final class C9690L2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40935q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f40936r;

    /* renamed from: s */
    public final /* synthetic */ float f40937s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9690L2(C11363c c11363c, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40936r = c11363c;
        this.f40937s = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9690L2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9690L2(this.f40936r, this.f40937s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40935q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c = this.f40936r;
            Float f8 = new Float(((Number) c11363c.m18567d()).floatValue() + this.f40937s);
            this.f40935q = 1;
            if (c11363c.m18568e(this, f8) == enumC2975a) {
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
