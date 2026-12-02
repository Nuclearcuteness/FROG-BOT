package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.H */
/* loaded from: classes.dex */
public class C10817H {

    /* renamed from: m */
    public int[] f46023m;

    /* renamed from: n */
    public Object[] f46024n;

    /* renamed from: o */
    public int f46025o;

    public C10817H(int i8) {
        this.f46023m = i8 == 0 ? AbstractC10901a.f46490a : new int[i8];
        this.f46024n = i8 == 0 ? AbstractC10901a.f46492c : new Object[i8 << 1];
    }

    /* renamed from: a */
    public final int m17368a(Object obj) {
        int i8 = this.f46025o * 2;
        Object[] objArr = this.f46024n;
        if (obj == null) {
            for (int i9 = 1; i9 < i8; i9 += 2) {
                if (objArr[i9] == null) {
                    return i9 >> 1;
                }
            }
            return -1;
        }
        for (int i10 = 1; i10 < i8; i10 += 2) {
            if (obj.equals(objArr[i10])) {
                return i10 >> 1;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public final int m17369c(int i8, Object obj) {
        int i9 = this.f46025o;
        if (i9 == 0) {
            return -1;
        }
        int m17734a = AbstractC10901a.m17734a(i9, i8, this.f46023m);
        if (m17734a < 0 || AbstractC5444k.m9023c(obj, this.f46024n[m17734a << 1])) {
            return m17734a;
        }
        int i10 = m17734a + 1;
        while (i10 < i9 && this.f46023m[i10] == i8) {
            if (AbstractC5444k.m9023c(obj, this.f46024n[i10 << 1])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = m17734a - 1; i11 >= 0 && this.f46023m[i11] == i8; i11--) {
            if (AbstractC5444k.m9023c(obj, this.f46024n[i11 << 1])) {
                return i11;
            }
        }
        return ~i10;
    }

    public final void clear() {
        if (this.f46025o > 0) {
            this.f46023m = AbstractC10901a.f46490a;
            this.f46024n = AbstractC10901a.f46492c;
            this.f46025o = 0;
        }
        if (this.f46025o > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m17370d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m17368a(obj) >= 0;
    }

    /* renamed from: d */
    public final int m17370d(Object obj) {
        return obj == null ? m17371e() : m17369c(obj.hashCode(), obj);
    }

    /* renamed from: e */
    public final int m17371e() {
        int i8 = this.f46025o;
        if (i8 == 0) {
            return -1;
        }
        int m17734a = AbstractC10901a.m17734a(i8, 0, this.f46023m);
        if (m17734a < 0 || this.f46024n[m17734a << 1] == null) {
            return m17734a;
        }
        int i9 = m17734a + 1;
        while (i9 < i8 && this.f46023m[i9] == 0) {
            if (this.f46024n[i9 << 1] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = m17734a - 1; i10 >= 0 && this.f46023m[i10] == 0; i10--) {
            if (this.f46024n[i10 << 1] == null) {
                return i10;
            }
        }
        return ~i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C10817H) {
                int i8 = this.f46025o;
                if (i8 != ((C10817H) obj).f46025o) {
                    return false;
                }
                C10817H c10817h = (C10817H) obj;
                for (int i9 = 0; i9 < i8; i9++) {
                    Object m17372f = m17372f(i9);
                    Object m17375i = m17375i(i9);
                    Object obj2 = c10817h.get(m17372f);
                    if (m17375i == null) {
                        if (obj2 != null || !c10817h.containsKey(m17372f)) {
                            return false;
                        }
                    } else if (!m17375i.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f46025o != ((Map) obj).size()) {
                return false;
            }
            int i10 = this.f46025o;
            for (int i11 = 0; i11 < i10; i11++) {
                Object m17372f2 = m17372f(i11);
                Object m17375i2 = m17375i(i11);
                Object obj3 = ((Map) obj).get(m17372f2);
                if (m17375i2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(m17372f2)) {
                        return false;
                    }
                } else if (!m17375i2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* renamed from: f */
    public final Object m17372f(int i8) {
        boolean z8 = false;
        if (i8 >= 0 && i8 < this.f46025o) {
            z8 = true;
        }
        if (z8) {
            return this.f46024n[i8 << 1];
        }
        AbstractC6577C.m11699L("Expected index to be within 0..size()-1, but was " + i8);
        throw null;
    }

    /* renamed from: g */
    public final Object m17373g(int i8) {
        if (!(i8 >= 0 && i8 < this.f46025o)) {
            AbstractC6577C.m11699L("Expected index to be within 0..size()-1, but was " + i8);
            throw null;
        }
        Object[] objArr = this.f46024n;
        int i9 = i8 << 1;
        Object obj = objArr[i9 + 1];
        int i10 = this.f46025o;
        if (i10 <= 1) {
            clear();
            return obj;
        }
        int i11 = i10 - 1;
        int[] iArr = this.f46023m;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            if (i8 < i11) {
                int i12 = i8 + 1;
                AbstractC1145n.m2265Y(i8, i12, i10, iArr, iArr);
                Object[] objArr2 = this.f46024n;
                AbstractC1145n.m2266Z(i9, i12 << 1, i10 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f46024n;
            int i13 = i11 << 1;
            objArr3[i13] = null;
            objArr3[i13 + 1] = null;
        } else {
            int i14 = i10 > 8 ? i10 + (i10 >> 1) : 8;
            int[] copyOf = Arrays.copyOf(iArr, i14);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46023m = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f46024n, i14 << 1);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f46024n = copyOf2;
            if (i10 != this.f46025o) {
                throw new ConcurrentModificationException();
            }
            if (i8 > 0) {
                AbstractC1145n.m2265Y(0, 0, i8, iArr, this.f46023m);
                AbstractC1145n.m2266Z(0, 0, i9, objArr, this.f46024n);
            }
            if (i8 < i11) {
                int i15 = i8 + 1;
                AbstractC1145n.m2265Y(i8, i15, i10, iArr, this.f46023m);
                AbstractC1145n.m2266Z(i9, i15 << 1, i10 << 1, objArr, this.f46024n);
            }
        }
        if (i10 != this.f46025o) {
            throw new ConcurrentModificationException();
        }
        this.f46025o = i11;
        return obj;
    }

    public Object get(Object obj) {
        int m17370d = m17370d(obj);
        if (m17370d >= 0) {
            return this.f46024n[(m17370d << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int m17370d = m17370d(obj);
        return m17370d >= 0 ? this.f46024n[(m17370d << 1) + 1] : obj2;
    }

    /* renamed from: h */
    public final Object m17374h(int i8, Object obj) {
        boolean z8 = false;
        if (i8 >= 0 && i8 < this.f46025o) {
            z8 = true;
        }
        if (!z8) {
            AbstractC6577C.m11699L("Expected index to be within 0..size()-1, but was " + i8);
            throw null;
        }
        int i9 = (i8 << 1) + 1;
        Object[] objArr = this.f46024n;
        Object obj2 = objArr[i9];
        objArr[i9] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.f46023m;
        Object[] objArr = this.f46024n;
        int i8 = this.f46025o;
        int i9 = 1;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i8) {
            Object obj = objArr[i9];
            i11 += (obj != null ? obj.hashCode() : 0) ^ iArr[i10];
            i10++;
            i9 += 2;
        }
        return i11;
    }

    /* renamed from: i */
    public final Object m17375i(int i8) {
        boolean z8 = false;
        if (i8 >= 0 && i8 < this.f46025o) {
            z8 = true;
        }
        if (z8) {
            return this.f46024n[(i8 << 1) + 1];
        }
        AbstractC6577C.m11699L("Expected index to be within 0..size()-1, but was " + i8);
        throw null;
    }

    public final boolean isEmpty() {
        return this.f46025o <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i8 = this.f46025o;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int m17369c = obj != null ? m17369c(hashCode, obj) : m17371e();
        if (m17369c >= 0) {
            int i9 = (m17369c << 1) + 1;
            Object[] objArr = this.f46024n;
            Object obj3 = objArr[i9];
            objArr[i9] = obj2;
            return obj3;
        }
        int i10 = ~m17369c;
        int[] iArr = this.f46023m;
        if (i8 >= iArr.length) {
            int i11 = 8;
            if (i8 >= 8) {
                i11 = (i8 >> 1) + i8;
            } else if (i8 < 4) {
                i11 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i11);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46023m = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f46024n, i11 << 1);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f46024n = copyOf2;
            if (i8 != this.f46025o) {
                throw new ConcurrentModificationException();
            }
        }
        if (i10 < i8) {
            int[] iArr2 = this.f46023m;
            int i12 = i10 + 1;
            AbstractC1145n.m2265Y(i12, i10, i8, iArr2, iArr2);
            Object[] objArr2 = this.f46024n;
            AbstractC1145n.m2266Z(i12 << 1, i10 << 1, this.f46025o << 1, objArr2, objArr2);
        }
        int i13 = this.f46025o;
        if (i8 == i13) {
            int[] iArr3 = this.f46023m;
            if (i10 < iArr3.length) {
                iArr3[i10] = hashCode;
                Object[] objArr3 = this.f46024n;
                int i14 = i10 << 1;
                objArr3[i14] = obj;
                objArr3[i14 + 1] = obj2;
                this.f46025o = i13 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int m17370d = m17370d(obj);
        if (m17370d >= 0) {
            return m17373g(m17370d);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int m17370d = m17370d(obj);
        if (m17370d >= 0) {
            return m17374h(m17370d, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f46025o;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f46025o * 28);
        sb.append('{');
        int i8 = this.f46025o;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            Object m17372f = m17372f(i9);
            if (m17372f != sb) {
                sb.append(m17372f);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object m17375i = m17375i(i9);
            if (m17375i != sb) {
                sb.append(m17375i);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final boolean remove(Object obj, Object obj2) {
        int m17370d = m17370d(obj);
        if (m17370d < 0 || !AbstractC5444k.m9023c(obj2, m17375i(m17370d))) {
            return false;
        }
        m17373g(m17370d);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int m17370d = m17370d(obj);
        if (m17370d < 0 || !AbstractC5444k.m9023c(obj2, m17375i(m17370d))) {
            return false;
        }
        m17374h(m17370d, obj3);
        return true;
    }
}
