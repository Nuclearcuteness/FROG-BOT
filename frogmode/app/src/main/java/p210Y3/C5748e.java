package p210Y3;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.C4521v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8959q;
import p313j7.InterfaceC8960r;

/* renamed from: Y3.e */
/* loaded from: classes3.dex */
public final class C5748e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22759q;

    /* renamed from: r */
    public final /* synthetic */ C5750g f22760r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC8960r f22761s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5748e(C5750g c5750g, InterfaceC8960r interfaceC8960r, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22760r = c5750g;
        this.f22761s = interfaceC8960r;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5748e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5748e(this.f22760r, this.f22761s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22759q;
        C5750g c5750g = this.f22760r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c5750g.getClass();
            this.f22759q = 1;
            if (AbstractC7635F.m13231l(1000L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C4521v m7575e = C4521v.m7575e();
        String str = AbstractC5757n.f22783a;
        c5750g.getClass();
        m7575e.m7577a(str, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after 1000 ms");
        ((C8959q) this.f22761s).mo14943s(new C5745b(7));
        return C0900B.f3255a;
    }
}
