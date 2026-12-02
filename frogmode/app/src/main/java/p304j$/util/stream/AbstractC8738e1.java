package p304j$.util.stream;

import java.util.ArrayDeque;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.e1 */
/* loaded from: classes2.dex */
public abstract class AbstractC8738e1 extends AbstractC8748g1 implements InterfaceC8518M {
    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(Object obj) {
        InterfaceC8597C0 interfaceC8597C0;
        if (!m14598c()) {
            return false;
        }
        boolean tryAdvance = ((InterfaceC8518M) this.f36845d).tryAdvance(obj);
        if (!tryAdvance) {
            if (this.f36844c == null && (interfaceC8597C0 = (InterfaceC8597C0) AbstractC8748g1.m14596a(this.f36846e)) != null) {
                InterfaceC8518M spliterator = interfaceC8597C0.spliterator();
                this.f36845d = spliterator;
                return spliterator.tryAdvance(obj);
            }
            this.f36842a = null;
        }
        return tryAdvance;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(Object obj) {
        if (this.f36842a == null) {
            return;
        }
        if (this.f36845d == null) {
            Spliterator spliterator = this.f36844c;
            if (spliterator == null) {
                ArrayDeque m14597b = m14597b();
                while (true) {
                    InterfaceC8597C0 interfaceC8597C0 = (InterfaceC8597C0) AbstractC8748g1.m14596a(m14597b);
                    if (interfaceC8597C0 != null) {
                        interfaceC8597C0.mo14487f(obj);
                    } else {
                        this.f36842a = null;
                        return;
                    }
                }
            } else {
                ((InterfaceC8518M) spliterator).forEachRemaining(obj);
            }
        } else {
            while (tryAdvance(obj)) {
            }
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
