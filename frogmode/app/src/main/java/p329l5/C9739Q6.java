package p329l5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.InterfaceC5122Z;
import p244c1.C6457l;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p432y.AbstractC12018j1;

/* renamed from: l5.Q6 */
/* loaded from: classes3.dex */
public final class C9739Q6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41153q;

    /* renamed from: r */
    public /* synthetic */ Object f41154r;

    /* renamed from: s */
    public final /* synthetic */ C5128c0 f41155s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f41156t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41157u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9739Q6(InterfaceC2717d interfaceC2717d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5128c0 c5128c0) {
        super(2, interfaceC2717d);
        this.f41155s = c5128c0;
        this.f41156t = interfaceC5122Z;
        this.f41157u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9739Q6) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9739Q6 c9739q6 = new C9739Q6(interfaceC2717d, this.f41156t, this.f41157u, this.f41155s);
        c9739q6.f41154r = obj;
        return c9739q6;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [l5.P6] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41153q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            final C0283N c0283n = (C0283N) this.f41154r;
            final InterfaceC5122Z interfaceC5122Z = this.f41156t;
            final C5128c0 c5128c0 = this.f41155s;
            final int i9 = 0;
            ?? r42 = new InterfaceC5042c() { // from class: l5.P6
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj2) {
                    C10333c c10333c = (C10333c) obj2;
                    switch (i9) {
                        case 0:
                            C5128c0 c5128c02 = c5128c0;
                            float m8386f = c5128c02.m8386f();
                            InterfaceC5122Z interfaceC5122Z2 = interfaceC5122Z;
                            if (m8386f > 1.0f) {
                                c5128c02.m8387g(1.0f);
                                interfaceC5122Z2.setValue(new C10333c(0L));
                            } else {
                                c5128c02.m8387g(2.2f);
                                C0283N c0283n2 = c0283n;
                                interfaceC5122Z2.setValue(new C10333c(AbstractC10102f.m16042I(((((int) (c0283n2.f927I >> 32)) / 2.0f) - C10333c.m16533f(c10333c.f44133a)) * 1.2f, ((((int) (c0283n2.f927I & 4294967295L)) / 2.0f) - C10333c.m16534g(c10333c.f44133a)) * 1.2f)));
                            }
                            break;
                        default:
                            if (c5128c0.m8386f() <= 1.0f) {
                                ((InterfaceC5044e) interfaceC5122Z.getValue()).mo3i(c10333c, new C6457l(c0283n.f927I));
                            }
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
            final InterfaceC5122Z interfaceC5122Z2 = this.f41157u;
            final int i10 = 1;
            InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: l5.P6
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj2) {
                    C10333c c10333c = (C10333c) obj2;
                    switch (i10) {
                        case 0:
                            C5128c0 c5128c02 = c5128c0;
                            float m8386f = c5128c02.m8386f();
                            InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z2;
                            if (m8386f > 1.0f) {
                                c5128c02.m8387g(1.0f);
                                interfaceC5122Z22.setValue(new C10333c(0L));
                            } else {
                                c5128c02.m8387g(2.2f);
                                C0283N c0283n2 = c0283n;
                                interfaceC5122Z22.setValue(new C10333c(AbstractC10102f.m16042I(((((int) (c0283n2.f927I >> 32)) / 2.0f) - C10333c.m16533f(c10333c.f44133a)) * 1.2f, ((((int) (c0283n2.f927I & 4294967295L)) / 2.0f) - C10333c.m16534g(c10333c.f44133a)) * 1.2f)));
                            }
                            break;
                        default:
                            if (c5128c0.m8386f() <= 1.0f) {
                                ((InterfaceC5044e) interfaceC5122Z2.getValue()).mo3i(c10333c, new C6457l(c0283n.f927I));
                            }
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
            this.f41153q = 1;
            if (AbstractC12018j1.m19210f(c0283n, r42, null, interfaceC5042c, this, 6) == enumC2975a) {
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
