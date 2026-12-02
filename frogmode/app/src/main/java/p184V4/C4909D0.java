package p184V4;

import p017C.C0396I;
import p017C.C0424x;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p359p0.C10505M;

/* renamed from: V4.D0 */
/* loaded from: classes3.dex */
public final class C4909D0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19668q;

    /* renamed from: r */
    public final /* synthetic */ Integer f19669r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f19670s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f19671t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f19672u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4909D0(Integer num, C0396I c0396i, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19669r = num;
        this.f19670s = c0396i;
        this.f19671t = interfaceC5122Z;
        this.f19672u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4909D0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4909D0(this.f19669r, this.f19670s, this.f19671t, this.f19672u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r4 != null ? r4.f1506l : null, r1) != false) goto L24;
     */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19668q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C10505M c10505m = AbstractC4912E0.f19679a;
        InterfaceC5122Z interfaceC5122Z = this.f19671t;
        Integer num = (Integer) interfaceC5122Z.getValue();
        interfaceC5122Z.setValue(this.f19669r);
        if (num != null && !num.equals((Integer) this.f19672u.getValue())) {
            C0396I c0396i = this.f19670s;
            if (((C5130d0) c0396i.f1344d.f1004c).m8389f() == 0) {
                if (((C5130d0) c0396i.f1344d.f1003b).m8389f() != 0) {
                    C0424x c0424x = (C0424x) AbstractC1147p.m2301M0(c0396i.m966h().f1487j);
                }
                this.f19668q = 1;
                if (C0396I.m958j(0, c0396i, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
        }
        return c0900b;
    }
}
