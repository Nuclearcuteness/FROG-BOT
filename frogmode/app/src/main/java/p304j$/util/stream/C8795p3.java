package p304j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Objects;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.p3 */
/* loaded from: classes2.dex */
public final class C8795p3 extends AbstractC8800q3 implements Spliterator {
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

    public C8795p3(Spliterator spliterator, long j8, long j9) {
        super(spliterator, j8, j9, 0L, Math.min(spliterator.estimateSize(), j9));
    }

    @Override // p304j$.util.stream.AbstractC8800q3
    /* renamed from: a */
    public final Spliterator mo14610a(Spliterator spliterator, long j8, long j9, long j10, long j11) {
        return new C8795p3(spliterator, j8, j9, j10, j11);
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        long j8;
        Objects.requireNonNull(consumer);
        long j9 = this.f36919e;
        long j10 = this.f36915a;
        if (j10 >= j9) {
            return false;
        }
        while (true) {
            j8 = this.f36918d;
            if (j10 <= j8) {
                break;
            }
            this.f36917c.tryAdvance(new C8675S(25));
            this.f36918d++;
        }
        if (j8 >= this.f36919e) {
            return false;
        }
        this.f36918d = j8 + 1;
        return this.f36917c.tryAdvance(consumer);
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        long j8 = this.f36919e;
        long j9 = this.f36915a;
        if (j9 >= j8) {
            return;
        }
        long j10 = this.f36918d;
        if (j10 >= j8) {
            return;
        }
        if (j10 >= j9 && this.f36917c.estimateSize() + j10 <= this.f36916b) {
            this.f36917c.forEachRemaining(consumer);
            this.f36918d = this.f36919e;
            return;
        }
        while (j9 > this.f36918d) {
            this.f36917c.tryAdvance(new C8675S(26));
            this.f36918d++;
        }
        while (this.f36918d < this.f36919e) {
            this.f36917c.tryAdvance(consumer);
            this.f36918d++;
        }
    }
}
