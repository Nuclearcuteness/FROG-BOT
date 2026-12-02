package p384s;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: s.b */
/* loaded from: classes3.dex */
public final class C10822b implements Set {

    /* renamed from: m */
    public final /* synthetic */ C10825e f46038m;

    public C10822b(C10825e c10825e) {
        this.f46038m = c10825e;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f46038m.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f46038m.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f46038m.m17386j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        C10825e c10825e = this.f46038m;
        try {
            if (c10825e.f46025o == set.size()) {
                return c10825e.m17386j(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C10825e c10825e = this.f46038m;
        int i8 = 0;
        for (int i9 = c10825e.f46025o - 1; i9 >= 0; i9--) {
            Object m17372f = c10825e.m17372f(i9);
            i8 += m17372f == null ? 0 : m17372f.hashCode();
        }
        return i8;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f46038m.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C10821a(this.f46038m, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C10825e c10825e = this.f46038m;
        int m17370d = c10825e.m17370d(obj);
        if (m17370d < 0) {
            return false;
        }
        c10825e.m17373g(m17370d);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f46038m.m17387k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C10825e c10825e = this.f46038m;
        int i8 = c10825e.f46025o;
        for (int i9 = i8 - 1; i9 >= 0; i9--) {
            if (!collection.contains(c10825e.m17372f(i9))) {
                c10825e.m17373g(i9);
            }
        }
        return i8 != c10825e.f46025o;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f46038m.f46025o;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C10825e c10825e = this.f46038m;
        int i8 = c10825e.f46025o;
        Object[] objArr = new Object[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = c10825e.m17372f(i9);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C10825e c10825e = this.f46038m;
        int i8 = c10825e.f46025o;
        if (objArr.length < i8) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i8);
        }
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = c10825e.m17372f(i9);
        }
        if (objArr.length > i8) {
            objArr[i8] = null;
        }
        return objArr;
    }
}
