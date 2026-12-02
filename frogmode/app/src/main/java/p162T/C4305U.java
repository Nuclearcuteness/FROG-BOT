package p162T;

import p000A.InterfaceC0011l;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p244c1.C6450e;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: T.U */
/* loaded from: classes3.dex */
public final class C4305U extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16317q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f16318r;

    /* renamed from: s */
    public final /* synthetic */ float f16319s;

    /* renamed from: t */
    public final /* synthetic */ boolean f16320t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC0011l f16321u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f16322v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4305U(C11363c c11363c, float f8, boolean z8, InterfaceC0011l interfaceC0011l, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16318r = c11363c;
        this.f16319s = f8;
        this.f16320t = z8;
        this.f16321u = interfaceC0011l;
        this.f16322v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4305U) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4305U(this.f16318r, this.f16319s, this.f16320t, this.f16321u, this.f16322v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (r8.m18568e(r7, r1) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (p170U.AbstractC4636w.m7684a(r8, r6, r1, r2, r7) == r0) goto L19;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16317q;
        InterfaceC0011l interfaceC0011l = this.f16321u;
        InterfaceC5122Z interfaceC5122Z = this.f16322v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c = this.f16318r;
            float f8 = ((C6450e) c11363c.f48222e.getValue()).f25985m;
            float f9 = this.f16319s;
            if (!C6450e.m11067b(f8, f9)) {
                if (this.f16320t) {
                    InterfaceC0011l interfaceC0011l2 = (InterfaceC0011l) interfaceC5122Z.getValue();
                    this.f16317q = 2;
                } else {
                    C6450e c6450e = new C6450e(f9);
                    this.f16317q = 1;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1 && i8 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue(interfaceC0011l);
        return C0900B.f3255a;
    }
}
