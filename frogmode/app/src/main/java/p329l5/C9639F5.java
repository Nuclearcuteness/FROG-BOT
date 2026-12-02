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
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9443w5;

/* renamed from: l5.F5 */
/* loaded from: classes3.dex */
public final class C9639F5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f40661q;

    /* renamed from: r */
    public int f40662r;

    /* renamed from: s */
    public final /* synthetic */ boolean f40663s;

    /* renamed from: t */
    public final /* synthetic */ int f40664t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40665u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40666v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f40667w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f40668x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9639F5(boolean z8, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40663s = z8;
        this.f40664t = i8;
        this.f40665u = interfaceC5122Z;
        this.f40666v = interfaceC5122Z2;
        this.f40667w = interfaceC5122Z3;
        this.f40668x = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9639F5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9639F5(this.f40663s, this.f40664t, this.f40665u, this.f40666v, this.f40667w, this.f40668x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40662r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z2 = this.f40667w;
        InterfaceC5122Z interfaceC5122Z3 = this.f40665u;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            String message = e8.getMessage();
            if (message == null) {
                message = "Episodes are unavailable.";
            }
            interfaceC5122Z2.setValue(message);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f40663s) {
                interfaceC5122Z3.setValue(Boolean.TRUE);
                C1157z c1157z = C1157z.f3959m;
                InterfaceC5122Z interfaceC5122Z4 = this.f40666v;
                interfaceC5122Z4.setValue(c1157z);
                interfaceC5122Z2.setValue(null);
                C9443w5 c9443w5 = C9443w5.f39873a;
                int i9 = this.f40664t % 10000000;
                int m8389f = this.f40668x.m8389f();
                this.f40661q = interfaceC5122Z4;
                this.f40662r = 1;
                obj = c9443w5.m15678j(i9, m8389f, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC5122Z = interfaceC5122Z4;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC5122Z = this.f40661q;
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue((List) obj);
        interfaceC5122Z3.setValue(Boolean.FALSE);
        return c0900b;
    }
}
