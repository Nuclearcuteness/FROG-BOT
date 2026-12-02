package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.i3 */
/* loaded from: classes2.dex */
public final class C8760i3 extends AbstractC8703X2 implements InterfaceC8512G {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14050k(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14017C(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8703X2
    /* renamed from: e */
    public final AbstractC8703X2 mo14554e(Spliterator spliterator) {
        return new C8760i3(this.f36769b, spliterator, this.f36768a);
    }

    @Override // p304j$.util.stream.AbstractC8703X2
    /* renamed from: d */
    public final void mo14553d() {
        C8649M2 c8649m2 = new C8649M2();
        this.f36775h = c8649m2;
        Objects.requireNonNull(c8649m2);
        this.f36772e = this.f36769b.m14571R(new C8755h3(c8649m2, 1));
        this.f36773f = new C8572h(this, 10);
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final InterfaceC8512G trySplit() {
        return (InterfaceC8512G) super.trySplit();
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final InterfaceC8518M trySplit() {
        return (InterfaceC8512G) super.trySplit();
    }

    @Override // p304j$.util.stream.AbstractC8703X2, p304j$.util.Spliterator
    public final Spliterator trySplit() {
        return (InterfaceC8512G) super.trySplit();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(IntConsumer intConsumer) {
        int i8;
        Objects.requireNonNull(intConsumer);
        boolean m14550a = m14550a();
        if (m14550a) {
            C8649M2 c8649m2 = (C8649M2) this.f36775h;
            long j8 = this.f36774g;
            int m14528u = c8649m2.m14528u(j8);
            if (c8649m2.f36815c == 0 && m14528u == 0) {
                i8 = ((int[]) c8649m2.f36707e)[(int) j8];
            } else {
                i8 = ((int[][]) c8649m2.f36708f)[m14528u][(int) (j8 - c8649m2.f36816d[m14528u])];
            }
            intConsumer.accept(i8);
        }
        return m14550a;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(IntConsumer intConsumer) {
        if (this.f36775h == null && !this.f36776i) {
            Objects.requireNonNull(intConsumer);
            m14552c();
            Objects.requireNonNull(intConsumer);
            C8755h3 c8755h3 = new C8755h3(intConsumer, 0);
            this.f36769b.m14570Q(this.f36771d, c8755h3);
            this.f36776i = true;
            return;
        }
        while (tryAdvance(intConsumer)) {
        }
    }
}
