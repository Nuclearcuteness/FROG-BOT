package p188W;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: W.N0 */
/* loaded from: classes3.dex */
public final class C5100N0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20606q;

    /* renamed from: r */
    public /* synthetic */ Object f20607r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5044e f20608s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20609t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5100N0(InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20608s = interfaceC5044e;
        this.f20609t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5100N0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5100N0 c5100n0 = new C5100N0(this.f20608s, this.f20609t, interfaceC2717d);
        c5100n0.f20607r = obj;
        return c5100n0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20606q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l0 = new C5146l0(this.f20609t, ((InterfaceC7631D) this.f20607r).mo3532l());
            this.f20606q = 1;
            if (this.f20608s.mo3i(c5146l0, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
