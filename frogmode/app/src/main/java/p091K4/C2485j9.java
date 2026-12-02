package p091K4;

import p003A2.C0052V;
import p051F7.C1164g;
import p068H7.C1497g;
import p136P7.AbstractC3580b;
import p247c4.C6491A;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12505z;
import p449z7.InterfaceC12467A;

/* renamed from: K4.j9 */
/* loaded from: classes.dex */
public final class C2485j9 implements InterfaceC12467A {

    /* renamed from: a */
    public final /* synthetic */ int f8987a;

    public /* synthetic */ C2485j9(int i8) {
        this.f8987a = i8;
    }

    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    public final C12476J mo1178a(C1164g c1164g) {
        switch (this.f8987a) {
            case 0:
                C6491A c6491a = C2471i9.f8940a;
                C1497g c1497g = c1164g.f3971e;
                String m4686c = C2471i9.m4686c(((C12505z) c1497g.f5254b).f52740i, ((C12503x) c1497g.f5255c).m19768a("Referer"));
                if (!m4686c.equals(((C12505z) c1497g.f5254b).f52740i)) {
                    C12472F m3225k = c1497g.m3225k();
                    m3225k.m19719i(m4686c);
                    c1497g = m3225k.m19712b();
                }
                return c1164g.m2381b(c1497g);
            default:
                C12476J m2381b = c1164g.m2381b(c1164g.f3971e);
                AbstractC12477K abstractC12477K = m2381b.f52606s;
                if (abstractC12477K == null) {
                    return m2381b;
                }
                long mo2382e = abstractC12477K.mo2382e();
                if (mo2382e > 8388608) {
                    m2381b.close();
                    throw new C0052V();
                }
                C2088Ga c2088Ga = new C2088Ga(abstractC12477K, mo2382e, AbstractC3580b.m6625c(new C2102Ha(this, abstractC12477K.mo2384l())));
                C12475I m19740i = m2381b.m19740i();
                m19740i.f52593g = c2088Ga;
                return m19740i.m19735a();
        }
    }
}
