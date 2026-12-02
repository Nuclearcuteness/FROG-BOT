package p329l5;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.C9193W1;

/* renamed from: l5.D2 */
/* loaded from: classes3.dex */
public final class C9618D2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40534q;

    /* renamed from: r */
    public final /* synthetic */ C9193W1 f40535r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40536s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40537t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9618D2(C9193W1 c9193w1, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40535r = c9193w1;
        this.f40536s = interfaceC5122Z;
        this.f40537t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9618D2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9618D2(this.f40535r, this.f40536s, this.f40537t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40534q;
        C9193W1 c9193w1 = this.f40535r;
        InterfaceC5122Z interfaceC5122Z = this.f40537t;
        InterfaceC5122Z interfaceC5122Z2 = this.f40536s;
        try {
            try {
                try {
                    if (i8 == 0) {
                        AbstractC4759u.m7881Y(obj);
                        List list = AbstractC9761T2.f41287a;
                        interfaceC5122Z2.setValue(Boolean.TRUE);
                        interfaceC5122Z.setValue(Boolean.FALSE);
                        C9609C2 c9609c2 = new C9609C2(c9193w1, interfaceC5122Z, interfaceC5122Z2, null);
                        this.f40534q = 1;
                        if (AbstractC7635F.m13230k(c9609c2, this) == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    List list2 = AbstractC9761T2.f41287a;
                } catch (Exception unused) {
                    C1157z c1157z = C1157z.f3959m;
                    c9193w1.m15342g(c1157z);
                    c9193w1.f38725J.setValue(c1157z);
                    List list3 = AbstractC9761T2.f41287a;
                    interfaceC5122Z.setValue(Boolean.TRUE);
                }
                interfaceC5122Z2.setValue(Boolean.FALSE);
                return C0900B.f3255a;
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            List list4 = AbstractC9761T2.f41287a;
            interfaceC5122Z2.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
