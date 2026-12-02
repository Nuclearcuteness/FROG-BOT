package p219Z4;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p057G4.AbstractC1258P;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: Z4.x */
/* loaded from: classes3.dex */
public final class C5840x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23033q;

    /* renamed from: r */
    public final /* synthetic */ C5841y f23034r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5840x(C5841y c5841y, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23034r = c5841y;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5840x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5840x(this.f23034r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23033q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f23033q = 1;
            if (AbstractC7635F.m13231l(12000L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C5841y c5841y = this.f23034r;
        if (((List) c5841y.f23043j.getValue()).isEmpty() && c5841y.f23037d != null) {
            C9528m0 c9528m0 = AbstractC1258P.f4355a;
            AbstractC1258P.m2672a(AbstractC3656a.m6791P(EnumC3170a.f11393R0, new Object[0], null, null, AbstractC1125G.m2225d0(new C0911j("afterMs", new Long(12000L))), 6).m5556e(null));
            AbstractC1258P.m2672a("- Is the television showing its \"Sign in from your phone\" screen right now?");
            AbstractC1258P.m2672a("- Are both on the same Wi-Fi? A guest network will not work.");
            AbstractC1258P.m2672a("- TV on Ethernet and phone on Wi-Fi often blocks discovery.");
            AbstractC1258P.m2672a("- Many routers drop this traffic (\"AP isolation\"). Use the address box below.");
        }
        return C0900B.f3255a;
    }
}
