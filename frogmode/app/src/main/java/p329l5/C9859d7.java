package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;
import p241b7.C6434f;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: l5.d7 */
/* loaded from: classes3.dex */
public final class C9859d7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41966q;

    /* renamed from: r */
    public final /* synthetic */ boolean f41967r;

    /* renamed from: s */
    public final /* synthetic */ C11363c f41968s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9859d7(InterfaceC2717d interfaceC2717d, C11363c c11363c, boolean z8) {
        super(2, interfaceC2717d);
        this.f41967r = z8;
        this.f41968s = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9859d7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9859d7(interfaceC2717d, this.f41968s, this.f41967r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0065, code lost:
    
        if (p407v.C11363c.m18566c(r14.f41968s, r9, r10, null, r12, 12) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0080, code lost:
    
        if (p407v.C11363c.m18566c(r12.f41968s, r9, r10, null, r12, 12) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0082, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0048, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r8, r14) == r0) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0080 -> B:7:0x0031). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9859d7 c9859d7;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41966q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f41967r) {
                return C0900B.f3255a;
            }
        } else if (i8 == 1) {
            AbstractC4759u.m7881Y(obj);
            Float f8 = new Float(0.82f);
            C11326B0 m18587r = AbstractC11365d.m18587r(70, 0, null, 6);
            this.f41966q = 2;
            c9859d7 = this;
        } else if (i8 == 2) {
            AbstractC4759u.m7881Y(obj);
            c9859d7 = this;
            Float f9 = new Float(1.0f);
            C11326B0 m18587r2 = AbstractC11365d.m18587r(120, 0, null, 6);
            c9859d7.f41966q = 3;
        } else {
            if (i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C6434f c6434f = new C6434f(0, 4200, 1);
        C5850c c5850c = AbstractC5851d.f23061m;
        long m6317X = AbstractC3487a.m6317X(c6434f) + 3200;
        this.f41966q = 1;
    }
}
