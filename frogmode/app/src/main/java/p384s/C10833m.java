package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Arrays;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.m */
/* loaded from: classes.dex */
public final class C10833m implements Cloneable {

    /* renamed from: m */
    public /* synthetic */ boolean f46056m;

    /* renamed from: n */
    public /* synthetic */ long[] f46057n;

    /* renamed from: o */
    public /* synthetic */ Object[] f46058o;

    /* renamed from: p */
    public /* synthetic */ int f46059p;

    public C10833m(int i8) {
        if (i8 == 0) {
            this.f46057n = AbstractC10901a.f46491b;
            this.f46058o = AbstractC10901a.f46492c;
            return;
        }
        int i9 = i8 * 8;
        int i10 = 4;
        while (true) {
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (i9 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 8;
        this.f46057n = new long[i12];
        this.f46058o = new Object[i12];
    }

    /* renamed from: a */
    public final void m17390a(long j8, Long l8) {
        int i8 = this.f46059p;
        if (i8 != 0 && j8 <= this.f46057n[i8 - 1]) {
            m17396g(j8, l8);
            return;
        }
        if (this.f46056m) {
            long[] jArr = this.f46057n;
            if (i8 >= jArr.length) {
                Object[] objArr = this.f46058o;
                int i9 = 0;
                for (int i10 = 0; i10 < i8; i10++) {
                    Object obj = objArr[i10];
                    if (obj != AbstractC10834n.f46060a) {
                        if (i10 != i9) {
                            jArr[i9] = jArr[i10];
                            objArr[i9] = obj;
                            objArr[i10] = null;
                        }
                        i9++;
                    }
                }
                this.f46056m = false;
                this.f46059p = i9;
            }
        }
        int i11 = this.f46059p;
        if (i11 >= this.f46057n.length) {
            int i12 = (i11 + 1) * 8;
            int i13 = 4;
            while (true) {
                if (i13 >= 32) {
                    break;
                }
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
                i13++;
            }
            int i15 = i12 / 8;
            long[] copyOf = Arrays.copyOf(this.f46057n, i15);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46057n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f46058o, i15);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f46058o = copyOf2;
        }
        this.f46057n[i11] = j8;
        this.f46058o[i11] = l8;
        this.f46059p = i11 + 1;
    }

    /* renamed from: b */
    public final void m17391b() {
        int i8 = this.f46059p;
        Object[] objArr = this.f46058o;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        this.f46059p = 0;
        this.f46056m = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C10833m clone() {
        Object clone = super.clone();
        AbstractC5444k.m9026f(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C10833m c10833m = (C10833m) clone;
        c10833m.f46057n = (long[]) this.f46057n.clone();
        c10833m.f46058o = (Object[]) this.f46058o.clone();
        return c10833m;
    }

    /* renamed from: d */
    public final Object m17393d(long j8) {
        Object obj;
        int m17735b = AbstractC10901a.m17735b(this.f46057n, this.f46059p, j8);
        if (m17735b < 0 || (obj = this.f46058o[m17735b]) == AbstractC10834n.f46060a) {
            return null;
        }
        return obj;
    }

    /* renamed from: e */
    public final Object m17394e(long j8) {
        Object obj;
        int m17735b = AbstractC10901a.m17735b(this.f46057n, this.f46059p, j8);
        if (m17735b < 0 || (obj = this.f46058o[m17735b]) == AbstractC10834n.f46060a) {
            return -1L;
        }
        return obj;
    }

    /* renamed from: f */
    public final long m17395f(int i8) {
        if (!(i8 >= 0 && i8 < this.f46059p)) {
            AbstractC6577C.m11699L("Expected index to be within 0..size()-1, but was " + i8);
            throw null;
        }
        if (this.f46056m) {
            int i9 = this.f46059p;
            long[] jArr = this.f46057n;
            Object[] objArr = this.f46058o;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                Object obj = objArr[i11];
                if (obj != AbstractC10834n.f46060a) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f46056m = false;
            this.f46059p = i10;
        }
        return this.f46057n[i8];
    }

    /* renamed from: g */
    public final void m17396g(long j8, Object obj) {
        int m17735b = AbstractC10901a.m17735b(this.f46057n, this.f46059p, j8);
        if (m17735b >= 0) {
            this.f46058o[m17735b] = obj;
            return;
        }
        int i8 = ~m17735b;
        int i9 = this.f46059p;
        Object obj2 = AbstractC10834n.f46060a;
        if (i8 < i9) {
            Object[] objArr = this.f46058o;
            if (objArr[i8] == obj2) {
                this.f46057n[i8] = j8;
                objArr[i8] = obj;
                return;
            }
        }
        if (this.f46056m) {
            long[] jArr = this.f46057n;
            if (i9 >= jArr.length) {
                Object[] objArr2 = this.f46058o;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    Object obj3 = objArr2[i11];
                    if (obj3 != obj2) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr2[i10] = obj3;
                            objArr2[i11] = null;
                        }
                        i10++;
                    }
                }
                this.f46056m = false;
                this.f46059p = i10;
                i8 = ~AbstractC10901a.m17735b(this.f46057n, i10, j8);
            }
        }
        int i12 = this.f46059p;
        if (i12 >= this.f46057n.length) {
            int i13 = (i12 + 1) * 8;
            int i14 = 4;
            while (true) {
                if (i14 >= 32) {
                    break;
                }
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
                i14++;
            }
            int i16 = i13 / 8;
            long[] copyOf = Arrays.copyOf(this.f46057n, i16);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46057n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f46058o, i16);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f46058o = copyOf2;
        }
        int i17 = this.f46059p - i8;
        if (i17 != 0) {
            long[] jArr2 = this.f46057n;
            int i18 = i8 + 1;
            AbstractC5444k.m9028h(jArr2, "<this>");
            System.arraycopy(jArr2, i8, jArr2, i18, i17);
            Object[] objArr3 = this.f46058o;
            AbstractC1145n.m2266Z(i18, i8, this.f46059p, objArr3, objArr3);
        }
        this.f46057n[i8] = j8;
        this.f46058o[i8] = obj;
        this.f46059p++;
    }

    /* renamed from: h */
    public final void m17397h(long j8) {
        int m17735b = AbstractC10901a.m17735b(this.f46057n, this.f46059p, j8);
        if (m17735b >= 0) {
            Object[] objArr = this.f46058o;
            Object obj = objArr[m17735b];
            Object obj2 = AbstractC10834n.f46060a;
            if (obj != obj2) {
                objArr[m17735b] = obj2;
                this.f46056m = true;
            }
        }
    }

    /* renamed from: i */
    public final int m17398i() {
        if (this.f46056m) {
            int i8 = this.f46059p;
            long[] jArr = this.f46057n;
            Object[] objArr = this.f46058o;
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                Object obj = objArr[i10];
                if (obj != AbstractC10834n.f46060a) {
                    if (i10 != i9) {
                        jArr[i9] = jArr[i10];
                        objArr[i9] = obj;
                        objArr[i10] = null;
                    }
                    i9++;
                }
            }
            this.f46056m = false;
            this.f46059p = i9;
        }
        return this.f46059p;
    }

    /* renamed from: j */
    public final Object m17399j(int i8) {
        if (!(i8 >= 0 && i8 < this.f46059p)) {
            AbstractC6577C.m11699L("Expected index to be within 0..size()-1, but was " + i8);
            throw null;
        }
        if (this.f46056m) {
            int i9 = this.f46059p;
            long[] jArr = this.f46057n;
            Object[] objArr = this.f46058o;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                Object obj = objArr[i11];
                if (obj != AbstractC10834n.f46060a) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f46056m = false;
            this.f46059p = i10;
        }
        return this.f46058o[i8];
    }

    public final String toString() {
        if (m17398i() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f46059p * 28);
        sb.append('{');
        int i8 = this.f46059p;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            sb.append(m17395f(i9));
            sb.append('=');
            Object m17399j = m17399j(i9);
            if (m17399j != sb) {
                sb.append(m17399j);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public /* synthetic */ C10833m(Object obj) {
        this(10);
    }
}
