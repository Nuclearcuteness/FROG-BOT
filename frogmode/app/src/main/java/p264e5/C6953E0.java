package p264e5;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.C1157z;
import p091K4.C2218Q0;
import p091K4.C2379c1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: e5.E0 */
/* loaded from: classes3.dex */
public final class C6953E0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f27856q;

    /* renamed from: r */
    public /* synthetic */ Object f27857r;

    /* renamed from: s */
    public final /* synthetic */ C6961I0 f27858s;

    /* renamed from: t */
    public final /* synthetic */ String f27859t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6953E0(InterfaceC2717d interfaceC2717d, C6961I0 c6961i0, String str) {
        super(2, interfaceC2717d);
        this.f27858s = c6961i0;
        this.f27859t = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6953E0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6953E0 c6953e0 = new C6953E0(interfaceC2717d, this.f27858s, this.f27859t);
        c6953e0.f27857r = obj;
        return c6953e0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        if (r10 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0038, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(250, r9) == r0) goto L19;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f27856q;
        String str = this.f27859t;
        C6961I0 c6961i0 = this.f27858s;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f27857r = (InterfaceC7631D) this.f27857r;
            this.f27856q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m7903z = (List) obj;
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    if (m1988a instanceof CancellationException) {
                        throw m1988a;
                    }
                    m7903z = C1157z.f3959m;
                }
                List list = (List) m7903z;
                if (AbstractC5444k.m9023c(AbstractC7049p.m12333E1((String) c6961i0.f27910B.getValue()).toString(), str)) {
                    c6961i0.f27911C.m15772i(list);
                }
                Boolean bool = Boolean.FALSE;
                C9528m0 c9528m0 = c6961i0.f27913E;
                c9528m0.getClass();
                c9528m0.m15773k(null, bool);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C9528m0 c9528m02 = c6961i0.f27913E;
        Boolean bool2 = Boolean.TRUE;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool2);
        C12221l1 c12221l1 = c6961i0.f27923c;
        this.f27857r = null;
        this.f27856q = 2;
        c12221l1.getClass();
        Set set = C2379c1.f8572o;
        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2218Q0(str, c12221l1.f51588a, null), this);
    }
}
