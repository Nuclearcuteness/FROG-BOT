package p384s;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5669b;
import p204X6.InterfaceC5673f;
import p392t.AbstractC10901a;

/* renamed from: s.f */
/* loaded from: classes.dex */
public final class C10826f implements Collection, Set, InterfaceC5669b, InterfaceC5673f {

    /* renamed from: m */
    public int[] f46047m = AbstractC10901a.f46490a;

    /* renamed from: n */
    public Object[] f46048n = AbstractC10901a.f46492c;

    /* renamed from: o */
    public int f46049o;

    public C10826f(int i8) {
        if (i8 > 0) {
            AbstractC10819J.m17384b(this, i8);
        }
    }

    /* renamed from: a */
    public final Object m17388a(int i8) {
        int i9 = this.f46049o;
        Object[] objArr = this.f46048n;
        Object obj = objArr[i8];
        if (i9 <= 1) {
            clear();
            return obj;
        }
        int i10 = i9 - 1;
        int[] iArr = this.f46047m;
        if (iArr.length <= 8 || i9 >= iArr.length / 3) {
            if (i8 < i10) {
                int i11 = i8 + 1;
                AbstractC1145n.m2265Y(i8, i11, i9, iArr, iArr);
                Object[] objArr2 = this.f46048n;
                AbstractC1145n.m2266Z(i8, i11, i9, objArr2, objArr2);
            }
            this.f46048n[i10] = null;
        } else {
            AbstractC10819J.m17384b(this, i9 > 8 ? i9 + (i9 >> 1) : 8);
            if (i8 > 0) {
                AbstractC1145n.m2268b0(0, i8, 6, iArr, this.f46047m);
                AbstractC1145n.m2269c0(0, i8, 6, objArr, this.f46048n);
            }
            if (i8 < i10) {
                int i12 = i8 + 1;
                AbstractC1145n.m2265Y(i8, i12, i9, iArr, this.f46047m);
                AbstractC1145n.m2266Z(i8, i12, i9, objArr, this.f46048n);
            }
        }
        if (i9 != this.f46049o) {
            throw new ConcurrentModificationException();
        }
        this.f46049o = i10;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i8;
        int m17385c;
        int i9 = this.f46049o;
        if (obj == null) {
            m17385c = AbstractC10819J.m17385c(this, null, 0);
            i8 = 0;
        } else {
            int hashCode = obj.hashCode();
            i8 = hashCode;
            m17385c = AbstractC10819J.m17385c(this, obj, hashCode);
        }
        if (m17385c >= 0) {
            return false;
        }
        int i10 = ~m17385c;
        int[] iArr = this.f46047m;
        if (i9 >= iArr.length) {
            int i11 = 8;
            if (i9 >= 8) {
                i11 = (i9 >> 1) + i9;
            } else if (i9 < 4) {
                i11 = 4;
            }
            Object[] objArr = this.f46048n;
            AbstractC10819J.m17384b(this, i11);
            if (i9 != this.f46049o) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f46047m;
            if (iArr2.length != 0) {
                AbstractC1145n.m2268b0(0, iArr.length, 6, iArr, iArr2);
                AbstractC1145n.m2269c0(0, objArr.length, 6, objArr, this.f46048n);
            }
        }
        if (i10 < i9) {
            int[] iArr3 = this.f46047m;
            int i12 = i10 + 1;
            AbstractC1145n.m2265Y(i12, i10, i9, iArr3, iArr3);
            Object[] objArr2 = this.f46048n;
            AbstractC1145n.m2266Z(i12, i10, i9, objArr2, objArr2);
        }
        int i13 = this.f46049o;
        if (i9 == i13) {
            int[] iArr4 = this.f46047m;
            if (i10 < iArr4.length) {
                iArr4[i10] = i8;
                this.f46048n[i10] = obj;
                this.f46049o = i13 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        int size = collection.size() + this.f46049o;
        int i8 = this.f46049o;
        int[] iArr = this.f46047m;
        boolean z8 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f46048n;
            AbstractC10819J.m17384b(this, size);
            int i9 = this.f46049o;
            if (i9 > 0) {
                AbstractC1145n.m2268b0(0, i9, 6, iArr, this.f46047m);
                AbstractC1145n.m2269c0(0, this.f46049o, 6, objArr, this.f46048n);
            }
        }
        if (this.f46049o != i8) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z8 |= add(it.next());
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f46049o != 0) {
            this.f46047m = AbstractC10901a.f46490a;
            this.f46048n = AbstractC10901a.f46492c;
            this.f46049o = 0;
        }
        if (this.f46049o != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC10819J.m17385c(this, null, 0) : AbstractC10819J.m17385c(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f46049o != ((Set) obj).size()) {
            return false;
        }
        try {
            int i8 = this.f46049o;
            for (int i9 = 0; i9 < i8; i9++) {
                if (!((Set) obj).contains(this.f46048n[i9])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f46047m;
        int i8 = this.f46049o;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            i9 += iArr[i10];
        }
        return i9;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f46049o <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C10821a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int m17385c = obj == null ? AbstractC10819J.m17385c(this, null, 0) : AbstractC10819J.m17385c(this, obj, obj.hashCode());
        if (m17385c < 0) {
            return false;
        }
        m17388a(m17385c);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        Iterator it = collection.iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            z8 |= remove(it.next());
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        boolean z8 = false;
        for (int i8 = this.f46049o - 1; -1 < i8; i8--) {
            if (!AbstractC1147p.m2294F0(collection, this.f46048n[i8])) {
                m17388a(i8);
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f46049o;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC1145n.m2272f0(this.f46048n, 0, this.f46049o);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f46049o * 14);
        sb.append('{');
        int i8 = this.f46049o;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            Object obj = this.f46048n[i9];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "array");
        Object[] m17401b = AbstractC10834n.m17401b(this.f46049o, objArr);
        AbstractC1145n.m2266Z(0, 0, this.f46049o, this.f46048n, m17401b);
        return m17401b;
    }
}
