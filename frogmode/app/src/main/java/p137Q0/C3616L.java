package p137Q0;

import p129P.AbstractC3489c;
import p188W.AbstractC5147m;
import p271f3.AbstractC7166j;

/* renamed from: Q0.L */
/* loaded from: classes.dex */
public final class C3616L {

    /* renamed from: b */
    public static final long f13119b = AbstractC3489c.m6471m(0, 0);

    /* renamed from: c */
    public static final /* synthetic */ int f13120c = 0;

    /* renamed from: a */
    public final long f13121a;

    public /* synthetic */ C3616L(long j8) {
        this.f13121a = j8;
    }

    /* renamed from: a */
    public static final boolean m6716a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static final boolean m6717b(long j8) {
        return ((int) (j8 >> 32)) == ((int) (j8 & 4294967295L));
    }

    /* renamed from: c */
    public static final int m6718c(long j8) {
        return m6719d(j8) - m6720e(j8);
    }

    /* renamed from: d */
    public static final int m6719d(long j8) {
        int i8 = (int) (j8 >> 32);
        int i9 = (int) (j8 & 4294967295L);
        return i8 > i9 ? i8 : i9;
    }

    /* renamed from: e */
    public static final int m6720e(long j8) {
        int i8 = (int) (j8 >> 32);
        int i9 = (int) (j8 & 4294967295L);
        return i8 > i9 ? i9 : i8;
    }

    /* renamed from: f */
    public static final boolean m6721f(long j8) {
        return ((int) (j8 >> 32)) > ((int) (j8 & 4294967295L));
    }

    /* renamed from: g */
    public static String m6722g(long j8) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j8 >> 32));
        sb.append(", ");
        return AbstractC5147m.m8446q(sb, (int) (j8 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3616L) {
            return this.f13121a == ((C3616L) obj).f13121a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f13121a);
    }

    public final String toString() {
        return m6722g(this.f13121a);
    }
}
