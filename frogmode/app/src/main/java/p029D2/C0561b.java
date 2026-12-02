package p029D2;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import p011B2.AbstractC0328l;
import p011B2.InterfaceC0329m;
import p037E2.InterfaceC0722d;
import p172U1.C4708q0;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5612B;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8342h0;
import p301i6.C8344i0;
import p301i6.C8348k0;
import p301i6.C8354n0;
import p301i6.C8357p;

/* renamed from: D2.b */
/* loaded from: classes3.dex */
public final class C0561b extends AbstractC0563d {

    /* renamed from: g */
    public final InterfaceC0722d f1952g;

    /* renamed from: h */
    public final long f1953h;

    /* renamed from: i */
    public final long f1954i;

    /* renamed from: j */
    public final long f1955j;

    /* renamed from: k */
    public final int f1956k;

    /* renamed from: l */
    public final int f1957l;

    /* renamed from: m */
    public final float f1958m;

    /* renamed from: n */
    public final float f1959n;

    /* renamed from: o */
    public final AbstractC8318Q f1960o;

    /* renamed from: p */
    public final C5612B f1961p;

    /* renamed from: q */
    public float f1962q;

    /* renamed from: r */
    public int f1963r;

    /* renamed from: s */
    public int f1964s;

    /* renamed from: t */
    public long f1965t;

    /* renamed from: u */
    public AbstractC0328l f1966u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0561b(C4708q0 c4708q0, int[] iArr, InterfaceC0722d interfaceC0722d, long j8, long j9, long j10, AbstractC8318Q abstractC8318Q) {
        super(c4708q0, iArr);
        C5612B c5612b = C5612B.f22435a;
        if (j10 < j8) {
            AbstractC5622e.m9364k("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j10 = j8;
        }
        this.f1952g = interfaceC0722d;
        this.f1953h = j8 * 1000;
        this.f1954i = j9 * 1000;
        this.f1955j = j10 * 1000;
        this.f1956k = 1279;
        this.f1957l = 719;
        this.f1958m = 0.7f;
        this.f1959n = 0.75f;
        this.f1960o = AbstractC8318Q.m13922p(abstractC8318Q);
        this.f1961p = c5612b;
        this.f1962q = 1.0f;
        this.f1964s = 0;
        this.f1965t = -9223372036854775807L;
    }

    /* renamed from: a */
    public static C8354n0 m1383a(C0581v[] c0581vArr) {
        long j8;
        long j9;
        int i8 = 0;
        int i9 = 1;
        ArrayList arrayList = new ArrayList();
        for (C0581v c0581v : c0581vArr) {
            if (c0581v == null || c0581v.f2093b.length <= 1) {
                arrayList.add(null);
            } else {
                C8316O c8316o = AbstractC8318Q.f35904n;
                C8315N c8315n = new C8315N(4);
                c8315n.m13904a(new C0560a(0L, 0L));
                arrayList.add(c8315n);
            }
        }
        int length = c0581vArr.length;
        long[][] jArr = new long[length][];
        int i10 = 0;
        while (true) {
            j8 = -1;
            if (i10 >= c0581vArr.length) {
                break;
            }
            C0581v c0581v2 = c0581vArr[i10];
            if (c0581v2 == null) {
                jArr[i10] = new long[0];
            } else {
                int[] iArr = c0581v2.f2093b;
                jArr[i10] = new long[iArr.length];
                for (int i11 = 0; i11 < iArr.length; i11++) {
                    long j10 = c0581v2.f2092a.f18452d[iArr[i11]].f18560j;
                    long[] jArr2 = jArr[i10];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr2[i11] = j10;
                }
                Arrays.sort(jArr[i10]);
            }
            i10++;
        }
        int[] iArr2 = new int[length];
        long[] jArr3 = new long[length];
        for (int i12 = 0; i12 < length; i12++) {
            long[] jArr4 = jArr[i12];
            jArr3[i12] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        m1384w(arrayList, jArr3);
        AbstractC8367u.m13979g(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(C8348k0.f35963n);
        C8342h0 c8342h0 = new C8342h0();
        C8344i0 c8344i0 = new C8344i0(treeMap);
        c8344i0.f35960r = c8342h0;
        int i13 = 0;
        while (i13 < length) {
            long[] jArr5 = jArr[i13];
            if (jArr5.length <= i9) {
                j9 = j8;
            } else {
                int length2 = jArr5.length;
                double[] dArr = new double[length2];
                int i14 = 0;
                while (true) {
                    long[] jArr6 = jArr[i13];
                    j9 = j8;
                    double d8 = 0.0d;
                    if (i14 >= jArr6.length) {
                        break;
                    }
                    long j11 = jArr6[i14];
                    if (j11 != j9) {
                        d8 = Math.log(j11);
                    }
                    dArr[i14] = d8;
                    i14++;
                    j8 = j9;
                }
                int i15 = length2 - 1;
                double d9 = dArr[i15] - dArr[0];
                int i16 = 0;
                while (i16 < i15) {
                    double d10 = dArr[i16];
                    i16++;
                    c8344i0.m13949g(Double.valueOf(d9 == 0.0d ? 1.0d : (((d10 + dArr[i16]) * 0.5d) - dArr[0]) / d9), Integer.valueOf(i13));
                }
            }
            i13++;
            j8 = j9;
            i9 = 1;
        }
        Collection collection = c8344i0.f35991n;
        if (collection == null) {
            collection = new C8357p(i8, c8344i0);
            c8344i0.f35991n = collection;
        }
        AbstractC8318Q m13922p = AbstractC8318Q.m13922p(collection);
        for (int i17 = 0; i17 < m13922p.size(); i17++) {
            int intValue = ((Integer) m13922p.get(i17)).intValue();
            int i18 = iArr2[intValue] + 1;
            iArr2[intValue] = i18;
            jArr3[intValue] = jArr[intValue][i18];
            m1384w(arrayList, jArr3);
        }
        for (int i19 = 0; i19 < c0581vArr.length; i19++) {
            if (arrayList.get(i19) != null) {
                jArr3[i19] = jArr3[i19] * 2;
            }
        }
        m1384w(arrayList, jArr3);
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i20 = 0;
        while (i8 < arrayList.size()) {
            C8315N c8315n2 = (C8315N) arrayList.get(i8);
            C8354n0 m13918i = c8315n2 == null ? C8354n0.f35980q : c8315n2.m13918i();
            m13918i.getClass();
            int i21 = i20 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i21);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i20] = m13918i;
            i8++;
            i20 = i21;
        }
        return AbstractC8318Q.m13920n(i20, objArr);
    }

    /* renamed from: w */
    public static void m1384w(ArrayList arrayList, long[] jArr) {
        long j8 = 0;
        for (long j9 : jArr) {
            j8 += j9;
        }
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C8315N c8315n = (C8315N) arrayList.get(i8);
            if (c8315n != null) {
                c8315n.m13904a(new C0560a(j8, jArr[i8]));
            }
        }
    }

