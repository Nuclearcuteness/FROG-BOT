package p062H0;

import java.util.Arrays;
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
import p050F6.AbstractC1148q;
import p059G6.C1323a;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p222a.AbstractC5852a;
import p295i0.AbstractC7737p;
import p300i5.AbstractC7972S3;
import p304j$.lang.Iterable;
import p304j$.util.Collection;
import p304j$.util.List;
import p304j$.util.Spliterator;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;

/* renamed from: H0.s */
/* loaded from: classes.dex */
public final class C1406s implements List, InterfaceC5668a, p304j$.util.List {

    /* renamed from: p */
    public int f4918p;

    /* renamed from: m */
    public Object[] f4915m = new Object[16];

    /* renamed from: n */
    public long[] f4916n = new long[16];

    /* renamed from: o */
    public int f4917o = -1;

    /* renamed from: q */
    public boolean f4919q = true;

    /* renamed from: a */
    public final long m3096a() {
        long m13592g = AbstractC7972S3.m13592g(Float.POSITIVE_INFINITY, false);
        int i8 = this.f4917o + 1;
        int m2344g0 = AbstractC1148q.m2344g0(this);
        if (i8 <= m2344g0) {
            while (true) {
                long j8 = this.f4916n[i8];
                if (AbstractC5852a.m9682u(j8, m13592g) < 0) {
                    m13592g = j8;
                }
                if ((AbstractC5852a.m9638A(m13592g) < 0.0f && AbstractC5852a.m9645H(m13592g)) || i8 == m2344g0) {
                    break;
                }
                i8++;
            }
        }
        return m13592g;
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
        this.f4917o = -1;
        m3098j();
        this.f4919q = true;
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
        Object obj = this.f4915m[i8];
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC7737p) obj;
    }

    /* renamed from: h */
    public final void m3097h(AbstractC7737p abstractC7737p, float f8, boolean z8, InterfaceC5040a interfaceC5040a) {
        int i8 = this.f4917o;
        int i9 = i8 + 1;
        this.f4917o = i9;
        Object[] objArr = this.f4915m;
        if (i9 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] copyOf = Arrays.copyOf(objArr, length);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f4915m = copyOf;
            long[] copyOf2 = Arrays.copyOf(this.f4916n, length);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f4916n = copyOf2;
        }
        Object[] objArr2 = this.f4915m;
        int i10 = this.f4917o;
        objArr2[i10] = abstractC7737p;
        this.f4916n[i10] = AbstractC7972S3.m13592g(f8, z8);
        m3098j();
        interfaceC5040a.mo15a();
        this.f4917o = i8;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC7737p)) {
            return -1;
        }
        AbstractC7737p abstractC7737p = (AbstractC7737p) obj;
        int m2344g0 = AbstractC1148q.m2344g0(this);
        if (m2344g0 >= 0) {
            int i8 = 0;
            while (!AbstractC5444k.m9023c(this.f4915m[i8], abstractC7737p)) {
                if (i8 != m2344g0) {
                    i8++;
                }
            }
            return i8;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f4918p == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1323a(this, 0, 7);
    }

    /* renamed from: j */
    public final void m3098j() {
        int i8 = this.f4917o + 1;
        int m2344g0 = AbstractC1148q.m2344g0(this);
        if (i8 <= m2344g0) {
            while (true) {
                this.f4915m[i8] = null;
                if (i8 == m2344g0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.f4918p = this.f4917o + 1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC7737p)) {
            return -1;
        }
        AbstractC7737p abstractC7737p = (AbstractC7737p) obj;
        for (int m2344g0 = AbstractC1148q.m2344g0(this); -1 < m2344g0; m2344g0--) {
            if (AbstractC5444k.m9023c(this.f4915m[m2344g0], abstractC7737p)) {
                return m2344g0;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C1323a(this, 0, 7);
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
        return this.f4918p;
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
        return new C1404r(this, i8, i9);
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
        return new C1323a(this, i8, 6);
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
