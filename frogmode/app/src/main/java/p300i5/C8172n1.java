package p300i5;

import java.util.Set;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.n1 */
/* loaded from: classes3.dex */
public final class C8172n1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34859q;

    /* renamed from: r */
    public /* synthetic */ Object f34860r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f34861s;

    /* renamed from: t */
    public final /* synthetic */ boolean f34862t;

    /* renamed from: u */
    public final /* synthetic */ boolean f34863u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f34864v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f34865w;

    /* renamed from: x */
    public final /* synthetic */ C10257p f34866x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f34867y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8172n1(C3679c c3679c, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, C5136g0 c5136g0, C10257p c10257p, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34861s = c3679c;
        this.f34862t = z8;
        this.f34863u = z9;
        this.f34864v = interfaceC5040a;
        this.f34865w = c5136g0;
        this.f34866x = c10257p;
        this.f34867y = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8172n1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8172n1 c8172n1 = new C8172n1(this.f34861s, this.f34862t, this.f34863u, this.f34864v, this.f34865w, this.f34866x, this.f34867y, interfaceC2717d);
        c8172n1.f34860r = obj;
        return c8172n1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(1:(1:4)(2:17|18))(3:19|(3:23|(2:25|(2:27|(1:29)))|(1:35))|12)|5|6|7|8|9|(1:11)|12) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
    
        r7 = p174U3.AbstractC4759u.m7903z(r7);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34859q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f34860r;
            if (this.f34861s.m6847i() && this.f34862t) {
                C5136g0 c5136g0 = this.f34865w;
                boolean z8 = this.f34863u;
                if (z8) {
                    Set set = AbstractC7979T1.f33363a;
                    if (!((Boolean) c5136g0.getValue()).booleanValue()) {
                        this.f34860r = interfaceC7631D;
                        this.f34859q = 1;
                        if (AbstractC7635F.m13231l(64L, this) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                }
                if (!z8 && AbstractC7979T1.m13639s(this.f34867y) && ((Boolean) c5136g0.getValue()).booleanValue()) {
                    this.f34864v.mo15a();
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        this.f34866x.m16366b();
        Object m7903z = c0900b;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("EmbedWebView skip action unfocusable", m1988a);
        }
        return c0900b;
    }
}
