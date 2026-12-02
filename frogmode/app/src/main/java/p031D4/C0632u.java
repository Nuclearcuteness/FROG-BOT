package p031D4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: D4.u */
/* loaded from: classes3.dex */
public final class C0632u extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f2240q;

    /* renamed from: r */
    public /* synthetic */ Object f2241r;

    /* renamed from: s */
    public final /* synthetic */ long f2242s;

    /* renamed from: t */
    public final /* synthetic */ C0633v f2243t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0632u(long j8, C0633v c0633v, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2242s = j8;
        this.f2243t = c0633v;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0632u) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0632u c0632u = new C0632u(this.f2242s, this.f2243t, interfaceC2717d);
        c0632u.f2241r = obj;
        return c0632u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        if (p293h7.AbstractC7635F.m13231l((long) (r8 * r2), r10) == r0) goto L17;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2240q;
        long j8 = this.f2242s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f2241r;
            C5850c c5850c = AbstractC5851d.f23061m;
            double nextDouble = AbstractC5851d.f23062n.mo9636e().nextDouble();
            this.f2241r = interfaceC7631D;
            this.f2240q = 1;
        } else {
            if (i8 != 1 && i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7631D = (InterfaceC7631D) this.f2241r;
            AbstractC4759u.m7881Y(obj);
        }
        while (AbstractC7635F.m13242w(interfaceC7631D)) {
            this.f2243t.m1491f(false);
            this.f2241r = interfaceC7631D;
            this.f2240q = 2;
            if (AbstractC7635F.m13231l(j8, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return C0900B.f3255a;
    }
}