    /* renamed from: y */
    public static long m1385y(List list) {
        if (!list.isEmpty()) {
            AbstractC0328l abstractC0328l = (AbstractC0328l) AbstractC8367u.m13987p(list);
            long j8 = abstractC0328l.f1040s;
            if (j8 != -9223372036854775807L) {
                long j9 = abstractC0328l.f1041t;
                if (j9 != -9223372036854775807L) {
                    return j9 - j8;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // p029D2.AbstractC0563d, p029D2.InterfaceC0583x
    /* renamed from: b */
    public final void mo135b() {
        this.f1966u = null;
    }

    @Override // p029D2.AbstractC0563d, p029D2.InterfaceC0583x
    /* renamed from: f */
    public final void mo139f() {
        this.f1965t = -9223372036854775807L;
        this.f1966u = null;
    }

    @Override // p029D2.AbstractC0563d, p029D2.InterfaceC0583x
    /* renamed from: h */
    public final int mo141h(long j8, List list) {
        int i8;
        int i9;
        this.f1961p.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j9 = this.f1965t;
        if (j9 != -9223372036854775807L && elapsedRealtime - j9 < 1000 && (list.isEmpty() || ((AbstractC0328l) AbstractC8367u.m13987p(list)).equals(this.f1966u))) {
            return list.size();
        }
        this.f1965t = elapsedRealtime;
        this.f1966u = list.isEmpty() ? null : (AbstractC0328l) AbstractC8367u.m13987p(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long m9263H = AbstractC5617G.m9263H(this.f1962q, ((AbstractC0328l) list.get(size - 1)).f1040s - j8);
        long j10 = this.f1955j;
        if (m9263H >= j10) {
            C4711s c4711s = this.f1971d[m1386x(elapsedRealtime, m1385y(list))];
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC0328l abstractC0328l = (AbstractC0328l) list.get(i10);
                C4711s c4711s2 = abstractC0328l.f1037p;
                if (AbstractC5617G.m9263H(this.f1962q, abstractC0328l.f1040s - j8) >= j10 && c4711s2.f18560j < c4711s.f18560j && (i8 = c4711s2.f18572v) != -1 && i8 <= this.f1957l && (i9 = c4711s2.f18571u) != -1 && i9 <= this.f1956k && i8 < c4711s.f18572v) {
                    return i10;
                }
            }
        }
        return size;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: j */
    public final void mo143j(long j8, long j9, long j10, List list, InterfaceC0329m[] interfaceC0329mArr) {
        long m1385y;
        this.f1961p.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i8 = this.f1963r;
        if (i8 >= interfaceC0329mArr.length || !interfaceC0329mArr[i8].next()) {
            int length = interfaceC0329mArr.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    m1385y = m1385y(list);
                    break;
                }
                InterfaceC0329m interfaceC0329m = interfaceC0329mArr[i9];
                if (interfaceC0329m.next()) {
                    m1385y = interfaceC0329m.mo839a() - interfaceC0329m.mo840h();
                    break;
                }
                i9++;
            }
        } else {
            InterfaceC0329m interfaceC0329m2 = interfaceC0329mArr[this.f1963r];
            m1385y = interfaceC0329m2.mo839a() - interfaceC0329m2.mo840h();
        }
        int i10 = this.f1964s;
        if (i10 == 0) {
            this.f1964s = 1;
            this.f1963r = m1386x(elapsedRealtime, m1385y);
            return;
        }
        int i11 = this.f1963r;
        int mo142i = list.isEmpty() ? -1 : mo142i(((AbstractC0328l) AbstractC8367u.m13987p(list)).f1037p);
        if (mo142i != -1) {
            i10 = ((AbstractC0328l) AbstractC8367u.m13987p(list)).f1038q;
            i11 = mo142i;
        }
        int m1386x = m1386x(elapsedRealtime, m1385y);
        if (m1386x != i11 && !mo137d(i11, elapsedRealtime)) {
            C4711s[] c4711sArr = this.f1971d;
            C4711s c4711s = c4711sArr[i11];
            C4711s c4711s2 = c4711sArr[m1386x];
            long j11 = this.f1953h;
            if (j10 != -9223372036854775807L) {
                j11 = Math.min((long) ((m1385y != -9223372036854775807L ? j10 - m1385y : j10) * this.f1959n), j11);
            }
            int i12 = c4711s2.f18560j;
            int i13 = c4711s.f18560j;
            if ((i12 > i13 && j9 < j11) || (i12 < i13 && j9 >= this.f1954i)) {
                m1386x = i11;
            }
        }
        if (m1386x != i11) {
            i10 = 3;
        }
        this.f1964s = i10;
        this.f1963r = m1386x;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: n */
    public final int mo147n() {
        return this.f1964s;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: o */
    public final int mo148o() {
        return this.f1963r;
    }

    @Override // p029D2.AbstractC0563d, p029D2.InterfaceC0583x
    /* renamed from: q */
    public final void mo150q(float f8) {
        this.f1962q = f8;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: r */
    public final Object mo151r() {
        return null;
    }

    /* renamed from: x */
    public final int m1386x(long j8, long j9) {
        long mo1583c = (long) (((long) (this.f1952g.mo1583c() * this.f1958m)) / this.f1962q);
        AbstractC8318Q abstractC8318Q = this.f1960o;
        if (!abstractC8318Q.isEmpty()) {
            int i8 = 1;
            while (i8 < abstractC8318Q.size() - 1 && ((C0560a) abstractC8318Q.get(i8)).f1950a < mo1583c) {
                i8++;
            }
            C0560a c0560a = (C0560a) abstractC8318Q.get(i8 - 1);
            C0560a c0560a2 = (C0560a) abstractC8318Q.get(i8);
            long j10 = c0560a.f1950a;
            float f8 = (mo1583c - j10) / (c0560a2.f1950a - j10);
            long j11 = c0560a2.f1951b;
            mo1583c = ((long) (f8 * (j11 - r0))) + c0560a.f1951b;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f1969b; i10++) {
            if (j8 == Long.MIN_VALUE || !mo137d(i10, j8)) {
                if (this.f1971d[i10].f18560j <= mo1583c) {
                    return i10;
                }
                i9 = i10;
            }
        }
        return i9;
    }
}
