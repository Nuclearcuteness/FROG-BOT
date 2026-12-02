package p062H0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import p059G6.C1323a;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p295i0.AbstractC7737p;
import p304j$.lang.Iterable;
import p304j$.util.Collection;
import p304j$.util.List;
import p304j$.util.Spliterator;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;

/* renamed from: H0.r */
/* loaded from: classes.dex */
public final class C1404r implements List, InterfaceC5668a, p304j$.util.List {

    /* renamed from: m */
    public final int f4912m;

    /* renamed from: n */
    public final int f4913n;

    /* renamed from: o */
    public final /* synthetic */ C1406s f4914o;

    public C1404r(C1406s c1406s, int i8, int i9) {
        this.f4914o = c1406s;
        this.f4912m = i8;
        this.f4913n = i9;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i8, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i8, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC7737p) && indexOf((AbstractC7737p) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC7737p) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable, p304j$.util.Collection, p304j$.lang.Iterable
    public final /* synthetic */ void forEach(Consumer consumer) {
        Iterable.CC.$default$forEach(this, consumer);
    }

    @Override // java.util.List
    public final Object get(int i8) {
        Object obj = this.f4914o.f4915m[i8 + this.f4912m];
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC7737p) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC7737p)) {
            return -1;
        }
        AbstractC7737p abstractC7737p = (AbstractC7737p) obj;
        int i8 = this.f4912m;
        int i9 = this.f4913n;
        if (i8 <= i9) {
            int i10 = i8;
            while (!AbstractC5444k.m9023c(this.f4914o.f4915m[i10], abstractC7737p)) {
                if (i10 != i9) {
                    i10++;
                }
            }
            return i10 - i8;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i8 = this.f4912m;
        return new C1323a(this.f4914o, i8, i8, this.f4913n);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC7737p)) {
            return -1;
        }
        AbstractC7737p abstractC7737p = (AbstractC7737p) obj;
        int i8 = this.f4913n;
        int i9 = this.f4912m;
        if (i9 <= i8) {
            while (!AbstractC5444k.m9023c(this.f4914o.f4915m[i8], abstractC7737p)) {
                if (i8 != i9) {
                    i8--;
                }
            }
            return i8 - i9;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int i8 = this.f4912m;
        return new C1323a(this.f4914o, i8, i8, this.f4913n);
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        p304j$.util.stream.Stream stream;
        stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
        return Stream.Wrapper.convert(stream);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i8) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ boolean removeIf(Predicate predicate) {
        return Collection.CC.$default$removeIf(this, predicate);
    }

    @Override // java.util.List, p304j$.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i8, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f4913n - this.f4912m;
    }

    @Override // java.util.List, p304j$.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(List.CC.$default$spliterator(this));
    }

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream stream() {
        return Stream.Wrapper.convert(Collection.CC.$default$stream(this));
    }

    @Override // java.util.List
    public final java.util.List subList(int i8, int i9) {
        int i10 = this.f4912m;
        return new C1404r(this.f4914o, i8 + i10, i10 + i9);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC5443j.m9019a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i8) {
        int i9 = this.f4912m;
        int i10 = this.f4913n;
        return new C1323a(this.f4914o, i8 + i9, i9, i10);
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ p304j$.util.stream.Stream parallelStream() {
        p304j$.util.stream.Stream stream;
        stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
        return stream;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable, p304j$.util.List, p304j$.util.Collection, p304j$.lang.Iterable
    public final /* synthetic */ p304j$.util.Spliterator spliterator() {
        return List.CC.$default$spliterator(this);
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ p304j$.util.stream.Stream stream() {
        return Collection.CC.$default$stream(this);
    }

    @Override // java.util.Collection, p304j$.util.Collection
    public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
        Object[] array;
        array = toArray((Object[]) intFunction.apply(0));
        return array;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC5443j.m9020b(this, objArr);
    }
}
