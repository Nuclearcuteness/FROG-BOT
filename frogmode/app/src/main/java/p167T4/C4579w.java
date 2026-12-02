package p167T4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4066D1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p247c4.C6512u;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p415w.C11633D0;
import p415w.EnumC11677k0;

/* renamed from: T4.w */
/* loaded from: classes3.dex */
public final class C4579w extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17777q;

    /* renamed from: r */
    public final /* synthetic */ C11633D0 f17778r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f17779s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f17780t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f17781u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4579w(C11633D0 c11633d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17778r = c11633d0;
        this.f17779s = interfaceC5122Z;
        this.f17780t = interfaceC5122Z2;
        this.f17781u = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4579w) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4579w(this.f17778r, this.f17779s, this.f17780t, this.f17781u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        if (r3.mo961c(r1, r2, r10) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (r11 == r0) goto L15;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17777q;
        C11633D0 c11633d0 = this.f17778r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C6512u c6512u = new C6512u(AbstractC5157r.m8581e0(new C4066D1(c11633d0, this.f17779s, this.f17780t, this.f17781u, 1)), 1);
            this.f17777q = 1;
            obj = AbstractC9502Z.m15756j(c6512u, this);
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
        int intValue = ((Number) obj).intValue();
        EnumC11677k0 enumC11677k0 = EnumC11677k0.f49445o;
        C4578v c4578v = new C4578v(intValue, c11633d0, null);
        this.f17777q = 2;
    }
}
