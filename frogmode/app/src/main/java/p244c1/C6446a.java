package p244c1;

import p129P.AbstractC3489c;
import p188W.AbstractC5147m;
import p271f3.AbstractC7166j;

/* renamed from: c1.a */
/* loaded from: classes.dex */
public final class C6446a {

    /* renamed from: a */
    public final long f25979a;

    public /* synthetic */ C6446a(long j8) {
        this.f25979a = j8;
    }

    /* renamed from: a */
    public static long m11054a(long j8, int i8, int i9, int i10, int i11, int i12) {
        if ((i12 & 1) != 0) {
            i8 = m11063j(j8);
        }
        if ((i12 & 2) != 0) {
            i9 = m11061h(j8);
        }
        if ((i12 & 4) != 0) {
            i10 = m11062i(j8);
        }
        if ((i12 & 8) != 0) {
            i11 = m11060g(j8);
        }
        if (!(i10 >= 0 && i8 >= 0)) {
            AbstractC6453h.m11077F("minHeight(" + i10 + ") and minWidth(" + i8 + ") must be >= 0");
            throw null;
        }
        if (!(i9 >= i8)) {
            AbstractC6453h.m11077F("maxWidth(" + i9 + ") must be >= minWidth(" + i8 + ')');
            throw null;
        }
        if (i11 >= i10) {
            return AbstractC3489c.m6434N(i8, i9, i10, i11);
        }
        AbstractC6453h.m11077F("maxHeight(" + i11 + ") must be >= minHeight(" + i10 + ')');
        throw null;
    }

    /* renamed from: b */
    public static final boolean m11055b(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: c */
    public static final boolean m11056c(long j8) {
        int i8 = (int) (3 & j8);
        int i9 = (((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1);
        return (((int) (j8 >> (i9 + 46))) & ((1 << (18 - i9)) - 1)) != 0;
    }

    /* renamed from: d */
    public static final boolean m11057d(long j8) {
        int i8 = (int) (3 & j8);
        return (((int) (j8 >> 33)) & ((1 << (((((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1)) + 13)) - 1)) != 0;
    }

    /* renamed from: e */
    public static final boolean m11058e(long j8) {
        int i8 = (int) (3 & j8);
        int i9 = (((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1);
        int i10 = (1 << (18 - i9)) - 1;
        int i11 = ((int) (j8 >> (i9 + 15))) & i10;
        int i12 = ((int) (j8 >> (i9 + 46))) & i10;
        return i11 == (i12 == 0 ? Integer.MAX_VALUE : i12 - 1);
    }

    /* renamed from: f */
    public static final boolean m11059f(long j8) {
        int i8 = (int) (3 & j8);
        int i9 = (1 << (((((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1)) + 13)) - 1;
        int i10 = ((int) (j8 >> 2)) & i9;
        int i11 = ((int) (j8 >> 33)) & i9;
        return i10 == (i11 == 0 ? Integer.MAX_VALUE : i11 - 1);
    }

    /* renamed from: g */
    public static final int m11060g(long j8) {
        int i8 = (int) (3 & j8);
        int i9 = (((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1);
        int i10 = ((int) (j8 >> (i9 + 46))) & ((1 << (18 - i9)) - 1);
        if (i10 == 0) {
            return Integer.MAX_VALUE;
        }
        return i10 - 1;
    }

    /* renamed from: h */
    public static final int m11061h(long j8) {
        int i8 = (int) (3 & j8);
        int i9 = (int) (j8 >> 33);
        int i10 = i9 & ((1 << (((((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1)) + 13)) - 1);
        if (i10 == 0) {
            return Integer.MAX_VALUE;
        }
        return i10 - 1;
    }

    /* renamed from: i */
    public static final int m11062i(long j8) {
        int i8 = (int) (3 & j8);
        int i9 = (((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1);
        return ((int) (j8 >> (i9 + 15))) & ((1 << (18 - i9)) - 1);
    }

    /* renamed from: j */
    public static final int m11063j(long j8) {
        int i8 = (int) (3 & j8);
        return ((int) (j8 >> 2)) & ((1 << (((((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1)) + 13)) - 1);
    }

    /* renamed from: k */
    public static final boolean m11064k(long j8) {
        int i8 = (int) (3 & j8);
        int i9 = (((i8 & 2) >> 1) * 3) + ((i8 & 1) << 1);
        if ((((int) (j8 >> 33)) & ((1 << (i9 + 13)) - 1)) - 1 == 0) {
            return true;
        }
        return (((1 << (18 - i9)) - 1) & ((int) (j8 >> (i9 + 46)))) - 1 == 0;
    }

    /* renamed from: l */
    public static String m11065l(long j8) {
        int m11061h = m11061h(j8);
        String valueOf = m11061h == Integer.MAX_VALUE ? "Infinity" : String.valueOf(m11061h);
        int m11060g = m11060g(j8);
        String valueOf2 = m11060g != Integer.MAX_VALUE ? String.valueOf(m11060g) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(m11063j(j8));
        sb.append(", maxWidth = ");
        sb.append(valueOf);
        sb.append(", minHeight = ");
        sb.append(m11062i(j8));
        sb.append(", maxHeight = ");
        return AbstractC5147m.m8447r(sb, valueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6446a) {
            return this.f25979a == ((C6446a) obj).f25979a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f25979a);
    }

    public final String toString() {
        return m11065l(this.f25979a);
    }
}
