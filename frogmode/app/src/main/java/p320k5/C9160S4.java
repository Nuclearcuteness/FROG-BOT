package p320k5;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.C1120B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: k5.S4 */
/* loaded from: classes3.dex */
public final class C9160S4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38507q;

    /* renamed from: r */
    public /* synthetic */ Object f38508r;

    /* renamed from: s */
    public final /* synthetic */ C9196W4 f38509s;

    /* renamed from: t */
    public final /* synthetic */ C9080J4 f38510t;

    /* renamed from: u */
    public final /* synthetic */ Map f38511u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9160S4(C9196W4 c9196w4, C9080J4 c9080j4, Map map, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38509s = c9196w4;
        this.f38510t = c9080j4;
        this.f38511u = map;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9160S4) mo4m((InterfaceC2717d) obj2, (C9263d5) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9160S4 c9160s4 = new C9160S4(this.f38509s, this.f38510t, this.f38511u, interfaceC2717d);
        c9160s4.f38508r = obj;
        return c9160s4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9144Q5 m15280d;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38507q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9263d5 c9263d5 = (C9263d5) this.f38508r;
            C9215Y5 c9215y5 = C9215Y5.f38841a;
            EnumC9062H4 enumC9062H4 = this.f38509s.f38754a;
            C9080J4 c9080j4 = this.f38510t;
            int i9 = c9080j4.f38082a;
            Set set = (Set) this.f38511u.get(c9263d5.f39042a);
            if (set == null) {
                set = C1120B.f3914m;
            }
            this.f38507q = 1;
            obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9170T5(c9263d5, enumC9062H4, i9, c9080j4.f38083b, set, null), this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        m15280d = ((C9144Q5) obj).m15280d(System.currentTimeMillis() / 1000);
        if (m15280d != null) {
            return m15280d;
        }
        throw new IOException("The media link has expired");
    }
}
