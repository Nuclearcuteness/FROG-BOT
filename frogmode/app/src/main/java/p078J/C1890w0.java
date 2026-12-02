package p078J;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import p004A3.C0139m;
import p041E6.C0900B;
import p050F6.C1157z;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p070I0.AbstractC1652w0;
import p070I0.InterfaceC1614j1;
import p095L.C2743C;
import p095L.C2754g;
import p095L.C2763p;
import p095L.C2772y;
import p137Q0.C3616L;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p189W0.C5176B;
import p189W0.C5200n;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5453t;
import p195W6.C5455v;
import p244c1.EnumC6458m;
import p278g1.C7392s;
import p278g1.C7396w;
import p333m0.AbstractC10102f;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.C10525d0;
import p445z3.C12363D;
import p445z3.C12391m;

/* renamed from: J.w0 */
/* loaded from: classes3.dex */
public final class C1890w0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6806n;

    /* renamed from: o */
    public final /* synthetic */ Object f6807o;

    /* renamed from: p */
    public final /* synthetic */ Object f6808p;

    /* renamed from: q */
    public final /* synthetic */ Object f6809q;

    /* renamed from: r */
    public final /* synthetic */ Object f6810r;

    /* renamed from: s */
    public final /* synthetic */ Object f6811s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1890w0(C5176B c5176b, C2754g c2754g, C5200n c5200n, C0139m c0139m, C1798C c1798c) {
        super(1);
        this.f6806n = 1;
        this.f6807o = c5176b;
        this.f6808p = c2754g;
        this.f6809q = c5200n;
        this.f6810r = c0139m;
        this.f6811s = c1798c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        List list;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f6811s;
        Object obj3 = this.f6810r;
        Object obj4 = this.f6807o;
        Object obj5 = this.f6809q;
        Object obj6 = this.f6808p;
        switch (this.f6806n) {
            case 0:
                C1353I c1353i = (C1353I) obj;
                c1353i.m2900a();
                float m8386f = ((C2763p) obj6).f9791b.m8386f();
                if (m8386f != 0.0f) {
                    int i8 = C3616L.f13120c;
                    int mo3886e = ((InterfaceC5207u) obj5).mo3886e((int) (((C5176B) obj4).f20868b >> 32));
                    C1825P0 m3921d = ((C1860h0) obj3).m3921d();
                    C10334d m6700c = m3921d != null ? m3921d.f6542a.m6700c(mo3886e) : new C10334d(0.0f, 0.0f, 0.0f, 0.0f);
                    float mo627y = c1353i.mo627y(AbstractC1894y0.f6831a);
                    float f8 = mo627y / 2;
                    float f9 = m6700c.f44135a + f8;
                    float m16555e = C10336f.m16555e(c1353i.f4678m.f45701n.m11270B()) - f8;
                    if (f9 > m16555e) {
                        f9 = m16555e;
                    }
                    if (f9 >= f8) {
                        f8 = f9;
                    }
                    c1353i.mo2892E((C10525d0) obj2, AbstractC10102f.m16042I(f8, m6700c.f44136b), AbstractC10102f.m16042I(f8, m6700c.f44138d), mo627y, (r17 & 64) != 0 ? 1.0f : m8386f);
                }
                return c0900b;
            case 1:
                C2743C c2743c = (C2743C) obj;
                C2772y c2772y = ((C2754g) obj6).f9776a;
                c2743c.f9736h = (C5176B) obj4;
                c2743c.f9737i = (C5200n) obj5;
                c2743c.f9731c = (C0139m) obj3;
                c2743c.f9732d = (C1798C) obj2;
                c2743c.f9733e = c2772y != null ? c2772y.f9803A : null;
                c2743c.f9734f = c2772y != null ? c2772y.f9804B : null;
                c2743c.f9735g = c2772y != null ? (InterfaceC1614j1) AbstractC1382g.m3005f(c2772y, AbstractC1652w0.f5737q) : null;
                return c0900b;
            case 2:
                C7392s c7392s = (C7392s) obj6;
                c7392s.f30308z.addView(c7392s, c7392s.f30290A);
                c7392s.m12770l((InterfaceC5040a) obj5, (C7396w) obj4, (String) obj3, (EnumC6458m) obj2);
                return new C1883t(5, c7392s);
            default:
                C12391m c12391m = (C12391m) obj;
                AbstractC5444k.m9028h(c12391m, "entry");
                ((C5453t) obj6).f22109m = true;
                ArrayList arrayList = (ArrayList) obj5;
                int indexOf = arrayList.indexOf(c12391m);
                if (indexOf != -1) {
                    C5455v c5455v = (C5455v) obj4;
                    int i9 = indexOf + 1;
                    list = arrayList.subList(c5455v.f22111m, i9);
                    c5455v.f22111m = i9;
                } else {
                    list = C1157z.f3959m;
                }
                ((C12363D) obj3).m19581a(c12391m.f52290n, (Bundle) obj2, c12391m, list);
                return c0900b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1890w0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i8) {
        super(1);
        this.f6806n = i8;
        this.f6808p = obj;
        this.f6809q = obj2;
        this.f6807o = obj3;
        this.f6810r = obj4;
        this.f6811s = obj5;
    }
}
