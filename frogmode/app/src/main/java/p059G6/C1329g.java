package p059G6;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5672e;
import p234b0.C6286g;

/* renamed from: G6.g */
/* loaded from: classes.dex */
public final class C1329g implements Map, Serializable, InterfaceC5672e {

    /* renamed from: z */
    public static final C1329g f4581z;

    /* renamed from: m */
    public Object[] f4582m;

    /* renamed from: n */
    public Object[] f4583n;

    /* renamed from: o */
    public int[] f4584o;

    /* renamed from: p */
    public int[] f4585p;

    /* renamed from: q */
    public int f4586q;

    /* renamed from: r */
    public int f4587r;

    /* renamed from: s */
    public int f4588s;

    /* renamed from: t */
    public int f4589t;

    /* renamed from: u */
    public int f4590u;

    /* renamed from: v */
    public C6286g f4591v;

    /* renamed from: w */
    public C1331i f4592w;

    /* renamed from: x */
    public C1330h f4593x;

    /* renamed from: y */
    public boolean f4594y;

    static {
        C1329g c1329g = new C1329g(0);
        c1329g.f4594y = true;
        f4581z = c1329g;
    }

    public C1329g() {
        this(8);
    }

    /* renamed from: a */
    public final int m2803a(Object obj) {
        m2805d();
        while (true) {
            int m2812k = m2812k(obj);
            int i8 = this.f4586q * 2;
            int length = this.f4585p.length / 2;
            if (i8 > length) {
                i8 = length;
            }
            int i9 = 0;
            while (true) {
                int[] iArr = this.f4585p;
                int i10 = iArr[m2812k];
                if (i10 <= 0) {
                    int i11 = this.f4587r;
                    Object[] objArr = this.f4582m;
                    if (i11 < objArr.length) {
                        int i12 = i11 + 1;
                        this.f4587r = i12;
                        objArr[i11] = obj;
                        this.f4584o[i11] = m2812k;
                        iArr[m2812k] = i12;
                        this.f4590u++;
                        this.f4589t++;
                        if (i9 > this.f4586q) {
                            this.f4586q = i9;
                        }
                        return i11;
                    }
                    m2809h(1);
                } else {
                    if (AbstractC5444k.m9023c(this.f4582m[i10 - 1], obj)) {
                        return -i10;
                    }
                    i9++;
                    if (i9 > i8) {
                        m2813l(this.f4585p.length * 2);
                        break;
                    }
                    m2812k = m2812k == 0 ? this.f4585p.length - 1 : m2812k - 1;
                }
            }
        }
    }

