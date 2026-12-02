package p384s;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: s.d */
/* loaded from: classes3.dex */
public final class C10824d implements Collection {

    /* renamed from: m */
    public final /* synthetic */ C10825e f46043m;

    public C10824d(C10825e c10825e) {
        this.f46043m = c10825e;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f46043m.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f46043m.m17368a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f46043m.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C10821a(this.f46043m, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C10825e c10825e = this.f46043m;
        int m17368a = c10825e.m17368a(obj);
        if (m17368a < 0) {
            return false;
        }
        c10825e.m17373g(m17368a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C10825e c10825e = this.f46043m;
        int i8 = c10825e.f46025o;
        int i9 = 0;
        boolean z8 = false;
        while (i9 < i8) {
            if (collection.contains(c10825e.m17375i(i9))) {
                c10825e.m17373g(i9);
                i9--;
                i8--;
                z8 = true;
            }
            i9++;
        }
        return z8;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C10825e c10825e = this.f46043m;
        int i8 = c10825e.f46025o;
        int i9 = 0;
        boolean z8 = false;
        while (i9 < i8) {
            if (!collection.contains(c10825e.m17375i(i9))) {
                c10825e.m17373g(i9);
                i9--;
                i8--;
                z8 = true;
            }
            i9++;
        }
        return z8;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f46043m.f46025o;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C10825e c10825e = this.f46043m;
        int i8 = c10825e.f46025o;
        Object[] objArr = new Object[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = c10825e.m17375i(i9);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C10825e c10825e = this.f46043m;
        int i8 = c10825e.f46025o;
        if (objArr.length < i8) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i8);
        }
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = c10825e.m17375i(i9);
        }
        if (objArr.length > i8) {
            objArr[i8] = null;
        }
        return objArr;
    }
}
