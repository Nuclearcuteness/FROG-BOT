package p301i6;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import p304j$.lang.Iterable;
import p304j$.util.Collection;
import p304j$.util.Spliterator;
import p304j$.util.Spliterators;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;

/* renamed from: i6.L */
/* loaded from: classes.dex */
public abstract class AbstractC8313L extends AbstractCollection implements Serializable, Collection {

    /* renamed from: m */
    public static final Object[] f35897m = new Object[0];

    /* renamed from: a */
    public abstract AbstractC8318Q mo13910a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(java.util.Collection collection) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public abstract int mo13911b(int i8, Object[] objArr);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    @Override // java.lang.Iterable, p304j$.util.Collection, p304j$.lang.Iterable
    public final /* synthetic */ void forEach(Consumer consumer) {
        Iterable.CC.$default$forEach(this, consumer);
    }

    /* renamed from: h */
    public Object[] mo13912h() {
        return null;
    }

    /* renamed from: j */
    public int mo13913j() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: k */
    public int mo13914k() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public abstract boolean mo13915l();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC8303B0 iterator();

    @Override // java.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        p304j$.util.stream.Stream stream;
        stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
        return Stream.Wrapper.convert(stream);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(java.util.Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ boolean removeIf(Predicate predicate) {
        return Collection.CC.$default$removeIf(this, predicate);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(java.util.Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return Spliterator.Wrapper.convert(Spliterators.spliterator(this, 1296));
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

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ p304j$.util.stream.Stream parallelStream() {
        p304j$.util.stream.Stream stream;
        stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
        return stream;
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ p304j$.util.stream.Stream stream() {
        return Collection.CC.$default$stream(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f35897m);
    }

    @Override // java.util.Collection, java.lang.Iterable, p304j$.util.Collection, p304j$.util.List, p304j$.lang.Iterable
    public final p304j$.util.Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int size = size();
        if (objArr.length < size) {
            Object[] mo13912h = mo13912h();
            if (mo13912h != null) {
                return AbstractC8367u.m13980h(mo13914k(), mo13913j(), mo13912h, objArr);
            }
            objArr = AbstractC8367u.m13993v(size, objArr);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        mo13911b(0, objArr);
        return objArr;
    }
}
