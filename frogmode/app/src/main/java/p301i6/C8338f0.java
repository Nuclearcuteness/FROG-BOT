package p301i6;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;
import p292h6.InterfaceC7618d;

/* renamed from: i6.f0 */
/* loaded from: classes3.dex */
public final class C8338f0 extends AbstractSequentialList implements Serializable {

    /* renamed from: m */
    public final AbstractCollection f35953m;

    /* renamed from: n */
    public final InterfaceC7618d f35954n;

    /* JADX WARN: Multi-variable type inference failed */
    public C8338f0(InterfaceC7618d interfaceC7618d, List list) {
        list.getClass();
        this.f35953m = (AbstractCollection) list;
        this.f35954n = interfaceC7618d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f35953m.isEmpty();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i8) {
        return new C8334d0(this, this.f35953m.listIterator(i8), 1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractList
    public final void removeRange(int i8, int i9) {
        this.f35953m.subList(i8, i9).clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35953m.size();
    }
}
