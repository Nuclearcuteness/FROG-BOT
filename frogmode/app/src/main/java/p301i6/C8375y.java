package p301i6;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p129P.AbstractC3487a;
import p241b7.AbstractC6437i;
import p304j$.util.Objects;

/* renamed from: i6.y */
/* loaded from: classes3.dex */
public final class C8375y extends AbstractMap implements Serializable {

    /* renamed from: v */
    public static final Object f36029v = new Object();

    /* renamed from: m */
    public transient Object f36030m;

    /* renamed from: n */
    public transient int[] f36031n;

    /* renamed from: o */
    public transient Object[] f36032o;

    /* renamed from: p */
    public transient Object[] f36033p;

    /* renamed from: q */
    public transient int f36034q;

    /* renamed from: r */
    public transient int f36035r;

    /* renamed from: s */
    public transient C8371w f36036s;

    /* renamed from: t */
    public transient C8371w f36037t;

    /* renamed from: u */
    public transient C8357p f36038u;

    /* renamed from: a */
    public static C8375y m13999a() {
        C8375y c8375y = new C8375y();
        c8375y.f36034q = Math.min(Math.max(3, 1), 1073741823);
        return c8375y;
    }

    /* renamed from: c */
    public static C8375y m14000c(int i8) {
        C8375y c8375y = new C8375y();
        if (i8 < 0) {
            throw new IllegalArgumentException("Expected size must be >= 0");
        }
        c8375y.f36034q = Math.min(Math.max(i8, 1), 1073741823);
        return c8375y;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (m14005h()) {
            return;
        }
        this.f36034q += 32;
        Map m14001d = m14001d();
        if (m14001d != null) {
            this.f36034q = Math.min(Math.max(size(), 3), 1073741823);
            m14001d.clear();
            this.f36030m = null;
            this.f36035r = 0;
            return;
        }
        Arrays.fill(m14008k(), 0, this.f36035r, (Object) null);
        Arrays.fill(m14009l(), 0, this.f36035r, (Object) null);
        Object obj = this.f36030m;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m14007j(), 0, this.f36035r, 0);
        this.f36035r = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map m14001d = m14001d();
        return m14001d != null ? m14001d.containsKey(obj) : m14003f(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map m14001d = m14001d();
        if (m14001d != null) {
            return m14001d.containsValue(obj);
        }
        for (int i8 = 0; i8 < this.f36035r; i8++) {
            if (AbstractC6437i.m11012B(obj, m14009l()[i8])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final Map m14001d() {
        Object obj = this.f36030m;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* renamed from: e */
    public final int m14002e() {
        return (1 << (this.f36034q & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C8371w c8371w = this.f36037t;
        if (c8371w != null) {
            return c8371w;
        }
        C8371w c8371w2 = new C8371w(this, 0);
        this.f36037t = c8371w2;
        return c8371w2;
    }

    /* renamed from: f */
    public final int m14003f(Object obj) {
        if (m14005h()) {
            return -1;
        }
        int m13969A = AbstractC8367u.m13969A(obj);
        int m14002e = m14002e();
        Object obj2 = this.f36030m;
        Objects.requireNonNull(obj2);
        int m13970B = AbstractC8367u.m13970B(m13969A & m14002e, obj2);
        if (m13970B == 0) {
            return -1;
        }
        int i8 = ~m14002e;
        int i9 = m13969A & i8;
        do {
            int i10 = m13970B - 1;
            int i11 = m14007j()[i10];
            if ((i11 & i8) == i9 && AbstractC6437i.m11012B(obj, m14008k()[i10])) {
                return i10;
            }
            m13970B = i11 & m14002e;
        } while (m13970B != 0);
        return -1;
    }

    /* renamed from: g */
    public final void m14004g(int i8, int i9) {
        Object obj = this.f36030m;
        Objects.requireNonNull(obj);
        int[] m14007j = m14007j();
        Object[] m14008k = m14008k();
        Object[] m14009l = m14009l();
        int size = size();
        int i10 = size - 1;
        if (i8 >= i10) {
            m14008k[i8] = null;
            m14009l[i8] = null;
            m14007j[i8] = 0;
            return;
        }
        Object obj2 = m14008k[i10];
        m14008k[i8] = obj2;
        m14009l[i8] = m14009l[i10];
        m14008k[i10] = null;
        m14009l[i10] = null;
        m14007j[i8] = m14007j[i10];
        m14007j[i10] = 0;
        int m13969A = AbstractC8367u.m13969A(obj2) & i9;
        int m13970B = AbstractC8367u.m13970B(m13969A, obj);
        if (m13970B == size) {
            AbstractC8367u.m13971C(m13969A, obj, i8 + 1);
            return;
        }
        while (true) {
            int i11 = m13970B - 1;
            int i12 = m14007j[i11];
            int i13 = i12 & i9;
            if (i13 == size) {
                m14007j[i11] = AbstractC8367u.m13992u(i12, i8 + 1, i9);
                return;
            }
            m13970B = i13;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map m14001d = m14001d();
        if (m14001d != null) {
            return m14001d.get(obj);
        }
        int m14003f = m14003f(obj);
        if (m14003f == -1) {
            return null;
        }
        return m14009l()[m14003f];
    }

    /* renamed from: h */
    public final boolean m14005h() {
        return this.f36030m == null;
    }

    /* renamed from: i */
    public final Object m14006i(Object obj) {
        boolean m14005h = m14005h();
        Object obj2 = f36029v;
        if (!m14005h) {
            int m14002e = m14002e();
            Object obj3 = this.f36030m;
            Objects.requireNonNull(obj3);
            int m13995x = AbstractC8367u.m13995x(obj, null, m14002e, obj3, m14007j(), m14008k(), null);
            if (m13995x != -1) {
                Object obj4 = m14009l()[m13995x];
                m14004g(m13995x, m14002e);
                this.f36035r--;
                this.f36034q += 32;
                return obj4;
            }
        }
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: j */
    public final int[] m14007j() {
        int[] iArr = this.f36031n;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* renamed from: k */
    public final Object[] m14008k() {
        Object[] objArr = this.f36032o;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C8371w c8371w = this.f36036s;
        if (c8371w != null) {
            return c8371w;
        }
        C8371w c8371w2 = new C8371w(this, 1);
        this.f36036s = c8371w2;
        return c8371w2;
    }

    /* renamed from: l */
    public final Object[] m14009l() {
        Object[] objArr = this.f36033p;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* renamed from: m */
    public final int m14010m(int i8, int i9, int i10, int i11) {
        Object m13981i = AbstractC8367u.m13981i(i9);
        int i12 = i9 - 1;
        if (i11 != 0) {
            AbstractC8367u.m13971C(i10 & i12, m13981i, i11 + 1);
        }
        Object obj = this.f36030m;
        Objects.requireNonNull(obj);
        int[] m14007j = m14007j();
        for (int i13 = 0; i13 <= i8; i13++) {
            int m13970B = AbstractC8367u.m13970B(i13, obj);
            while (m13970B != 0) {
                int i14 = m13970B - 1;
                int i15 = m14007j[i14];
                int i16 = ((~i8) & i15) | i13;
                int i17 = i16 & i12;
                int m13970B2 = AbstractC8367u.m13970B(i17, m13981i);
                AbstractC8367u.m13971C(i17, m13981i, m13970B);
                m14007j[i14] = AbstractC8367u.m13992u(i16, m13970B2, i12);
                m13970B = i15 & i8;
            }
        }
        this.f36030m = m13981i;
        this.f36034q = AbstractC8367u.m13992u(this.f36034q, 32 - Integer.numberOfLeadingZeros(i12), 31);
        return i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ec  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00ff -> B:43:0x00e5). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object put(Object obj, Object obj2) {
        int i8;
        int min;
        int i9 = 1;
        if (m14005h()) {
            AbstractC3487a.m6358y("Arrays already allocated", m14005h());
            int i10 = this.f36034q;
            int max = Math.max(i10 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > ((int) (1.0d * highestOneBit)) && (highestOneBit = highestOneBit << 1) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f36030m = AbstractC8367u.m13981i(max2);
            this.f36034q = AbstractC8367u.m13992u(this.f36034q, 32 - Integer.numberOfLeadingZeros(max2 - 1), 31);
            this.f36031n = new int[i10];
            this.f36032o = new Object[i10];
            this.f36033p = new Object[i10];
        }
        Map m14001d = m14001d();
        if (m14001d != null) {
            return m14001d.put(obj, obj2);
        }
        int[] m14007j = m14007j();
        Object[] m14008k = m14008k();
        Object[] m14009l = m14009l();
        int i11 = this.f36035r;
        int i12 = i11 + 1;
        int m13969A = AbstractC8367u.m13969A(obj);
        int m14002e = m14002e();
        int i13 = m13969A & m14002e;
        Object obj3 = this.f36030m;
        Objects.requireNonNull(obj3);
        int m13970B = AbstractC8367u.m13970B(i13, obj3);
        if (m13970B != 0) {
            int i14 = ~m14002e;
            int i15 = m13969A & i14;
            int i16 = 0;
            while (true) {
                int i17 = m13970B - i9;
                int i18 = m14007j[i17];
                if ((i18 & i14) == i15 && AbstractC6437i.m11012B(obj, m14008k[i17])) {
                    Object obj4 = m14009l[i17];
                    m14009l[i17] = obj2;
                    return obj4;
                }
                int i19 = i18 & m14002e;
                int i20 = i16 + 1;
                if (i19 != 0) {
                    i16 = i20;
                    m13970B = i19;
                    i9 = 1;
                } else {
                    if (i20 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(m14002e() + 1, 1.0f);
                        if (!isEmpty()) {
                            i8 = 0;
                            while (i8 >= 0) {
                                linkedHashMap.put(m14008k()[i8], m14009l()[i8]);
                                int i21 = i8 + 1;
                                if (i21 < this.f36035r) {
                                    i8 = i21;
                                }
                            }
                            this.f36030m = linkedHashMap;
                            this.f36031n = null;
                            this.f36032o = null;
                            this.f36033p = null;
                            this.f36034q += 32;
                            return linkedHashMap.put(obj, obj2);
                        }
                        i8 = -1;
                        while (i8 >= 0) {
                        }
                        this.f36030m = linkedHashMap;
                        this.f36031n = null;
                        this.f36032o = null;
                        this.f36033p = null;
                        this.f36034q += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i12 > m14002e) {
                        m14002e = m14010m(m14002e, (m14002e + 1) * (m14002e < 32 ? 4 : 2), m13969A, i11);
                    } else {
                        m14007j[i17] = AbstractC8367u.m13992u(i18, i12, m14002e);
                    }
                }
            }
        } else if (i12 > m14002e) {
            m14002e = m14010m(m14002e, (m14002e + 1) * (m14002e < 32 ? 4 : 2), m13969A, i11);
        } else {
            Object obj5 = this.f36030m;
            Objects.requireNonNull(obj5);
            AbstractC8367u.m13971C(i13, obj5, i12);
        }
        int length = m14007j().length;
        if (i12 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f36031n = Arrays.copyOf(m14007j(), min);
            this.f36032o = Arrays.copyOf(m14008k(), min);
            this.f36033p = Arrays.copyOf(m14009l(), min);
        }
        m14007j()[i11] = AbstractC8367u.m13992u(m13969A, 0, m14002e);
        m14008k()[i11] = obj;
        m14009l()[i11] = obj2;
        this.f36035r = i12;
        this.f36034q += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map m14001d = m14001d();
        if (m14001d != null) {
            return m14001d.remove(obj);
        }
        Object m14006i = m14006i(obj);
        if (m14006i == f36029v) {
            return null;
        }
        return m14006i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map m14001d = m14001d();
        return m14001d != null ? m14001d.size() : this.f36035r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C8357p c8357p = this.f36038u;
        if (c8357p != null) {
            return c8357p;
        }
        C8357p c8357p2 = new C8357p(1, this);
        this.f36038u = c8357p2;
        return c8357p2;
    }
}
