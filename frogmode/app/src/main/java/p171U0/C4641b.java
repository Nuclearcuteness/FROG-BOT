package p171U0;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p050F6.AbstractC1145n;
import p180V0.C4855d;
import p180V0.C4856e;
import p195W6.AbstractC5444k;

/* renamed from: U0.b */
/* loaded from: classes.dex */
public final class C4641b {

    /* renamed from: a */
    public int[] f18000a;

    /* renamed from: b */
    public Object[] f18001b;

    /* renamed from: c */
    public int f18002c;

    /* renamed from: a */
    public final Object m7686a(Object obj) {
        int m7688c = obj == null ? m7688c() : m7687b(obj.hashCode(), obj);
        if (m7688c >= 0) {
            return this.f18001b[(m7688c << 1) + 1];
        }
        return null;
    }

    /* renamed from: b */
    public final int m7687b(int i8, Object obj) {
        int i9 = this.f18002c;
        if (i9 == 0) {
            return -1;
        }
        int m7685a = AbstractC4640a.m7685a(i9, i8, this.f18000a);
        if (m7685a < 0 || AbstractC5444k.m9023c(obj, this.f18001b[m7685a << 1])) {
            return m7685a;
        }
        int i10 = m7685a + 1;
        while (i10 < i9 && this.f18000a[i10] == i8) {
            if (AbstractC5444k.m9023c(obj, this.f18001b[i10 << 1])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = m7685a - 1; i11 >= 0 && this.f18000a[i11] == i8; i11--) {
            if (AbstractC5444k.m9023c(obj, this.f18001b[i11 << 1])) {
                return i11;
            }
        }
        return ~i10;
    }

    /* renamed from: c */
    public final int m7688c() {
        int i8 = this.f18002c;
        if (i8 == 0) {
            return -1;
        }
        int m7685a = AbstractC4640a.m7685a(i8, 0, this.f18000a);
        if (m7685a < 0 || this.f18001b[m7685a << 1] == null) {
            return m7685a;
        }
        int i9 = m7685a + 1;
        while (i9 < i8 && this.f18000a[i9] == 0) {
            if (this.f18001b[i9 << 1] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = m7685a - 1; i10 >= 0 && this.f18000a[i10] == 0; i10--) {
            if (this.f18001b[i10 << 1] == null) {
                return i10;
            }
        }
        return ~i9;
    }

    /* renamed from: d */
    public final Object m7689d(C4856e c4856e, C4855d c4855d) {
        int hashCode;
        int m7687b;
        int i8 = this.f18002c;
        if (c4856e == null) {
            m7687b = m7688c();
            hashCode = 0;
        } else {
            hashCode = c4856e.hashCode();
            m7687b = m7687b(hashCode, c4856e);
        }
        if (m7687b >= 0) {
            int i9 = (m7687b << 1) + 1;
            Object[] objArr = this.f18001b;
            Object obj = objArr[i9];
            objArr[i9] = c4855d;
            return obj;
        }
        int i10 = ~m7687b;
        int[] iArr = this.f18000a;
        if (i8 >= iArr.length) {
            int i11 = 8;
            if (i8 >= 8) {
                i11 = (i8 >> 1) + i8;
            } else if (i8 < 4) {
                i11 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i11);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f18000a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f18001b, i11 << 1);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f18001b = copyOf2;
            if (i8 != this.f18002c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i10 < i8) {
            int[] iArr2 = this.f18000a;
            int i12 = i10 + 1;
            AbstractC1145n.m2265Y(i12, i10, i8, iArr2, iArr2);
            Object[] objArr2 = this.f18001b;
            AbstractC1145n.m2266Z(i12 << 1, i10 << 1, this.f18002c << 1, objArr2, objArr2);
        }
        int i13 = this.f18002c;
        if (i8 == i13) {
            int[] iArr3 = this.f18000a;
            if (i10 < iArr3.length) {
                iArr3[i10] = hashCode;
                Object[] objArr3 = this.f18001b;
                int i14 = i10 << 1;
                objArr3[i14] = c4856e;
                objArr3[i14 + 1] = c4855d;
                this.f18002c = i13 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C4641b) {
                C4641b c4641b = (C4641b) obj;
                int i8 = this.f18002c;
                if (i8 == c4641b.f18002c) {
                    for (int i9 = 0; i9 < i8; i9++) {
                        Object[] objArr = this.f18001b;
                        int i10 = i9 << 1;
                        Object obj2 = objArr[i10];
                        Object obj3 = objArr[i10 + 1];
                        Object m7686a = c4641b.m7686a(obj2);
                        if (obj3 == null) {
                            if (m7686a == null) {
                                if ((obj2 == null ? c4641b.m7688c() : c4641b.m7687b(obj2.hashCode(), obj2)) >= 0) {
                                }
                            }
                        } else if (!obj3.equals(m7686a)) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof Map) && this.f18002c == ((Map) obj).size()) {
                int i11 = this.f18002c;
                for (int i12 = 0; i12 < i11; i12++) {
                    Object[] objArr2 = this.f18001b;
                    int i13 = i12 << 1;
                    Object obj4 = objArr2[i13];
                    Object obj5 = objArr2[i13 + 1];
                    Object obj6 = ((Map) obj).get(obj4);
                    if (obj5 == null) {
                        if (obj6 == null && ((Map) obj).containsKey(obj4)) {
                        }
                    } else if (!obj5.equals(obj6)) {
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f18000a;
        Object[] objArr = this.f18001b;
        int i8 = this.f18002c;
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

    public final String toString() {
        int i8 = this.f18002c;
        if (i8 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i8 * 28);
        sb.append('{');
        int i9 = this.f18002c;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            int i11 = i10 << 1;
            Object obj = this.f18001b[i11];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f18001b[i11 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
