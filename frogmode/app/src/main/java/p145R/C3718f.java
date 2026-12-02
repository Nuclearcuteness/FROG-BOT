package p145R;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p415w.C11681m0;
import p415w.C11685o0;
import p415w.EnumC11677k0;

/* renamed from: R.f */
/* loaded from: classes3.dex */
public final class C3718f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13486q;

    /* renamed from: r */
    public final /* synthetic */ C3719g f13487r;

    /* renamed from: s */
    public final /* synthetic */ float f13488s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3718f(C3719g c3719g, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13487r = c3719g;
        this.f13488s = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3718f) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3718f(this.f13487r, this.f13488s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13486q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C3719g c3719g = this.f13487r;
            C11685o0 c11685o0 = c3719g.f13497i;
            C3717e c3717e = new C3717e(c3719g, this.f13488s, null);
            this.f13486q = 1;
            EnumC11677k0 enumC11677k0 = EnumC11677k0.f49443m;
            c11685o0.getClass();
            if (AbstractC7635F.m13230k(new C11681m0(enumC11677k0, c11685o0, c3717e, null), this) == enumC2975a) {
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
