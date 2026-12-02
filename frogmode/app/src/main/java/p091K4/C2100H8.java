package p091K4;

import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p247c4.C6507p;
import p293h7.InterfaceC7631D;
import p449z7.C12472F;

/* renamed from: K4.H8 */
/* loaded from: classes3.dex */
public final class C2100H8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C6507p f7617q;

    /* renamed from: r */
    public int f7618r;

    /* renamed from: s */
    public final /* synthetic */ C6507p f7619s;

    /* renamed from: t */
    public final /* synthetic */ int f7620t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2100H8(C6507p c6507p, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7619s = c6507p;
        this.f7620t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2100H8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2100H8(this.f7619s, this.f7620t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C6507p c6507p;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7618r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C6507p c6507p2 = this.f7619s;
            String m514o = AbstractC0203L.m514o(AbstractC0203L.m518s((String) c6507p2.f26252d, "/anime/"), this.f7620t, "/my_list_status");
            this.f7617q = c6507p2;
            this.f7618r = 1;
            Object m11371c = c6507p2.m11371c(m514o, this);
            if (m11371c == enumC2975a) {
                return enumC2975a;
            }
            c6507p = c6507p2;
            obj = m11371c;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6507p = this.f7617q;
            AbstractC4759u.m7881Y(obj);
        }
        C12472F c12472f = (C12472F) obj;
        c12472f.m19717g("DELETE", AbstractC0387c.f1316d);
        return c6507p.m11374f(c12472f.m19712b());
    }
}