    /* renamed from: c */
    public final C1329g m2804c() {
        m2805d();
        this.f4594y = true;
        if (this.f4590u > 0) {
            return this;
        }
        C1329g c1329g = f4581z;
        AbstractC5444k.m9026f(c1329g, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return c1329g;
    }

    @Override // java.util.Map
    public final void clear() {
        m2805d();
        int i8 = this.f4587r - 1;
        if (i8 >= 0) {
            int i9 = 0;
            while (true) {
                int[] iArr = this.f4584o;
                int i10 = iArr[i9];
                if (i10 >= 0) {
                    this.f4585p[i10] = 0;
                    iArr[i9] = -1;
                }
                if (i9 == i8) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        AbstractC4759u.m7876T(this.f4582m, 0, this.f4587r);
        Object[] objArr = this.f4583n;
        if (objArr != null) {
            AbstractC4759u.m7876T(objArr, 0, this.f4587r);
        }
        this.f4590u = 0;
        this.f4587r = 0;
        this.f4589t++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m2810i(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m2811j(obj) >= 0;
    }

    /* renamed from: d */
    public final void m2805d() {
        if (this.f4594y) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: e */
    public final void m2806e(boolean z8) {
        int i8;
        Object[] objArr = this.f4583n;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i8 = this.f4587r;
            if (i9 >= i8) {
                break;
            }
            int[] iArr = this.f4584o;
            int i11 = iArr[i9];
            if (i11 >= 0) {
                Object[] objArr2 = this.f4582m;
                objArr2[i10] = objArr2[i9];
                if (objArr != null) {
                    objArr[i10] = objArr[i9];
                }
                if (z8) {
                    iArr[i10] = i11;
                    this.f4585p[i11] = i10 + 1;
                }
                i10++;
            }
            i9++;
        }
        AbstractC4759u.m7876T(this.f4582m, i10, i8);
        if (objArr != null) {
            AbstractC4759u.m7876T(objArr, i10, this.f4587r);
        }
        this.f4587r = i10;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C1330h c1330h = this.f4593x;
        if (c1330h != null) {
            return c1330h;
        }
        C1330h c1330h2 = new C1330h(this);
        this.f4593x = c1330h2;
        return c1330h2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f4590u == map.size() && m2807f(map.entrySet());
    }

    /* renamed from: f */
    public final boolean m2807f(Collection collection) {
        AbstractC5444k.m9028h(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!m2808g((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m2808g(Map.Entry entry) {
        AbstractC5444k.m9028h(entry, "entry");
        int m2810i = m2810i(entry.getKey());
        if (m2810i < 0) {
            return false;
        }
        Object[] objArr = this.f4583n;
        AbstractC5444k.m9025e(objArr);
        return AbstractC5444k.m9023c(objArr[m2810i], entry.getValue());
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int m2810i = m2810i(obj);
        if (m2810i < 0) {
            return null;
        }
        Object[] objArr = this.f4583n;
        AbstractC5444k.m9025e(objArr);
        return objArr[m2810i];
    }

    /* renamed from: h */
    public final void m2809h(int i8) {
        Object[] objArr;
        Object[] objArr2 = this.f4582m;
        int length = objArr2.length;
        int i9 = this.f4587r;
        int i10 = length - i9;
        int i11 = i9 - this.f4590u;
        if (i10 < i8 && i10 + i11 >= i8 && i11 >= objArr2.length / 4) {
            m2806e(true);
            return;
        }
        int i12 = i9 + i8;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        if (i12 > objArr2.length) {
            int length2 = objArr2.length;
            int i13 = length2 + (length2 >> 1);
            if (i13 - i12 < 0) {
                i13 = i12;
            }
            if (i13 - 2147483639 > 0) {
                i13 = i12 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr2, i13);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f4582m = copyOf;
            Object[] objArr3 = this.f4583n;
            if (objArr3 != null) {
                objArr = Arrays.copyOf(objArr3, i13);
                AbstractC5444k.m9027g(objArr, "copyOf(...)");
            } else {
                objArr = null;
            }
            this.f4583n = objArr;
            int[] copyOf2 = Arrays.copyOf(this.f4584o, i13);
            AbstractC5444k.m9027g(copyOf2, "copyOf(...)");
            this.f4584o = copyOf2;
            int highestOneBit = Integer.highestOneBit((i13 >= 1 ? i13 : 1) * 3);
            if (highestOneBit > this.f4585p.length) {
                m2813l(highestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        C1327e c1327e = new C1327e(this, 0);
        int i8 = 0;
        while (c1327e.hasNext()) {
            int i9 = c1327e.f2505m;
            C1329g c1329g = (C1329g) c1327e.f2508p;
            if (i9 >= c1329g.f4587r) {
                throw new NoSuchElementException();
            }
            c1327e.f2505m = i9 + 1;
            c1327e.f2506n = i9;
            Object obj = c1329g.f4582m[i9];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = c1329g.f4583n;
            AbstractC5444k.m9025e(objArr);
            Object obj2 = objArr[c1327e.f2506n];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            c1327e.m1580d();
            i8 += hashCode ^ hashCode2;
        }
        return i8;
    }

    /* renamed from: i */
    public final int m2810i(Object obj) {
        int m2812k = m2812k(obj);
        int i8 = this.f4586q;
        while (true) {
            int i9 = this.f4585p[m2812k];
            if (i9 == 0) {
                return -1;
            }
            if (i9 > 0) {
                int i10 = i9 - 1;
                if (AbstractC5444k.m9023c(this.f4582m[i10], obj)) {
                    return i10;
                }
            }
            i8--;
            if (i8 < 0) {
                return -1;
            }
            m2812k = m2812k == 0 ? this.f4585p.length - 1 : m2812k - 1;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f4590u == 0;
    }

    /* renamed from: j */
    public final int m2811j(Object obj) {
        int i8 = this.f4587r;
        while (true) {
            i8--;
            if (i8 < 0) {
                return -1;
            }
            if (this.f4584o[i8] >= 0) {
                Object[] objArr = this.f4583n;
                AbstractC5444k.m9025e(objArr);
                if (AbstractC5444k.m9023c(objArr[i8], obj)) {
                    return i8;
                }
            }
        }
    }

    /* renamed from: k */
    public final int m2812k(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f4588s;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C6286g c6286g = this.f4591v;
        if (c6286g != null) {
            return c6286g;
        }
        C6286g c6286g2 = new C6286g(2, this);
        this.f4591v = c6286g2;
        return c6286g2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f4584o[r2] = r0;
        r2 = r6;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2813l(int i8) {
        this.f4589t++;
        int i9 = 0;
        if (this.f4587r > this.f4590u) {
            m2806e(false);
        }
        this.f4585p = new int[i8];
        this.f4588s = Integer.numberOfLeadingZeros(i8) + 1;
        while (i9 < this.f4587r) {
            int i10 = i9 + 1;
            int m2812k = m2812k(this.f4582m[i9]);
            int i11 = this.f4586q;
            while (true) {
                int[] iArr = this.f4585p;
                if (iArr[m2812k] == 0) {
                    break;
                }
                i11--;
                if (i11 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                m2812k = m2812k == 0 ? iArr.length - 1 : m2812k - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0024->B:25:?, LOOP_END, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2814m(int i8) {
        Object[] objArr = this.f4582m;
        AbstractC5444k.m9028h(objArr, "<this>");
        objArr[i8] = null;
        Object[] objArr2 = this.f4583n;
        if (objArr2 != null) {
            objArr2[i8] = null;
        }
        int i9 = this.f4584o[i8];
        int i10 = this.f4586q * 2;
        int length = this.f4585p.length / 2;
        if (i10 > length) {
            i10 = length;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = i9;
        while (true) {
            i9 = i9 == 0 ? this.f4585p.length - 1 : i9 - 1;
            i12++;
            if (i12 > this.f4586q) {
                this.f4585p[i13] = 0;
                break;
            }
            int[] iArr = this.f4585p;
            int i14 = iArr[i9];
            if (i14 == 0) {
                iArr[i13] = 0;
                break;
            }
            if (i14 < 0) {
                iArr[i13] = -1;
            } else {
                int i15 = i14 - 1;
                int m2812k = m2812k(this.f4582m[i15]) - i9;
                int[] iArr2 = this.f4585p;
                if ((m2812k & (iArr2.length - 1)) >= i12) {
                    iArr2[i13] = i14;
                    this.f4584o[i15] = i13;
                }
                i11--;
                if (i11 >= 0) {
                    this.f4585p[i13] = -1;
                    break;
                }
            }
            i13 = i9;
            i12 = 0;
            i11--;
            if (i11 >= 0) {
            }
        }
        this.f4584o[i8] = -1;
        this.f4590u--;
        this.f4589t++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        m2805d();
        int m2803a = m2803a(obj);
        Object[] objArr = this.f4583n;
        if (objArr == null) {
            int length = this.f4582m.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f4583n = objArr;
        }
        if (m2803a >= 0) {
            objArr[m2803a] = obj2;
            return null;
        }
        int i8 = (-m2803a) - 1;
        Object obj3 = objArr[i8];
        objArr[i8] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        AbstractC5444k.m9028h(map, "from");
        m2805d();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        m2809h(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int m2803a = m2803a(entry.getKey());
            Object[] objArr = this.f4583n;
            if (objArr == null) {
                int length = this.f4582m.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f4583n = objArr;
            }
            if (m2803a >= 0) {
                objArr[m2803a] = entry.getValue();
            } else {
                int i8 = (-m2803a) - 1;
                if (!AbstractC5444k.m9023c(entry.getValue(), objArr[i8])) {
                    objArr[i8] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        m2805d();
        int m2810i = m2810i(obj);
        if (m2810i < 0) {
            return null;
        }
        Object[] objArr = this.f4583n;
        AbstractC5444k.m9025e(objArr);
        Object obj2 = objArr[m2810i];
        m2814m(m2810i);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f4590u;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f4590u * 3) + 2);
        sb.append("{");
        C1327e c1327e = new C1327e(this, 0);
        int i8 = 0;
        while (c1327e.hasNext()) {
            if (i8 > 0) {
                sb.append(", ");
            }
            int i9 = c1327e.f2505m;
            C1329g c1329g = (C1329g) c1327e.f2508p;
            if (i9 >= c1329g.f4587r) {
                throw new NoSuchElementException();
            }
            c1327e.f2505m = i9 + 1;
            c1327e.f2506n = i9;
            Object obj = c1329g.f4582m[i9];
            if (obj == c1329g) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = c1329g.f4583n;
            AbstractC5444k.m9025e(objArr);
            Object obj2 = objArr[c1327e.f2506n];
            if (obj2 == c1329g) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            c1327e.m1580d();
            i8++;
        }
        sb.append("}");
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }

    @Override // java.util.Map
    public final Collection values() {
        C1331i c1331i = this.f4592w;
        if (c1331i != null) {
            return c1331i;
        }
        C1331i c1331i2 = new C1331i(this);
        this.f4592w = c1331i2;
        return c1331i2;
    }

    public C1329g(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i8];
        int[] iArr = new int[i8];
        int highestOneBit = Integer.highestOneBit((i8 < 1 ? 1 : i8) * 3);
        this.f4582m = objArr;
        this.f4583n = null;
        this.f4584o = iArr;
        this.f4585p = new int[highestOneBit];
        this.f4586q = 2;
        this.f4587r = 0;
        this.f4588s = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }
}
