package p219Z4;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p247c4.C6505n;
import p293h7.InterfaceC7631D;

/* renamed from: Z4.e */
/* loaded from: classes3.dex */
public final class C5821e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22985q;

    /* renamed from: r */
    public final /* synthetic */ C0396I f22986r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f22987s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5821e(C0396I c0396i, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22986r = c0396i;
        this.f22987s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5821e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5821e(this.f22986r, this.f22987s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22985q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z = this.f22987s;
            if (!((List) interfaceC5122Z.getValue()).isEmpty()) {
                int m2344g0 = AbstractC1148q.m2344g0((List) interfaceC5122Z.getValue());
                this.f22985q = 1;
                C6505n c6505n = C0396I.f1340x;
                if (this.f22986r.m964f(m2344g0, 0, this) == enumC2975a) {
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
