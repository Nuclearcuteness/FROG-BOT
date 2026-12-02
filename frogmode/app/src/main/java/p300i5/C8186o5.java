package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.o5 */
/* loaded from: classes3.dex */
public final class C8186o5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f34933A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f34934B;

    /* renamed from: C */
    public final /* synthetic */ C10257p f34935C;

    /* renamed from: q */
    public int f34936q;

    /* renamed from: r */
    public /* synthetic */ Object f34937r;

    /* renamed from: s */
    public final /* synthetic */ boolean f34938s;

    /* renamed from: t */
    public final /* synthetic */ boolean f34939t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f34940u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f34941v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f34942w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f34943x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f34944y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f34945z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8186o5(boolean z8, boolean z9, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g05, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34938s = z8;
        this.f34939t = z9;
        this.f34940u = c5136g0;
        this.f34941v = c5136g02;
        this.f34942w = c5136g03;
        this.f34943x = c5136g04;
        this.f34944y = interfaceC5122Z;
        this.f34945z = c5136g05;
        this.f34933A = interfaceC5122Z2;
        this.f34934B = interfaceC5122Z3;
        this.f34935C = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8186o5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8186o5 c8186o5 = new C8186o5(this.f34938s, this.f34939t, this.f34940u, this.f34941v, this.f34942w, this.f34943x, this.f34944y, this.f34945z, this.f34933A, this.f34934B, this.f34935C, interfaceC2717d);
        c8186o5.f34937r = obj;
        return c8186o5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34936q;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f34940u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f34937r;
            if (!this.f34938s) {
                AbstractC8276x5.m13829f(c5136g0, false);
                return c0900b;
            }
            if (AbstractC8276x5.m13827e(c5136g0) && !this.f34939t && !AbstractC8276x5.m13833h(this.f34941v) && !AbstractC8276x5.m13835i(this.f34942w) && !AbstractC8276x5.m13837j(this.f34943x) && !AbstractC8276x5.m13831g(this.f34944y) && !AbstractC8276x5.m13823c(this.f34945z)) {
                this.f34937r = interfaceC7631D;
                this.f34936q = 1;
                if (AbstractC7635F.m13231l(8000L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        AbstractC8276x5.m13829f(c5136g0, false);
        if (!((Boolean) this.f34933A.getValue()).booleanValue() && !AbstractC8276x5.m13846r(this.f34934B)) {
            try {
                this.f34935C.m16366b();
                return c0900b;
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        return c0900b;
    }
}
