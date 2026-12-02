package p239b5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p395t2.AbstractC10980c;

/* renamed from: b5.k0 */
/* loaded from: classes3.dex */
public final class C6396k0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f25824q;

    /* renamed from: r */
    public final /* synthetic */ C5130d0 f25825r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f25826s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6396k0(C5130d0 c5130d0, C5130d0 c5130d02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f25825r = c5130d0;
        this.f25826s = c5130d02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6396k0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6396k0(this.f25825r, this.f25826s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f25824q;
        C5130d0 c5130d0 = this.f25826s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC6426z0.f25929a;
            if (this.f25825r.m8389f() == c5130d0.m8389f() && c5130d0.m8389f() < 2) {
                this.f25824q = 1;
                if (AbstractC7635F.m13231l(3000L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        List list2 = AbstractC6426z0.f25929a;
        AbstractC10980c.m17936r(c5130d0, 1);
        return C0900B.f3255a;
    }
}
