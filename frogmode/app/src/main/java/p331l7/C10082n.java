package p331l7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;

/* renamed from: l7.n */
/* loaded from: classes.dex */
public final class C10082n extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43225q;

    /* renamed from: r */
    public /* synthetic */ Object f43226r;

    /* renamed from: s */
    public final /* synthetic */ C10083o f43227s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC9519i f43228t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10082n(C10083o c10083o, InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43227s = c10083o;
        this.f43228t = interfaceC9519i;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10082n) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10082n c10082n = new C10082n(this.f43227s, this.f43228t, interfaceC2717d);
        c10082n.f43226r = obj;
        return c10082n;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43225q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f43226r;
            C5457x c5457x = new C5457x();
            C10083o c10083o = this.f43227s;
            InterfaceC9517h interfaceC9517h = c10083o.f43211p;
            C10081m c10081m = new C10081m(c5457x, interfaceC7631D, c10083o, this.f43228t);
            this.f43225q = 1;
            if (interfaceC9517h.mo5838b(c10081m, this) == enumC2975a) {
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
