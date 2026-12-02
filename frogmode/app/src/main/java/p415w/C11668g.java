package p415w;

import p000A.C0013n;
import p000A.C0015p;
import p000A.C0016q;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: w.g */
/* loaded from: classes.dex */
public final class C11668g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49401q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC11676k f49402r;

    /* renamed from: s */
    public final /* synthetic */ C0015p f49403s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11668g(AbstractC11676k abstractC11676k, C0015p c0015p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49402r = abstractC11676k;
        this.f49403s = c0015p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11668g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11668g(this.f49402r, this.f49403s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49401q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0013n c0013n = this.f49402r.f49426B;
            if (c0013n != null) {
                C0016q c0016q = new C0016q(this.f49403s);
                this.f49401q = 1;
                if (c0013n.m7b(c0016q, this) == enumC2975a) {
                    return enumC2975a;
                }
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
