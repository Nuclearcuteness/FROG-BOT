package p112N;

import p009B0.C0283N;
import p041E6.C0900B;
import p078J.C1872n0;
import p078J.InterfaceC1886u0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;

/* renamed from: N.P */
/* loaded from: classes3.dex */
public final class C3119P extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11184q;

    /* renamed from: r */
    public /* synthetic */ Object f11185r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC1886u0 f11186s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3119P(InterfaceC1886u0 interfaceC1886u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11186s = interfaceC1886u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3119P) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3119P c3119p = new C3119P(this.f11186s, interfaceC2717d);
        c3119p.f11185r = obj;
        return c3119p;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11184q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f11185r;
            this.f11184q = 1;
            Object m13230k = AbstractC7635F.m13230k(new C1872n0(c0283n, this.f11186s, null), this);
            if (m13230k != enumC2975a) {
                m13230k = c0900b;
            }
            if (m13230k == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return c0900b;
    }
}
