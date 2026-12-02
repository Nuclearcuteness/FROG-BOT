package p301i6;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: i6.l */
/* loaded from: classes3.dex */
public class C8349l extends C8339g implements SortedSet {

    /* renamed from: o */
    public final /* synthetic */ C8344i0 f35966o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8349l(C8344i0 c8344i0, SortedMap sortedMap) {
        super(c8344i0, sortedMap);
        this.f35966o = c8344i0;
    }

    /* renamed from: a */
    public SortedMap mo13957a() {
        return (SortedMap) this.f35955m;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return mo13957a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return mo13957a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C8349l(this.f35966o, mo13957a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return mo13957a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C8349l(this.f35966o, mo13957a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C8349l(this.f35966o, mo13957a().tailMap(obj));
    }
}
