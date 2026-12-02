package p304j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;

/* renamed from: j$.util.concurrent.v */
/* loaded from: classes2.dex */
public final class C8558v implements InterfaceC8509D {

    /* renamed from: a */
    public long f36515a;

    /* renamed from: b */
    public final long f36516b;

    /* renamed from: c */
    public final double f36517c;

    /* renamed from: d */
    public final double f36518d;

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14049j(this, consumer);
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
        return AbstractC8385a.m14016B(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C8558v(long j8, long j9, double d8, double d9) {
        this.f36515a = j8;
        this.f36516b = j9;
        this.f36517c = d8;
        this.f36518d = d9;
    }

    @Override // p304j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C8558v trySplit() {
        long j8 = this.f36515a;
        long j9 = (this.f36516b + j8) >>> 1;
        if (j9 <= j8) {
            return null;
        }
        this.f36515a = j9;
        return new C8558v(j8, j9, this.f36517c, this.f36518d);
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36516b - this.f36515a;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j8 = this.f36515a;
        if (j8 >= this.f36516b) {
            return false;
        }
        doubleConsumer.accept(ThreadLocalRandom.current().m14432a(this.f36517c, this.f36518d));
        this.f36515a = j8 + 1;
        return true;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j8 = this.f36515a;
        long j9 = this.f36516b;
        if (j8 < j9) {
            this.f36515a = j9;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                doubleConsumer.accept(current.m14432a(this.f36517c, this.f36518d));
                j8++;
            } while (j8 < j9);
        }
    }
}
