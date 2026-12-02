package p172U1;

import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.m0 */
/* loaded from: classes3.dex */
public final class C4700m0 {

    /* renamed from: h */
    public static final String f18390h;

    /* renamed from: i */
    public static final String f18391i;

    /* renamed from: j */
    public static final String f18392j;

    /* renamed from: k */
    public static final String f18393k;

    /* renamed from: l */
    public static final String f18394l;

    /* renamed from: a */
    public Object f18395a;

    /* renamed from: b */
    public Object f18396b;

    /* renamed from: c */
    public int f18397c;

    /* renamed from: d */
    public long f18398d;

    /* renamed from: e */
    public long f18399e;

    /* renamed from: f */
    public boolean f18400f;

    /* renamed from: g */
    public C4677b f18401g = C4677b.f18288f;

    static {
        String str = AbstractC5617G.f22445a;
        f18390h = Integer.toString(0, 36);
        f18391i = Integer.toString(1, 36);
        f18392j = Integer.toString(2, 36);
        f18393k = Integer.toString(3, 36);
        f18394l = Integer.toString(4, 36);
    }

    /* renamed from: a */
    public final long m7779a(int i8, int i9) {
        C4675a m7757a = this.f18401g.m7757a(i8);
        if (m7757a.f18275b != -1) {
            return m7757a.f18280g[i9];
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if (r1 == (-9223372036854775807L)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r0.m7757a(r6).f18274a > r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        return r6;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m7780b(long j8) {
        C4675a m7757a;
        int i8;
        C4677b c4677b = this.f18401g;
        long j9 = this.f18398d;
        c4677b.getClass();
        if (j8 != Long.MIN_VALUE && (j9 == -9223372036854775807L || j8 < j9)) {
            int i9 = c4677b.f18297d;
            while (true) {
                int i10 = c4677b.f18294a;
                if (i9 >= i10 || ((c4677b.m7757a(i9).f18274a == Long.MIN_VALUE || c4677b.m7757a(i9).f18274a > j8) && ((i8 = (m7757a = c4677b.m7757a(i9)).f18275b) == -1 || m7757a.m7753a(-1) < i8))) {
                    break;
                }
                i9++;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0054  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m7781c(long j8) {
        int i8;
        int i9;
        int i10;
        long j9;
        C4677b c4677b = this.f18401g;
        long j10 = this.f18398d;
        int i11 = c4677b.f18294a;
        int i12 = i11 - 1;
        if (i12 == i11 - 1) {
            C4675a m7757a = c4677b.m7757a(i12);
            if (m7757a.f18284k && m7757a.f18274a == Long.MIN_VALUE && m7757a.f18275b == -1) {
                i8 = 1;
                i9 = i12 - i8;
                while (i9 >= 0 && j8 != Long.MIN_VALUE) {
                    C4675a m7757a2 = c4677b.m7757a(i9);
                    j9 = m7757a2.f18274a;
                    if (j9 == Long.MIN_VALUE) {
                        if (j8 >= j9) {
                            break;
                        }
                        i9--;
                    } else {
                        if (j10 != -9223372036854775807L && ((!m7757a2.f18284k || j9 != Long.MIN_VALUE || m7757a2.f18275b != -1) && j8 >= j10)) {
                            break;
                        }
                        i9--;
                    }
                }
                if (i9 >= 0) {
                    C4675a m7757a3 = c4677b.m7757a(i9);
                    int i13 = m7757a3.f18275b;
                    if (i13 != -1) {
                        while (i10 < i13) {
                            int i14 = m7757a3.f18279f[i10];
                            i10 = (i14 == 0 || i14 == 1) ? 0 : i10 + 1;
                        }
                    }
                    return i9;
                }
                return -1;
            }
        }
        i8 = 0;
        i9 = i12 - i8;
        while (i9 >= 0) {
            C4675a m7757a22 = c4677b.m7757a(i9);
            j9 = m7757a22.f18274a;
            if (j9 == Long.MIN_VALUE) {
            }
        }
        if (i9 >= 0) {
        }
        return -1;
    }

    /* renamed from: d */
    public final long m7782d(int i8) {
        return this.f18401g.m7757a(i8).f18274a;
    }

    /* renamed from: e */
    public final int m7783e(int i8, int i9) {
        C4675a m7757a = this.f18401g.m7757a(i8);
        if (m7757a.f18275b != -1) {
            return m7757a.f18279f[i9];
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4700m0.class.equals(obj.getClass())) {
            C4700m0 c4700m0 = (C4700m0) obj;
            if (Objects.equals(this.f18395a, c4700m0.f18395a) && Objects.equals(this.f18396b, c4700m0.f18396b) && this.f18397c == c4700m0.f18397c && this.f18398d == c4700m0.f18398d && this.f18399e == c4700m0.f18399e && this.f18400f == c4700m0.f18400f && Objects.equals(this.f18401g, c4700m0.f18401g)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final int m7784f(int i8) {
        return this.f18401g.m7757a(i8).m7753a(-1);
    }

    /* renamed from: g */
    public final boolean m7785g(int i8) {
        C4677b c4677b = this.f18401g;
        int i9 = c4677b.f18294a;
        if (i8 != i9 - 1 || i8 != i9 - 1) {
            return false;
        }
        C4675a m7757a = c4677b.m7757a(i8);
        return m7757a.f18284k && m7757a.f18274a == Long.MIN_VALUE && m7757a.f18275b == -1;
    }

    /* renamed from: h */
    public final boolean m7786h(int i8) {
        return this.f18401g.m7757a(i8).f18283j;
    }

    public final int hashCode() {
        Object obj = this.f18395a;
        int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f18396b;
        int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f18397c) * 31;
        long j8 = this.f18398d;
        int i8 = (hashCode2 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f18399e;
        return this.f18401g.hashCode() + ((((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f18400f ? 1 : 0)) * 31);
    }

    /* renamed from: i */
    public final void m7787i(Object obj, Object obj2, int i8, long j8, long j9) {
        m7788j(obj, obj2, i8, j8, j9, C4677b.f18288f, false);
    }

    /* renamed from: j */
    public final void m7788j(Object obj, Object obj2, int i8, long j8, long j9, C4677b c4677b, boolean z8) {
        this.f18395a = obj;
        this.f18396b = obj2;
        this.f18397c = i8;
        this.f18398d = j8;
        this.f18399e = j9;
        this.f18401g = c4677b;
        this.f18400f = z8;
    }
}
