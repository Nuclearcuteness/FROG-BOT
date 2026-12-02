package p228a5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3529t;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p446z4.C12434c;
import p446z4.C12447k;

/* renamed from: a5.L0 */
/* loaded from: classes3.dex */
public final class C5943L0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23515q;

    /* renamed from: r */
    public final /* synthetic */ String f23516r;

    /* renamed from: s */
    public final /* synthetic */ C5945M0 f23517s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5943L0(String str, C5945M0 c5945m0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23516r = str;
        this.f23517s = c5945m0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5943L0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5943L0(this.f23516r, this.f23517s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23515q;
        C5945M0 c5945m0 = this.f23517s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12434c c12434c = C12434c.f52426a;
                String str = this.f23516r;
                this.f23515q = 1;
                if (c12434c.m19664a(str, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            c5945m0.m9850f(false);
        } catch (Exception e3) {
            if (e3 instanceof CancellationException) {
                throw e3;
            }
            C12447k c12447k = C12447k.f52458a;
            C12447k.m19684i();
            C9528m0 c9528m0 = c5945m0.f23520c;
            C3529t c3529t = new C3529t(AbstractC3656a.m6793R(e3, EnumC3170a.f11441y0, new Object[0], AbstractC1125G.m2226e0(new C0911j("service", "MAL"), new C0911j("stage", "code_exchange"))));
            c9528m0.getClass();
            c9528m0.m15773k(null, c3529t);
        }
        return C0900B.f3255a;
    }
}
