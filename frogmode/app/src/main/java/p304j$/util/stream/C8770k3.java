package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.k3 */
/* loaded from: classes2.dex */
public final class C8770k3 extends AbstractC8703X2 implements InterfaceC8515J {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14051l(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14018D(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8703X2
    /* renamed from: e */
    public final AbstractC8703X2 mo14554e(Spliterator spliterator) {
        return new C8770k3(this.f36769b, spliterator, this.f36768a);
    }

    @Override // p304j$.util.stream.AbstractC8703X2
    /* renamed from: d */
    public final void mo14553d() {
        C8659O2 c8659o2 = new C8659O2();
        this.f36775h = c8659o2;
        Objects.requireNonNull(c8659o2);
        this.f36772e = this.f36769b.m14571R(new C8765j3(c8659o2, 1));
        this.f36773f = new C8572h(this, 11);
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final InterfaceC8515J trySplit() {
        return (InterfaceC8515J) super.trySplit();
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final InterfaceC8518M trySplit() {
        return (InterfaceC8515J) super.trySplit();
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final Spliterator trySplit() {
        return (InterfaceC8515J) super.trySplit();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(LongConsumer longConsumer) {
        long j8;
        Objects.requireNonNull(longConsumer);
        boolean m14550a = m14550a();
        if (m14550a) {
            C8659O2 c8659o2 = (C8659O2) this.f36775h;
            long j9 = this.f36774g;
            int m14528u = c8659o2.m14528u(j9);
            if (c8659o2.f36815c == 0 && m14528u == 0) {
                j8 = ((long[]) c8659o2.f36707e)[(int) j9];
            } else {
                j8 = ((long[][]) c8659o2.f36708f)[m14528u][(int) (j9 - c8659o2.f36816d[m14528u])];
            }
            longConsumer.accept(j8);
        }
        return m14550a;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(LongConsumer longConsumer) {
        if (this.f36775h == null && !this.f36776i) {
            Objects.requireNonNull(longConsumer);
            m14552c();
            Objects.requireNonNull(longConsumer);
            C8765j3 c8765j3 = new C8765j3(longConsumer, 0);
            this.f36769b.m14570Q(this.f36771d, c8765j3);
            this.f36776i = true;
            return;
        }
        while (tryAdvance(longConsumer)) {
        }
    }
}
