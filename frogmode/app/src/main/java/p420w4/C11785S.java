package p420w4;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p202X4.C5664j;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p413v6.C11553f;
import p445z3.C12363D;

/* renamed from: w4.S */
/* loaded from: classes.dex */
public final class C11785S extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f49946q;

    /* renamed from: r */
    public final /* synthetic */ C12363D f49947r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f49948s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11785S(String str, C12363D c12363d, InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49946q = str;
        this.f49947r = c12363d;
        this.f49948s = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11785S c11785s = (C11785S) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11785s.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11785S(this.f49946q, this.f49947r, this.f49948s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String str = this.f49946q;
        if (str != null) {
            if (AbstractC7049p.m12354c1(str)) {
                str = null;
            }
            if (str != null) {
                C3057n0.f11008a.m5415e("Consuming pending route=".concat(str));
                Set set = C5664j.f22576a;
                boolean contains = C5664j.f22576a.contains(str);
                C12363D c12363d = this.f49947r;
                if (contains) {
                    AbstractC11802e0.m19023h(c12363d, str);
                } else {
                    c12363d.m19593n(new C11553f(12), str);
                }
                this.f49948s.mo15a();
            }
        }
        return C0900B.f3255a;
    }
}
