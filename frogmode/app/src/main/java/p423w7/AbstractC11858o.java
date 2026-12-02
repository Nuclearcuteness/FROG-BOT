package p423w7;

import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p266e7.AbstractC7055v;
import p414v7.AbstractC11572P;
import p414v7.C11557A;
import p414v7.C11589d0;
import p431x7.AbstractC11910J;
import p431x7.C11909I;
import p431x7.C11927p;

/* renamed from: w7.o */
/* loaded from: classes.dex */
public abstract class AbstractC11858o {

    /* renamed from: a */
    public static final C11557A f50173a = AbstractC11572P.m18850a("kotlinx.serialization.json.JsonUnquotedLiteral", C11589d0.f49223a);

    /* renamed from: a */
    public static final AbstractC11841E m19044a(Number number) {
        return number == null ? C11866w.INSTANCE : new C11863t(number, false, null);
    }

    /* renamed from: b */
    public static final AbstractC11841E m19045b(String str) {
        return str == null ? C11866w.INSTANCE : new C11863t(str, true, null);
    }

    /* renamed from: c */
    public static final void m19046c(String str, AbstractC11857n abstractC11857n) {
        throw new IllegalArgumentException("Element " + AbstractC5458y.m9035a(abstractC11857n.getClass()) + " is not a " + str);
    }

    /* renamed from: d */
    public static final Boolean m19047d(AbstractC11841E abstractC11841E) {
        AbstractC5444k.m9028h(abstractC11841E, "<this>");
        String mo19035a = abstractC11841E.mo19035a();
        String[] strArr = AbstractC11910J.f50345a;
        AbstractC5444k.m9028h(mo19035a, "<this>");
        if (mo19035a.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (mo19035a.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: e */
    public static final String m19048e(AbstractC11841E abstractC11841E) {
        AbstractC5444k.m9028h(abstractC11841E, "<this>");
        if (abstractC11841E instanceof C11866w) {
            return null;
        }
        return abstractC11841E.mo19035a();
    }

    /* renamed from: f */
    public static final Double m19049f(AbstractC11841E abstractC11841E) {
        return AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
    }

    /* renamed from: g */
    public static final int m19050g(AbstractC11841E abstractC11841E) {
        AbstractC5444k.m9028h(abstractC11841E, "<this>");
        try {
            long m19102i = new C11909I(abstractC11841E.mo19035a()).m19102i();
            if (-2147483648L <= m19102i && m19102i <= 2147483647L) {
                return (int) m19102i;
            }
            throw new NumberFormatException(abstractC11841E.mo19035a() + " is not an Int");
        } catch (C11927p e3) {
            throw new NumberFormatException(e3.getMessage());
        }
    }

    /* renamed from: h */
    public static final Integer m19051h(AbstractC11841E abstractC11841E) {
        Long l8;
        try {
            l8 = Long.valueOf(new C11909I(abstractC11841E.mo19035a()).m19102i());
        } catch (C11927p unused) {
            l8 = null;
        }
        if (l8 != null) {
            long longValue = l8.longValue();
            if (-2147483648L <= longValue && longValue <= 2147483647L) {
                return Integer.valueOf((int) longValue);
            }
        }
        return null;
    }

    /* renamed from: i */
    public static final C11849f m19052i(AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "<this>");
        C11849f c11849f = abstractC11857n instanceof C11849f ? (C11849f) abstractC11857n : null;
        if (c11849f != null) {
            return c11849f;
        }
        m19046c("JsonArray", abstractC11857n);
        throw null;
    }

    /* renamed from: j */
    public static final C11869z m19053j(AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "<this>");
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        if (c11869z != null) {
            return c11869z;
        }
        m19046c("JsonObject", abstractC11857n);
        throw null;
    }

    /* renamed from: k */
    public static final AbstractC11841E m19054k(AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "<this>");
        AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
        if (abstractC11841E != null) {
            return abstractC11841E;
        }
        m19046c("JsonPrimitive", abstractC11857n);
        throw null;
    }

    /* renamed from: l */
    public static final Long m19055l(AbstractC11841E abstractC11841E) {
        try {
            return Long.valueOf(new C11909I(abstractC11841E.mo19035a()).m19102i());
        } catch (C11927p unused) {
            return null;
        }
    }
}
