package p184V4;

import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p247c4.C6505n;
import p293h7.InterfaceC7631D;

/* renamed from: V4.x1 */
/* loaded from: classes3.dex */
public final class C5030x1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20417q;

    /* renamed from: r */
    public final /* synthetic */ C0396I f20418r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f20419s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20420t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f20421u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5030x1(C0396I c0396i, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20418r = c0396i;
        this.f20419s = interfaceC5122Z;
        this.f20420t = interfaceC5122Z2;
        this.f20421u = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5030x1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5030x1(this.f20418r, this.f20419s, this.f20420t, this.f20421u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20417q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z = this.f20419s;
            float f8 = AbstractC4925I1.f19757a;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                this.f20420t.setValue(null);
                this.f20421u.setValue(null);
                this.f20417q = 1;
                C6505n c6505n = C0396I.f1340x;
                if (this.f20418r.m964f(0, 0, this) == enumC2975a) {
                    return enumC2975a;
                }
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
