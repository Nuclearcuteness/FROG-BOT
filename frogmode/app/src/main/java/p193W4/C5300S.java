package p193W4;

import p050F6.C1127I;
import p091K4.AbstractC2017B9;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p266e7.C7047n;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: W4.S */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5300S implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21449m;

    /* renamed from: n */
    public final /* synthetic */ C5306U f21450n;

    public /* synthetic */ C5300S(C5306U c5306u, int i8) {
        this.f21449m = i8;
        this.f21450n = c5306u;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str;
        C12505z m8808a;
        C5306U c5306u = this.f21450n;
        C7045l c7045l = (C7045l) obj;
        switch (this.f21449m) {
            case 0:
                AbstractC5444k.m9028h(c7045l, "row");
                C7045l m12323b = c5306u.f21470d.m12323b((CharSequence) ((C1127I) c7045l.m12317a()).get(2), 0);
                if (m12323b == null || (str = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
                    return null;
                }
                String m4174n = AbstractC2017B9.m4174n(str);
                if (AbstractC7049p.m12354c1(m4174n)) {
                    m4174n = null;
                }
                if (m4174n == null || (m8808a = c5306u.m8808a(AbstractC2017B9.m4164d((String) ((C1127I) c7045l.m12317a()).get(1), "href"))) == null) {
                    return null;
                }
                if (c5306u.f21468b.m12325e(m8808a.m19787b())) {
                    m8808a = null;
                }
                if (m8808a == null) {
                    return null;
                }
                return new C5411w(m4174n, m8808a.f52740i);
            default:
                AbstractC5444k.m9028h(c7045l, "tag");
                C7047n c7047n = AbstractC2017B9.f7277a;
                String m4164d = AbstractC2017B9.m4164d(c7045l.m12319c(), "data-src");
                if (AbstractC7049p.m12354c1(m4164d)) {
                    m4164d = AbstractC2017B9.m4164d(c7045l.m12319c(), "src");
                }
                C12505z m19796k = c5306u.f21467a.m19796k(m4164d);
                if (m19796k == null) {
                    return null;
                }
                if (!m19796k.f52741j || !c5306u.f21473g.contains(m19796k.f52735d) || AbstractC7049p.m12354c1(m4164d)) {
                    m19796k = null;
                }
                if (m19796k == null) {
                    return null;
                }
                C12504y m19791f = m19796k.m19791f();
                m19791f.f52730h = null;
                return m19791f.m19777d().f52740i;
        }
    }
}
