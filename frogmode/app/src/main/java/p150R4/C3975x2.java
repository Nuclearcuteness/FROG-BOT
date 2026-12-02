package p150R4;

import p041E6.C0900B;
import p091K4.C2492k2;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p145R.C3719g;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;

/* renamed from: R4.x2 */
/* loaded from: classes3.dex */
public final class C3975x2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14626q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f14627r;

    /* renamed from: s */
    public final /* synthetic */ C3719g f14628s;

    /* renamed from: t */
    public final /* synthetic */ C3757A2 f14629t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f14630u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3975x2(InterfaceC5122Z interfaceC5122Z, C3719g c3719g, C3757A2 c3757a2, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14627r = interfaceC5122Z;
        this.f14628s = c3719g;
        this.f14629t = c3757a2;
        this.f14630u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3975x2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3975x2(this.f14627r, this.f14628s, this.f14629t, this.f14630u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14626q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5755l m8581e0 = AbstractC5157r.m8581e0(new C2492k2(this.f14627r, this.f14628s, this.f14629t, 4));
            C3970w2 c3970w2 = new C3970w2(this.f14630u, null);
            this.f14626q = 1;
            if (AbstractC9502Z.m15753g(m8581e0, c3970w2, this) == enumC2975a) {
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
