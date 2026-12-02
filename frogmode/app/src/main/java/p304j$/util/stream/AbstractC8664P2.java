package p304j$.util.stream;

import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;

/* renamed from: j$.util.stream.P2 */
/* loaded from: classes2.dex */
public abstract class AbstractC8664P2 implements InterfaceC8518M {

    /* renamed from: a */
    public int f36696a;

    /* renamed from: b */
    public final int f36697b;

    /* renamed from: c */
    public int f36698c;

    /* renamed from: d */
    public final int f36699d;

    /* renamed from: e */
    public Object f36700e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC8669Q2 f36701f;

    /* renamed from: a */
    public abstract void mo14515a(int i8, Object obj, Object obj2);

    /* renamed from: b */
    public abstract InterfaceC8518M mo14516b(Object obj, int i8, int i9);

    /* renamed from: c */
    public abstract InterfaceC8518M mo14517c(int i8, int i9, int i10, int i11);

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

    public AbstractC8664P2(AbstractC8669Q2 abstractC8669Q2, int i8, int i9, int i10, int i11) {
        this.f36701f = abstractC8669Q2;
        this.f36696a = i8;
        this.f36697b = i9;
        this.f36698c = i10;
        this.f36699d = i11;
        Object[] objArr = abstractC8669Q2.f36708f;
        this.f36700e = objArr == null ? abstractC8669Q2.f36707e : objArr[i8];
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        int i8 = this.f36696a;
        int i9 = this.f36699d;
        int i10 = this.f36697b;
        if (i8 == i10) {
            return i9 - this.f36698c;
        }
        long[] jArr = this.f36701f.f36816d;
        return ((jArr[i10] + i9) - jArr[i8]) - this.f36698c;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        int i8 = this.f36696a;
        int i9 = this.f36697b;
        if (i8 >= i9 && (i8 != i9 || this.f36698c >= this.f36699d)) {
            return false;
        }
        Object obj2 = this.f36700e;
        int i10 = this.f36698c;
        this.f36698c = i10 + 1;
        mo14515a(i10, obj2, obj);
        int i11 = this.f36698c;
        Object obj3 = this.f36700e;
        AbstractC8669Q2 abstractC8669Q2 = this.f36701f;
        if (i11 == abstractC8669Q2.mo14520t(obj3)) {
            this.f36698c = 0;
            int i12 = this.f36696a + 1;
            this.f36696a = i12;
            Object[] objArr = abstractC8669Q2.f36708f;
            if (objArr != null && i12 <= i9) {
                this.f36700e = objArr[i12];
            }
        }
        return true;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(Object obj) {
        AbstractC8669Q2 abstractC8669Q2;
        Objects.requireNonNull(obj);
        int i8 = this.f36696a;
        int i9 = this.f36699d;
        int i10 = this.f36697b;
        if (i8 < i10 || (i8 == i10 && this.f36698c < i9)) {
            int i11 = this.f36698c;
            while (true) {
                abstractC8669Q2 = this.f36701f;
                if (i8 >= i10) {
                    break;
                }
                Object obj2 = abstractC8669Q2.f36708f[i8];
                abstractC8669Q2.mo14519s(obj2, i11, abstractC8669Q2.mo14520t(obj2), obj);
                i8++;
                i11 = 0;
            }
            abstractC8669Q2.mo14519s(this.f36696a == i10 ? this.f36700e : abstractC8669Q2.f36708f[i10], i11, i9, obj);
            this.f36696a = i10;
            this.f36698c = i9;
        }
    }

    @Override // p304j$.util.Spliterator
    public final InterfaceC8518M trySplit() {
        int i8 = this.f36696a;
        int i9 = this.f36697b;
        if (i8 < i9) {
            int i10 = i9 - 1;
            int i11 = this.f36698c;
            AbstractC8669Q2 abstractC8669Q2 = this.f36701f;
            InterfaceC8518M mo14517c = mo14517c(i8, i10, i11, abstractC8669Q2.mo14520t(abstractC8669Q2.f36708f[i10]));
            this.f36696a = i9;
            this.f36698c = 0;
            this.f36700e = abstractC8669Q2.f36708f[i9];
            return mo14517c;
        }
        if (i8 != i9) {
            return null;
        }
        int i12 = this.f36698c;
        int i13 = (this.f36699d - i12) / 2;
        if (i13 == 0) {
            return null;
        }
        InterfaceC8518M mo14516b = mo14516b(this.f36700e, i12, i13);
        this.f36698c += i13;
        return mo14516b;
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8512G trySplit() {
        return (InterfaceC8512G) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8515J trySplit() {
        return (InterfaceC8515J) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8509D trySplit() {
        return (InterfaceC8509D) trySplit();
    }
}
