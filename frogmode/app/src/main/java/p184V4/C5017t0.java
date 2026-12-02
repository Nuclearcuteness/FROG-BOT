package p184V4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3530u;
import p133P4.InterfaceC3532w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p359p0.C10505M;

/* renamed from: V4.t0 */
/* loaded from: classes3.dex */
public final class C5017t0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20334q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f20335r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f20336s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20337t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5017t0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20335r = interfaceC5122Z;
        this.f20336s = interfaceC5122Z2;
        this.f20337t = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5017t0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5017t0(this.f20335r, this.f20336s, this.f20337t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20334q;
        InterfaceC5122Z interfaceC5122Z = this.f20335r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10505M c10505m = AbstractC4912E0.f19679a;
            interfaceC5122Z.setValue(Boolean.FALSE);
            this.f20336s.setValue(null);
            if (((InterfaceC3532w) this.f20337t.getValue()) instanceof C3530u) {
                this.f20334q = 1;
                if (AbstractC7635F.m13231l(10000L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        C10505M c10505m2 = AbstractC4912E0.f19679a;
        interfaceC5122Z.setValue(Boolean.TRUE);
        C3057n0.f11008a.m5415e("Home still loading after 10 seconds");
        return C0900B.f3255a;
    }
}
