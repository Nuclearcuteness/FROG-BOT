package p205X7;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import p169T7.AbstractC4587d;
import p178U7.AbstractC4814i;
import p178U7.C4812g;
import p187V7.AbstractC5065q;
import p304j$.lang.Iterable;
import p304j$.util.Collection;
import p304j$.util.List;
import p304j$.util.Spliterator;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;

/* renamed from: X7.v */
/* loaded from: classes.dex */
public abstract class AbstractC5699v extends ArrayList implements List {
    /* renamed from: a */
    public AbstractC5065q mo9479a(int i8) {
        AbstractC5065q abstractC5065q = (AbstractC5065q) super.remove(i8);
        abstractC5065q.m8286H();
        return abstractC5065q;
    }

    /* renamed from: b */
    public abstract C5682e mo9480b();

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        mo9480b();
        super.clear();
    }

    @Override // java.util.ArrayList, java.lang.Iterable, p304j$.util.Collection, p304j$.lang.Iterable
    public final /* synthetic */ void forEach(Consumer consumer) {
        Iterable.CC.$default$forEach(this, consumer);
    }

    /* renamed from: h */
    public AbstractC5065q mo9481h(int i8, AbstractC5065q abstractC5065q) {
        AbstractC4587d.m7631I(abstractC5065q);
        AbstractC5065q abstractC5065q2 = (AbstractC5065q) super.set(i8, abstractC5065q);
        abstractC5065q2.m8288K(abstractC5065q);
        return abstractC5065q2;
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        p304j$.util.stream.Stream stream;
        stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
        return Stream.Wrapper.convert(stream);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = super.indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        mo9479a(indexOf);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection collection) {
        Iterator it = collection.iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            z8 |= remove(it.next());
        }
        return z8;
    }

    @Override // java.util.ArrayList, java.util.Collection, p304j$.util.Collection
    public final boolean removeIf(Predicate predicate) {
        Iterator<E> it = iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            if (predicate.test((AbstractC5065q) it.next())) {
                it.remove();
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.List, p304j$.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        for (int i8 = 0; i8 < size(); i8++) {
            mo9481h(i8, (AbstractC5065q) unaryOperator.apply((AbstractC5065q) get(i8)));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection collection) {
        Iterator<E> it = iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            if (!collection.contains((AbstractC5065q) it.next())) {
                it.remove();
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.ArrayList, java.util.List, p304j$.util.List
    public final /* synthetic */ void sort(Comparator comparator) {
        List.CC.$default$sort(this, comparator);
    }

    @Override // java.util.ArrayList, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(List.CC.$default$spliterator(this));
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

    @Override // java.util.AbstractCollection
    public final String toString() {
        return (String) Collection.EL.stream(this).map(new C4812g(4)).collect(AbstractC4814i.m7979l("\n"));
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ p304j$.util.stream.Stream parallelStream() {
        p304j$.util.stream.Stream stream;
        stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
        return stream;
    }

    @Override // java.util.ArrayList, java.util.Collection, java.lang.Iterable, java.util.List, p304j$.util.List, p304j$.util.Collection, p304j$.lang.Iterable
    public final /* synthetic */ p304j$.util.Spliterator spliterator() {
        return List.CC.$default$spliterator(this);
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ p304j$.util.stream.Stream stream() {
        return Collection.CC.$default$stream(this);
    }
}
