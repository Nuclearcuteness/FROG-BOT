package p304j$.util.stream;

import java.util.ArrayDeque;
import java.util.function.Consumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.f1 */
/* loaded from: classes2.dex */
public final class C8743f1 extends AbstractC8748g1 {
    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        InterfaceC8602D0 m14596a;
        if (!m14598c()) {
            return false;
        }
        boolean tryAdvance = this.f36845d.tryAdvance(consumer);
        if (!tryAdvance) {
            if (this.f36844c == null && (m14596a = AbstractC8748g1.m14596a(this.f36846e)) != null) {
                Spliterator spliterator = m14596a.spliterator();
                this.f36845d = spliterator;
                return spliterator.tryAdvance(consumer);
            }
            this.f36842a = null;
        }
        return tryAdvance;
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.f36842a == null) {
            return;
        }
        if (this.f36845d == null) {
            Spliterator spliterator = this.f36844c;
            if (spliterator == null) {
                ArrayDeque m14597b = m14597b();
                while (true) {
                    InterfaceC8602D0 m14596a = AbstractC8748g1.m14596a(m14597b);
                    if (m14596a != null) {
                        m14596a.forEach(consumer);
                    } else {
                        this.f36842a = null;
                        return;
                    }
                }
            } else {
                spliterator.forEachRemaining(consumer);
            }
        } else {
            while (tryAdvance(consumer)) {
            }
        }
    }
}
