package p300i5;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.t4 */
/* loaded from: classes3.dex */
public final class C8235t4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f35332A;

    /* renamed from: B */
    public final /* synthetic */ C10257p f35333B;

    /* renamed from: q */
    public int f35334q;

    /* renamed from: r */
    public /* synthetic */ Object f35335r;

    /* renamed from: s */
    public final /* synthetic */ boolean f35336s;

    /* renamed from: t */
    public final /* synthetic */ C3679c f35337t;

    /* renamed from: u */
    public final /* synthetic */ boolean f35338u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35339v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f35340w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f35341x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f35342y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f35343z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8235t4(boolean z8, C3679c c3679c, boolean z9, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g04, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35336s = z8;
        this.f35337t = c3679c;
        this.f35338u = z9;
        this.f35339v = interfaceC5122Z;
        this.f35340w = c5136g0;
        this.f35341x = c5136g02;
        this.f35342y = c5136g03;
        this.f35343z = interfaceC5122Z2;
        this.f35332A = c5136g04;
        this.f35333B = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8235t4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5136g0 c5136g0 = this.f35332A;
        C8235t4 c8235t4 = new C8235t4(this.f35336s, this.f35337t, this.f35338u, this.f35339v, this.f35340w, this.f35341x, this.f35342y, this.f35343z, c5136g0, this.f35333B, interfaceC2717d);
        c8235t4.f35335r = obj;
        return c8235t4;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(1:(1:4)(2:17|18))(2:19|(2:21|22)(3:23|(2:27|(2:37|(1:39)))|12))|5|6|7|8|9|(1:11)|12) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009c, code lost:
    
        r6 = p174U3.AbstractC4759u.m7903z(r6);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35334q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f35335r;
            if (!this.f35336s) {
                List list = AbstractC8276x5.f35673a;
                this.f35339v.setValue(Boolean.FALSE);
                return c0900b;
            }
            if (this.f35337t.m6847i() && this.f35338u) {
                C5136g0 c5136g0 = this.f35340w;
                List list2 = AbstractC8276x5.f35673a;
                if (!((Boolean) c5136g0.getValue()).booleanValue() && !((Boolean) this.f35341x.getValue()).booleanValue() && !((Boolean) this.f35342y.getValue()).booleanValue() && !((Boolean) this.f35343z.getValue()).booleanValue() && !((Boolean) this.f35332A.getValue()).booleanValue()) {
                    this.f35335r = interfaceC7631D;
                    this.f35334q = 1;
                    if (AbstractC7635F.m13231l(64L, this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        this.f35333B.m16366b();
        Object m7903z = c0900b;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("PlayerSurface next-episode card unfocusable", m1988a);
        }
        return c0900b;
    }
}
