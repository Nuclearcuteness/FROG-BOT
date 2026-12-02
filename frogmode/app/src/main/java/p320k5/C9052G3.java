package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;

/* renamed from: k5.G3 */
/* loaded from: classes3.dex */
public final class C9052G3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37888q;

    /* renamed from: r */
    public final /* synthetic */ C9186V3 f37889r;

    /* renamed from: s */
    public final /* synthetic */ String f37890s;

    /* renamed from: t */
    public final /* synthetic */ C12470D f37891t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9052G3(C9186V3 c9186v3, String str, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37889r = c9186v3;
        this.f37890s = str;
        this.f37891t = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9052G3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9052G3(this.f37889r, this.f37890s, this.f37891t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37888q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9115N3 c9115n3 = C9115N3.f38260a;
        this.f37888q = 1;
        Object m15235d = C9115N3.m15235d(this.f37889r, this.f37890s, this.f37891t, this);
        return m15235d == enumC2975a ? enumC2975a : m15235d;
    }
}
