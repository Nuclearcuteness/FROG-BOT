package p437y4;

import p041E6.C0900B;
import p091K4.C2379c1;
import p091K4.C2658w0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p241b7.C6438j;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: y4.K0 */
/* loaded from: classes3.dex */
public final class C12146K0 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f51236q;

    /* renamed from: r */
    public int f51237r;

    /* renamed from: s */
    public final /* synthetic */ C12221l1 f51238s;

    /* renamed from: t */
    public final /* synthetic */ C6438j f51239t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12146K0(C12221l1 c12221l1, C6438j c6438j, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f51236q = i8;
        this.f51238s = c12221l1;
        this.f51239t = c6438j;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f51236q) {
            case 0:
                return new C12146K0(this.f51238s, this.f51239t, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            default:
                return new C12146K0(this.f51238s, this.f51239t, interfaceC2717d, 1).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f51236q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f51237r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c1 = this.f51238s.f51588a;
                C6438j c6438j = this.f51239t;
                long j8 = c6438j.f25943m;
                long j9 = 1 + c6438j.f25944n;
                this.f51237r = 1;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2658w0(c2379c1, j8, j9, null), this);
                return m13216H == enumC2975a ? enumC2975a : m13216H;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f51237r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c12 = this.f51238s.f51588a;
                C6438j c6438j2 = this.f51239t;
                long j10 = c6438j2.f25943m;
                long j11 = 1 + c6438j2.f25944n;
                this.f51237r = 1;
                Object m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2658w0(c2379c12, j10, j11, null), this);
                return m13216H2 == enumC2975a2 ? enumC2975a2 : m13216H2;
        }
    }
}
