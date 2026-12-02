package p167T4;

import p041E6.C0900B;
import p052G.C1168c;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p150R4.C3880e2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p210Y3.C5755l;
import p244c1.C6457l;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p342n0.C10257p;
import p350o0.C10334d;

/* renamed from: T4.Z */
/* loaded from: classes3.dex */
public final class C4550Z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C10257p f17652A;

    /* renamed from: q */
    public int f17653q;

    /* renamed from: r */
    public /* synthetic */ Object f17654r;

    /* renamed from: s */
    public final /* synthetic */ C4538M f17655s;

    /* renamed from: t */
    public final /* synthetic */ C1168c f17656t;

    /* renamed from: u */
    public final /* synthetic */ float f17657u;

    /* renamed from: v */
    public final /* synthetic */ C3679c f17658v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5040a f17659w;

    /* renamed from: x */
    public final /* synthetic */ boolean f17660x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f17661y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f17662z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4550Z(C4538M c4538m, C1168c c1168c, float f8, C3679c c3679c, InterfaceC5040a interfaceC5040a, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17655s = c4538m;
        this.f17656t = c1168c;
        this.f17657u = f8;
        this.f17658v = c3679c;
        this.f17659w = interfaceC5040a;
        this.f17660x = z8;
        this.f17661y = interfaceC5122Z;
        this.f17662z = interfaceC5122Z2;
        this.f17652A = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4550Z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4550Z c4550z = new C4550Z(this.f17655s, this.f17656t, this.f17657u, this.f17658v, this.f17659w, this.f17660x, this.f17661y, this.f17662z, this.f17652A, interfaceC2717d);
        c4550z.f17654r = obj;
        return c4550z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        if (r9.f17656t.m2386a(r10, r9) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        if (r10 == r0) goto L22;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17653q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f17654r;
            C4538M c4538m = this.f17655s;
            if (c4538m != null) {
                InterfaceC5122Z interfaceC5122Z = this.f17661y;
                C5173z c5173z = AbstractC4554b0.f17667a;
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    c4538m.f17558c.mo15a();
                    return c0900b;
                }
                C5755l m8581e0 = AbstractC5157r.m8581e0(new C3880e2(20, this.f17662z));
                C4549Y c4549y = new C4549Y(2, null);
                this.f17654r = interfaceC7631D;
                this.f17653q = 1;
                obj = AbstractC9502Z.m15757k(m8581e0, c4549y, this);
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            if (this.f17658v.m6847i() && this.f17659w != null && this.f17660x) {
                try {
                    this.f17652A.m16366b();
                    return c0900b;
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
            }
            return c0900b;
        }
        interfaceC7631D = (InterfaceC7631D) this.f17654r;
        AbstractC4759u.m7881Y(obj);
        long j8 = ((C6457l) obj).f25998a;
        C10334d c10334d = new C10334d(0.0f, 0.0f, (int) (j8 >> 32), ((int) (j8 & 4294967295L)) + this.f17657u);
        this.f17654r = interfaceC7631D;
        this.f17653q = 2;
    }
}
