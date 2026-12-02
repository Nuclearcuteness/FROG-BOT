package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: R4.Y1 */
/* loaded from: classes3.dex */
public final class C3851Y1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14002q;

    /* renamed from: r */
    public final /* synthetic */ long f14003r;

    /* renamed from: s */
    public final /* synthetic */ C5132e0 f14004s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3851Y1(long j8, C5132e0 c5132e0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14003r = j8;
        this.f14004s = c5132e0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3851Y1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3851Y1(this.f14003r, this.f14004s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        long currentTimeMillis;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14002q;
        if (i8 != 0 && i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        do {
            currentTimeMillis = System.currentTimeMillis();
            C5132e0 c5132e0 = this.f14004s;
            c5132e0.m8392g(currentTimeMillis / 1000);
            if (this.f14003r - c5132e0.m8391f() <= 0) {
                return C0900B.f3255a;
            }
            this.f14002q = 1;
        } while (AbstractC7635F.m13231l(1000 - (currentTimeMillis % 1000), this) != enumC2975a);
        return enumC2975a;
    }
}
