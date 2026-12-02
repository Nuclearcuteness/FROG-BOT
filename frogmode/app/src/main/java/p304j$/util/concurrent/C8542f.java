package p304j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.concurrent.f */
/* loaded from: classes2.dex */
public final class C8542f extends C8551o implements Spliterator {

    /* renamed from: i */
    public final ConcurrentHashMap f36477i;

    /* renamed from: j */
    public long f36478j;

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return 4353;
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

    public C8542f(C8547k[] c8547kArr, int i8, int i9, int i10, long j8, ConcurrentHashMap concurrentHashMap) {
        super(c8547kArr, i8, i9, i10);
        this.f36477i = concurrentHashMap;
        this.f36478j = j8;
    }

    @Override // p304j$.util.Spliterator
    public final Spliterator trySplit() {
        int i8 = this.f36499f;
        int i9 = this.f36500g;
        int i10 = (i8 + i9) >>> 1;
        if (i10 <= i8) {
            return null;
        }
        C8547k[] c8547kArr = this.f36494a;
        this.f36500g = i10;
        long j8 = this.f36478j >>> 1;
        this.f36478j = j8;
        return new C8542f(c8547kArr, this.f36501h, i10, i9, j8, this.f36477i);
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        while (true) {
            C8547k m14437a = m14437a();
            if (m14437a == null) {
                return;
            } else {
                consumer.m14499q(new C8546j(m14437a.f36487b, m14437a.f36488c, this.f36477i));
            }
        }
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        C8547k m14437a = m14437a();
        if (m14437a == null) {
            return false;
        }
        consumer.m14499q(new C8546j(m14437a.f36487b, m14437a.f36488c, this.f36477i));
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36478j;
    }
}
