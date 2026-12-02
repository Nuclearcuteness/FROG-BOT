package p223a0;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p050F6.AbstractC1140i;
import p050F6.AbstractC1145n;
import p050F6.C1134c;
import p096L0.C2774a;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5669b;
import p252d0.C6818b;

/* renamed from: a0.f */
/* loaded from: classes3.dex */
public final class C5858f extends AbstractC1140i implements Collection, InterfaceC5669b {

    /* renamed from: m */
    public AbstractC5855c f23086m;

    /* renamed from: n */
    public Object[] f23087n;

    /* renamed from: o */
    public Object[] f23088o;

    /* renamed from: p */
    public int f23089p;

    /* renamed from: q */
    public C6818b f23090q = new C6818b();

    /* renamed from: r */
    public Object[] f23091r;

    /* renamed from: s */
    public Object[] f23092s;

    /* renamed from: t */
    public int f23093t;

    public C5858f(AbstractC5855c abstractC5855c, Object[] objArr, Object[] objArr2, int i8) {
        this.f23086m = abstractC5855c;
        this.f23087n = objArr;
        this.f23088o = objArr2;
        this.f23089p = i8;
        this.f23091r = objArr;
        this.f23092s = objArr2;
        this.f23093t = abstractC5855c.mo2237a();
    }

    /* renamed from: k */
    public static void m9704k(Object[] objArr, int i8, Iterator it) {
        while (i8 < 32 && it.hasNext()) {
            objArr[i8] = it.next();
            i8++;
        }
    }

    /* renamed from: A */
    public final Object[] m9705A(Object[] objArr, int i8, Object[][] objArr2) {
        C1134c m9030j = AbstractC5444k.m9030j(objArr2);
        int i9 = i8 >> 5;
        int i10 = this.f23089p;
        Object[] m9732z = i9 < (1 << i10) ? m9732z(objArr, i8, i10, m9030j) : m9725s(objArr);
        while (m9030j.hasNext()) {
            this.f23089p += 5;
            m9732z = m9728v(m9732z);
            int i11 = this.f23089p;
            m9732z(m9732z, 1 << i11, i11, m9030j);
        }
        return m9732z;
    }

    /* renamed from: B */
    public final void m9706B(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i8 = this.f23093t;
        int i9 = i8 >> 5;
        int i10 = this.f23089p;
        if (i9 > (1 << i10)) {
            this.f23091r = m9707C(this.f23089p + 5, m9728v(objArr), objArr2);
            this.f23092s = objArr3;
            this.f23089p += 5;
            this.f23093t++;
            return;
        }
        if (objArr == null) {
            this.f23091r = objArr2;
            this.f23092s = objArr3;
            this.f23093t = i8 + 1;
        } else {
            this.f23091r = m9707C(i10, objArr, objArr2);
            this.f23092s = objArr3;
            this.f23093t++;
        }
    }

    /* renamed from: C */
    public final Object[] m9707C(int i8, Object[] objArr, Object[] objArr2) {
        int m6450b0 = AbstractC3489c.m6450b0(mo2246a() - 1, i8);
        Object[] m9725s = m9725s(objArr);
        if (i8 == 5) {
            m9725s[m6450b0] = objArr2;
            return m9725s;
        }
        m9725s[m6450b0] = m9707C(i8 - 5, (Object[]) m9725s[m6450b0], objArr2);
        return m9725s;
    }

