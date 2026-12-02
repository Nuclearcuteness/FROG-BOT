package p301i6;

import java.util.List;
import java.util.ListIterator;

/* renamed from: i6.m */
/* loaded from: classes3.dex */
public final class C8351m extends C8335e implements ListIterator {

    /* renamed from: q */
    public final /* synthetic */ C8353n f35967q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8351m(C8353n c8353n) {
        super(c8353n);
        this.f35967q = c8353n;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C8353n c8353n = this.f35967q;
        boolean isEmpty = c8353n.isEmpty();
        m13961b().add(obj);
        c8353n.f35979r.f35930q++;
        if (isEmpty) {
            c8353n.m13962a();
        }
    }

    /* renamed from: b */
    public final ListIterator m13961b() {
        m13950a();
        return (ListIterator) this.f35944n;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m13961b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m13961b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return m13961b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m13961b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m13961b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8351m(C8353n c8353n, int i8) {
        super(c8353n, ((List) c8353n.f35975n).listIterator(i8));
        this.f35967q = c8353n;
    }
}
