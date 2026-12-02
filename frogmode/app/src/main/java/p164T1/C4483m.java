package p164T1;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.Arrays;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p172U1.C4700m0;
import p172U1.C4704o0;

/* renamed from: T1.m */
/* loaded from: classes3.dex */
public final class C4483m extends AbstractC4706p0 {

    /* renamed from: k */
    public static final C4483m f17357k = new C4483m(new int[0], new SparseArray());

    /* renamed from: e */
    public final SparseIntArray f17358e;

    /* renamed from: f */
    public final C4662M[] f17359f;

    /* renamed from: g */
    public final int[] f17360g;

    /* renamed from: h */
    public final long[] f17361h;

    /* renamed from: i */
    public final long[] f17362i;

    /* renamed from: j */
    public final boolean[] f17363j;

    public C4483m(int[] iArr, SparseArray sparseArray) {
        int length = iArr.length;
        this.f17358e = new SparseIntArray(length);
        this.f17360g = Arrays.copyOf(iArr, length);
        this.f17361h = new long[length];
        this.f17362i = new long[length];
        this.f17363j = new boolean[length];
        this.f17359f = new C4662M[length];
        int i8 = 0;
        while (true) {
            int[] iArr2 = this.f17360g;
            if (i8 >= iArr2.length) {
                return;
            }
            int i9 = iArr2[i8];
            this.f17358e.put(i9, i8);
            C4482l c4482l = (C4482l) sparseArray.get(i9, C4482l.f17351f);
            this.f17359f[i8] = c4482l.f17355d;
            this.f17361h[i8] = c4482l.f17352a;
            long[] jArr = this.f17362i;
            long j8 = c4482l.f17353b;
            if (j8 == -9223372036854775807L) {
                j8 = 0;
            }
            jArr[i8] = j8;
            this.f17363j[i8] = c4482l.f17354c;
            i8++;
        }
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: b */
    public final int mo37b(Object obj) {
        if (obj instanceof Integer) {
            return this.f17358e.get(((Integer) obj).intValue(), -1);
        }
        return -1;
    }

    @Override // p172U1.AbstractC4706p0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4483m)) {
            return false;
        }
        C4483m c4483m = (C4483m) obj;
        return Arrays.equals(this.f17360g, c4483m.f17360g) && Arrays.equals(this.f17361h, c4483m.f17361h) && Arrays.equals(this.f17362i, c4483m.f17362i) && Arrays.equals(this.f17363j, c4483m.f17363j);
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        int i9 = this.f17360g[i8];
        c4700m0.m7787i(Integer.valueOf(i9), Integer.valueOf(i9), i8, this.f17361h[i8], 0L);
        return c4700m0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: h */
    public final int mo41h() {
        return this.f17360g.length;
    }

    @Override // p172U1.AbstractC4706p0
    public final int hashCode() {
        return Arrays.hashCode(this.f17363j) + ((Arrays.hashCode(this.f17362i) + ((Arrays.hashCode(this.f17361h) + (Arrays.hashCode(this.f17360g) * 31)) * 31)) * 31);
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: l */
    public final Object mo39l(int i8) {
        return Integer.valueOf(this.f17360g[i8]);
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: m */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        long j9 = this.f17361h[i8];
        boolean z8 = j9 == -9223372036854775807L;
        Integer valueOf = Integer.valueOf(this.f17360g[i8]);
        C4662M c4662m = this.f17359f[i8];
        c4704o0.m7791b(valueOf, c4662m, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, !z8, z8, this.f17363j[i8] ? c4662m.f18122c : null, this.f17362i[i8], j9, i8, i8, 0L);
        return c4704o0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: o */
    public final int mo42o() {
        return this.f17360g.length;
    }
}
