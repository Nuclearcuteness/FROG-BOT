package p304j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.T */
/* loaded from: classes2.dex */
public final class C8524T implements Spliterator {

    /* renamed from: a */
    public final Object[] f36421a;

    /* renamed from: b */
    public int f36422b;

    /* renamed from: c */
    public final int f36423c;

    /* renamed from: d */
    public final int f36424d;

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    public C8524T(Object[] objArr, int i8, int i9, int i10) {
        this.f36421a = objArr;
        this.f36422b = i8;
        this.f36423c = i9;
        this.f36424d = i10 | 16448;
    }

    @Override // p304j$.util.Spliterator
    public final Spliterator trySplit() {
        int i8 = this.f36422b;
        int i9 = (this.f36423c + i8) >>> 1;
        if (i8 >= i9) {
            return null;
        }
        this.f36422b = i9;
        return new C8524T(this.f36421a, i8, i9, this.f36424d);
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int i8;
        consumer.getClass();
        Object[] objArr = this.f36421a;
        int length = objArr.length;
        int i9 = this.f36423c;
        if (length < i9 || (i8 = this.f36422b) < 0) {
            return;
        }
        this.f36422b = i9;
        if (i8 < i9) {
            do {
                consumer.m14499q(objArr[i8]);
                i8++;
            } while (i8 < i9);
        }
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int i8 = this.f36422b;
        if (i8 < 0 || i8 >= this.f36423c) {
            return false;
        }
        this.f36422b = i8 + 1;
        consumer.m14499q(this.f36421a[i8]);
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36423c - this.f36422b;
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return this.f36424d;
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC8385a.m14056q(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
