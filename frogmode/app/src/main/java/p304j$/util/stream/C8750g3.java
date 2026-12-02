package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.g3 */
/* loaded from: classes2.dex */
public final class C8750g3 extends AbstractC8703X2 implements InterfaceC8509D {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14049j(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14016B(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8703X2
    /* renamed from: e */
    public final AbstractC8703X2 mo14554e(Spliterator spliterator) {
        return new C8750g3(this.f36769b, spliterator, this.f36768a);
    }

    @Override // p304j$.util.stream.AbstractC8703X2
    /* renamed from: d */
    public final void mo14553d() {
        C8639K2 c8639k2 = new C8639K2();
        this.f36775h = c8639k2;
        Objects.requireNonNull(c8639k2);
        this.f36772e = this.f36769b.m14571R(new C8745f3(c8639k2, 1));
        this.f36773f = new C8572h(this, 9);
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final InterfaceC8509D trySplit() {
        return (InterfaceC8509D) super.trySplit();
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final InterfaceC8518M trySplit() {
        return (InterfaceC8509D) super.trySplit();
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final Spliterator trySplit() {
        return (InterfaceC8509D) super.trySplit();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        double d8;
        Objects.requireNonNull(doubleConsumer);
        boolean m14550a = m14550a();
        if (m14550a) {
            C8639K2 c8639k2 = (C8639K2) this.f36775h;
            long j8 = this.f36774g;
            int m14528u = c8639k2.m14528u(j8);
            if (c8639k2.f36815c == 0 && m14528u == 0) {
                d8 = ((double[]) c8639k2.f36707e)[(int) j8];
            } else {
                d8 = ((double[][]) c8639k2.f36708f)[m14528u][(int) (j8 - c8639k2.f36816d[m14528u])];
            }
            doubleConsumer.accept(d8);
        }
        return m14550a;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        if (this.f36775h == null && !this.f36776i) {
            Objects.requireNonNull(doubleConsumer);
            m14552c();
            Objects.requireNonNull(doubleConsumer);
            C8745f3 c8745f3 = new C8745f3(doubleConsumer, 0);
            this.f36769b.m14570Q(this.f36771d, c8745f3);
            this.f36776i = true;
            return;
        }
        while (tryAdvance(doubleConsumer)) {
        }
    }
}
