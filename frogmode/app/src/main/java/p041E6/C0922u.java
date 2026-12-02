package p041E6;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: E6.u */
/* loaded from: classes.dex */
public final class C0922u implements Collection, InterfaceC5668a {

    /* renamed from: m */
    public final int[] f3287m;

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof C0921t)) {
            return false;
        }
        return AbstractC1145n.m2261U(this.f3287m, ((C0921t) obj).f3286m);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof C0921t)) {
                return false;
            }
            if (!AbstractC1145n.m2261U(this.f3287m, ((C0921t) obj).f3286m)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof C0922u) {
            return AbstractC5444k.m9023c(this.f3287m, ((C0922u) obj).f3287m);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f3287m);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f3287m.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0919r(1, this.f3287m);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f3287m.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC5443j.m9019a(this);
    }

    public final String toString() {
        return "UIntArray(storage=" + Arrays.toString(this.f3287m) + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "array");
        return AbstractC5443j.m9020b(this, objArr);
    }
}
