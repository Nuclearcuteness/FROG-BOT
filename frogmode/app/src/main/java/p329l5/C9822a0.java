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
import p320k5.C9132P2;
import p320k5.C9247c;
import p320k5.C9278f0;

/* renamed from: l5.a0 */
/* loaded from: classes3.dex */
public final class C9822a0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f41713q;

    /* renamed from: r */
    public int f41714r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f41715s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f41716t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41717u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9822a0(C9132P2 c9132p2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41715s = c9132p2;
        this.f41716t = interfaceC5122Z;
        this.f41717u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9822a0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9822a0(this.f41715s, this.f41716t, this.f41717u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41714r;
        InterfaceC5122Z interfaceC5122Z2 = this.f41716t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z2.setValue(null);
                InterfaceC5122Z interfaceC5122Z3 = this.f41717u;
                interfaceC5122Z3.setValue(null);
                C9278f0 c9278f0 = C9278f0.f39110a;
                C9132P2 c9132p2 = this.f41715s;
                this.f41713q = interfaceC5122Z3;
                this.f41714r = 1;
                obj = c9278f0.m15443m(c9132p2, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC5122Z = interfaceC5122Z3;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5122Z = this.f41713q;
                AbstractC4759u.m7881Y(obj);
            }
            interfaceC5122Z.setValue((C9247c) obj);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            String message = e8.getMessage();
            if (message == null) {
                message = "The gallery could not be loaded.";
            }
            interfaceC5122Z2.setValue(message);
        }
        return C0900B.f3255a;
    }
}
