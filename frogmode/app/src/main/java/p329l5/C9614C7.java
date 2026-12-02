package p329l5;

import p041E6.C0900B;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;

/* renamed from: l5.C7 */
/* loaded from: classes3.dex */
public final class C9614C7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40520q;

    /* renamed from: r */
    public final /* synthetic */ C0966e f40521r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40522s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9614C7(C0966e c0966e, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40521r = c0966e;
        this.f40522s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9614C7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9614C7(this.f40521r, this.f40522s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r7 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r4, r6) == r0) goto L19;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m2047f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40520q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            long j8 = ((Boolean) this.f40522s.getValue()).booleanValue() ? 11500L : 6500L;
            this.f40520q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C0966e c0966e = this.f40521r;
        int m2055o = (c0966e.m2055o() + 1) % c0966e.mo2052l();
        this.f40520q = 2;
        m2047f = c0966e.m2047f(m2055o, AbstractC11365d.m18586q(0.0f, 0.0f, 7, null), this);
    }
}
