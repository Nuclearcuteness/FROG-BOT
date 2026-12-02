package p445z3;

import java.util.ArrayList;
import java.util.Iterator;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1134c;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p247c4.C6491A;
import p259d7.AbstractC6904o;
import p259d7.C6890a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p384s.C10818I;

/* renamed from: z3.A */
/* loaded from: classes.dex */
public class C12360A extends AbstractC12403y implements Iterable, InterfaceC5668a {

    /* renamed from: z */
    public static final /* synthetic */ int f52185z = 0;

    /* renamed from: v */
    public final C10818I f52186v;

    /* renamed from: w */
    public int f52187w;

    /* renamed from: x */
    public String f52188x;

    /* renamed from: y */
    public String f52189y;

    public C12360A(C12362C c12362c) {
        super(c12362c);
        this.f52186v = new C10818I(0);
    }

    @Override // p445z3.AbstractC12403y
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C12360A) || !super.equals(obj)) {
            return false;
        }
        C10818I c10818i = this.f52186v;
        int m17381f = c10818i.m17381f();
        C12360A c12360a = (C12360A) obj;
        C10818I c10818i2 = c12360a.f52186v;
        if (m17381f != c10818i2.m17381f() || this.f52187w != c12360a.f52187w) {
            return false;
        }
        Iterator it = ((C6890a) AbstractC6904o.m12202o0(new C1134c(3, c10818i))).iterator();
        while (it.hasNext()) {
            AbstractC12403y abstractC12403y = (AbstractC12403y) it.next();
            if (!abstractC12403y.equals(c10818i2.m17378c(abstractC12403y.f52360r))) {
                return false;
            }
        }
        return true;
    }

    @Override // p445z3.AbstractC12403y
    public final int hashCode() {
        int i8 = this.f52187w;
        C10818I c10818i = this.f52186v;
        int m17381f = c10818i.m17381f();
        for (int i9 = 0; i9 < m17381f; i9++) {
            i8 = (((i8 * 31) + c10818i.m17379d(i9)) * 31) + ((AbstractC12403y) c10818i.m17382g(i9)).hashCode();
        }
        return i8;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C12404z(this);
    }

    @Override // p445z3.AbstractC12403y
    /* renamed from: j */
    public final C12401w mo19572j(C6491A c6491a) {
        return m19575n(c6491a, false, this);
    }

    /* renamed from: l */
    public final AbstractC12403y m19573l(String str, boolean z8) {
        Object obj;
        C12360A c12360a;
        AbstractC5444k.m9028h(str, "route");
        C10818I c10818i = this.f52186v;
        AbstractC5444k.m9028h(c10818i, "<this>");
        Iterator it = ((C6890a) AbstractC6904o.m12202o0(new C1134c(3, c10818i))).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            AbstractC12403y abstractC12403y = (AbstractC12403y) obj;
            if (AbstractC7056w.m12384B0(abstractC12403y.f52361s, str, false) || abstractC12403y.m19650k(str) != null) {
                break;
            }
        }
        AbstractC12403y abstractC12403y2 = (AbstractC12403y) obj;
        if (abstractC12403y2 != null) {
            return abstractC12403y2;
        }
        if (!z8 || (c12360a = this.f52356n) == null || AbstractC7049p.m12354c1(str)) {
            return null;
        }
        return c12360a.m19573l(str, true);
    }

    /* renamed from: m */
    public final AbstractC12403y m19574m(int i8, C12360A c12360a, boolean z8, AbstractC12403y abstractC12403y) {
        C10818I c10818i = this.f52186v;
        AbstractC12403y abstractC12403y2 = (AbstractC12403y) c10818i.m17378c(i8);
        if (abstractC12403y != null) {
            if (AbstractC5444k.m9023c(abstractC12403y2, abstractC12403y) && AbstractC5444k.m9023c(abstractC12403y2.f52356n, abstractC12403y.f52356n)) {
                return abstractC12403y2;
            }
            abstractC12403y2 = null;
        } else if (abstractC12403y2 != null) {
            return abstractC12403y2;
        }
        if (z8) {
            Iterator it = ((C6890a) AbstractC6904o.m12202o0(new C1134c(3, c10818i))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    abstractC12403y2 = null;
                    break;
                }
                AbstractC12403y abstractC12403y3 = (AbstractC12403y) it.next();
                abstractC12403y2 = (!(abstractC12403y3 instanceof C12360A) || AbstractC5444k.m9023c(abstractC12403y3, c12360a)) ? null : ((C12360A) abstractC12403y3).m19574m(i8, this, true, abstractC12403y);
                if (abstractC12403y2 != null) {
                    break;
                }
            }
        }
        if (abstractC12403y2 != null) {
            return abstractC12403y2;
        }
        C12360A c12360a2 = this.f52356n;
        if (c12360a2 == null || c12360a2.equals(c12360a)) {
            return null;
        }
        C12360A c12360a3 = this.f52356n;
        AbstractC5444k.m9025e(c12360a3);
        return c12360a3.m19574m(i8, this, z8, abstractC12403y);
    }

    /* renamed from: n */
    public final C12401w m19575n(C6491A c6491a, boolean z8, C12360A c12360a) {
        C12401w c12401w;
        C12401w mo19572j = super.mo19572j(c6491a);
        ArrayList arrayList = new ArrayList();
        C12404z c12404z = new C12404z(this);
        while (true) {
            if (!c12404z.hasNext()) {
                break;
            }
            AbstractC12403y abstractC12403y = (AbstractC12403y) c12404z.next();
            c12401w = AbstractC5444k.m9023c(abstractC12403y, c12360a) ? null : abstractC12403y.mo19572j(c6491a);
            if (c12401w != null) {
                arrayList.add(c12401w);
            }
        }
        C12401w c12401w2 = (C12401w) AbstractC1147p.m2309U0(arrayList);
        C12360A c12360a2 = this.f52356n;
        if (c12360a2 != null && z8 && !c12360a2.equals(c12360a)) {
            c12401w = c12360a2.m19575n(c6491a, true, this);
        }
        return (C12401w) AbstractC1147p.m2309U0(AbstractC1145n.m2276j0(new C12401w[]{mo19572j, c12401w2, c12401w}));
    }

    /* renamed from: o */
    public final C12401w m19576o(String str, boolean z8, C12360A c12360a) {
        C12401w c12401w;
        AbstractC5444k.m9028h(str, "route");
        C12401w m19650k = m19650k(str);
        ArrayList arrayList = new ArrayList();
        C12404z c12404z = new C12404z(this);
        while (true) {
            if (!c12404z.hasNext()) {
                break;
            }
            AbstractC12403y abstractC12403y = (AbstractC12403y) c12404z.next();
            c12401w = AbstractC5444k.m9023c(abstractC12403y, c12360a) ? null : abstractC12403y instanceof C12360A ? ((C12360A) abstractC12403y).m19576o(str, false, this) : abstractC12403y.m19650k(str);
            if (c12401w != null) {
                arrayList.add(c12401w);
            }
        }
        C12401w c12401w2 = (C12401w) AbstractC1147p.m2309U0(arrayList);
        C12360A c12360a2 = this.f52356n;
        if (c12360a2 != null && z8 && !c12360a2.equals(c12360a)) {
            c12401w = c12360a2.m19576o(str, true, this);
        }
        return (C12401w) AbstractC1147p.m2309U0(AbstractC1145n.m2276j0(new C12401w[]{m19650k, c12401w2, c12401w}));
    }

    @Override // p445z3.AbstractC12403y
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str = this.f52189y;
        AbstractC12403y m19573l = (str == null || AbstractC7049p.m12354c1(str)) ? null : m19573l(str, true);
        if (m19573l == null) {
            m19573l = m19574m(this.f52187w, this, false, null);
        }
        sb.append(" startDestination=");
        if (m19573l == null) {
            String str2 = this.f52189y;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.f52188x;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(this.f52187w));
                }
            }
        } else {
            sb.append("{");
            sb.append(m19573l.toString());
            sb.append("}");
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "sb.toString()");
        return sb2;
    }
}
