package p432y;

import p009B0.C0281L;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p350o0.C10333c;

/* renamed from: y.f1 */
/* loaded from: classes3.dex */
public final class C12006f1 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f50673o;

    /* renamed from: p */
    public /* synthetic */ Object f50674p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7631D f50675q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f50676r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f50677s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f50678t;

    /* renamed from: u */
    public final /* synthetic */ C12008g0 f50679u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12006f1(InterfaceC7631D interfaceC7631D, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C5457x c5457x, C12008g0 c12008g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50675q = interfaceC7631D;
        this.f50676r = interfaceC5042c;
        this.f50677s = interfaceC5042c2;
        this.f50678t = c5457x;
        this.f50679u = c12008g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12006f1) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12006f1 c12006f1 = new C12006f1(this.f50675q, this.f50676r, this.f50677s, this.f50678t, this.f50679u, interfaceC2717d);
        c12006f1.f50674p = obj;
        return c12006f1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50673o;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0281L c0281l = (C0281L) this.f50674p;
            this.f50673o = 1;
            obj = AbstractC12018j1.m19211g(c0281l, EnumC0294k.f958n, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C0305v c0305v = (C0305v) obj;
        C0900B c0900b = C0900B.f3255a;
        C12008g0 c12008g0 = this.f50679u;
        InterfaceC7631D interfaceC7631D = this.f50675q;
        if (c0305v == null) {
            AbstractC7635F.m13243x(interfaceC7631D, null, null, new C12003e1(c12008g0, null), 3);
            this.f50677s.mo350c(new C10333c(((C0305v) this.f50678t.f22113m).f975c));
            return c0900b;
        }
        c0305v.m695a();
        AbstractC7635F.m13243x(interfaceC7631D, null, null, new C12000d1(c12008g0, null), 3);
        this.f50676r.mo350c(new C10333c(c0305v.f975c));
        return c0900b;
    }
}
