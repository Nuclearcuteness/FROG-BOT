package p304j$.util;

import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.a */
/* loaded from: classes2.dex */
public final class C8531a implements Spliterator {

    /* renamed from: a */
    public final List f36433a;

    /* renamed from: b */
    public int f36434b;

    /* renamed from: c */
    public int f36435c;

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C8531a(List list) {
        this.f36433a = list;
        this.f36434b = 0;
        this.f36435c = -1;
    }

    public C8531a(C8531a c8531a, int i8, int i9) {
        this.f36433a = c8531a.f36433a;
        this.f36434b = i8;
        this.f36435c = i9;
    }

    /* renamed from: a */
    public final int m14412a() {
        int i8 = this.f36435c;
        if (i8 >= 0) {
            return i8;
        }
        int size = this.f36433a.size();
        this.f36435c = size;
        return size;
    }

    @Override // p304j$.util.Spliterator
    public final Spliterator trySplit() {
        int m14412a = m14412a();
        int i8 = this.f36434b;
        int i9 = (m14412a + i8) >>> 1;
        if (i8 >= i9) {
            return null;
        }
        this.f36434b = i9;
        return new C8531a(this, i8, i9);
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int m14412a = m14412a();
        int i8 = this.f36434b;
        if (i8 >= m14412a) {
            return false;
        }
        this.f36434b = i8 + 1;
        try {
            consumer.accept(this.f36433a.get(i8));
            return true;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        int m14412a = m14412a();
        this.f36434b = m14412a;
        for (int i8 = this.f36434b; i8 < m14412a; i8++) {
            try {
                consumer.accept(this.f36433a.get(i8));
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return m14412a() - this.f36434b;
    }
}
