package p301i6;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: i6.i */
/* loaded from: classes3.dex */
public final class C8343i extends C8349l implements NavigableSet {

    /* renamed from: p */
    public final /* synthetic */ C8344i0 f35959p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8343i(C8344i0 c8344i0, NavigableMap navigableMap) {
        super(c8344i0, navigableMap);
        this.f35959p = c8344i0;
    }

    @Override // p301i6.C8349l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final NavigableMap mo13957a() {
        return (NavigableMap) ((SortedMap) this.f35955m);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return mo13957a().ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((C8339g) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new C8343i(this.f35959p, mo13957a().descendingMap());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return mo13957a().floorKey(obj);
    }

    @Override // p301i6.C8349l, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return mo13957a().higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return mo13957a().lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        C8335e c8335e = (C8335e) iterator();
        if (!c8335e.hasNext()) {
            return null;
        }
        Object next = c8335e.next();
        c8335e.remove();
        return next;
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        Iterator descendingIterator = descendingIterator();
        if (!descendingIterator.hasNext()) {
            return null;
        }
        Object next = descendingIterator.next();
        descendingIterator.remove();
        return next;
    }

    @Override // p301i6.C8349l, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // p301i6.C8349l, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z8) {
        return new C8343i(this.f35959p, mo13957a().headMap(obj, z8));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z8, Object obj2, boolean z9) {
        return new C8343i(this.f35959p, mo13957a().subMap(obj, z8, obj2, z9));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z8) {
        return new C8343i(this.f35959p, mo13957a().tailMap(obj, z8));
    }
}
