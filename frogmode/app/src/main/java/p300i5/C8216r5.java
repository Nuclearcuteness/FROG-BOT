package p300i5;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p419w3.C11729D;

/* renamed from: i5.r5 */
/* loaded from: classes3.dex */
public final class C8216r5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f35188A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f35189B;

    /* renamed from: C */
    public final /* synthetic */ C5136g0 f35190C;

    /* renamed from: D */
    public final /* synthetic */ C5136g0 f35191D;

    /* renamed from: E */
    public final /* synthetic */ C10257p f35192E;

    /* renamed from: q */
    public int f35193q;

    /* renamed from: r */
    public /* synthetic */ Object f35194r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f35195s;

    /* renamed from: t */
    public final /* synthetic */ boolean f35196t;

    /* renamed from: u */
    public final /* synthetic */ boolean f35197u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f35198v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f35199w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f35200x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f35201y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f35202z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8216r5(InterfaceC2717d interfaceC2717d, C3679c c3679c, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, C5136g0 c5136g07, C10257p c10257p, boolean z8, boolean z9) {
        super(2, interfaceC2717d);
        this.f35195s = c3679c;
        this.f35196t = z8;
        this.f35197u = z9;
        this.f35198v = interfaceC5042c;
        this.f35199w = c5136g0;
        this.f35200x = c5136g02;
        this.f35201y = c5136g03;
        this.f35202z = c5136g04;
        this.f35188A = c5136g05;
        this.f35189B = interfaceC5122Z;
        this.f35190C = c5136g06;
        this.f35191D = c5136g07;
        this.f35192E = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8216r5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5136g0 c5136g0 = this.f35191D;
        C3679c c3679c = this.f35195s;
        C5136g0 c5136g02 = this.f35201y;
        C5136g0 c5136g03 = this.f35202z;
        C5136g0 c5136g04 = this.f35188A;
        C8216r5 c8216r5 = new C8216r5(interfaceC2717d, c3679c, this.f35198v, this.f35189B, this.f35199w, this.f35200x, c5136g02, c5136g03, c5136g04, this.f35190C, c5136g0, this.f35192E, this.f35196t, this.f35197u);
        c8216r5.f35194r = obj;
        return c8216r5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x004f, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(400, r12) == r0) goto L52;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC8057b6 m13786i;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35193q;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f35199w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f35194r;
            List list = AbstractC8276x5.f35673a;
            if (!((Boolean) c5136g0.getValue()).booleanValue() && ((C11729D) this.f35200x.getValue()) != null) {
                this.f35194r = interfaceC7631D;
                this.f35193q = 1;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        boolean m6847i = this.f35195s.m6847i();
        List list2 = AbstractC8276x5.f35673a;
        boolean booleanValue = ((Boolean) c5136g0.getValue()).booleanValue();
        boolean z8 = ((Boolean) this.f35201y.getValue()).booleanValue() || ((Boolean) this.f35202z.getValue()).booleanValue() || ((Boolean) this.f35188A.getValue()).booleanValue() || ((Boolean) this.f35189B.getValue()).booleanValue() || ((Boolean) this.f35190C.getValue()).booleanValue();
        boolean booleanValue2 = ((Boolean) this.f35191D.getValue()).booleanValue();
        if (booleanValue) {
            float f8 = AbstractC8197p6.f35031a;
            m13786i = EnumC8057b6.f33925p;
        } else {
            m13786i = AbstractC8197p6.m13786i(m6847i, this.f35196t, this.f35197u, z8, booleanValue2, false);
        }
        int ordinal = m13786i.ordinal();
        if (ordinal == 0) {
            C3057n0.f11008a.m5415e("PlayerSurface TV focus lost; refocusing controls");
            this.f35194r = null;
            this.f35193q = 2;
            if (this.f35198v.mo350c(this) == enumC2975a) {
                return enumC2975a;
            }
        } else if (ordinal == 1) {
            C3057n0.f11008a.m5415e("PlayerSurface TV focus lost; refocusing surface");
            try {
                this.f35192E.m16366b();
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        } else if (ordinal != 2 && ordinal != 3) {
            throw new C0907f();
        }
        return c0900b;
    }
}
