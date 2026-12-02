package p288h2;

import java.util.Collections;
import java.util.List;

/* renamed from: h2.o */
/* loaded from: classes3.dex */
public final class C7554o {

    /* renamed from: I */
    public static final C7554o f31105I = m13156a(new C7554o[0]);

    /* renamed from: A */
    public final long f31106A;

    /* renamed from: B */
    public final long f31107B;

    /* renamed from: C */
    public final long f31108C;

    /* renamed from: D */
    public final long f31109D;

    /* renamed from: E */
    public final int f31110E;

    /* renamed from: F */
    public final int f31111F;

    /* renamed from: G */
    public final int f31112G;

    /* renamed from: H */
    public final long[] f31113H;

    /* renamed from: a */
    public final int f31114a;

    /* renamed from: b */
    public final long f31115b;

    /* renamed from: c */
    public final int f31116c;

    /* renamed from: d */
    public final int f31117d;

    /* renamed from: e */
    public final int f31118e;

    /* renamed from: f */
    public final int f31119f;

    /* renamed from: g */
    public final long f31120g;

    /* renamed from: h */
    public final int f31121h;

    /* renamed from: i */
    public final int f31122i;

    /* renamed from: j */
    public final int f31123j;

    /* renamed from: k */
    public final int f31124k;

    /* renamed from: l */
    public final int f31125l;

    /* renamed from: m */
    public final long f31126m;

    /* renamed from: n */
    public final int f31127n;

    /* renamed from: o */
    public final long f31128o;

    /* renamed from: p */
    public final long f31129p;

    /* renamed from: q */
    public final long f31130q;

    /* renamed from: r */
    public final long f31131r;

    /* renamed from: s */
    public final long f31132s;

    /* renamed from: t */
    public final long f31133t;

    /* renamed from: u */
    public final int f31134u;

    /* renamed from: v */
    public final int f31135v;

    /* renamed from: w */
    public final int f31136w;

    /* renamed from: x */
    public final long f31137x;

    /* renamed from: y */
    public final int f31138y;

    /* renamed from: z */
    public final long f31139z;

    public C7554o(int i8, long[] jArr, List list, List list2, long j8, int i9, int i10, int i11, int i12, long j9, int i13, int i14, int i15, int i16, int i17, long j10, int i18, List list3, List list4, long j11, long j12, long j13, long j14, long j15, long j16, int i19, int i20, int i21, long j17, int i22, long j18, long j19, long j20, long j21, long j22, int i23, int i24, int i25, List list5, List list6) {
        this.f31114a = i8;
        this.f31113H = jArr;
        Collections.unmodifiableList(list);
        Collections.unmodifiableList(list2);
        this.f31115b = j8;
        this.f31116c = i9;
        this.f31117d = i10;
        this.f31118e = i11;
        this.f31119f = i12;
        this.f31120g = j9;
        this.f31121h = i13;
        this.f31122i = i14;
        this.f31123j = i15;
        this.f31124k = i16;
        this.f31125l = i17;
        this.f31126m = j10;
        this.f31127n = i18;
        Collections.unmodifiableList(list3);
        Collections.unmodifiableList(list4);
        this.f31128o = j11;
        this.f31129p = j12;
        this.f31130q = j13;
        this.f31131r = j14;
        this.f31132s = j15;
        this.f31133t = j16;
        this.f31134u = i19;
        this.f31135v = i20;
        this.f31136w = i21;
        this.f31137x = j17;
        this.f31138y = i22;
        this.f31139z = j18;
        this.f31106A = j19;
        this.f31107B = j20;
        this.f31108C = j21;
        this.f31109D = j22;
        this.f31110E = i23;
        this.f31111F = i24;
        this.f31112G = i25;
        Collections.unmodifiableList(list5);
        Collections.unmodifiableList(list6);
    }

    /* renamed from: a */
    public static C7554o m13156a(C7554o... c7554oArr) {
        C7554o[] c7554oArr2 = c7554oArr;
        int i8 = 16;
        long[] jArr = new long[16];
        int length = c7554oArr2.length;
        int i9 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = -1;
        long j19 = -1;
        long j20 = -1;
        long j21 = -9223372036854775807L;
        int i10 = 0;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        long j22 = -9223372036854775807L;
        int i14 = 0;
        int i15 = 0;
        long j23 = -9223372036854775807L;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i10 < length) {
            long j24 = j18;
            C7554o c7554o = c7554oArr2[i10];
            i9 += c7554o.f31114a;
            int i28 = 0;
            while (i28 < i8) {
                jArr[i28] = jArr[i28] + c7554o.f31113H[i28];
                i28++;
                i8 = 16;
            }
            long j25 = c7554o.f31115b;
            if (j22 == -9223372036854775807L) {
                j22 = j25;
            } else if (j25 != -9223372036854775807L) {
                j22 = Math.min(j22, j25);
            }
            i14 += c7554o.f31116c;
            i12 += c7554o.f31117d;
            i13 += c7554o.f31118e;
            i15 += c7554o.f31119f;
            long j26 = c7554o.f31120g;
            if (j23 == -9223372036854775807L) {
                j23 = j26;
            } else if (j26 != -9223372036854775807L) {
                j23 += j26;
            }
            i16 += c7554o.f31121h;
            i17 += c7554o.f31122i;
            i18 += c7554o.f31123j;
            i19 += c7554o.f31124k;
            i20 += c7554o.f31125l;
            long j27 = c7554o.f31126m;
            if (j21 == -9223372036854775807L) {
                j21 = j27;
            } else if (j27 != -9223372036854775807L) {
                j21 = Math.max(j21, j27);
            }
            i21 += c7554o.f31127n;
            j8 += c7554o.f31128o;
            j9 += c7554o.f31129p;
            j10 += c7554o.f31130q;
            j11 += c7554o.f31131r;
            j12 += c7554o.f31132s;
            j13 += c7554o.f31133t;
            i22 += c7554o.f31134u;
            i23 += c7554o.f31135v;
            int i29 = c7554o.f31136w;
            if (i11 == -1) {
                i11 = i29;
            } else if (i29 != -1) {
                i11 += i29;
            }
            int i30 = length;
            long j28 = c7554o.f31137x;
            if (j19 == j24) {
                j19 = j28;
            } else if (j28 != j24) {
                j19 += j28;
            }
            i24 += c7554o.f31138y;
            long j29 = c7554o.f31139z;
            if (j20 == j24) {
                j20 = j29;
            } else if (j29 != j24) {
                j20 += j29;
            }
            j14 += c7554o.f31106A;
            j15 += c7554o.f31107B;
            j16 += c7554o.f31108C;
            j17 += c7554o.f31109D;
            i25 += c7554o.f31110E;
            i26 += c7554o.f31111F;
            i27 += c7554o.f31112G;
            i10++;
            length = i30;
            j18 = j24;
            i8 = 16;
            c7554oArr2 = c7554oArr;
        }
        long j30 = j21;
        List list = Collections.EMPTY_LIST;
        return new C7554o(i9, jArr, list, list, j22, i14, i12, i13, i15, j23, i16, i17, i18, i19, i20, j30, i21, list, list, j8, j9, j10, j11, j12, j13, i22, i23, i11, j19, i24, j20, j14, j15, j16, j17, i25, i26, i27, list, list);
    }
}
