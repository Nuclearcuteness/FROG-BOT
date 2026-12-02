package p193W4;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4067E;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;

/* renamed from: W4.y1 */
/* loaded from: classes3.dex */
public final class C5419y1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22038q;

    /* renamed from: r */
    public final /* synthetic */ List f22039r;

    /* renamed from: s */
    public final /* synthetic */ boolean f22040s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f22041t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f22042u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5419y1(List list, boolean z8, C0396I c0396i, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22039r = list;
        this.f22040s = z8;
        this.f22041t = c0396i;
        this.f22042u = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5419y1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5419y1(this.f22039r, this.f22040s, this.f22041t, this.f22042u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22038q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        if (!this.f22039r.isEmpty() && !this.f22040s) {
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(AbstractC5157r.m8581e0(new C4067E(this.f22041t, 6)));
            C5416x1 c5416x1 = new C5416x1(this.f22042u, null);
            this.f22038q = 1;
            if (AbstractC9502Z.m15753g(m15754h, c5416x1, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
