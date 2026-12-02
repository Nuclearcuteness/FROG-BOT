package p304j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8515J;

/* renamed from: j$.util.concurrent.x */
/* loaded from: classes2.dex */
public final class C8560x implements InterfaceC8515J {

    /* renamed from: a */
    public long f36523a;

    /* renamed from: b */
    public final long f36524b;

    /* renamed from: c */
    public final long f36525c;

    /* renamed from: d */
    public final long f36526d;

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14051l(this, consumer);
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
        return AbstractC8385a.m14018D(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C8560x(long j8, long j9, long j10, long j11) {
        this.f36523a = j8;
        this.f36524b = j9;
        this.f36525c = j10;
        this.f36526d = j11;
    }

    @Override // p304j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C8560x trySplit() {
        long j8 = this.f36523a;
        long j9 = (this.f36524b + j8) >>> 1;
        if (j9 <= j8) {
            return null;
        }
        this.f36523a = j9;
        return new C8560x(j8, j9, this.f36525c, this.f36526d);
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36524b - this.f36523a;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j8 = this.f36523a;
        if (j8 >= this.f36524b) {
            return false;
        }
        longConsumer.accept(ThreadLocalRandom.current().m14434c(this.f36525c, this.f36526d));
        this.f36523a = j8 + 1;
        return true;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j8 = this.f36523a;
        long j9 = this.f36524b;
        if (j8 < j9) {
            this.f36523a = j9;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                longConsumer.accept(current.m14434c(this.f36525c, this.f36526d));
                j8++;
            } while (j8 < j9);
        }
    }
}
