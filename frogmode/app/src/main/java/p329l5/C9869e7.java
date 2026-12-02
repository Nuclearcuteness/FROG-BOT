package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9402s0;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: l5.e7 */
/* loaded from: classes3.dex */
public final class C9869e7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42025q;

    /* renamed from: r */
    public final /* synthetic */ C9402s0 f42026r;

    /* renamed from: s */
    public final /* synthetic */ C11363c f42027s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42028t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9869e7(C9402s0 c9402s0, C11363c c11363c, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42026r = c9402s0;
        this.f42027s = c11363c;
        this.f42028t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9869e7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9869e7(this.f42026r, this.f42027s, this.f42028t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (r11.f42027s.m18568e(r11, r12) == r0) goto L23;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42025q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z = this.f42028t;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                interfaceC5122Z.setValue(Boolean.FALSE);
                return c0900b;
            }
            if (!this.f42026r.m15637g()) {
                Float f8 = new Float(0.0f);
                this.f42025q = 1;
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
        C11326B0 m18587r = AbstractC11365d.m18587r(620, 0, AbstractC11323A.f48058a, 2);
        this.f42025q = 2;
        return C11363c.m18566c(this.f42027s, f9, m18587r, null, this, 12) == enumC2975a ? enumC2975a : c0900b;
    }
}
