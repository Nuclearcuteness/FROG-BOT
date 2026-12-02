package p304j$.util.concurrent;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import p304j$.util.Collection;
import p304j$.util.Spliterator;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;

/* renamed from: j$.util.concurrent.r */
/* loaded from: classes2.dex */
public final class C8554r extends AbstractC8538b implements Collection {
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

    @Override // java.util.Collection, java.lang.Iterable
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

    @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f36476a.containsValue(obj);
    }

    @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        AbstractC8537a abstractC8537a;
        if (obj == null) {
            return false;
        }
        Object it = iterator();
        do {
            abstractC8537a = (AbstractC8537a) it;
            if (!abstractC8537a.hasNext()) {
                return false;
            }
        } while (!obj.equals(((C8544h) it).next()));
        abstractC8537a.remove();
        return true;
    }

    @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f36476a;
        C8547k[] c8547kArr = concurrentHashMap.f36460a;
        int length = c8547kArr == null ? 0 : c8547kArr.length;
        return new C8544h(c8547kArr, length, length, concurrentHashMap, 1);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection
    public final boolean removeAll(java.util.Collection collection) {
        collection.getClass();
        Object it = iterator();
        boolean z8 = false;
        while (true) {
            AbstractC8537a abstractC8537a = (AbstractC8537a) it;
            if (!abstractC8537a.hasNext()) {
                return z8;
            }
            if (collection.contains(((C8544h) it).next())) {
                abstractC8537a.remove();
                z8 = true;
            }
        }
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
                if (predicate.test(obj2) && concurrentHashMap.m14424g(obj, null, obj2) != null) {
                    z8 = true;
                }
            }
        }
        return z8;
    }

    @Override // java.util.Collection, java.lang.Iterable, p304j$.util.Collection, p304j$.util.List, p304j$.lang.Iterable
    public final p304j$.util.Spliterator spliterator() {
        ConcurrentHashMap concurrentHashMap = this.f36476a;
        long m14425j = concurrentHashMap.m14425j();
        C8547k[] c8547kArr = concurrentHashMap.f36460a;
        int length = c8547kArr == null ? 0 : c8547kArr.length;
        return new C8545i(c8547kArr, length, 0, length, m14425j < 0 ? 0L : m14425j, 1);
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
                consumer.m14499q(m14437a.f36488c);
            }
        }
    }
}
