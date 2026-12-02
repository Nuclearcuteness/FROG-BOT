package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p244c1.C6462q;
import p293h7.InterfaceC7631D;
import p300i5.C8214r3;

/* renamed from: y.X */
/* loaded from: classes3.dex */
public final class C11983X extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50623q;

    /* renamed from: r */
    public /* synthetic */ Object f50624r;

    /* renamed from: s */
    public final /* synthetic */ C11985Y f50625s;

    /* renamed from: t */
    public final /* synthetic */ long f50626t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11983X(C11985Y c11985y, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50625s = c11985y;
        this.f50626t = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11983X) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11983X c11983x = new C11983X(this.f50625s, this.f50626t, interfaceC2717d);
        c11983x.f50624r = obj;
        return c11983x;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50623q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f50624r;
            C11985Y c11985y = this.f50625s;
            InterfaceC5045f interfaceC5045f = c11985y.f50633N;
            boolean z8 = c11985y.f50634O;
            long m11164h = C6462q.m11164h(z8 ? -1.0f : 1.0f, this.f50626t);
            EnumC11999d0 enumC11999d0 = c11985y.f50630K;
            C8214r3 c8214r3 = AbstractC11977U.f50606a;
            Float f8 = new Float(enumC11999d0 == EnumC11999d0.f50656m ? C6462q.m11161e(m11164h) : C6462q.m11160d(m11164h));
            this.f50623q = 1;
            if (interfaceC5045f.mo360e(interfaceC7631D, f8, this) == enumC2975a) {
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
