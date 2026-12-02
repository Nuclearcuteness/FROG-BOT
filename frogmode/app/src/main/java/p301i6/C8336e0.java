package p301i6;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p292h6.InterfaceC7618d;

/* renamed from: i6.e0 */
/* loaded from: classes3.dex */
public final class C8336e0 extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: m */
    public final AbstractCollection f35947m;

    /* renamed from: n */
    public final InterfaceC7618d f35948n;

    /* JADX WARN: Multi-variable type inference failed */
    public C8336e0(InterfaceC7618d interfaceC7618d, List list) {
        list.getClass();
        this.f35947m = (AbstractCollection) list;
        this.f35948n = interfaceC7618d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        return this.f35948n.apply(this.f35947m.get(i8));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f35947m.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i8) {
        return new C8334d0(this, this.f35947m.listIterator(i8), 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i8) {
        return this.f35948n.apply(this.f35947m.remove(i8));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractList
    public final void removeRange(int i8, int i9) {
        this.f35947m.subList(i8, i9).clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35947m.size();
    }
}
