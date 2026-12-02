package p304j$.util.concurrent;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import p304j$.util.Collection;
import p304j$.util.Spliterator;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;

/* renamed from: j$.util.concurrent.e */
/* loaded from: classes2.dex */
public final class C8541e extends AbstractC8538b implements Set, p304j$.util.Set {
    private static final long serialVersionUID = 2249069246763182397L;

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        Stream stream;
        stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
        return stream;
    }

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream parallelStream() {
        Stream stream;
        stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
        return Stream.Wrapper.convert(stream);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ Stream stream() {
        return Collection.CC.$default$stream(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream stream() {
        return Stream.Wrapper.convert(Collection.CC.$default$stream(this));
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
        Object[] array;
        array = toArray((Object[]) intFunction.apply(0));
        return array;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        return this.f36476a.m14423f(entry.getKey(), entry.getValue(), false) == null;
    }

    @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        Object obj2;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = this.f36476a.get(key)) == null || (value = entry.getValue()) == null) {
            return false;
        }
        return value == obj2 || value.equals(obj2);
    }

    @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (value = entry.getValue()) != null && this.f36476a.remove(key, value);
    }

    @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f36476a;
        C8547k[] c8547kArr = concurrentHashMap.f36460a;
        int length = c8547kArr == null ? 0 : c8547kArr.length;
        return new C8540d(c8547kArr, length, length, concurrentHashMap);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(java.util.Collection collection) {
        Iterator it = collection.iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (this.f36476a.m14423f(entry.getKey(), entry.getValue(), false) == null) {
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final boolean removeIf(Predicate predicate) {
        ConcurrentHashMap concurrentHashMap = this.f36476a;
        predicate.getClass();
        C8547k[] c8547kArr = concurrentHashMap.f36460a;
        boolean z8 = false;
        if (c8547kArr != null) {
            C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
            while (true) {
                C8547k m14437a = c8551o.m14437a();
                if (m14437a == null) {
                    break;
                }
                Object obj = m14437a.f36487b;
                Object obj2 = m14437a.f36488c;
                if (predicate.test(new AbstractMap.SimpleImmutableEntry(obj, obj2)) && concurrentHashMap.m14424g(obj, null, obj2) != null) {
                    z8 = true;
                }
            }
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        C8547k[] c8547kArr = this.f36476a.f36460a;
        int i8 = 0;
        if (c8547kArr != null) {
            C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
            while (true) {
                C8547k m14437a = c8551o.m14437a();
                if (m14437a == null) {
                    break;
                }
                i8 += m14437a.hashCode();
            }
        }
        return i8;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (set != this) {
            return containsAll(set) && set.containsAll(this);
        }
        return true;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set, p304j$.util.Collection, p304j$.util.List, p304j$.lang.Iterable
    public final p304j$.util.Spliterator spliterator() {
        ConcurrentHashMap concurrentHashMap = this.f36476a;
        long m14425j = concurrentHashMap.m14425j();
        C8547k[] c8547kArr = concurrentHashMap.f36460a;
        int length = c8547kArr == null ? 0 : c8547kArr.length;
        return new C8542f(c8547kArr, length, 0, length, m14425j >= 0 ? m14425j : 0L, concurrentHashMap);
    }

    @Override // java.lang.Iterable, p304j$.util.Collection, p304j$.lang.Iterable
    public final void forEach(Consumer consumer) {
        consumer.getClass();
        C8547k[] c8547kArr = this.f36476a.f36460a;
        if (c8547kArr == null) {
            return;
        }
        C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
        while (true) {
            C8547k m14437a = c8551o.m14437a();
            if (m14437a == null) {
                return;
            } else {
                consumer.m14499q(new C8546j(m14437a.f36487b, m14437a.f36488c, this.f36476a));
            }
        }
    }
}
