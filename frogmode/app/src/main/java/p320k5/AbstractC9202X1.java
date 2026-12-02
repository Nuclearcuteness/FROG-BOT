package p320k5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;

/* renamed from: k5.X1 */
/* loaded from: classes3.dex */
public abstract class AbstractC9202X1 {

    /* renamed from: a */
    public static final C7047n f38785a = new C7047n("[^\\p{L}\\p{N}]+");

    /* renamed from: b */
    public static final C7047n f38786b = new C7047n("\\s+");

    /* renamed from: a */
    public static final boolean m15360a(String str, C9132P2 c9132p2) {
        AbstractC5444k.m9028h(c9132p2, "<this>");
        AbstractC5444k.m9028h(str, "category");
        if (!AbstractC7056w.m12384B0(c9132p2.f38353d, str, true)) {
            List list = c9132p2.f38364o;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC7056w.m12384B0((String) it.next(), str, true)) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public static final String m15361b(String str) {
        AbstractC5444k.m9028h(str, "value");
        Locale locale = Locale.ROOT;
        return f38786b.m12327g(AbstractC7049p.m12333E1(f38785a.m12327g(AbstractC0203L.m516q(locale, "ROOT", str, locale, "toLowerCase(...)"), " ")).toString(), " ");
    }
}
