package p329l5;

import java.util.Collection;
import java.util.Iterator;
import p009B0.AbstractC0277H;
import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.InterfaceC5122Z;
import p244c1.AbstractC6453h;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p432y.AbstractC12018j1;

/* renamed from: l5.R6 */
/* loaded from: classes3.dex */
public final class C9747R6 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f41221o;

    /* renamed from: p */
    public /* synthetic */ Object f41222p;

    /* renamed from: q */
    public final /* synthetic */ C5128c0 f41223q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f41224r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9747R6(C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41223q = c5128c0;
        this.f41224r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9747R6) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9747R6 c9747r6 = new C9747R6(this.f41223q, this.f41224r, interfaceC2717d);
        c9747r6.f41222p = obj;
        return c9747r6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0042, code lost:
    
        if (r5 == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0044, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0037, code lost:
    
        if (r5 == r1) goto L15;
     */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0042 -> B:6:0x0045). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        Object m19206b;
        Object m614a;
        int i8;
        C5128c0 c5128c0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f41221o;
        boolean z8 = true;
        ?? r3 = 1;
        z8 = true;
        int i10 = 2;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f41222p;
            this.f41222p = c0281l;
            this.f41221o = 1;
            m19206b = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0281l = (C0281L) this.f41222p;
                AbstractC4759u.m7881Y(obj);
                m614a = obj;
                C0293j c0293j = (C0293j) m614a;
                Iterable iterable = (Iterable) c0293j.f953a;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    i8 = 0;
                } else {
                    Iterator it = iterable.iterator();
                    i8 = 0;
                    while (it.hasNext()) {
                        if (((C0305v) it.next()).f976d && (i8 = i8 + 1) < 0) {
                            AbstractC1148q.m2352o0();
                            throw null;
                        }
                    }
                }
                Object obj2 = c0293j.f953a;
                InterfaceC5122Z interfaceC5122Z = this.f41224r;
                C5128c0 c5128c02 = this.f41223q;
                if (i8 > r3 || c5128c02.m8386f() > 1.0f) {
                    float m8386f = c5128c02.m8386f();
                    float m11093m = AbstractC6453h.m11093m(c0293j, r3);
                    float m11093m2 = AbstractC6453h.m11093m(c0293j, false);
                    c5128c02.m8387g(AbstractC3487a.m6300D(m8386f * ((m11093m == 0.0f || m11093m2 == 0.0f) ? 1.0f : m11093m / m11093m2), 1.0f, 4.0f));
                    float m8386f2 = ((c5128c02.m8386f() - 1.0f) * ((int) (c0281l.f916q.f927I >> 32))) / 2.0f;
                    c5128c0 = c5128c02;
                    float m8386f3 = ((c5128c0.m8386f() - 1.0f) * ((int) (c0281l.f916q.f927I & 4294967295L))) / 2.0f;
                    long j8 = ((C10333c) interfaceC5122Z.getValue()).f44133a;
                    long m11092l = AbstractC6453h.m11092l(c0293j, r3);
                    long m16537j = C10333c.m16537j(j8, C10333c.m16530c(m11092l, 9205357640488583168L) ? 0L : C10333c.m16536i(m11092l, AbstractC6453h.m11092l(c0293j, false)));
                    interfaceC5122Z.setValue(new C10333c(AbstractC10102f.m16042I(AbstractC3487a.m6300D(C10333c.m16533f(m16537j), -m8386f2, m8386f2), AbstractC3487a.m6300D(C10333c.m16534g(m16537j), -m8386f3, m8386f3))));
                    for (C0305v c0305v : (Iterable) obj2) {
                        if (!C10333c.m16530c(AbstractC0277H.m607l(c0305v, false), 0L)) {
                            c0305v.m695a();
                        }
                    }
                } else {
                    c5128c0 = c5128c02;
                }
                Iterable iterable2 = (Iterable) obj2;
                if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((C0305v) it2.next()).f976d) {
                            z8 = true;
                            i10 = 2;
                        }
                    }
                }
                if (c5128c0.m8386f() < 1.05f) {
                    c5128c0.m8387g(1.0f);
                    interfaceC5122Z.setValue(new C10333c(0L));
                }
                return C0900B.f3255a;
            }
            c0281l = (C0281L) this.f41222p;
            AbstractC4759u.m7881Y(obj);
        }
        this.f41222p = c0281l;
        this.f41221o = i10;
        m614a = c0281l.m614a(EnumC0294k.f958n, this);
        r3 = z8;
    }
}
