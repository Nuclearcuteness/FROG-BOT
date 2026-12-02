package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p407v.C11363c;
import p407v.C11368e0;

/* renamed from: l5.Z6 */
/* loaded from: classes3.dex */
public final class C9819Z6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41697q;

    /* renamed from: r */
    public final /* synthetic */ boolean f41698r;

    /* renamed from: s */
    public final /* synthetic */ boolean f41699s;

    /* renamed from: t */
    public final /* synthetic */ int f41700t;

    /* renamed from: u */
    public final /* synthetic */ C11363c f41701u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9819Z6(boolean z8, boolean z9, int i8, C11363c c11363c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41698r = z8;
        this.f41699s = z9;
        this.f41700t = i8;
        this.f41701u = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9819Z6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9819Z6(this.f41698r, this.f41699s, this.f41700t, this.f41701u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        if (p407v.C11363c.m18566c(r9.f41701u, r4, r5, null, r9, 12) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r4, r9) == r0) goto L19;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41697q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f41698r && !this.f41699s) {
                long j8 = this.f41700t * 45;
                this.f41697q = 1;
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        Float f8 = new Float(1.0f);
        C11368e0 m18586q = AbstractC11365d.m18586q(0.5f, 520.0f, 4, null);
        this.f41697q = 2;
    }
}
