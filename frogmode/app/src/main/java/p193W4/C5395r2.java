package p193W4;

import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: W4.r2 */
/* loaded from: classes3.dex */
public final class C5395r2 {

    /* renamed from: a */
    public static final C5395r2 f21931a = new C5395r2();

    /* renamed from: b */
    public static final C12505z f21932b;

    /* renamed from: c */
    public static final C7047n f21933c;

    /* renamed from: d */
    public static final C7047n f21934d;

    /* renamed from: e */
    public static final C7047n f21935e;

    /* renamed from: f */
    public static final C7047n f21936f;

    /* renamed from: g */
    public static final C7047n f21937g;

    /* renamed from: h */
    public static final C7047n f21938h;

    static {
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://qtoon.org/");
        f21932b = c12504y.m19777d();
        f21933c = new C7047n("/(?:manga|manhwa|manhua|webtoon)/\\d+/[^/]+/?");
        f21934d = new C7047n("/read/(\\d+)/?");
        f21935e = new C7047n("\\d+(?:\\.\\d+)?");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f21936f = new C7047n("(<a\\s+[^>]*>)([\\s\\S]*?)</a\\s*>", enumC7048o);
        f21937g = new C7047n("(<li\\b[^>]*\\sdata-ep-num\\s*=[^>]*>)([\\s\\S]*?)</li\\s*>", enumC7048o);
        f21938h = new C7047n("<img\\s+[^>]*>", enumC7048o);
    }

    /* renamed from: a */
    public static C12505z m8873a(String str) {
        C12505z c12505z;
        C12505z m19796k;
        if (AbstractC7049p.m12354c1(str)) {
            str = null;
        }
        if (str != null && (m19796k = (c12505z = f21932b).m19796k(str)) != null) {
            if (!m19796k.f52741j || !AbstractC5444k.m9023c(m19796k.f52735d, c12505z.f52735d) || m19796k.f52733b.length() != 0 || m19796k.f52734c.length() != 0) {
                m19796k = null;
            }
            if (m19796k != null) {
                C12504y m19791f = m19796k.m19791f();
                m19791f.f52729g = null;
                m19791f.f52730h = null;
                return m19791f.m19777d();
            }
        }
        return null;
    }
}
