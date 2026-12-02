package p184V4;

import com.anilili.data.model.HomeCollections;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: V4.Q0 */
/* loaded from: classes3.dex */
public final class C4941Q0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19850q;

    /* renamed from: r */
    public final /* synthetic */ C4954X0 f19851r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4941Q0(C4954X0 c4954x0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19851r = c4954x0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4941Q0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4941Q0(this.f19851r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19850q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12221l1 c12221l1 = this.f19851r.f19908b;
            this.f19850q = 1;
            obj = c12221l1.m19408H(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        HomeCollections homeCollections = (HomeCollections) obj;
        if (homeCollections != null) {
            return AbstractC3656a.m6808o(homeCollections);
        }
        return null;
    }
}
