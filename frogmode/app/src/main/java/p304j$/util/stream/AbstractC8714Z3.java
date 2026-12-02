package p304j$.util.stream;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.Z3 */
/* loaded from: classes2.dex */
public abstract class AbstractC8714Z3 implements Spliterator {

    /* renamed from: a */
    public final Spliterator f36788a;

    /* renamed from: b */
    public final AtomicBoolean f36789b;

    /* renamed from: c */
    public boolean f36790c;

    /* renamed from: d */
    public int f36791d;

    /* renamed from: c */
    public abstract Spliterator mo14546c(Spliterator spliterator);

    @Override // p304j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return -1L;
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    @Override // p304j$.util.Spliterator
    public void forEachRemaining(Consumer consumer) {
        while (tryAdvance(consumer)) {
        }
    }

    public AbstractC8714Z3(Spliterator spliterator) {
        this.f36790c = true;
        this.f36788a = spliterator;
        this.f36789b = new AtomicBoolean();
    }

    public AbstractC8714Z3(Spliterator spliterator, AbstractC8714Z3 abstractC8714Z3) {
        this.f36790c = true;
        this.f36788a = spliterator;
        abstractC8714Z3.getClass();
        this.f36789b = abstractC8714Z3.f36789b;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36788a.estimateSize();
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return this.f36788a.characteristics() & (-16449);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f36788a.getComparator();
    }

    @Override // p304j$.util.Spliterator
    public Spliterator trySplit() {
        Spliterator trySplit = this.f36788a.trySplit();
        if (trySplit != null) {
            return mo14546c(trySplit);
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m14562b() {
        return (this.f36791d == 0 && this.f36789b.get()) ? false : true;
    }

    @Override // p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8512G trySplit() {
        return (InterfaceC8512G) trySplit();
    }

    @Override // p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8515J trySplit() {
        return (InterfaceC8515J) trySplit();
    }

    @Override // p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8509D trySplit() {
        return (InterfaceC8509D) trySplit();
    }

    @Override // p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8518M trySplit() {
        return (InterfaceC8518M) trySplit();
    }
}
