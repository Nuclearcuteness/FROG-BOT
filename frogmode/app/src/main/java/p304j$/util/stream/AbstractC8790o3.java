package p304j$.util.stream;

import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;

/* renamed from: j$.util.stream.o3 */
/* loaded from: classes2.dex */
public abstract class AbstractC8790o3 extends AbstractC8800q3 implements InterfaceC8518M {
    /* renamed from: b */
    public abstract Object mo14611b();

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

    public AbstractC8790o3(InterfaceC8518M interfaceC8518M, long j8, long j9) {
        super(interfaceC8518M, j8, j9, 0L, Math.min(interfaceC8518M.estimateSize(), j9));
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(Object obj) {
        long j8;
        Objects.requireNonNull(obj);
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
            ((InterfaceC8518M) this.f36917c).tryAdvance(mo14611b());
            this.f36918d++;
        }
        if (j8 >= this.f36919e) {
            return false;
        }
        this.f36918d = j8 + 1;
        return ((InterfaceC8518M) this.f36917c).tryAdvance(obj);
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        long j8 = this.f36919e;
        long j9 = this.f36915a;
        if (j9 >= j8) {
            return;
        }
        long j10 = this.f36918d;
        if (j10 >= j8) {
            return;
        }
        if (j10 >= j9 && ((InterfaceC8518M) this.f36917c).estimateSize() + j10 <= this.f36916b) {
            ((InterfaceC8518M) this.f36917c).forEachRemaining(obj);
            this.f36918d = this.f36919e;
            return;
        }
        while (j9 > this.f36918d) {
            ((InterfaceC8518M) this.f36917c).tryAdvance(mo14611b());
            this.f36918d++;
        }
        while (this.f36918d < this.f36919e) {
            ((InterfaceC8518M) this.f36917c).tryAdvance(obj);
            this.f36918d++;
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
