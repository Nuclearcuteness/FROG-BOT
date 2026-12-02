package p300i5;

import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.o7 */
/* loaded from: classes3.dex */
public final class C8188o7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public boolean f34951q;

    /* renamed from: r */
    public int f34952r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f34953s;

    /* renamed from: t */
    public final /* synthetic */ boolean f34954t;

    /* renamed from: u */
    public final /* synthetic */ C0396I f34955u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f34956v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8188o7(C3679c c3679c, boolean z8, C0396I c0396i, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34953s = c3679c;
        this.f34954t = z8;
        this.f34955u = c0396i;
        this.f34956v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8188o7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8188o7(this.f34953s, this.f34954t, this.f34955u, this.f34956v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0080, code lost:
    
        if (p017C.C0396I.m958j(0, r3, r10) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(300, r10) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (p017C.C0396I.m958j(0, r3, r10) != r0) goto L29;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        boolean z8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34952r;
        C0396I c0396i = this.f34955u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f34953s.m6847i() && !this.f34954t) {
                float f8 = AbstractC7985T7.f33415a;
                boolean booleanValue = ((Boolean) this.f34956v.getValue()).booleanValue();
                long j8 = booleanValue ? 260L : 850L;
                this.f34951q = booleanValue;
                this.f34952r = 1;
                if (AbstractC7635F.m13231l(j8, this) != enumC2975a) {
                    z8 = booleanValue;
                    this.f34951q = z8;
                    this.f34952r = 2;
                }
                return enumC2975a;
            }
        } else if (i8 == 1) {
            z8 = this.f34951q;
            AbstractC4759u.m7881Y(obj);
            this.f34951q = z8;
            this.f34952r = 2;
        } else if (i8 == 2) {
            z8 = this.f34951q;
            AbstractC4759u.m7881Y(obj);
            if (!z8) {
                this.f34952r = 3;
            }
        } else if (i8 == 3) {
            AbstractC4759u.m7881Y(obj);
            this.f34952r = 4;
        } else {
            if (i8 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
