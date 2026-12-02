package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.C9089K4;
import p395t2.AbstractC10980c;

/* renamed from: l5.b6 */
/* loaded from: classes3.dex */
public final class C9838b6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41847q;

    /* renamed from: r */
    public final /* synthetic */ boolean f41848r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f41849s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f41850t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41851u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41852v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f41853w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9838b6(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41848r = z8;
        this.f41849s = interfaceC5122Z;
        this.f41850t = interfaceC5122Z2;
        this.f41851u = interfaceC5122Z3;
        this.f41852v = interfaceC5122Z4;
        this.f41853w = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9838b6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9838b6(this.f41848r, this.f41849s, this.f41850t, this.f41851u, this.f41852v, this.f41853w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41847q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f41848r) {
                return c0900b;
            }
            this.f41847q = 1;
            if (AbstractC7635F.m13231l(1000L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f41849s.setValue(Boolean.TRUE);
        this.f41850t.setValue(Boolean.FALSE);
        this.f41851u.setValue(C1119A.f3913m);
        this.f41852v.setValue(new C9089K4(15, 0L, (List) null, false));
        AbstractC10980c.m17936r(this.f41853w, 1);
        return c0900b;
    }
}
