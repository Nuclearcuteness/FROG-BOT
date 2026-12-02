package p193W4;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: W4.w1 */
/* loaded from: classes3.dex */
public final class C5413w1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22023q;

    /* renamed from: r */
    public final /* synthetic */ List f22024r;

    /* renamed from: s */
    public final /* synthetic */ boolean f22025s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f22026t;

    /* renamed from: u */
    public final /* synthetic */ int f22027u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f22028v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5413w1(List list, boolean z8, C0396I c0396i, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22024r = list;
        this.f22025s = z8;
        this.f22026t = c0396i;
        this.f22027u = i8;
        this.f22028v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5413w1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5413w1(this.f22024r, this.f22025s, this.f22026t, this.f22027u, this.f22028v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22023q;
        InterfaceC5122Z interfaceC5122Z = this.f22028v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i9 = AbstractC5343e2.f21676c;
            if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                List list = this.f22024r;
                if (!list.isEmpty() && !this.f22025s) {
                    int m6301E = AbstractC3487a.m6301E(this.f22027u, 0, AbstractC1148q.m2344g0(list));
                    this.f22023q = 1;
                    if (C0396I.m958j(m6301E, this.f22026t, this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        int i10 = AbstractC5343e2.f21676c;
        interfaceC5122Z.setValue(Boolean.TRUE);
        return C0900B.f3255a;
    }
}
