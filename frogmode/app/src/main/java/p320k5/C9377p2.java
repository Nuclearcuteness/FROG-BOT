package p320k5;

import p041E6.C0900B;
import p091K4.C2491k1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;

/* renamed from: k5.p2 */
/* loaded from: classes3.dex */
public final class C9377p2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C8947e f39565q;

    /* renamed from: r */
    public int f39566r;

    /* renamed from: s */
    public final /* synthetic */ C8947e f39567s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f39568t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9377p2(C8947e c8947e, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39567s = c8947e;
        this.f39568t = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9377p2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9377p2(this.f39567s, this.f39568t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r1.mo14928a(r7, r8) == r0) goto L16;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C8947e c8947e;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39566r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9042F2 c9042f2 = C9042F2.f37831a;
            C2491k1 c2491k1 = new C2491k1(this.f39568t, (InterfaceC2717d) null, 7);
            C8947e c8947e2 = this.f39567s;
            this.f39565q = c8947e2;
            this.f39566r = 1;
            obj = c9042f2.m15158f(c2491k1, this);
            if (obj != enumC2975a) {
                c8947e = c8947e2;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        c8947e = this.f39565q;
        AbstractC4759u.m7881Y(obj);
        this.f39565q = null;
        this.f39566r = 2;
    }
}
