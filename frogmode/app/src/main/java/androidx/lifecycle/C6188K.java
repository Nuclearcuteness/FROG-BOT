package androidx.lifecycle;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p375q7.C10725c;

/* renamed from: androidx.lifecycle.K */
/* loaded from: classes3.dex */
public final class C6188K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5457x f24809q;

    /* renamed from: r */
    public C5457x f24810r;

    /* renamed from: s */
    public int f24811s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC2997b f24812t;

    /* renamed from: u */
    public final /* synthetic */ EnumC6223p f24813u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC7631D f24814v;

    /* renamed from: w */
    public final /* synthetic */ AbstractC3103i f24815w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6188K(AbstractC2997b abstractC2997b, EnumC6223p enumC6223p, InterfaceC7631D interfaceC7631D, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f24812t = abstractC2997b;
        this.f24813u = enumC6223p;
        this.f24814v = interfaceC7631D;
        this.f24815w = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6188K) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6188K(this.f24812t, this.f24813u, this.f24814v, this.f24815w, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a0  */
    /* JADX WARN: Type inference failed for: r13v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5457x c5457x;
        Throwable th;
        C5457x c5457x2;
        EnumC6222o enumC6222o;
        EnumC6222o enumC6222o2;
        InterfaceC7692l0 interfaceC7692l0;
        InterfaceC6228u interfaceC6228u;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f24811s;
        C0900B c0900b = C0900B.f3255a;
        AbstractC2997b abstractC2997b = this.f24812t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (abstractC2997b.mo5283b() != EnumC6223p.f24876m) {
                C5457x c5457x3 = new C5457x();
                c5457x = new C5457x();
                try {
                    EnumC6223p enumC6223p = this.f24813u;
                    InterfaceC7631D interfaceC7631D = this.f24814v;
                    ?? r13 = this.f24815w;
                    this.f24809q = c5457x3;
                    this.f24810r = c5457x;
                    this.f24811s = 1;
                    C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(this));
                    c7691l.m13310u();
                    EnumC6222o.Companion.getClass();
                    AbstractC5444k.m9028h(enumC6223p, "state");
                    int ordinal = enumC6223p.ordinal();
                    EnumC6222o enumC6222o3 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : EnumC6222o.ON_RESUME : EnumC6222o.ON_START : EnumC6222o.ON_CREATE;
                    int ordinal2 = enumC6223p.ordinal();
                    if (ordinal2 == 2) {
                        enumC6222o = EnumC6222o.ON_DESTROY;
                    } else if (ordinal2 == 3) {
                        enumC6222o = EnumC6222o.ON_STOP;
                    } else if (ordinal2 != 4) {
                        enumC6222o2 = null;
                        C6187J c6187j = new C6187J(enumC6222o3, c5457x3, interfaceC7631D, enumC6222o2, c7691l, new C10725c(), r13);
                        c5457x.f22113m = c6187j;
                        abstractC2997b.mo5282a(c6187j);
                        if (c7691l.m13309t() != enumC2975a) {
                            return enumC2975a;
                        }
                        c5457x2 = c5457x3;
                    } else {
                        enumC6222o = EnumC6222o.ON_PAUSE;
                    }
                    enumC6222o2 = enumC6222o;
                    C6187J c6187j2 = new C6187J(enumC6222o3, c5457x3, interfaceC7631D, enumC6222o2, c7691l, new C10725c(), r13);
                    c5457x.f22113m = c6187j2;
                    abstractC2997b.mo5282a(c6187j2);
                    if (c7691l.m13309t() != enumC2975a) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c5457x2 = c5457x3;
                    interfaceC7692l0 = (InterfaceC7692l0) c5457x2.f22113m;
                    if (interfaceC7692l0 != null) {
                        interfaceC7692l0.mo13203c(null);
                    }
                    interfaceC6228u = (InterfaceC6228u) c5457x.f22113m;
                    if (interfaceC6228u != null) {
                        throw th;
                    }
                    abstractC2997b.mo5286e(interfaceC6228u);
                    throw th;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c5457x = this.f24810r;
        c5457x2 = this.f24809q;
        try {
            AbstractC4759u.m7881Y(obj);
        } catch (Throwable th3) {
            th = th3;
            interfaceC7692l0 = (InterfaceC7692l0) c5457x2.f22113m;
            if (interfaceC7692l0 != null) {
            }
            interfaceC6228u = (InterfaceC6228u) c5457x.f22113m;
            if (interfaceC6228u != null) {
            }
        }
        InterfaceC7692l0 interfaceC7692l02 = (InterfaceC7692l0) c5457x2.f22113m;
        if (interfaceC7692l02 != null) {
            interfaceC7692l02.mo13203c(null);
        }
        InterfaceC6228u interfaceC6228u2 = (InterfaceC6228u) c5457x.f22113m;
        if (interfaceC6228u2 != null) {
            abstractC2997b.mo5286e(interfaceC6228u2);
        }
        return c0900b;
    }
}
