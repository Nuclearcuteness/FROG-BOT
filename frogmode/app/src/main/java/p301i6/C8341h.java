package p301i6;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: i6.h */
/* loaded from: classes3.dex */
public final class C8341h extends C8347k implements NavigableMap {

    /* renamed from: s */
    public final /* synthetic */ C8344i0 f35957s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8341h(C8344i0 c8344i0, NavigableMap navigableMap) {
        super(c8344i0, navigableMap);
        this.f35957s = c8344i0;
    }

    @Override // p301i6.C8347k
    /* renamed from: c */
    public final SortedSet mo13952c() {
        return new C8343i(this.f35957s, mo13954e());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry ceilingEntry = mo13954e().ceilingEntry(obj);
        if (ceilingEntry == null) {
            return null;
        }
        return m13951a(ceilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return mo13954e().ceilingKey(obj);
    }

    @Override // p301i6.C8347k
    /* renamed from: d */
    public final SortedSet keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return new C8341h(this.f35957s, mo13954e().descendingMap());
    }

    /* renamed from: f */
    public final C8314M m13955f(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        Collection mo13947e = this.f35957s.mo13947e();
        mo13947e.addAll((Collection) entry.getValue());
        it.remove();
        return new C8314M(entry.getKey(), Collections.unmodifiableList((List) mo13947e));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        Map.Entry firstEntry = mo13954e().firstEntry();
        if (firstEntry == null) {
            return null;
        }
        return m13951a(firstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        Map.Entry floorEntry = mo13954e().floorEntry(obj);
        if (floorEntry == null) {
            return null;
        }
        return m13951a(floorEntry);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return mo13954e().floorKey(obj);
    }

    @Override // p301i6.C8347k
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final NavigableMap mo13954e() {
        return (NavigableMap) ((SortedMap) this.f35951o);
    }

    @Override // p301i6.C8347k, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        Map.Entry higherEntry = mo13954e().higherEntry(obj);
        if (higherEntry == null) {
            return null;
        }
        return m13951a(higherEntry);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return mo13954e().higherKey(obj);
    }

    @Override // p301i6.C8347k, p301i6.C8337f, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        Map.Entry lastEntry = mo13954e().lastEntry();
        if (lastEntry == null) {
            return null;
        }
        return m13951a(lastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry lowerEntry = mo13954e().lowerEntry(obj);
        if (lowerEntry == null) {
            return null;
        }
        return m13951a(lowerEntry);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return mo13954e().lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return m13955f(((C8333d) entrySet()).iterator());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return m13955f(((C8333d) ((C8337f) descendingMap()).entrySet()).iterator());
    }

    @Override // p301i6.C8347k, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // p301i6.C8347k, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z8) {
        return new C8341h(this.f35957s, mo13954e().headMap(obj, z8));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z8, Object obj2, boolean z9) {
        return new C8341h(this.f35957s, mo13954e().subMap(obj, z8, obj2, z9));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z8) {
        return new C8341h(this.f35957s, mo13954e().tailMap(obj, z8));
    }
}
