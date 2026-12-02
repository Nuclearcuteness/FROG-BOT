package p301i6;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: i6.k */
/* loaded from: classes3.dex */
public class C8347k extends C8337f implements SortedMap {

    /* renamed from: q */
    public SortedSet f35961q;

    /* renamed from: r */
    public final /* synthetic */ C8344i0 f35962r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8347k(C8344i0 c8344i0, SortedMap sortedMap) {
        super(c8344i0, sortedMap);
        this.f35962r = c8344i0;
    }

    /* renamed from: c */
    public SortedSet mo13952c() {
        return new C8349l(this.f35962r, mo13954e());
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return mo13954e().comparator();
    }

    @Override // p301i6.C8337f, java.util.AbstractMap, java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f35961q;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet mo13952c = mo13952c();
        this.f35961q = mo13952c;
        return mo13952c;
    }

    /* renamed from: e */
    public SortedMap mo13954e() {
        return (SortedMap) this.f35951o;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return mo13954e().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C8347k(this.f35962r, mo13954e().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return mo13954e().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C8347k(this.f35962r, mo13954e().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C8347k(this.f35962r, mo13954e().tailMap(obj));
    }
}
