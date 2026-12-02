package p193W4;

import java.util.LinkedHashSet;
import java.util.Set;
import p050F6.AbstractC1130L;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: W4.U */
/* loaded from: classes3.dex */
public final class C5306U {

    /* renamed from: a */
    public final C12505z f21467a;

    /* renamed from: b */
    public final C7047n f21468b;

    /* renamed from: c */
    public final C7047n f21469c;

    /* renamed from: d */
    public final C7047n f21470d;

    /* renamed from: e */
    public final C7047n f21471e;

    /* renamed from: f */
    public final C7047n f21472f;

    /* renamed from: g */
    public final LinkedHashSet f21473g;

    public C5306U(Set set) {
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://kingofshojo.com/");
        C12505z m19777d = c12504y.m19777d();
        this.f21467a = m19777d;
        this.f21468b = new C7047n("/manga/[a-z0-9-]+/?");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        EnumC7048o enumC7048o2 = EnumC7048o.f28391p;
        this.f21469c = new C7047n("(<a\\s+[^>]*>)(.*?)</a\\s*>", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        this.f21470d = new C7047n("<span\\s+class=[\"']chapternum[\"'][^>]*>(.*?)</span\\s*>", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        this.f21471e = new C7047n("<div\\s+[^>]*\\bid=[\"']readerarea[\"'][^>]*>(.*?)</div\\s*>", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        this.f21472f = new C7047n("<img\\s+[^>]*>", enumC7048o);
        this.f21473g = AbstractC1130L.m2243V(set, m19777d.f52735d);
    }

    /* renamed from: a */
    public final C12505z m8808a(String str) {
        C12505z c12505z;
        C12505z m19796k;
        if (AbstractC7049p.m12354c1(str)) {
            str = null;
        }
        if (str != null && (m19796k = (c12505z = this.f21467a).m19796k(str)) != null) {
            if (!m19796k.f52741j || !AbstractC5444k.m9023c(m19796k.f52735d, c12505z.f52735d)) {
                m19796k = null;
            }
            if (m19796k != null) {
                C12504y m19791f = m19796k.m19791f();
                m19791f.f52730h = null;
                return m19791f.m19777d();
            }
        }
        return null;
    }
}
