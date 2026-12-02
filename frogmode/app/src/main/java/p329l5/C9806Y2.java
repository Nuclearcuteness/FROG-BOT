package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: l5.Y2 */
/* loaded from: classes3.dex */
public final class C9806Y2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41620q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f41621r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9806Y2(C11363c c11363c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41621r = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C9806Y2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9806Y2(this.f41621r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0093, code lost:
    
        if (p407v.C11363c.m18566c(r15.f41621r, r1, r2, null, r15, 12) == r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(850, r15) == r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006e, code lost:
    
        if (p407v.C11363c.m18566c(r15.f41621r, r2, r0, null, r15, 12) == r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(850, r15) == r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0095, code lost:
    
        return r6;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0093 -> B:13:0x002f). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41620q;
        if (i8 != 0) {
            if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
                float m6300D = AbstractC3487a.m6300D((1.0f - ((Number) this.f41621r.m18567d()).floatValue()) * 0.5f, 0.0f, 1.0f);
                Float f8 = new Float(1.0f);
                C11326B0 m18587r = AbstractC11365d.m18587r((int) (8500 * m6300D), 0, AbstractC11323A.f48058a, 2);
                this.f41620q = 2;
            } else if (i8 == 2) {
                AbstractC4759u.m7881Y(obj);
                this.f41620q = 3;
            } else if (i8 == 3) {
                AbstractC4759u.m7881Y(obj);
                Float f9 = new Float(-1.0f);
                C11326B0 m18587r2 = AbstractC11365d.m18587r(8500, 0, AbstractC11323A.f48058a, 2);
                this.f41620q = 4;
            } else if (i8 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        AbstractC4759u.m7881Y(obj);
        this.f41620q = 1;
    }
}
