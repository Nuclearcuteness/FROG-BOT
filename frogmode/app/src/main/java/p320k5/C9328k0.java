package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.k0 */
/* loaded from: classes3.dex */
public final class C9328k0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39297q;

    /* renamed from: r */
    public final /* synthetic */ C9120O f39298r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9328k0(C9120O c9120o, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39298r = c9120o;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9328k0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9328k0(this.f39298r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(250, r5) == r0) goto L16;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39297q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f39297q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return obj;
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f39297q = 2;
        Object m15542s = C9338l0.m15542s(this.f39298r, this);
        return m15542s == enumC2975a ? enumC2975a : m15542s;
    }
}
