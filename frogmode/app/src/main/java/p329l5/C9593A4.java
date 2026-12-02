package p329l5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.Instant;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;

/* renamed from: l5.A4 */
/* loaded from: classes3.dex */
public final class C9593A4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40442q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f40443r;

    /* renamed from: s */
    public final /* synthetic */ C5132e0 f40444s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9593A4(C9181U7 c9181u7, C5132e0 c5132e0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40443r = c9181u7;
        this.f40444s = c5132e0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9593A4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9593A4(this.f40443r, this.f40444s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40442q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9181U7 c9181u7 = this.f40443r;
            if (c9181u7.f38639a != EnumC9062H4.f37941v) {
                return C0900B.f3255a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        do {
            long epochSecond = Instant.now().getEpochSecond();
            List list = AbstractC9674J4.f40847a;
            this.f40444s.m8392g(epochSecond);
            this.f40442q = 1;
        } while (AbstractC7635F.m13231l(30000L, this) != enumC2975a);
        return enumC2975a;
    }
}
