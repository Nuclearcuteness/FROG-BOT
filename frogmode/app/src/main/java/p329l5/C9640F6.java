package p329l5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9038E7;
import p320k5.C9253c5;
import p320k5.C9443w5;

/* renamed from: l5.F6 */
/* loaded from: classes3.dex */
public final class C9640F6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f40669q;

    /* renamed from: r */
    public int f40670r;

    /* renamed from: s */
    public final /* synthetic */ C9038E7 f40671s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40672t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40673u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9640F6(C9038E7 c9038e7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40671s = c9038e7;
        this.f40672t = interfaceC5122Z;
        this.f40673u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9640F6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9640F6(this.f40671s, this.f40672t, this.f40673u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40670r;
        InterfaceC5122Z interfaceC5122Z2 = this.f40672t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z2.setValue(Boolean.FALSE);
                InterfaceC5122Z interfaceC5122Z3 = this.f40673u;
                C9443w5 c9443w5 = C9443w5.f39873a;
                int i9 = this.f40671s.f37817a;
                this.f40669q = interfaceC5122Z3;
                this.f40670r = 1;
                Object m15683u = c9443w5.m15683u(i9, this);
                if (m15683u == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC5122Z = interfaceC5122Z3;
                obj = m15683u;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5122Z = this.f40669q;
                AbstractC4759u.m7881Y(obj);
            }
            interfaceC5122Z.setValue((C9253c5) obj);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            interfaceC5122Z2.setValue(Boolean.TRUE);
        }
        return C0900B.f3255a;
    }
}
