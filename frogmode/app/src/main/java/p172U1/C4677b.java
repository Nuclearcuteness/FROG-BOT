package p172U1;

import java.util.Arrays;
import p199X1.AbstractC5617G;

/* renamed from: U1.b */
/* loaded from: classes3.dex */
public final class C4677b {

    /* renamed from: f */
    public static final C4677b f18288f = new C4677b(new C4675a[0], 0, -9223372036854775807L, 0);

    /* renamed from: g */
    public static final C4675a f18289g;

    /* renamed from: h */
    public static final String f18290h;

    /* renamed from: i */
    public static final String f18291i;

    /* renamed from: j */
    public static final String f18292j;

    /* renamed from: k */
    public static final String f18293k;

    /* renamed from: a */
    public final int f18294a;

    /* renamed from: b */
    public final long f18295b;

    /* renamed from: c */
    public final long f18296c;

    /* renamed from: d */
    public final int f18297d;

    /* renamed from: e */
    public final C4675a[] f18298e;

    static {
        C4675a c4675a = new C4675a(0L, -1, -1, new int[0], new C4662M[0], new long[0], 0L, false, new String[0], false);
        int[] iArr = c4675a.f18279f;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = c4675a.f18280g;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        f18289g = new C4675a(c4675a.f18274a, 0, c4675a.f18276c, copyOf, (C4662M[]) Arrays.copyOf(c4675a.f18278e, 0), copyOf2, c4675a.f18282i, c4675a.f18283j, (String[]) Arrays.copyOf(c4675a.f18281h, 0), c4675a.f18284k);
        String str = AbstractC5617G.f22445a;
        f18290h = Integer.toString(1, 36);
        f18291i = Integer.toString(2, 36);
        f18292j = Integer.toString(3, 36);
        f18293k = Integer.toString(4, 36);
    }

    public C4677b(C4675a[] c4675aArr, long j8, long j9, int i8) {
        this.f18295b = j8;
        this.f18296c = j9;
        this.f18294a = c4675aArr.length + i8;
        this.f18298e = c4675aArr;
        this.f18297d = i8;
    }

    /* renamed from: a */
    public final C4675a m7757a(int i8) {
        int i9 = this.f18297d;
        return i8 < i9 ? f18289g : this.f18298e[i8 - i9];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4677b.class != obj.getClass()) {
            return false;
        }
        C4677b c4677b = (C4677b) obj;
        return this.f18294a == c4677b.f18294a && this.f18295b == c4677b.f18295b && this.f18296c == c4677b.f18296c && this.f18297d == c4677b.f18297d && Arrays.equals(this.f18298e, c4677b.f18298e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f18298e) + (((((((this.f18294a * 961) + ((int) this.f18295b)) * 31) + ((int) this.f18296c)) * 31) + this.f18297d) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb.append(this.f18295b);
        sb.append(", adGroups=[");
        int i8 = 0;
        while (true) {
            C4675a[] c4675aArr = this.f18298e;
            if (i8 >= c4675aArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=");
            sb.append(c4675aArr[i8].f18274a);
            sb.append(", ads=[");
            for (int i9 = 0; i9 < c4675aArr[i8].f18279f.length; i9++) {
                sb.append("ad(state=");
                int i10 = c4675aArr[i8].f18279f[i9];
                if (i10 == 0) {
                    sb.append('_');
                } else if (i10 == 1) {
                    sb.append('R');
                } else if (i10 == 2) {
                    sb.append('S');
                } else if (i10 == 3) {
                    sb.append('P');
                } else if (i10 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(c4675aArr[i8].f18280g[i9]);
                sb.append(')');
                if (i9 < c4675aArr[i8].f18279f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i8 < c4675aArr.length - 1) {
                sb.append(", ");
            }
            i8++;
        }
    }
}
