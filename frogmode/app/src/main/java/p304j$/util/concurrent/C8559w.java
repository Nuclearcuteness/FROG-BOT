package p304j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8512G;

/* renamed from: j$.util.concurrent.w */
/* loaded from: classes2.dex */
public final class C8559w implements InterfaceC8512G {

    /* renamed from: a */
    public long f36519a;

    /* renamed from: b */
    public final long f36520b;

    /* renamed from: c */
    public final int f36521c;

    /* renamed from: d */
    public final int f36522d;

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14050k(this, consumer);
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
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14017C(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C8559w(long j8, long j9, int i8, int i9) {
        this.f36519a = j8;
        this.f36520b = j9;
        this.f36521c = i8;
        this.f36522d = i9;
    }

    @Override // p304j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C8559w trySplit() {
        long j8 = this.f36519a;
        long j9 = (this.f36520b + j8) >>> 1;
        if (j9 <= j8) {
            return null;
        }
        this.f36519a = j9;
        return new C8559w(j8, j9, this.f36521c, this.f36522d);
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36520b - this.f36519a;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j8 = this.f36519a;
        if (j8 >= this.f36520b) {
            return false;
        }
        intConsumer.accept(ThreadLocalRandom.current().m14433b(this.f36521c, this.f36522d));
        this.f36519a = j8 + 1;
        return true;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j8 = this.f36519a;
        long j9 = this.f36520b;
        if (j8 < j9) {
            this.f36519a = j9;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                intConsumer.accept(current.m14433b(this.f36521c, this.f36522d));
                j8++;
            } while (j8 < j9);
        }
    }
}
