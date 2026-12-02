package p184V4;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3530u;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p357o7.C10363e;

/* renamed from: V4.R0 */
/* loaded from: classes3.dex */
public final class C4942R0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19852q;

    /* renamed from: r */
    public /* synthetic */ Object f19853r;

    /* renamed from: s */
    public final /* synthetic */ int f19854s;

    /* renamed from: t */
    public final /* synthetic */ C4954X0 f19855t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4942R0(int i8, C4954X0 c4954x0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19854s = i8;
        this.f19855t = c4954x0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4942R0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4942R0 c4942r0 = new C4942R0(this.f19854s, this.f19855t, interfaceC2717d);
        c4942r0.f19853r = obj;
        return c4942r0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r9 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0036, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(300, r8) == r0) goto L18;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19852q;
        C4954X0 c4954x0 = this.f19855t;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f19853r = (InterfaceC7631D) this.f19853r;
            this.f19852q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m7903z = (C4974f) obj;
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                C4974f c4974f = (C4974f) m7903z;
                if (c4974f != null) {
                    if (this.f19854s == c4954x0.f19918l) {
                        C9528m0 c9528m0 = c4954x0.f19909c;
                        if (c9528m0.getValue() instanceof C3530u) {
                            C3531v c3531v = new C3531v(c4974f);
                            c9528m0.getClass();
                            c9528m0.m15773k(null, c3531v);
                            C3057n0.f11008a.m5415e("Home displayed bundled catalogue while live data loads");
                        }
                    }
                }
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C10363e c10363e = AbstractC7655P.f31475a;
        C4941Q0 c4941q0 = new C4941Q0(c4954x0, null);
        this.f19853r = null;
        this.f19852q = 2;
        obj = AbstractC7635F.m13216H(c10363e, c4941q0, this);
    }
}