    /* renamed from: D */
    public final int m9708D(InterfaceC5042c interfaceC5042c, Object[] objArr, int i8, int i9, C2774a c2774a, ArrayList arrayList, ArrayList arrayList2) {
        if (m9723p(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = c2774a.f9824a;
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArr3 = objArr2;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj2 = objArr[i10];
            if (!((Boolean) interfaceC5042c.mo350c(obj2)).booleanValue()) {
                if (i9 == 32) {
                    objArr3 = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m9727u();
                    i9 = 0;
                }
                objArr3[i9] = obj2;
                i9++;
            }
        }
        c2774a.f9824a = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i9;
    }

    /* renamed from: E */
    public final int m9709E(InterfaceC5042c interfaceC5042c, Object[] objArr, int i8, C2774a c2774a) {
        Object[] objArr2 = objArr;
        int i9 = i8;
        boolean z8 = false;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (((Boolean) interfaceC5042c.mo350c(obj)).booleanValue()) {
                if (!z8) {
                    objArr2 = m9725s(objArr);
                    z8 = true;
                    i9 = i10;
                }
            } else if (z8) {
                objArr2[i9] = obj;
                i9++;
            }
        }
        c2774a.f9824a = objArr2;
        return i9;
    }

    /* renamed from: F */
    public final int m9710F(InterfaceC5042c interfaceC5042c, int i8, C2774a c2774a) {
        int m9709E = m9709E(interfaceC5042c, this.f23092s, i8, c2774a);
        if (m9709E == i8) {
            return i8;
        }
        Object obj = c2774a.f9824a;
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, m9709E, i8, (Object) null);
        this.f23092s = objArr;
        this.f23093t -= i8 - m9709E;
        return m9709E;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r0 != r8) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (m9710F(r1, r8, r5) != r8) goto L6;
     */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m9711G(InterfaceC5042c interfaceC5042c) {
        Object[] m9732z;
        int i8;
        InterfaceC5042c interfaceC5042c2 = interfaceC5042c;
        int m9717M = m9717M();
        Object[] objArr = null;
        C2774a c2774a = new C2774a(null);
        boolean z8 = false;
        if (this.f23091r != null) {
            AbstractC5853a m9724q = m9724q(0);
            int i9 = 32;
            while (i9 == 32 && m9724q.hasNext()) {
                i9 = m9709E(interfaceC5042c2, (Object[]) m9724q.next(), 32, c2774a);
            }
            if (i9 == 32) {
                int m9710F = m9710F(interfaceC5042c2, m9717M, c2774a);
                if (m9710F == 0) {
                    m9731y(this.f23091r, this.f23093t, this.f23089p);
                }
            } else {
                int i10 = (m9724q.f23077m - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i11 = i9;
                while (m9724q.hasNext()) {
                    i11 = m9708D(interfaceC5042c2, (Object[]) m9724q.next(), 32, i11, c2774a, arrayList2, arrayList);
                    interfaceC5042c2 = interfaceC5042c;
                }
                int m9708D = m9708D(interfaceC5042c, this.f23092s, m9717M, i11, c2774a, arrayList2, arrayList);
                Object obj = c2774a.f9824a;
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr2 = (Object[]) obj;
                Arrays.fill(objArr2, m9708D, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    m9732z = this.f23091r;
                    AbstractC5444k.m9025e(m9732z);
                } else {
                    m9732z = m9732z(this.f23091r, i10, this.f23089p, arrayList.iterator());
                }
                int size = i10 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    AbstractC5157r.m8583f0("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.f23089p = 0;
                } else {
                    int i12 = size - 1;
                    while (true) {
                        i8 = this.f23089p;
                        if ((i12 >> i8) != 0) {
                            break;
                        }
                        this.f23089p = i8 - 5;
                        Object[] objArr3 = m9732z[0];
                        AbstractC5444k.m9026f(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        m9732z = objArr3;
                    }
                    objArr = m9729w(m9732z, i12, i8);
                }
                this.f23091r = objArr;
                this.f23092s = objArr2;
                this.f23093t = size + m9708D;
            }
            z8 = true;
            if (z8) {
                ((AbstractList) this).modCount++;
            }
            return z8;
        }
    }

    /* renamed from: H */
    public final Object[] m9712H(Object[] objArr, int i8, int i9, C2774a c2774a) {
        int m6450b0 = AbstractC3489c.m6450b0(i9, i8);
        if (i8 == 0) {
            Object obj = objArr[m6450b0];
            Object[] m9725s = m9725s(objArr);
            AbstractC1145n.m2266Z(m6450b0, m6450b0 + 1, 32, objArr, m9725s);
            m9725s[31] = c2774a.f9824a;
            c2774a.f9824a = obj;
            return m9725s;
        }
        int m6450b02 = objArr[31] == null ? AbstractC3489c.m6450b0(m9714J() - 1, i8) : 31;
        Object[] m9725s2 = m9725s(objArr);
        int i10 = i8 - 5;
        int i11 = m6450b0 + 1;
        if (i11 <= m6450b02) {
            while (true) {
                Object obj2 = m9725s2[m6450b02];
                AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                m9725s2[m6450b02] = m9712H((Object[]) obj2, i10, 0, c2774a);
                if (m6450b02 == i11) {
                    break;
                }
                m6450b02--;
            }
        }
        Object obj3 = m9725s2[m6450b0];
        AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        m9725s2[m6450b0] = m9712H((Object[]) obj3, i10, i9, c2774a);
        return m9725s2;
    }

    /* renamed from: I */
    public final Object m9713I(Object[] objArr, int i8, int i9, int i10) {
        int i11 = this.f23093t - i8;
        if (i11 == 1) {
            Object obj = this.f23092s[0];
            m9731y(objArr, i8, i9);
            return obj;
        }
        Object[] objArr2 = this.f23092s;
        Object obj2 = objArr2[i10];
        Object[] m9725s = m9725s(objArr2);
        AbstractC1145n.m2266Z(i10, i10 + 1, i11, objArr2, m9725s);
        m9725s[i11 - 1] = null;
        this.f23091r = objArr;
        this.f23092s = m9725s;
        this.f23093t = (i8 + i11) - 1;
        this.f23089p = i9;
        return obj2;
    }

    /* renamed from: J */
    public final int m9714J() {
        int i8 = this.f23093t;
        if (i8 <= 32) {
            return 0;
        }
        return (i8 - 1) & (-32);
    }

    /* renamed from: K */
    public final Object[] m9715K(Object[] objArr, int i8, int i9, Object obj, C2774a c2774a) {
        int m6450b0 = AbstractC3489c.m6450b0(i9, i8);
        Object[] m9725s = m9725s(objArr);
        if (i8 != 0) {
            Object obj2 = m9725s[m6450b0];
            AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            m9725s[m6450b0] = m9715K((Object[]) obj2, i8 - 5, i9, obj, c2774a);
            return m9725s;
        }
        if (m9725s != objArr) {
            ((AbstractList) this).modCount++;
        }
        c2774a.f9824a = m9725s[m6450b0];
        m9725s[m6450b0] = obj;
        return m9725s;
    }

    /* renamed from: L */
    public final void m9716L(Collection collection, int i8, Object[] objArr, int i9, Object[][] objArr2, int i10, Object[] objArr3) {
        Object[] m9727u;
        if (i10 < 1) {
            AbstractC5157r.m8583f0("requires at least one nullBuffer");
            throw null;
        }
        Object[] m9725s = m9725s(objArr);
        objArr2[0] = m9725s;
        int i11 = i8 & 31;
        int size = ((collection.size() + i8) - 1) & 31;
        int i12 = (i9 - i11) + size;
        if (i12 < 32) {
            AbstractC1145n.m2266Z(size + 1, i11, i9, m9725s, objArr3);
        } else {
            int i13 = i12 - 31;
            if (i10 == 1) {
                m9727u = m9725s;
            } else {
                m9727u = m9727u();
                i10--;
                objArr2[i10] = m9727u;
            }
            int i14 = i9 - i13;
            AbstractC1145n.m2266Z(0, i14, i9, m9725s, objArr3);
            AbstractC1145n.m2266Z(size + 1, i11, i14, m9725s, m9727u);
            objArr3 = m9727u;
        }
        Iterator it = collection.iterator();
        m9704k(m9725s, i11, it);
        for (int i15 = 1; i15 < i10; i15++) {
            Object[] m9727u2 = m9727u();
            m9704k(m9727u2, 0, it);
            objArr2[i15] = m9727u2;
        }
        m9704k(objArr3, 0, it);
    }

    /* renamed from: M */
    public final int m9717M() {
        int i8 = this.f23093t;
        return i8 <= 32 ? i8 : i8 - ((i8 - 1) & (-32));
    }

    @Override // p050F6.AbstractC1140i
    /* renamed from: a */
    public final int mo2246a() {
        return this.f23093t;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        AbstractC3487a.m6354u(i8, mo2246a());
        if (i8 == mo2246a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int m9714J = m9714J();
        if (i8 >= m9714J) {
            m9722o(i8 - m9714J, obj, this.f23091r);
            return;
        }
        C2774a c2774a = new C2774a(null);
        Object[] objArr = this.f23091r;
        AbstractC5444k.m9025e(objArr);
        m9722o(0, c2774a.f9824a, m9721n(objArr, this.f23089p, i8, obj, c2774a));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i8, Collection collection) {
        Collection collection2;
        C5858f c5858f;
        Object[] m9727u;
        AbstractC3487a.m6354u(i8, this.f23093t);
        if (i8 == this.f23093t) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i9 = (i8 >> 5) << 5;
        int size = ((collection.size() + (this.f23093t - i9)) - 1) / 32;
        if (size == 0) {
            int i10 = i8 & 31;
            int size2 = ((collection.size() + i8) - 1) & 31;
            Object[] objArr = this.f23092s;
            Object[] m9725s = m9725s(objArr);
            AbstractC1145n.m2266Z(size2 + 1, i10, m9717M(), objArr, m9725s);
            m9704k(m9725s, i10, collection.iterator());
            this.f23092s = m9725s;
            this.f23093t = collection.size() + this.f23093t;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int m9717M = m9717M();
        int size3 = collection.size() + this.f23093t;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i8 >= m9714J()) {
            m9727u = m9727u();
            collection2 = collection;
            m9716L(collection2, i8, this.f23092s, m9717M, objArr2, size, m9727u);
            c5858f = this;
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            c5858f = this;
            if (size3 > m9717M) {
                int i11 = size3 - m9717M;
                Object[] m9726t = m9726t(i11, c5858f.f23092s);
                c5858f.m9720m(collection2, i8, i11, objArr2, size, m9726t);
                objArr2 = objArr2;
                m9727u = m9726t;
            } else {
                Object[] objArr3 = c5858f.f23092s;
                m9727u = m9727u();
                int i12 = m9717M - size3;
                AbstractC1145n.m2266Z(0, i12, m9717M, objArr3, m9727u);
                int i13 = 32 - i12;
                Object[] m9726t2 = m9726t(i13, c5858f.f23092s);
                int i14 = size - 1;
                objArr2[i14] = m9726t2;
                c5858f.m9720m(collection2, i8, i13, objArr2, i14, m9726t2);
                collection2 = collection2;
            }
        }
        c5858f.f23091r = m9705A(c5858f.f23091r, i9, objArr2);
        c5858f.f23092s = m9727u;
        c5858f.f23093t = collection2.size() + c5858f.f23093t;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        Object[] objArr;
        AbstractC3487a.m6351r(i8, mo2246a());
        if (m9714J() <= i8) {
            objArr = this.f23092s;
        } else {
            objArr = this.f23091r;
            AbstractC5444k.m9025e(objArr);
            for (int i9 = this.f23089p; i9 > 0; i9 -= 5) {
                Object obj = objArr[AbstractC3489c.m6450b0(i8, i9)];
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i8 & 31];
    }

    @Override // p050F6.AbstractC1140i
    /* renamed from: h */
    public final Object mo2247h(int i8) {
        AbstractC3487a.m6351r(i8, mo2246a());
        ((AbstractList) this).modCount++;
        int m9714J = m9714J();
        if (i8 >= m9714J) {
            return m9713I(this.f23091r, m9714J, this.f23089p, i8 - m9714J);
        }
        C2774a c2774a = new C2774a(this.f23092s[0]);
        Object[] objArr = this.f23091r;
        AbstractC5444k.m9025e(objArr);
        m9713I(m9712H(objArr, this.f23089p, i8, c2774a), m9714J, this.f23089p, 0);
        return c2774a.f9824a;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public final AbstractC5855c m9718j() {
        AbstractC5855c c5857e;
        Object[] objArr = this.f23091r;
        if (objArr == this.f23087n && this.f23092s == this.f23088o) {
            c5857e = this.f23086m;
        } else {
            this.f23090q = new C6818b();
            this.f23087n = objArr;
            Object[] objArr2 = this.f23092s;
            this.f23088o = objArr2;
            if (objArr != null) {
                c5857e = new C5857e(this.f23093t, this.f23089p, objArr, objArr2);
            } else if (objArr2.length == 0) {
                c5857e = C5862j.f23101n;
            } else {
                Object[] copyOf = Arrays.copyOf(objArr2, this.f23093t);
                AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
                c5857e = new C5862j(copyOf);
            }
        }
        this.f23086m = c5857e;
        return c5857e;
    }

    /* renamed from: l */
    public final int m9719l() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i8) {
        AbstractC3487a.m6354u(i8, this.f23093t);
        return new C5860h(this, i8);
    }

    /* renamed from: m */
    public final void m9720m(Collection collection, int i8, int i9, Object[][] objArr, int i10, Object[] objArr2) {
        if (this.f23091r == null) {
            throw new IllegalStateException("root is null");
        }
        int i11 = i8 >> 5;
        AbstractC5853a m9724q = m9724q(m9714J() >> 5);
        int i12 = i10;
        Object[] objArr3 = objArr2;
        while (m9724q.f23077m - 1 != i11) {
            Object[] objArr4 = (Object[]) m9724q.previous();
            AbstractC1145n.m2266Z(0, 32 - i9, 32, objArr4, objArr3);
            objArr3 = m9726t(i9, objArr4);
            i12--;
            objArr[i12] = objArr3;
        }
        Object[] objArr5 = (Object[]) m9724q.previous();
        int m9714J = i10 - (((m9714J() >> 5) - 1) - i11);
        if (m9714J < i10) {
            objArr2 = objArr[m9714J];
            AbstractC5444k.m9025e(objArr2);
        }
        m9716L(collection, i8, objArr5, 32, objArr, m9714J, objArr2);
    }

    /* renamed from: n */
    public final Object[] m9721n(Object[] objArr, int i8, int i9, Object obj, C2774a c2774a) {
        Object obj2;
        int m6450b0 = AbstractC3489c.m6450b0(i9, i8);
        if (i8 == 0) {
            c2774a.f9824a = objArr[31];
            Object[] m9725s = m9725s(objArr);
            AbstractC1145n.m2266Z(m6450b0 + 1, m6450b0, 31, objArr, m9725s);
            m9725s[m6450b0] = obj;
            return m9725s;
        }
        Object[] m9725s2 = m9725s(objArr);
        int i10 = i8 - 5;
        Object obj3 = m9725s2[m6450b0];
        AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        m9725s2[m6450b0] = m9721n((Object[]) obj3, i10, i9, obj, c2774a);
        while (true) {
            m6450b0++;
            if (m6450b0 >= 32 || (obj2 = m9725s2[m6450b0]) == null) {
                break;
            }
            m9725s2[m6450b0] = m9721n((Object[]) obj2, i10, 0, c2774a.f9824a, c2774a);
        }
        return m9725s2;
    }

    /* renamed from: o */
    public final void m9722o(int i8, Object obj, Object[] objArr) {
        int m9717M = m9717M();
        Object[] m9725s = m9725s(this.f23092s);
        if (m9717M >= 32) {
            Object[] objArr2 = this.f23092s;
            Object obj2 = objArr2[31];
            AbstractC1145n.m2266Z(i8 + 1, i8, 31, objArr2, m9725s);
            m9725s[i8] = obj;
            m9706B(objArr, m9725s, m9728v(obj2));
            return;
        }
        AbstractC1145n.m2266Z(i8 + 1, i8, m9717M, this.f23092s, m9725s);
        m9725s[i8] = obj;
        this.f23091r = objArr;
        this.f23092s = m9725s;
        this.f23093t++;
    }

    /* renamed from: p */
    public final boolean m9723p(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f23090q;
    }

    /* renamed from: q */
    public final AbstractC5853a m9724q(int i8) {
        Object[] objArr = this.f23091r;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int m9714J = m9714J() >> 5;
        AbstractC3487a.m6354u(i8, m9714J);
        int i9 = this.f23089p;
        return i9 == 0 ? new C5861i(i8, objArr) : new C5863k(objArr, i8, m9714J, i9 / 5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return m9711G(new C5854b(1, collection));
    }

    /* renamed from: s */
    public final Object[] m9725s(Object[] objArr) {
        if (objArr == null) {
            return m9727u();
        }
        if (m9723p(objArr)) {
            return objArr;
        }
        Object[] m9727u = m9727u();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC1145n.m2269c0(0, length, 6, objArr, m9727u);
        return m9727u;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        AbstractC3487a.m6351r(i8, mo2246a());
        if (m9714J() > i8) {
            C2774a c2774a = new C2774a(null);
            Object[] objArr = this.f23091r;
            AbstractC5444k.m9025e(objArr);
            this.f23091r = m9715K(objArr, this.f23089p, i8, obj, c2774a);
            return c2774a.f9824a;
        }
        Object[] m9725s = m9725s(this.f23092s);
        if (m9725s != this.f23092s) {
            ((AbstractList) this).modCount++;
        }
        int i9 = i8 & 31;
        Object obj2 = m9725s[i9];
        m9725s[i9] = obj;
        this.f23092s = m9725s;
        return obj2;
    }

    /* renamed from: t */
    public final Object[] m9726t(int i8, Object[] objArr) {
        if (m9723p(objArr)) {
            AbstractC1145n.m2266Z(i8, 0, 32 - i8, objArr, objArr);
            return objArr;
        }
        Object[] m9727u = m9727u();
        AbstractC1145n.m2266Z(i8, 0, 32 - i8, objArr, m9727u);
        return m9727u;
    }

    /* renamed from: u */
    public final Object[] m9727u() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f23090q;
        return objArr;
    }

    /* renamed from: v */
    public final Object[] m9728v(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f23090q;
        return objArr;
    }

    /* renamed from: w */
    public final Object[] m9729w(Object[] objArr, int i8, int i9) {
        if (!(i9 >= 0)) {
            AbstractC5157r.m8583f0("shift should be positive");
            throw null;
        }
        if (i9 == 0) {
            return objArr;
        }
        int m6450b0 = AbstractC3489c.m6450b0(i8, i9);
        Object obj = objArr[m6450b0];
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object m9729w = m9729w((Object[]) obj, i8, i9 - 5);
        if (m6450b0 < 31) {
            int i10 = m6450b0 + 1;
            if (objArr[i10] != null) {
                if (m9723p(objArr)) {
                    Arrays.fill(objArr, i10, 32, (Object) null);
                }
                Object[] m9727u = m9727u();
                AbstractC1145n.m2266Z(0, 0, i10, objArr, m9727u);
                objArr = m9727u;
            }
        }
        if (m9729w == objArr[m6450b0]) {
            return objArr;
        }
        Object[] m9725s = m9725s(objArr);
        m9725s[m6450b0] = m9729w;
        return m9725s;
    }

    /* renamed from: x */
    public final Object[] m9730x(Object[] objArr, int i8, int i9, C2774a c2774a) {
        Object[] m9730x;
        int m6450b0 = AbstractC3489c.m6450b0(i9 - 1, i8);
        if (i8 == 5) {
            c2774a.f9824a = objArr[m6450b0];
            m9730x = null;
        } else {
            Object obj = objArr[m6450b0];
            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            m9730x = m9730x((Object[]) obj, i8 - 5, i9, c2774a);
        }
        if (m9730x == null && m6450b0 == 0) {
            return null;
        }
        Object[] m9725s = m9725s(objArr);
        m9725s[m6450b0] = m9730x;
        return m9725s;
    }

    /* renamed from: y */
    public final void m9731y(Object[] objArr, int i8, int i9) {
        if (i9 == 0) {
            this.f23091r = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f23092s = objArr;
            this.f23093t = i8;
            this.f23089p = i9;
            return;
        }
        C2774a c2774a = new C2774a(null);
        AbstractC5444k.m9025e(objArr);
        Object[] m9730x = m9730x(objArr, i9, i8, c2774a);
        AbstractC5444k.m9025e(m9730x);
        Object obj = c2774a.f9824a;
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f23092s = (Object[]) obj;
        this.f23093t = i8;
        if (m9730x[1] == null) {
            this.f23091r = (Object[]) m9730x[0];
            this.f23089p = i9 - 5;
        } else {
            this.f23091r = m9730x;
            this.f23089p = i9;
        }
    }

    /* renamed from: z */
    public final Object[] m9732z(Object[] objArr, int i8, int i9, Iterator it) {
        if (!it.hasNext()) {
            AbstractC5157r.m8583f0("invalid buffersIterator");
            throw null;
        }
        if (!(i9 >= 0)) {
            AbstractC5157r.m8583f0("negative shift");
            throw null;
        }
        if (i9 == 0) {
            return (Object[]) it.next();
        }
        Object[] m9725s = m9725s(objArr);
        int m6450b0 = AbstractC3489c.m6450b0(i8, i9);
        int i10 = i9 - 5;
        m9725s[m6450b0] = m9732z((Object[]) m9725s[m6450b0], i8, i10, it);
        while (true) {
            m6450b0++;
            if (m6450b0 >= 32 || !it.hasNext()) {
                break;
            }
            m9725s[m6450b0] = m9732z((Object[]) m9725s[m6450b0], 0, i10, it);
        }
        return m9725s;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int m9717M = m9717M();
        if (m9717M < 32) {
            Object[] m9725s = m9725s(this.f23092s);
            m9725s[m9717M] = obj;
            this.f23092s = m9725s;
            this.f23093t = mo2246a() + 1;
        } else {
            m9706B(this.f23091r, this.f23092s, m9728v(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int m9717M = m9717M();
        Iterator it = collection.iterator();
        if (32 - m9717M >= collection.size()) {
            Object[] m9725s = m9725s(this.f23092s);
            m9704k(m9725s, m9717M, it);
            this.f23092s = m9725s;
            this.f23093t = collection.size() + this.f23093t;
            return true;
        }
        int size = ((collection.size() + m9717M) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] m9725s2 = m9725s(this.f23092s);
        m9704k(m9725s2, m9717M, it);
        objArr[0] = m9725s2;
        for (int i8 = 1; i8 < size; i8++) {
            Object[] m9727u = m9727u();
            m9704k(m9727u, 0, it);
            objArr[i8] = m9727u;
        }
        this.f23091r = m9705A(this.f23091r, m9714J(), objArr);
        Object[] m9727u2 = m9727u();
        m9704k(m9727u2, 0, it);
        this.f23092s = m9727u2;
        this.f23093t = collection.size() + this.f23093t;
        return true;
    }
}
