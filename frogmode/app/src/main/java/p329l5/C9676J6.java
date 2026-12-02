package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C9167T2;
import p320k5.C9225Z6;
import p320k5.C9235a7;
import p395t2.AbstractC10980c;

/* renamed from: l5.J6 */
/* loaded from: classes3.dex */
public final class C9676J6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40852q;

    /* renamed from: r */
    public final /* synthetic */ C9167T2 f40853r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40854s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f40855t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9676J6(C9167T2 c9167t2, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40853r = c9167t2;
        this.f40854s = interfaceC5122Z;
        this.f40855t = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9676J6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9676J6(this.f40853r, this.f40854s, this.f40855t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40852q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9235a7 c9235a7 = C9235a7.f38924a;
            String str = this.f40853r.f38554a;
            this.f40852q = 1;
            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9225Z6(str, null), this);
            if (m13216H != enumC2975a) {
                m13216H = c0900b;
            }
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f40854s.setValue(null);
        AbstractC10980c.m17936r(this.f40855t, 1);
        return c0900b;
    }
}
