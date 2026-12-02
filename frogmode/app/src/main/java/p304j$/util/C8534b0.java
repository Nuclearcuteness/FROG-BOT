package p304j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.b0 */
/* loaded from: classes2.dex */
public final class C8534b0 implements InterfaceC8515J {

    /* renamed from: a */
    public final long[] f36443a;

    /* renamed from: b */
    public int f36444b;

    /* renamed from: c */
    public final int f36445c;

    /* renamed from: d */
    public final int f36446d;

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

    public C8534b0(long[] jArr, int i8, int i9, int i10) {
        this.f36443a = jArr;
        this.f36444b = i8;
        this.f36445c = i9;
        this.f36446d = i10 | 16448;
    }

    @Override // p304j$.util.Spliterator
    public final InterfaceC8515J trySplit() {
        int i8 = this.f36444b;
        int i9 = (this.f36445c + i8) >>> 1;
        if (i8 >= i9) {
            return null;
        }
        this.f36444b = i9;
        return new C8534b0(this.f36443a, i8, i9, this.f36446d);
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(LongConsumer longConsumer) {
        int i8;
        longConsumer.getClass();
        long[] jArr = this.f36443a;
        int length = jArr.length;
        int i9 = this.f36445c;
        if (length < i9 || (i8 = this.f36444b) < 0) {
            return;
        }
        this.f36444b = i9;
        if (i8 < i9) {
            do {
                longConsumer.accept(jArr[i8]);
                i8++;
            } while (i8 < i9);
        }
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        int i8 = this.f36444b;
        if (i8 < 0 || i8 >= this.f36445c) {
            return false;
        }
        this.f36444b = i8 + 1;
        longConsumer.accept(this.f36443a[i8]);
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36445c - this.f36444b;
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return this.f36446d;
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC8385a.m14056q(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
