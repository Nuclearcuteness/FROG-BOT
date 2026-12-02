package p329l5;

import android.content.Context;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p357o7.ExecutorC10362d;
import p449z7.C12505z;

/* renamed from: l5.P0 */
/* loaded from: classes3.dex */
public final class C9724P0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41086q;

    /* renamed from: r */
    public final /* synthetic */ C9193W1 f41087r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f41088s;

    /* renamed from: t */
    public final /* synthetic */ Context f41089t;

    /* renamed from: u */
    public final /* synthetic */ C12505z f41090u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41091v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9724P0(C9193W1 c9193w1, C9181U7 c9181u7, Context context, C12505z c12505z, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41087r = c9193w1;
        this.f41088s = c9181u7;
        this.f41089t = context;
        this.f41090u = c12505z;
        this.f41091v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9724P0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9724P0(this.f41087r, this.f41088s, this.f41089t, this.f41090u, this.f41091v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41086q;
        C0900B c0900b = C0900B.f3255a;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C9715O0 c9715o0 = new C9715O0(this.f41089t, this.f41090u, null);
                this.f41086q = 1;
                obj = AbstractC7635F.m13216H(executorC10362d, c9715o0, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            C9132P2 c9132p2 = (C9132P2) obj;
            this.f41087r.m15341f(c9132p2);
            this.f41088s.m15318o(new C9101L7(c9132p2.f38350a, 1));
            return c0900b;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            this.f41091v.setValue(Boolean.TRUE);
            return c0900b;
        }
    }
}
