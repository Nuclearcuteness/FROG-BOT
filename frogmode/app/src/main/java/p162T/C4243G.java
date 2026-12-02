package p162T;

import p000A.C0005f;
import p000A.C0009j;
import p000A.C0015p;
import p000A.InterfaceC0011l;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.C6450e;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: T.G */
/* loaded from: classes.dex */
public final class C4243G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15948q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f15949r;

    /* renamed from: s */
    public final /* synthetic */ float f15950s;

    /* renamed from: t */
    public final /* synthetic */ boolean f15951t;

    /* renamed from: u */
    public final /* synthetic */ C4248H f15952u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC0011l f15953v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4243G(C11363c c11363c, float f8, boolean z8, C4248H c4248h, InterfaceC0011l interfaceC0011l, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15949r = c11363c;
        this.f15950s = f8;
        this.f15951t = z8;
        this.f15952u = c4248h;
        this.f15953v = interfaceC0011l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4243G) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4243G(this.f15949r, this.f15950s, this.f15951t, this.f15952u, this.f15953v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r8.m18568e(r7, r1) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0085, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        if (p170U.AbstractC4636w.m7684a(r8, r4, r1, r7.f15953v, r7) == r0) goto L29;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15948q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c = this.f15949r;
            float f8 = ((C6450e) c11363c.f48222e.getValue()).f25985m;
            float f9 = this.f15950s;
            if (!C6450e.m11067b(f8, f9)) {
                if (this.f15951t) {
                    float f10 = ((C6450e) c11363c.f48222e.getValue()).f25985m;
                    C4248H c4248h = this.f15952u;
                    InterfaceC0011l c0015p = C6450e.m11067b(f10, c4248h.f15976b) ? new C0015p(0L) : C6450e.m11067b(f10, c4248h.f15978d) ? new C0009j() : C6450e.m11067b(f10, c4248h.f15977c) ? new C0005f() : null;
                    this.f15948q = 2;
                } else {
                    C6450e c6450e = new C6450e(f9);
                    this.f15948q = 1;
                }
            }
        } else {
            if (i8 != 1 && i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
