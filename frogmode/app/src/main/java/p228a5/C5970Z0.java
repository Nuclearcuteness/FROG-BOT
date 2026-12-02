package p228a5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3699w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: a5.Z0 */
/* loaded from: classes3.dex */
public final class C5970Z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23671q;

    /* renamed from: r */
    public /* synthetic */ Object f23672r;

    /* renamed from: s */
    public final /* synthetic */ C3699w f23673s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5970Z0(C3699w c3699w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23673s = c3699w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5970Z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5970Z0 c5970z0 = new C5970Z0(this.f23673s, interfaceC2717d);
        c5970z0.f23672r = obj;
        return c5970z0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23671q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f23672r = (InterfaceC7631D) this.f23672r;
            this.f23671q = 1;
            if (AbstractC7635F.m13231l(80L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        try {
            this.f23673s.f13422a.m16366b();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        return C0900B.f3255a;
    }
}
