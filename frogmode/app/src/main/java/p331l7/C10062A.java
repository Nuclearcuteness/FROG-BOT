package p331l7;

import p004A3.C0143q;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.InterfaceC3098d;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7050q;
import p293h7.AbstractC7635F;
import p322k7.InterfaceC9519i;

/* renamed from: l7.A */
/* loaded from: classes.dex */
public final class C10062A extends AbstractC3097c implements InterfaceC9519i {

    /* renamed from: p */
    public final InterfaceC9519i f43177p;

    /* renamed from: q */
    public final InterfaceC2723j f43178q;

    /* renamed from: r */
    public final int f43179r;

    /* renamed from: s */
    public InterfaceC2723j f43180s;

    /* renamed from: t */
    public InterfaceC2717d f43181t;

    public C10062A(InterfaceC9519i interfaceC9519i, InterfaceC2723j interfaceC2723j) {
        super(C10092x.f43252m, C2724k.f9706m);
        this.f43177p = interfaceC9519i;
        this.f43178q = interfaceC2723j;
        this.f43179r = ((Number) interfaceC2723j.mo3361m(0, C10094z.f43254n)).intValue();
    }

    @Override // p111M6.AbstractC3095a, p111M6.InterfaceC3098d
    /* renamed from: f */
    public final InterfaceC3098d mo4915f() {
        InterfaceC2717d interfaceC2717d = this.f43181t;
        if (interfaceC2717d instanceof InterfaceC3098d) {
            return (InterfaceC3098d) interfaceC2717d;
        }
        return null;
    }

    @Override // p111M6.AbstractC3097c, p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        InterfaceC2723j interfaceC2723j = this.f43180s;
        return interfaceC2723j == null ? C2724k.f9706m : interfaceC2723j;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        try {
            Object m16020s = m16020s(interfaceC2717d, obj);
            return m16020s == EnumC2975a.f10724m ? m16020s : C0900B.f3255a;
        } catch (Throwable th) {
            this.f43180s = new C10089u(interfaceC2717d.mo620h(), th);
            throw th;
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: n */
    public final StackTraceElement mo5476n() {
        return null;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Throwable m1988a = C0914m.m1988a(obj);
        if (m1988a != null) {
            this.f43180s = new C10089u(mo620h(), m1988a);
        }
        InterfaceC2717d interfaceC2717d = this.f43181t;
        if (interfaceC2717d != null) {
            interfaceC2717d.mo623k(obj);
        }
        return EnumC2975a.f10724m;
    }

    /* renamed from: s */
    public final Object m16020s(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC2723j mo620h = interfaceC2717d.mo620h();
        AbstractC7635F.m13232m(mo620h);
        InterfaceC2723j interfaceC2723j = this.f43180s;
        if (interfaceC2723j != mo620h) {
            if (interfaceC2723j instanceof C10089u) {
                throw new IllegalStateException(AbstractC7050q.m12378t0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((C10089u) interfaceC2723j).f43250m + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) mo620h.mo3361m(0, new C0143q(13, this))).intValue() != this.f43179r) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f43178q + ",\n\t\tbut emission happened in " + mo620h + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f43180s = mo620h;
        }
        this.f43181t = interfaceC2717d;
        C10063B c10063b = AbstractC10064C.f43183a;
        InterfaceC9519i interfaceC9519i = this.f43177p;
        AbstractC5444k.m9026f(interfaceC9519i, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        c10063b.getClass();
        Object mo2j = interfaceC9519i.mo2j(obj, this);
        if (!AbstractC5444k.m9023c(mo2j, EnumC2975a.f10724m)) {
            this.f43181t = null;
        }
        return mo2j;
    }
}
