package p445z3;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p009B0.C0296m;
import p050F6.AbstractC1125G;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p333m0.AbstractC10108l;

@InterfaceC12376Q("navigation")
/* renamed from: z3.C */
/* loaded from: classes.dex */
public class C12362C extends AbstractC12377S {

    /* renamed from: c */
    public final C12378T f52193c;

    public C12362C(C12378T c12378t) {
        AbstractC5444k.m9028h(c12378t, "navigatorProvider");
        this.f52193c = c12378t;
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: d */
    public final void mo363d(List list, C12366G c12366g) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C12391m c12391m = (C12391m) it.next();
            AbstractC12403y abstractC12403y = c12391m.f52290n;
            AbstractC5444k.m9026f(abstractC12403y, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            C12360A c12360a = (C12360A) abstractC12403y;
            C5457x c5457x = new C5457x();
            c5457x.f22113m = c12391m.m19630c();
            int i8 = c12360a.f52187w;
            String str = c12360a.f52189y;
            if (i8 == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                int i9 = c12360a.f52360r;
                sb.append(i9 != 0 ? String.valueOf(i9) : "the root navigation");
                throw new IllegalStateException(sb.toString().toString());
            }
            AbstractC12403y m19573l = str != null ? c12360a.m19573l(str, false) : (AbstractC12403y) c12360a.f52186v.m17378c(i8);
            if (m19573l == null) {
                if (c12360a.f52188x == null) {
                    String str2 = c12360a.f52189y;
                    if (str2 == null) {
                        str2 = String.valueOf(c12360a.f52187w);
                    }
                    c12360a.f52188x = str2;
                }
                String str3 = c12360a.f52188x;
                AbstractC5444k.m9025e(str3);
                throw new IllegalArgumentException(AbstractC5147m.m8443n("navigation destination ", str3, " is not a direct child of this NavGraph"));
            }
            if (str != null) {
                if (!str.equals(m19573l.f52361s)) {
                    C12401w m19650k = m19573l.m19650k(str);
                    Bundle bundle = m19650k != null ? m19650k.f52348n : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putAll(bundle);
                        Bundle bundle3 = (Bundle) c5457x.f22113m;
                        if (bundle3 != null) {
                            bundle2.putAll(bundle3);
                        }
                        c5457x.f22113m = bundle2;
                    }
                }
                LinkedHashMap linkedHashMap = m19573l.f52359q;
                if (AbstractC1125G.m2233l0(linkedHashMap).isEmpty()) {
                    continue;
                } else {
                    ArrayList m16132k0 = AbstractC10108l.m16132k0(AbstractC1125G.m2233l0(linkedHashMap), new C0296m(c5457x, 1));
                    if (!m16132k0.isEmpty()) {
                        throw new IllegalArgumentException(("Cannot navigate to startDestination " + m19573l + ". Missing required arguments [" + m16132k0 + ']').toString());
                    }
                }
            }
            AbstractC12377S m19620b = this.f52193c.m19620b(m19573l.f52355m);
            C12393o m19616b = m19616b();
            Bundle m19648a = m19573l.m19648a((Bundle) c5457x.f22113m);
            C12363D c12363d = m19616b.f52312h;
            m19620b.mo363d(AbstractC4759u.m7871M(C12387i.m19627a(c12363d.f52198a, m19573l, m19648a, c12363d.m19589j(), c12363d.f52213p)), c12366g);
        }
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C12360A mo361a() {
        return new C12360A(this);
    }
}
