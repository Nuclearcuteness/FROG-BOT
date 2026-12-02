package p154S;

import p000A.C0003d;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9517h;

/* renamed from: S.v */
/* loaded from: classes.dex */
public final class C4029v extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14792q;

    /* renamed from: r */
    public /* synthetic */ Object f14793r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC4030w f14794s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4029v(AbstractC4030w abstractC4030w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14794s = abstractC4030w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4029v) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4029v c4029v = new C4029v(this.f14794s, interfaceC2717d);
        c4029v.f14793r = obj;
        return c4029v;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14792q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f14793r;
            AbstractC4030w abstractC4030w = this.f14794s;
            InterfaceC9517h mo6a = abstractC4030w.f14804z.mo6a();
            C0003d c0003d = new C0003d(abstractC4030w, 1, interfaceC7631D);
            this.f14792q = 1;
            if (mo6a.mo5838b(c0003d, this) == enumC2975a) {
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
