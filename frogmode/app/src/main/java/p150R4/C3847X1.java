package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: R4.X1 */
/* loaded from: classes3.dex */
public final class C3847X1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13964q;

    /* renamed from: r */
    public final /* synthetic */ int f13965r;

    /* renamed from: s */
    public final /* synthetic */ C11363c f13966s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3847X1(int i8, InterfaceC2717d interfaceC2717d, C11363c c11363c) {
        super(2, interfaceC2717d);
        this.f13965r = i8;
        this.f13966s = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3847X1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3847X1(this.f13965r, interfaceC2717d, this.f13966s);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r11.f13966s.m18568e(r11, r12) == r0) goto L19;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13964q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f13965r != 0) {
                Float f8 = new Float(0.0f);
                this.f13964q = 1;
            }
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        Float f9 = new Float(1.0f);
        C11326B0 m18587r = AbstractC11365d.m18587r(560, 0, AbstractC11323A.f48058a, 2);
        this.f13964q = 2;
        return C11363c.m18566c(this.f13966s, f9, m18587r, null, this, 12) == enumC2975a ? enumC2975a : c0900b;
    }
}
