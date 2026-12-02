package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8515J;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.t3 */
/* loaded from: classes2.dex */
public final class C8815t3 extends AbstractC8820u3 implements InterfaceC8515J, LongConsumer {

    /* renamed from: f */
    public long f36948f;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14051l(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14018D(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8835x3
    /* renamed from: c */
    public final Spliterator mo14616c(Spliterator spliterator) {
        return new C8815t3((InterfaceC8515J) spliterator, this);
    }

    @Override // p304j$.util.stream.AbstractC8820u3
    /* renamed from: e */
    public final void mo14617e(Object obj) {
        ((LongConsumer) obj).accept(this.f36948f);
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j8) {
        this.f36948f = j8;
    }

    @Override // p304j$.util.stream.AbstractC8820u3
    /* renamed from: f */
    public final AbstractC8725b3 mo14618f(int i8) {
        return new C8719a3(i8);
    }
}
