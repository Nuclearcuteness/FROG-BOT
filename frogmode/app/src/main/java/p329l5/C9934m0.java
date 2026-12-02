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
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9278f0;

/* renamed from: l5.m0 */
/* loaded from: classes3.dex */
public final class C9934m0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f42442q;

    /* renamed from: r */
    public int f42443r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f42444s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42445t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42446u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42447v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9934m0(C9132P2 c9132p2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42444s = c9132p2;
        this.f42445t = interfaceC5122Z;
        this.f42446u = interfaceC5122Z2;
        this.f42447v = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9934m0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9934m0(this.f42444s, this.f42445t, this.f42446u, this.f42447v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42443r;
        InterfaceC5122Z interfaceC5122Z2 = this.f42445t;
        InterfaceC5122Z interfaceC5122Z3 = this.f42447v;
        InterfaceC5122Z interfaceC5122Z4 = this.f42446u;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z2.setValue(Boolean.TRUE);
                interfaceC5122Z4.setValue(null);
                interfaceC5122Z3.setValue(C1157z.f3959m);
                C9278f0 c9278f0 = C9278f0.f39110a;
                C9132P2 c9132p2 = this.f42444s;
                this.f42442q = interfaceC5122Z3;
                this.f42443r = 1;
                obj = c9278f0.m15439D(c9132p2, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC5122Z = interfaceC5122Z3;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5122Z = this.f42442q;
                AbstractC4759u.m7881Y(obj);
            }
            interfaceC5122Z.setValue((List) obj);
            if (((List) interfaceC5122Z3.getValue()).isEmpty()) {
                interfaceC5122Z4.setValue("This source published no playable stream.");
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            String message = e8.getMessage();
            if (message == null) {
                message = "The stream could not be resolved.";
            }
            interfaceC5122Z4.setValue(message);
        }
        interfaceC5122Z2.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
