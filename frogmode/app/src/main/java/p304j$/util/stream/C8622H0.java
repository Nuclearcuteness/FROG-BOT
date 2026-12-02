package p304j$.util.stream;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import p304j$.util.Collection;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.H0 */
/* loaded from: classes2.dex */
public final class C8622H0 implements InterfaceC8602D0 {

    /* renamed from: a */
    public final Collection f36637a;

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14662w(this, j8, j9, intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: r */
    public final /* synthetic */ int mo14493r() {
        return 0;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final InterfaceC8602D0 mo14483b(int i8) {
        throw new IndexOutOfBoundsException();
    }

    public C8622H0(Collection collection) {
        this.f36637a = collection;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final Spliterator spliterator() {
        return Collection.EL.stream(this.f36637a).spliterator();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final void mo14491j(Object[] objArr, int i8) {
        Iterator it = this.f36637a.iterator();
        while (it.hasNext()) {
            objArr[i8] = it.next();
            i8++;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: p */
    public final Object[] mo14492p(IntFunction intFunction) {
        java.util.Collection collection = this.f36637a;
        return collection.toArray((Object[]) intFunction.apply(collection.size()));
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final long count() {
        return this.f36637a.size();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final void forEach(Consumer consumer) {
        Collection.EL.m14400a(this.f36637a, consumer);
    }

    public final String toString() {
        java.util.Collection collection = this.f36637a;
        return String.format("CollectionNode[%d][%s]", Integer.valueOf(collection.size()), collection);
    }
}
