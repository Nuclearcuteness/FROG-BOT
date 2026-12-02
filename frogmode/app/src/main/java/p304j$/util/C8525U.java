package p304j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.U */
/* loaded from: classes2.dex */
public final class C8525U implements InterfaceC8509D {

    /* renamed from: a */
    public final double[] f36425a;

    /* renamed from: b */
    public int f36426b;

    /* renamed from: c */
    public final int f36427c;

    /* renamed from: d */
    public final int f36428d;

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

    public C8525U(double[] dArr, int i8, int i9, int i10) {
        this.f36425a = dArr;
        this.f36426b = i8;
        this.f36427c = i9;
        this.f36428d = i10 | 16448;
    }

    @Override // p304j$.util.Spliterator
    public final InterfaceC8509D trySplit() {
        int i8 = this.f36426b;
        int i9 = (this.f36427c + i8) >>> 1;
        if (i8 >= i9) {
            return null;
        }
        this.f36426b = i9;
        return new C8525U(this.f36425a, i8, i9, this.f36428d);
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        int i8;
        doubleConsumer.getClass();
        double[] dArr = this.f36425a;
        int length = dArr.length;
        int i9 = this.f36427c;
        if (length < i9 || (i8 = this.f36426b) < 0) {
            return;
        }
        this.f36426b = i9;
        if (i8 < i9) {
            do {
                doubleConsumer.accept(dArr[i8]);
                i8++;
            } while (i8 < i9);
        }
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        int i8 = this.f36426b;
        if (i8 < 0 || i8 >= this.f36427c) {
            return false;
        }
        this.f36426b = i8 + 1;
        doubleConsumer.accept(this.f36425a[i8]);
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36427c - this.f36426b;
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return this.f36428d;
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC8385a.m14056q(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
