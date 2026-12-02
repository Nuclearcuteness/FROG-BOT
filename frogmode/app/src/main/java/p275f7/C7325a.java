package p275f7;

import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6453h;
import p266e7.AbstractC7049p;
import p271f3.AbstractC7166j;

/* renamed from: f7.a */
/* loaded from: classes.dex */
public final class C7325a implements Comparable {

    /* renamed from: n */
    public static final long f30089n;

    /* renamed from: o */
    public static final long f30090o;

    /* renamed from: p */
    public static final /* synthetic */ int f30091p = 0;

    /* renamed from: m */
    public final long f30092m;

    static {
        int i8 = AbstractC7326b.f30093a;
        f30089n = AbstractC3488b.m6411w(4611686018427387903L);
        f30090o = AbstractC3488b.m6411w(-4611686018427387903L);
    }

    /* renamed from: a */
    public static final long m12659a(long j8, long j9) {
        long j10 = 1000000;
        long j11 = j9 / j10;
        long j12 = j8 + j11;
        if (-4611686018426L > j12 || j12 >= 4611686018427L) {
            return AbstractC3488b.m6411w(AbstractC3487a.m6303G(j12, -4611686018427387903L, 4611686018427387903L));
        }
        long j13 = ((j12 * j10) + (j9 - (j11 * j10))) << 1;
        int i8 = AbstractC7326b.f30093a;
        return j13;
    }

    /* renamed from: b */
    public static final void m12660b(StringBuilder sb, int i8, int i9, int i10, String str, boolean z8) {
        sb.append(i8);
        if (i9 != 0) {
            sb.append('.');
            String m12361j1 = AbstractC7049p.m12361j1(i10, String.valueOf(i9));
            int i11 = -1;
            int length = m12361j1.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i12 = length - 1;
                    if (m12361j1.charAt(length) != '0') {
                        i11 = length;
                        break;
                    } else if (i12 < 0) {
                        break;
                    } else {
                        length = i12;
                    }
                }
            }
            int i13 = i11 + 1;
            if (z8 || i13 >= 3) {
                sb.append((CharSequence) m12361j1, 0, ((i11 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) m12361j1, 0, i13);
            }
        }
        sb.append(str);
    }

    /* renamed from: c */
    public static final int m12661c(long j8) {
        if (m12662d(j8)) {
            return 0;
        }
        return (((int) j8) & 1) == 1 ? (int) (((j8 >> 1) % 1000) * 1000000) : (int) ((j8 >> 1) % 1000000000);
    }

    /* renamed from: d */
    public static final boolean m12662d(long j8) {
        return j8 == f30089n || j8 == f30090o;
    }

    /* renamed from: e */
    public static final long m12663e(long j8, long j9) {
        if (m12662d(j8)) {
            if (!m12662d(j9) || (j9 ^ j8) >= 0) {
                return j8;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m12662d(j9)) {
            return j9;
        }
        int i8 = ((int) j8) & 1;
        if (i8 != (((int) j9) & 1)) {
            return i8 == 1 ? m12659a(j8 >> 1, j9 >> 1) : m12659a(j9 >> 1, j8 >> 1);
        }
        long j10 = (j8 >> 1) + (j9 >> 1);
        if (i8 != 0) {
            return AbstractC3488b.m6412x(j10);
        }
        if (-4611686018426999999L > j10 || j10 >= 4611686018427000000L) {
            return AbstractC3488b.m6411w(j10 / 1000000);
        }
        long j11 = j10 << 1;
        int i9 = AbstractC7326b.f30093a;
        return j11;
    }

    /* renamed from: f */
    public static final long m12664f(long j8, EnumC7327c enumC7327c) {
        AbstractC5444k.m9028h(enumC7327c, "unit");
        if (j8 == f30089n) {
            return Long.MAX_VALUE;
        }
        if (j8 == f30090o) {
            return Long.MIN_VALUE;
        }
        return AbstractC6453h.m11098r(j8 >> 1, (((int) j8) & 1) == 0 ? EnumC7327c.f30094n : EnumC7327c.f30095o, enumC7327c);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j8 = ((C7325a) obj).f30092m;
        long j9 = this.f30092m;
        long j10 = j9 ^ j8;
        if (j10 >= 0 && (((int) j10) & 1) != 0) {
            int i8 = (((int) j9) & 1) - (1 & ((int) j8));
            return j9 < 0 ? -i8 : i8;
        }
        if (j9 < j8) {
            return -1;
        }
        return j9 == j8 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7325a) {
            return this.f30092m == ((C7325a) obj).f30092m;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f30092m);
    }

    public final String toString() {
        long j8;
        int m12664f;
        boolean z8;
        int m12664f2;
        int i8;
        long j9 = this.f30092m;
        if (j9 == 0) {
            return "0s";
        }
        if (j9 == f30089n) {
            return "Infinity";
        }
        if (j9 == f30090o) {
            return "-Infinity";
        }
        boolean z9 = j9 < 0;
        StringBuilder sb = new StringBuilder();
        if (z9) {
            sb.append('-');
        }
        if (j9 < 0) {
            j9 = (((int) j9) & 1) + ((-(j9 >> 1)) << 1);
            int i9 = AbstractC7326b.f30093a;
        }
        long m12664f3 = m12664f(j9, EnumC7327c.f30099s);
        if (m12662d(j9)) {
            j8 = 0;
            m12664f = 0;
        } else {
            j8 = 0;
            m12664f = (int) (m12664f(j9, EnumC7327c.f30098r) % 24);
        }
        if (m12662d(j9)) {
            z8 = z9;
            m12664f2 = 0;
        } else {
            z8 = z9;
            m12664f2 = (int) (m12664f(j9, EnumC7327c.f30097q) % 60);
        }
        int m12664f4 = m12662d(j9) ? 0 : (int) (m12664f(j9, EnumC7327c.f30096p) % 60);
        int m12661c = m12661c(j9);
        boolean z10 = m12664f3 != j8;
        boolean z11 = m12664f != 0;
        boolean z12 = m12664f2 != 0;
        boolean z13 = (m12664f4 == 0 && m12661c == 0) ? false : true;
        if (z10) {
            sb.append(m12664f3);
            sb.append('d');
            i8 = 1;
        } else {
            i8 = 0;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i10 = i8 + 1;
            if (i8 > 0) {
                sb.append(' ');
            }
            sb.append(m12664f);
            sb.append('h');
            i8 = i10;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i11 = i8 + 1;
            if (i8 > 0) {
                sb.append(' ');
            }
            sb.append(m12664f2);
            sb.append('m');
            i8 = i11;
        }
        if (z13) {
            int i12 = i8 + 1;
            if (i8 > 0) {
                sb.append(' ');
            }
            if (m12664f4 != 0 || z10 || z11 || z12) {
                m12660b(sb, m12664f4, m12661c, 9, "s", false);
            } else if (m12661c >= 1000000) {
                m12660b(sb, m12661c / 1000000, m12661c % 1000000, 6, "ms", false);
            } else if (m12661c >= 1000) {
                m12660b(sb, m12661c / 1000, m12661c % 1000, 3, "us", false);
            } else {
                sb.append(m12661c);
                sb.append("ns");
            }
            i8 = i12;
        }
        if (z8 && i8 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
