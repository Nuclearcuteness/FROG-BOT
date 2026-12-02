package p301i6;

import java.util.AbstractList;
import java.util.ListIterator;

/* renamed from: i6.d0 */
/* loaded from: classes3.dex */
public final class C8334d0 extends AbstractC8301A0 implements ListIterator {

    /* renamed from: n */
    public final /* synthetic */ int f35941n;

    /* renamed from: o */
    public final /* synthetic */ AbstractList f35942o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8334d0(AbstractList abstractList, ListIterator listIterator, int i8) {
        super(listIterator);
        this.f35941n = i8;
        this.f35942o = abstractList;
    }

    @Override // p301i6.AbstractC8301A0
    /* renamed from: a */
    public final Object mo13895a(Object obj) {
        switch (this.f35941n) {
            case 0:
                return ((C8336e0) this.f35942o).f35948n.apply(obj);
            default:
                return ((C8338f0) this.f35942o).f35954n.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f35885m).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f35885m).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo13895a(((ListIterator) this.f35885m).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f35885m).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
