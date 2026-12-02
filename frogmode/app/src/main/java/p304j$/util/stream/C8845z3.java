package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.z3 */
/* loaded from: classes2.dex */
public final class C8845z3 extends AbstractC8703X2 {
    @Override // p304j$.util.stream.AbstractC8703X2
    /* renamed from: e */
    public final AbstractC8703X2 mo14554e(Spliterator spliterator) {
        return new C8845z3(this.f36769b, spliterator, this.f36768a);
    }

    @Override // p304j$.util.stream.AbstractC8703X2
    /* renamed from: d */
    public final void mo14553d() {
        C8673R2 c8673r2 = new C8673R2();
        this.f36775h = c8673r2;
        Objects.requireNonNull(c8673r2);
        this.f36772e = this.f36769b.m14571R(new C8840y3(c8673r2, 0));
        this.f36773f = new C8572h(this, 12);
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Object obj;
        Objects.requireNonNull(consumer);
        boolean m14550a = m14550a();
        if (!m14550a) {
            return m14550a;
        }
        C8673R2 c8673r2 = (C8673R2) this.f36775h;
        long j8 = this.f36774g;
        if (c8673r2.f36815c != 0) {
            if (j8 >= c8673r2.count()) {
                throw new IndexOutOfBoundsException(Long.toString(j8));
            }
            for (int i8 = 0; i8 <= c8673r2.f36815c; i8++) {
                long j9 = c8673r2.f36816d[i8];
                Object[] objArr = c8673r2.f36710f[i8];
                if (j8 < objArr.length + j9) {
                    obj = objArr[(int) (j8 - j9)];
                }
            }
            throw new IndexOutOfBoundsException(Long.toString(j8));
        }
        if (j8 < c8673r2.f36814b) {
            obj = c8673r2.f36709e[(int) j8];
        } else {
            throw new IndexOutOfBoundsException(Long.toString(j8));
        }
        consumer.m14499q(obj);
        return m14550a;
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.f36775h == null && !this.f36776i) {
            Objects.requireNonNull(consumer);
            m14552c();
            Objects.requireNonNull(consumer);
            C8840y3 c8840y3 = new C8840y3(consumer, 1);
            this.f36769b.m14570Q(this.f36771d, c8840y3);
            this.f36776i = true;
            return;
        }
        while (tryAdvance(consumer)) {
        }
    }
}
