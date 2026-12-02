package p431x7;

import p041E6.C0900B;
import p041E6.C0903b;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p423w7.AbstractC11857n;

/* renamed from: x7.B */
/* loaded from: classes.dex */
public final class C11902B extends AbstractC3102h implements InterfaceC5045f {

    /* renamed from: o */
    public int f50310o;

    /* renamed from: p */
    public /* synthetic */ C0903b f50311p;

    /* renamed from: q */
    public final /* synthetic */ C11904D f50312q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11902B(C11904D c11904d, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f50312q = c11904d;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C11902B c11902b = new C11902B(this.f50312q, (InterfaceC2717d) obj3);
        c11902b.f50311p = (C0903b) obj;
        return c11902b.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50310o;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0903b c0903b = this.f50311p;
            C11904D c11904d = this.f50312q;
            AbstractC11912a abstractC11912a = c11904d.f50320a;
            byte m19112x = abstractC11912a.m19112x();
            if (m19112x == 1) {
                return c11904d.m19077d(true);
            }
            if (m19112x == 0) {
                return c11904d.m19077d(false);
            }
            if (m19112x != 6) {
                if (m19112x == 8) {
                    return c11904d.m19076c();
                }
                AbstractC11912a.m19094r(abstractC11912a, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f50310o = 1;
            obj = C11904D.m19074a(c11904d, c0903b, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return (AbstractC11857n) obj;
    }
}
