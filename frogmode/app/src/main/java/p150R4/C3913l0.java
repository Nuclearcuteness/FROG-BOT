package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: R4.l0 */
/* loaded from: classes3.dex */
public final class C3913l0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14302q;

    /* renamed from: r */
    public final /* synthetic */ boolean f14303r;

    /* renamed from: s */
    public final /* synthetic */ C11363c f14304s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3913l0(InterfaceC2717d interfaceC2717d, C11363c c11363c, boolean z8) {
        super(2, interfaceC2717d);
        this.f14303r = z8;
        this.f14304s = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3913l0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3913l0(interfaceC2717d, this.f14304s, this.f14303r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        if (p407v.C11363c.m18566c(r11.f14304s, r6, r7, null, r11, 12) != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r1.m18568e(r11, r12) == r0) goto L22;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14302q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            boolean z8 = this.f14303r;
            C11363c c11363c = this.f14304s;
            if (z8) {
                Float f8 = new Float(0.0f);
                this.f14302q = 1;
                if (c11363c.m18568e(this, f8) == enumC2975a) {
                }
                Float f9 = new Float(1.0f);
                C11326B0 m18587r = AbstractC11365d.m18587r(440, 0, null, 6);
                this.f14302q = 2;
            } else {
                Float f10 = new Float(1.0f);
                this.f14302q = 3;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2 && i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        Float f92 = new Float(1.0f);
        C11326B0 m18587r2 = AbstractC11365d.m18587r(440, 0, null, 6);
        this.f14302q = 2;
    }
}
