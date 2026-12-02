package p290h4;

import p013B4.C0339a;
import p041E6.C0900B;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;
import p313j7.EnumC8943a;
import p322k7.AbstractC9479B;
import p322k7.C9478A;
import p331l7.C10083o;

/* renamed from: h4.l */
/* loaded from: classes.dex */
public final class C7581l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31301q;

    /* renamed from: r */
    public final /* synthetic */ C7583n f31302r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7581l(C7583n c7583n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31302r = c7583n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7581l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7581l(this.f31302r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31301q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7583n c7583n = this.f31302r;
            C5755l m8581e0 = AbstractC5157r.m8581e0(new C0339a(10, c7583n));
            C7579j c7579j = new C7579j(c7583n, null);
            int i9 = AbstractC9479B.f40007a;
            C10083o c10083o = new C10083o(new C9478A(c7579j, null), m8581e0, C2724k.f9706m, -2, EnumC8943a.f37468m);
            C7580k c7580k = new C7580k(c7583n);
            this.f31301q = 1;
            if (c10083o.mo5838b(c7580k, this) == enumC2975a) {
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
